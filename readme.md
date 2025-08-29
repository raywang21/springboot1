实现了一个最简单的spring boot程序，当访问/hello时返回一个字符串。
返回的函数直接在HelloController.java中定义
但这里又调用了clojure，通过import clojure.lang.RT
动态加载"com/example/demo/clojure_utils.clj"文件，并调用其中的foo函数。

在启动web服务器后，可以随时修改clojure脚本，修改将立即生效，无需重启服务器。
但请注意这个clj文件不是在src\main下的原始文件，而是编译后存放在
build\resources\main\com\example\demo\clojure_utils.clj下的这个文件。

有了这个机制，未来可以实现热加载clojure脚本，无需重启整个应用程序。
用clojure来做业务逻辑层，再去调用数据访问层的java程序。

注意这里是每次动态调用clj文件，这样效率较低，未来投入生产环境，
要么改成用static {
        // Require the Clojure namespace
        Clojure.var("clojure.core", "require").invoke(Clojure.read("com.example.demo.clojure-utils"));
    }静态调用clojure文件，要么把clojure文件改成java实现。

实际开发中，controller层，每次新增一个endpoint，改动倒是不多。但是参数传递，采用@RequestBody，把传入参数转换为一个对象，这里涉及到新建UserDto对象，基本要复制User对象的全部内容，显得重复。
UserDto对象里面，还可以使用注解来做参数校验，比如@NotBlank，@Email等。
使用BeanUtil.copyProperties来把userDto对象的内容拷贝到User对象，然后使用userRepository.save来把User对象存入数据库。
User对象定义了数据库表结构和各个字段的名称，userRepository来做CRUD，这些都不用改。

导致tomcat不断重启的，是校验部分和service层调用userRepository的代码。
