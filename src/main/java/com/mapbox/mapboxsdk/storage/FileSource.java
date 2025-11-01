package com.mapbox.mapboxsdk.storage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import com.mapbox.mapboxsdk.MapStrictMode;
import com.mapbox.mapboxsdk.Mapbox;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.log.Logger;
import com.mapbox.mapboxsdk.utils.FileUtils;
import com.mapbox.mapboxsdk.utils.ThreadUtils;
import java.io.File;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36434HSp;
import p000X.AbstractC50865Og0;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class FileSource {
    public static FileSource INSTANCE = null;
    public static final String MAPBOX_SHARED_PREFERENCE_RESOURCES_CACHE_PATH = "fileSourceResourcesCachePath";
    public static final String TAG = "Mbgl-FileSource";
    public static String internalCachePath;
    public static String resourcesCachePath;
    public static boolean sPersistCacheAcrossLogouts;
    public long nativePtr;
    public static final Lock resourcesCachePathLoaderLock = new ReentrantLock();
    public static final Lock internalCachePathLoaderLock = new ReentrantLock();

    /* renamed from: com.mapbox.mapboxsdk.storage.FileSource$1 */
    public class C04861 implements FileUtils.OnCheckFileWritePermissionListener {
        public final /* synthetic */ Context val$applicationContext;
        public final /* synthetic */ ResourcesCachePathChangeCallback val$callback;
        public final /* synthetic */ String val$path;

        public C04861(Context context, String str, ResourcesCachePathChangeCallback resourcesCachePathChangeCallback) {
            context = context;
            str = str;
            resourcesCachePathChangeCallback = resourcesCachePathChangeCallback;
        }

        @Override // com.mapbox.mapboxsdk.utils.FileUtils.OnCheckFileWritePermissionListener
        public void onError() {
            String strA0Z = AbstractC10760Rg.A0Z("Path is not writable: ", str);
            Logger.m431e(FileSource.TAG, strA0Z);
            resourcesCachePathChangeCallback.onError(strA0Z);
        }

        @Override // com.mapbox.mapboxsdk.utils.FileUtils.OnCheckFileWritePermissionListener
        public void onWritePermissionGranted() {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(MapboxConstants.MAPBOX_SHARED_PREFERENCES, 0).edit();
            editorEdit.putString(FileSource.MAPBOX_SHARED_PREFERENCE_RESOURCES_CACHE_PATH, str);
            editorEdit.apply();
            FileSource.internalSetResourcesCachePath(context, str, resourcesCachePathChangeCallback);
        }
    }

    /* renamed from: com.mapbox.mapboxsdk.storage.FileSource$2 */
    public class C04872 implements ResourcesCachePathChangeCallback {
        public final /* synthetic */ ResourcesCachePathChangeCallback val$callback;

        public C04872(ResourcesCachePathChangeCallback resourcesCachePathChangeCallback) {
            resourcesCachePathChangeCallback = resourcesCachePathChangeCallback;
        }

        @Override // com.mapbox.mapboxsdk.storage.FileSource.ResourcesCachePathChangeCallback
        public void onError(String str) {
            FileSource.this.deactivate();
            resourcesCachePathChangeCallback.onError(str);
        }

        @Override // com.mapbox.mapboxsdk.storage.FileSource.ResourcesCachePathChangeCallback
        public void onSuccess(String str) {
            FileSource.this.deactivate();
            Lock lock = FileSource.resourcesCachePathLoaderLock;
            lock.lock();
            FileSource.resourcesCachePath = str;
            lock.unlock();
            resourcesCachePathChangeCallback.onSuccess(str);
        }
    }

    public interface ResourceTransformCallback {
        String onURL(int i, String str);
    }

    public interface ResourcesCachePathChangeCallback {
        void onError(String str);

        void onSuccess(String str);
    }

    public FileSource(String str, AssetManager assetManager) {
        Mapbox.validateMapbox();
        initialize(Mapbox.INSTANCE.accessToken, str, assetManager);
    }

    public static String getCachePath(Context context) {
        String string = context.getSharedPreferences(MapboxConstants.MAPBOX_SHARED_PREFERENCES, 0).getString(MAPBOX_SHARED_PREFERENCE_RESOURCES_CACHE_PATH, null);
        if (isPathWritable(string)) {
            return string;
        }
        String defaultCachePath = getDefaultCachePath(context);
        context.getSharedPreferences(MapboxConstants.MAPBOX_SHARED_PREFERENCES, 0).edit().remove(MAPBOX_SHARED_PREFERENCE_RESOURCES_CACHE_PATH).apply();
        return defaultCachePath;
    }

    public static String getDefaultCachePath(Context context) {
        File dir;
        if (!isExternalStorageConfiguration(context) || !isExternalStorageReadable() || (dir = context.getExternalFilesDir(null)) == null) {
            dir = sPersistCacheAcrossLogouts ? context.getDir("mapbox", 0) : context.getFilesDir();
        }
        return dir.getAbsolutePath();
    }

    public static synchronized FileSource getInstance(Context context) {
        FileSource fileSource;
        fileSource = INSTANCE;
        if (fileSource == null) {
            fileSource = new FileSource(getResourcesCachePath(context), context.getResources().getAssets());
            INSTANCE = fileSource;
        }
        return fileSource;
    }

    public static String getInternalCachePath(Context context) {
        Lock lock = internalCachePathLoaderLock;
        lock.lock();
        try {
            String absolutePath = internalCachePath;
            if (absolutePath == null) {
                absolutePath = context.getCacheDir().getAbsolutePath();
                internalCachePath = absolutePath;
            }
            lock.unlock();
            return absolutePath;
        } catch (Throwable th) {
            internalCachePathLoaderLock.unlock();
            throw th;
        }
    }

    public static String getResourcesCachePath(Context context) {
        Lock lock = resourcesCachePathLoaderLock;
        lock.lock();
        try {
            String cachePath = resourcesCachePath;
            if (cachePath == null) {
                cachePath = getCachePath(context);
                resourcesCachePath = cachePath;
            }
            lock.unlock();
            return cachePath;
        } catch (Throwable th) {
            resourcesCachePathLoaderLock.unlock();
            throw th;
        }
    }

    private native void initialize(String str, String str2, AssetManager assetManager);

    public static void initializeFileDirsPaths(Context context) {
        ThreadUtils.checkThread(TAG);
        lockPathLoaders();
        if (resourcesCachePath == null || internalCachePath == null) {
            new FileDirsPathsTask().execute(context);
        }
    }

    public static void internalSetResourcesCachePath(Context context, String str, ResourcesCachePathChangeCallback resourcesCachePathChangeCallback) {
        FileSource fileSource = getInstance(context);
        fileSource.setResourceCachePath(str, new ResourcesCachePathChangeCallback() { // from class: com.mapbox.mapboxsdk.storage.FileSource.2
            public final /* synthetic */ ResourcesCachePathChangeCallback val$callback;

            public C04872(ResourcesCachePathChangeCallback resourcesCachePathChangeCallback2) {
                resourcesCachePathChangeCallback = resourcesCachePathChangeCallback2;
            }

            @Override // com.mapbox.mapboxsdk.storage.FileSource.ResourcesCachePathChangeCallback
            public void onError(String str2) {
                FileSource.this.deactivate();
                resourcesCachePathChangeCallback.onError(str2);
            }

            @Override // com.mapbox.mapboxsdk.storage.FileSource.ResourcesCachePathChangeCallback
            public void onSuccess(String str2) {
                FileSource.this.deactivate();
                Lock lock = FileSource.resourcesCachePathLoaderLock;
                lock.lock();
                FileSource.resourcesCachePath = str2;
                lock.unlock();
                resourcesCachePathChangeCallback.onSuccess(str2);
            }
        });
        fileSource.activate();
    }

    public static boolean isExternalStorageConfiguration(Context context) {
        String str;
        boolean z = false;
        try {
            Bundle bundle = ((PackageItemInfo) context.getPackageManager().getApplicationInfo(context.getPackageName(), 128)).metaData;
            if (bundle != null) {
                z = bundle.getBoolean(MapboxConstants.KEY_META_DATA_SET_STORAGE_EXTERNAL, false);
                return z;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e = e;
            str = "Failed to read the package metadata: ";
            Logger.m432e(TAG, str, e);
            MapStrictMode.strictModeViolation(e);
            return z;
        } catch (Exception e2) {
            e = e2;
            str = "Failed to read the storage key: ";
            Logger.m432e(TAG, str, e);
            MapStrictMode.strictModeViolation(e);
            return z;
        }
        return z;
    }

    public static boolean isExternalStorageReadable() {
        String externalStorageState = Environment.getExternalStorageState();
        if (AbstractC36434HSp.A00(121).equals(externalStorageState) || AbstractC36434HSp.A00(122).equals(externalStorageState)) {
            return true;
        }
        Logger.m437w(TAG, "External storage was requested but it isn't readable. For API level < 18 make sure you've requested READ_EXTERNAL_STORAGE or WRITE_EXTERNAL_STORAGE permissions in your app Manifest (defaulting to internal storage).");
        return false;
    }

    public static boolean isPathWritable(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return AnonymousClass001.A0G(str).canWrite();
    }

    public static void lockPathLoaders() {
        internalCachePathLoaderLock.lock();
        resourcesCachePathLoaderLock.lock();
    }

    private native void setResourceCachePath(String str, ResourcesCachePathChangeCallback resourcesCachePathChangeCallback);

    public static void setResourcesCachePath(String str, ResourcesCachePathChangeCallback resourcesCachePathChangeCallback) {
        Context contextA0M = AbstractC50865Og0.A0M();
        if (getInstance(contextA0M).isActivated()) {
            Logger.m437w(TAG, "Cannot set path, file source is activated. Make sure that the map or a resources download is not running.");
            resourcesCachePathChangeCallback.onError("Cannot set path, file source is activated. Make sure that the map or a resources download is not running.");
        } else if (str.equals(getResourcesCachePath(contextA0M))) {
            resourcesCachePathChangeCallback.onSuccess(str);
        } else {
            new FileUtils.CheckFileWritePermissionTask(new FileUtils.OnCheckFileWritePermissionListener() { // from class: com.mapbox.mapboxsdk.storage.FileSource.1
                public final /* synthetic */ Context val$applicationContext;
                public final /* synthetic */ ResourcesCachePathChangeCallback val$callback;
                public final /* synthetic */ String val$path;

                public C04861(Context contextA0M2, String str2, ResourcesCachePathChangeCallback resourcesCachePathChangeCallback2) {
                    context = contextA0M2;
                    str = str2;
                    resourcesCachePathChangeCallback = resourcesCachePathChangeCallback2;
                }

                @Override // com.mapbox.mapboxsdk.utils.FileUtils.OnCheckFileWritePermissionListener
                public void onError() {
                    String strA0Z = AbstractC10760Rg.A0Z("Path is not writable: ", str);
                    Logger.m431e(FileSource.TAG, strA0Z);
                    resourcesCachePathChangeCallback.onError(strA0Z);
                }

                @Override // com.mapbox.mapboxsdk.utils.FileUtils.OnCheckFileWritePermissionListener
                public void onWritePermissionGranted() {
                    SharedPreferences.Editor editorEdit = context.getSharedPreferences(MapboxConstants.MAPBOX_SHARED_PREFERENCES, 0).edit();
                    editorEdit.putString(FileSource.MAPBOX_SHARED_PREFERENCE_RESOURCES_CACHE_PATH, str);
                    editorEdit.apply();
                    FileSource.internalSetResourcesCachePath(context, str, resourcesCachePathChangeCallback);
                }
            }).execute(AnonymousClass001.A0G(str2));
        }
    }

    public static void unlockPathLoaders() {
        resourcesCachePathLoaderLock.unlock();
        internalCachePathLoaderLock.unlock();
    }

    public native void activate();

    public native void deactivate();

    public native void finalize();

    public native String getAccessToken();

    public native boolean isActivated();

    public native void setAccessToken(String str);

    public native void setApiBaseUrl(String str);

    public native void setResourceTransform(ResourceTransformCallback resourceTransformCallback);

    public class FileDirsPathsTask extends AsyncTask {
        public /* synthetic */ FileDirsPathsTask(C04861 c04861) {
        }

        @Override // android.os.AsyncTask
        public String[] doInBackground(Context... contextArr) {
            return new String[]{FileSource.getCachePath(contextArr[0]), contextArr[0].getCacheDir().getAbsolutePath()};
        }

        @Override // android.os.AsyncTask
        public void onCancelled() {
            FileSource.unlockPathLoaders();
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(String[] strArr) {
            FileSource.resourcesCachePath = strArr[0];
            FileSource.internalCachePath = strArr[1];
            FileSource.unlockPathLoaders();
        }

        public FileDirsPathsTask() {
        }
    }

    @Deprecated
    public static void setResourcesCachePath(Context context, String str, ResourcesCachePathChangeCallback resourcesCachePathChangeCallback) {
        setResourcesCachePath(str, resourcesCachePathChangeCallback);
    }
}
