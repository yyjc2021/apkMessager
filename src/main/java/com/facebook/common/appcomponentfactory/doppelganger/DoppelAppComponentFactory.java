package com.facebook.common.appcomponentfactory.doppelganger;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.util.Log;
import dalvik.system.DelegateLastClassLoader;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes9.dex */
public abstract class DoppelAppComponentFactory extends AppComponentFactory {
    public static String cachedProcessName;
    public static AppComponentFactory delegate;

    static {
        DoppelDexStatus.A00();
        Log.w("DoppelAppComponentFact", "Loading libappcomponentfactory-jni.so");
        System.loadLibrary("appcomponentfactory-jni");
        Log.w("DoppelAppComponentFact", "libappcomponentfactory-jni.so is loaded");
    }

    private ClassLoader createSplitClassLoader(String str, ClassLoader classLoader, ApplicationInfo applicationInfo) {
        String splitApkPath = getSplitApkPath(applicationInfo, str);
        if (splitApkPath == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("SplitApk not found for");
            sb.append(str);
            Log.w("DoppelAppComponentFact", sb.toString());
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Found splitApk at ");
        sb2.append(splitApkPath);
        Log.w("DoppelAppComponentFact", sb2.toString());
        doDistractHook();
        setMadviseFileForRangeEnabled(false);
        DelegateLastClassLoader delegateLastClassLoader = new DelegateLastClassLoader(splitApkPath, applicationInfo.nativeLibraryDir, classLoader);
        setMadviseFileForRangeEnabled(true);
        unhook();
        return delegateLastClassLoader;
    }

    private void delegateInstantiateClassLoader(ClassLoader classLoader, ApplicationInfo applicationInfo) {
        loadActualAppComponentFactory(classLoader);
        AppComponentFactory appComponentFactory = delegate;
        if (appComponentFactory != null) {
            appComponentFactory.instantiateClassLoader(classLoader, applicationInfo);
        }
    }

    private native void doDistractHook();

    private boolean ensureDelegateInitialized(ClassLoader classLoader) {
        if (delegate != null) {
            return true;
        }
        if (shouldSkipAppComponenFactory()) {
            Log.w("DoppelAppComponentFact", "Using IsolatedProcessAppComponentFactory for isolated process.");
            delegate = new IsolatedProcessAppComponentFactory();
            return true;
        }
        Log.w("DoppelAppComponentFact", "Delegate not initialized yet, fallback loading.");
        loadActualAppComponentFactory(classLoader);
        return delegate != null;
    }

    public static synchronized String getProcessNameByPid(int i) {
        String strTrim;
        File file;
        String str = cachedProcessName;
        if (str != null) {
            return str;
        }
        Log.w("DoppelAppComponentFact", "Enter slow path of getProcessNameByPid");
        strTrim = "";
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("/proc/");
            sb.append(i);
            sb.append("/cmdline");
            file = new File(sb.toString());
        } catch (IOException e) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Unable to get process name for pid from /proc");
            sb2.append(i);
            Log.w("DoppelAppComponentFact", sb2.toString(), e);
        }
        if (!file.exists() || !file.canRead()) {
            cachedProcessName = strTrim;
            return strTrim;
        }
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        String line = bufferedReader.readLine();
        strTrim = line != null ? line.trim() : "";
        bufferedReader.close();
        cachedProcessName = strTrim;
        return strTrim;
    }

    private String getSplitApkPath(ApplicationInfo applicationInfo, String str) {
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("split_");
        sb.append(str);
        sb.append(".apk");
        String string = sb.toString();
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].endsWith(string)) {
                return strArr[i];
            }
        }
        return null;
    }

    public static boolean isAppZygoteProcess(int i) {
        String processName = Application.getProcessName();
        if (processName != null) {
            logProcessInfo(processName);
            return processName.contains("_zygote");
        }
        String processNameByPid = getProcessNameByPid(i);
        logProcessInfo(processNameByPid);
        return processNameByPid.contains("_zygote");
    }

    private void loadActualAppComponentFactory(ClassLoader classLoader) {
        try {
            delegate = (AppComponentFactory) classLoader.loadClass(actualAppComponentFactoryName()).getConstructor(null).newInstance(null);
            StringBuilder sb = new StringBuilder();
            sb.append("Delegate factory has been initialized ");
            sb.append(delegate);
            Log.w("DoppelAppComponentFact", sb.toString());
        } catch (Exception e) {
            Log.e("DoppelAppComponentFact", "Failed to load delegate class", e);
        }
    }

    private void logDelegateNotInitialized(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Delegate not initialized for ");
        sb.append(str);
        Log.e("DoppelAppComponentFact", sb.toString());
    }

    public static void logProcessInfo(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("uid:");
        sb.append(Process.myUid());
        sb.append(" pid:");
        sb.append(Process.myPid());
        sb.append(" tid:");
        sb.append(Process.myTid());
        sb.append(" name:");
        sb.append(str);
        Log.w("DoppelAppComponentFact", sb.toString());
    }

    private native void setMadviseFileForRangeEnabled(boolean z);

    private native void unhook();

    public abstract String actualAppComponentFactoryName();

    @Override // android.app.AppComponentFactory
    public Activity instantiateActivity(ClassLoader classLoader, String str, Intent intent) {
        if (ensureDelegateInitialized(classLoader)) {
            return delegate.instantiateActivity(classLoader, str, intent);
        }
        logDelegateNotInitialized("instantiateActivity");
        return super.instantiateActivity(classLoader, str, intent);
    }

    @Override // android.app.AppComponentFactory
    public Application instantiateApplication(ClassLoader classLoader, String str) {
        if (ensureDelegateInitialized(classLoader)) {
            return delegate.instantiateApplication(classLoader, str);
        }
        logDelegateNotInitialized("instantiateApplication");
        return super.instantiateApplication(classLoader, str);
    }

    @Override // android.app.AppComponentFactory
    public ClassLoader instantiateClassLoader(ClassLoader classLoader, ApplicationInfo applicationInfo) {
        Log.w("DoppelAppComponentFact", "Enter instantiateClassLoader");
        if (shouldSkipAppComponenFactory()) {
            Log.w("DoppelAppComponentFact", "Skipping instantiateClassLoader for secondary processes.");
            return super.instantiateClassLoader(classLoader, applicationInfo);
        }
        if (classLoader instanceof DelegateLastClassLoader) {
            throw new RuntimeException("Base apk shouldn't be using a DelegateLastClassLoader in doppel-dex build! It can create inifiite loops!");
        }
        ClassLoader classLoaderCreateSplitClassLoader = createSplitClassLoader("d_longtail_raw_v13", classLoader, applicationInfo);
        if (classLoaderCreateSplitClassLoader != null) {
            delegateInstantiateClassLoader(classLoaderCreateSplitClassLoader, applicationInfo);
            return classLoaderCreateSplitClassLoader;
        }
        Log.w("DoppelAppComponentFact", "Could not create split class loader for d_longtail_raw_v13");
        delegateInstantiateClassLoader(classLoader, applicationInfo);
        return super.instantiateClassLoader(classLoader, applicationInfo);
    }

    @Override // android.app.AppComponentFactory
    public ContentProvider instantiateProvider(ClassLoader classLoader, String str) {
        if (ensureDelegateInitialized(classLoader)) {
            return delegate.instantiateProvider(classLoader, str);
        }
        logDelegateNotInitialized("instantiateProvider");
        return super.instantiateProvider(classLoader, str);
    }

    @Override // android.app.AppComponentFactory
    public BroadcastReceiver instantiateReceiver(ClassLoader classLoader, String str, Intent intent) {
        if (ensureDelegateInitialized(classLoader)) {
            return delegate.instantiateReceiver(classLoader, str, intent);
        }
        logDelegateNotInitialized("instantiateReceiver");
        return super.instantiateReceiver(classLoader, str, intent);
    }

    @Override // android.app.AppComponentFactory
    public Service instantiateService(ClassLoader classLoader, String str, Intent intent) {
        if (ensureDelegateInitialized(classLoader)) {
            return delegate.instantiateService(classLoader, str, intent);
        }
        logDelegateNotInitialized("instantiateService");
        return super.instantiateService(classLoader, str, intent);
    }

    public boolean shouldSkipAppComponenFactory() {
        if (Process.isIsolated()) {
            Log.w("DoppelAppComponentFact", "Is current process isolated true.");
            return true;
        }
        Log.w("DoppelAppComponentFact", "Is current process isolated false.");
        return isAppZygoteProcess(Process.myPid());
    }
}
