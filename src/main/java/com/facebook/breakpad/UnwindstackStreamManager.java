package com.facebook.breakpad;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class UnwindstackStreamManager {
    public static volatile boolean isRegistered;
    public static boolean isUnwindstackJniLoaded;

    public static native void nativeRegister(String str, String str2);

    public static native void nativeUnregister();

    static {
        try {
            C20050pB.loadLibrary("unwindstack_stream");
            isUnwindstackJniLoaded = true;
        } catch (UnsatisfiedLinkError e) {
            C18960nH.A0H("unwindstack", "Failed to load unwindstack jni library: ", e);
        }
    }

    public static boolean register() {
        String strA05;
        boolean z;
        synchronized (UnwindstackStreamManager.class) {
            if (!isRegistered) {
                if (isUnwindstackJniLoaded) {
                    try {
                        strA05 = C20050pB.A05("libunwindstack_binary.so");
                    } catch (IOException e) {
                        C18960nH.A0H("unwindstack", "Error registering unwindstack stream", e);
                    }
                    if (strA05 == null) {
                        C18960nH.A0E("unwindstack", "Unable to find libunwindstack_binary.so");
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("libunwindstack_binary.so");
                        ArrayList arrayList2 = new ArrayList();
                        File parentFile = new File(strA05).getParentFile();
                        if (parentFile != null) {
                            arrayList2.add(parentFile.getCanonicalPath());
                        }
                        for (int i = 0; i < arrayList.size(); i++) {
                            String str = (String) arrayList.get(i);
                            ReentrantReadWriteLock reentrantReadWriteLock = C20050pB.A0A;
                            reentrantReadWriteLock.readLock().lock();
                            try {
                                String[] strArrA02 = null;
                                if (C20050pB.A0E != null) {
                                    int i2 = 0;
                                    while (i2 < C20050pB.A0E.length) {
                                        strArrA02 = C20050pB.A0E[i2].A02(str);
                                        i2++;
                                        if (strArrA02 != null) {
                                            break;
                                        }
                                    }
                                }
                                reentrantReadWriteLock.readLock().unlock();
                                if (strArrA02 == null) {
                                    C18960nH.A0O("unwindstack", "unable to find dependencies for %s, but it's okay for SystemLoadWrapperSoSource", arrayList.get(i));
                                } else {
                                    for (String str2 : strArrA02) {
                                        String strA052 = C20050pB.A05(str2);
                                        if (strA052 == null) {
                                            C18960nH.A0O("unwindstack", "unable to find path for %s", str2);
                                        } else if (!arrayList.contains(str2) && !strA052.startsWith("/system") && !strA052.startsWith("/vendor") && !strA052.startsWith("/apex") && !strA052.startsWith("/odm")) {
                                            arrayList.add(str2);
                                            File parentFile2 = new File(strA052).getParentFile();
                                            if (parentFile2 != null) {
                                                String canonicalPath = parentFile2.getCanonicalPath();
                                                if (!arrayList2.contains(canonicalPath)) {
                                                    arrayList2.add(canonicalPath);
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                AnonymousClass001.A1M(reentrantReadWriteLock);
                                throw th;
                            }
                        }
                        StringBuilder sb = new StringBuilder((String) arrayList2.get(0));
                        for (int i3 = 1; i3 < arrayList2.size(); i3++) {
                            sb.append(":");
                            sb.append((String) arrayList2.get(i3));
                        }
                        nativeRegister(strA05, sb.toString());
                        z = true;
                        isRegistered = z;
                    }
                } else {
                    C18960nH.A0E("unwindstack", "Loading unwindstack jni native library failed. Cannot register unwindstack stream to breakpad");
                }
                z = false;
                isRegistered = z;
            }
        }
        return isRegistered;
    }
}
