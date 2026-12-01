# Long Download Engine
被精神分裂症（树苗嫁接）开发的 高性能、功能丰富、支持多线程负载均衡的 Java \ Android 下载引擎库

## 特性
1. 支持单线程下载
2. 支持多线程负载均衡下载，动态下载分担与调整
3. 支持暂停 \ 恢复 \ 停止 \ 退出
5. 支持状态回调 \ 进度回调 \ 速度回调 \ 剩余时间回调，动态计算数据，并可自定义回调间隔时间
6. 支持下载速度限制
7. 支持自定义请求头
8. 支持自定义代理
9. 支持全部下载和部分下载（通过 Range 头部）
10. 支持下载任务管理，可退出下载 \ 从退出状态恢复下载
11. 支持同步 \ 异步下载
12. 支持 Android

## 使用示例
### 普通下载器
```java
        LongDownloadEngine.newDownloader(url, directoryPath)
                .setTag("TAG")
                .setFollowRedirects(true) // 重定向
                .setAutoResolveName(false) // 决定是使用现有文件，还是从响应头 \ URL 里解析
                .setHeader("", "") // 请求头
                .setProxy(new Proxy()) // 代理
                .setStatusChangeYier((tag, oldStatus, newStatus, e) -> {
                    // 状态回调
                    System.err.println(tag + " | 旧状态: " + oldStatus + " | 新状态: " + newStatus);
                })
                .setProgressYier(7, (tag, length, downloaded, progress) -> {
                    // 进度回调
                    System.err.println(tag + " | 总长度: " + length + " | 已下载: " + downloaded);
                })
                .setProgressIncreaseYier(7, (tag, increase) -> {
                    // 进度增长回调
                    System.err.println(tag + " | 增长: " + increase);
                })
                .setSpeedYier(7, (tag, speed) -> {
                    // 速度回调
                    System.err.println(tag + " ｜ 速度: " + speed);
                })
                .setRemainingTimeYier(1000, (tag, remainingTime) -> {
                    // 剩余时间回调
                    System.err.println(tag + " ｜ 剩余时间: " + remainingTime);
                })
                .setErrorYier((tag, e) -> {
                    // 错误回调
                    System.err.println(tag + " ｜ 下载出错: " + e.getMessage());
                    e.printStackTrace();
                })
                .setCompletedYier(tag -> {
                    // 完成状态回调（也可在状态回调里监听）
                    System.err.println(tag + " ｜ 下载完成！");
                })
                .startDownload();
```

### 单线程下载任务
```java
        SingleThreadDownloadTask singleThreadDownloadTask = LongDownloadEngine.newSingleThreadDownloadTask(url, directoryPath)
                .setTag("TAG")
                .setFollowRedirects(true) // 重定向
                .setAutoResolveName(false) // 决定是使用现有文件，还是从响应头 \ URL 里解析
                .setHeader("", "") // 请求头
                .setProxy(new Proxy()) // 代理
                .setMaxSpeed(10000) //速度限制
                .setStatusChangeYier((tag, oldStatus, newStatus, e) -> {
                    // 状态回调
                    System.err.println(tag + " | 旧状态: " + oldStatus + " | 新状态: " + newStatus);
                })
                .setProgressYier(7, (tag, length, downloaded, progress) -> {
                    // 进度回调
                    System.err.println(tag + " | 总长度: " + length + " | 已下载: " + downloaded);
                })
                .setProgressIncreaseYier(7, (tag, increase) -> {
                    // 进度增长回调
                    System.err.println(tag + " | 增长: " + increase);
                })
                .setSpeedYier(7, (tag, speed) -> {
                    // 速度回调
                    System.err.println(tag + " ｜ 速度: " + speed);
                })
                .setRemainingTimeYier(1000, (tag, remainingTime) -> {
                    // 剩余时间回调
                    System.err.println(tag + " ｜ 剩余时间: " + remainingTime);
                })
                .setErrorYier((tag, e) -> {
                    // 错误回调
                    System.err.println(tag + " ｜ 下载出错: " + e.getMessage());
                    e.printStackTrace();
                })
                .setCompletedYier(tag -> {
                    // 完成状态回调（也可在状态回调里监听）
                    System.err.println(tag + " ｜ 下载完成！");
                });
        singleThreadDownloadTask.startDownloadSync(); // 同步下载
        SingleThreadDownloadTask.TaskStates taskStates = singleThreadDownloadTask.exit(); // 退出任务，导出任务数据
```

### 多线程下载任务
```java
        MultiThreadDownloadTask multiThreadDownloadTask = LongDownloadEngine.newMultiThreadDownloadTask(url, directoryPath,
                        21) // 21 线程
                .setTag("TAG")
                .setFollowRedirects(true) // 重定向
                .setAutoResolveName(false) // 决定是使用现有文件，还是从响应头 \ URL 里解析
                .setHeader("", "") // 请求头
                .setProxy(new Proxy()) // 代理
                .setStatusChangeYier((tag, oldStatus, newStatus, e) -> {
                    // 状态回调
                    System.err.println(tag + " | 旧状态: " + oldStatus + " | 新状态: " + newStatus);
                })
                .setProgressYier(7, (tag, length, downloaded, progress) -> {
                    // 进度回调
                    System.err.println(tag + " | 总长度: " + length + " | 已下载: " + downloaded);
                })
                .setProgressIncreaseYier(7, (tag, increase) -> {
                    // 进度增长回调
                    System.err.println(tag + " | 增长: " + increase);
                })
                .setSpeedYier(7, (tag, speed) -> {
                    // 速度回调
                    System.err.println(tag + " ｜ 速度: " + speed);
                })
                .setRemainingTimeYier(1000, (tag, remainingTime) -> {
                    // 剩余时间回调
                    System.err.println(tag + " ｜ 剩余时间: " + remainingTime);
                })
                .setErrorYier((tag, e) -> {
                    // 错误回调
                    System.err.println(tag + " ｜ 下载出错: " + e.getMessage());
                    e.printStackTrace();
                })
                .setCompletedYier(tag -> {
                    // 完成状态回调（也可在状态回调里监听）
                    System.err.println(tag + " ｜ 下载完成！");
                });
        multiThreadDownloadTask.startDownload();
        MultiThreadDownloadTask.TaskStates taskStates = multiThreadDownloadTask.exit(); // 退出任务，导出任务数据
        MultiThreadDownloadTask.buildUnfinishedInstance(taskStates); // 恢复状态
```

### 下载前检查
```java
        InspectResult inspect = downloader.inspect(); // 检查下载文件数据
        InspectResult inspect = DownloadInspector.inspect(url, destFile, autoResolveName); // 检查下载文件数据
```

### 启用平台支持
```java
        // 启用 Java File 支持（默认启用）
        LongDownloadEngine.enableJavaFileSupport(this);

        // 启用 Android Uri 支持（Android项目需手动启用）
        LongDownloadEngine.enableAndroidUriSupport(this);
```

### 配置 HTTP Client
```java
        // 总配置
        LongDownloadEngine.setClientConfigurator(builder -> {
            builder.connectTimeout(Value.CLIENT_CONNECT_TIMEOUT_SECOND, TimeUnit.SECONDS);
        });

        // 单独设置 HTTP Client
        LongDownloadEngine.newDownloader(url, directoryPath)
                .useOkHttpClient(null);

        // 配置当前 HTTP Client
        LongDownloadEngine.newDownloader(url, directoryPath)
                .configureOkHttpClient(builder -> {
                    // 配置
                });
```

### Android
```java
        // 支持 Android，只需使用类型为 UriDownloadFile 的对象参数即可（类型已内置）
        LongDownloadEngine.newDownloader(url, new UriDownloadFile(context, uri, isTreeUri))
                .startDownload();
```

### 自定义实现平台支持
1. 实现 RandomAccessOutput</br>
提供随机定位写入、调整大小和字节写入能力，供下载器写入数据使用。
```java
public class CustomRandomAccessOutput implements RandomAccessOutput {
    @Override
    public void seek(long offset) throws IOException {
        // 定位到指定字节偏移量
    }

    @Override
    public void setLength(long length) throws IOException {
        // 设置目标大小
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        // 写入数据
    }

    @Override
    public void close() throws IOException {
        // 释放底层资源
    }
}
```
2. 实现 DownloadFile</br>
封装自定义存储介质的文件/目录操作，并通过 toRecord() 导出 FileRecord 以支持任务退出与恢复。
```java
public class CustomDownloadFile implements DownloadFile {
    public static final String RECORD_TYPE = "custom_storage";
    public static final String KEY_PATH = "path";

    private final String path;

    public CustomDownloadFile(String path) {
        this.path = path;
    }

    @Override
    public boolean exists() {
        return false;
    }

    @Override
    public boolean isDirectory() {
        return false;
    }

    @Override
    public String getName() {
        return null;
    }

    @Override
    public String getPath() {
        return path != null ? path : "";
    }

    @Override
    public long length() {
        return 0;
    }

    @Override
    public DownloadFile generateUniqueFile(String fileName) {
        return new CustomDownloadFile(path + "/" + fileName);
    }

    @Override
    public void createDirs() {
    }

    @Override
    public void createNewFile() throws IOException {
    }

    @Override
    public RandomAccessOutput openForWrite() throws IOException {
        return new CustomRandomAccessOutput();
    }

    @Override
    public FileRecord toRecord() {
        FileRecord record = new FileRecord();
        record.setType(RECORD_TYPE);
        record.put(KEY_PATH, path);
        return record;
    }
}
```
3. 实现 FileRecordRestorer 并注册</br>
用于从退出导出的 FileRecord 中恢复 DownloadFile 实例。
```java
public class CustomDownloadFileRestorer implements FileRecordRestorer {
    @Override
    public String supportedType() {
        return CustomDownloadFile.RECORD_TYPE;
    }

    @Override
    public DownloadFile restore(FileRecord record) {
        if (record == null) {
            return null;
        }
        String path = record.get(CustomDownloadFile.KEY_PATH);
        return path != null ? new CustomDownloadFile(path) : null;
    }
}

// 注册自定义恢复器
FileRecordRestorerRegistry.register(new CustomDownloadFileRestorer());
```
4. 传入下载器或任务使用
```java
DownloadFile customFile = new CustomDownloadFile("/custom/path/target.bin");

LongDownloadEngine.newMultiThreadDownloadTask(url, customFile, 7)
        .setTag("CUSTOM_TAG")
        .startDownload();
```


