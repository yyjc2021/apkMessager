package com.facebook.jni;

import com.facebook.jni.NativeSoftErrorReporterProxy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C09D;
import p000X.C09E;
import p000X.C0LC;
import p000X.C0NH;

/* loaded from: classes.dex */
public final class NativeSoftErrorReporterProxy {
    public static ExecutorService sErrorReportingExecutorService;
    public static C0LC sErrorReportingGkReader;
    public static WeakReference sFbErrorReporterWeakReference;
    public static final LinkedList sSoftErrorCache = new LinkedList();

    public static native void generateNativeSoftError();

    public static synchronized void flushSoftErrorCacheAsync() {
        final C0NH c0nh;
        WeakReference weakReference = sFbErrorReporterWeakReference;
        if (weakReference != null && (c0nh = (C0NH) weakReference.get()) != null && sErrorReportingGkReader != null) {
            LinkedList linkedList = sSoftErrorCache;
            if (!linkedList.isEmpty()) {
                final ArrayList arrayListA0t = AnonymousClass001.A0t();
                synchronized (linkedList) {
                    arrayListA0t.addAll(linkedList);
                    linkedList.clear();
                }
                sErrorReportingExecutorService.execute(new Runnable() { // from class: X.0wI
                    public static final String __redex_internal_original_name = "NativeSoftErrorReporterProxy$1";

                    @Override // java.lang.Runnable
                    public void run() {
                        C0LC c0lc = NativeSoftErrorReporterProxy.sErrorReportingGkReader;
                        if (c0lc == null || !c0lc.D8R()) {
                            return;
                        }
                        Iterator it = arrayListA0t.iterator();
                        while (it.hasNext()) {
                            c0nh.DBH((C09D) it.next());
                        }
                    }
                });
            }
        }
    }

    public static void softReport(int i, String str, String str2, Throwable th, int i2) {
        String strA0k = AbstractC10760Rg.A0k("[Native] ", i != 1 ? i != 2 ? "<level:unknown> " : "<level:mustfix> " : "<level:warning> ", str);
        synchronized (NativeSoftErrorReporterProxy.class) {
            LinkedList linkedList = sSoftErrorCache;
            synchronized (linkedList) {
                C09E c09eA01 = C09D.A01(strA0k, str2);
                c09eA01.A04 = th;
                c09eA01.A00 = i2;
                linkedList.addLast(new C09D(c09eA01));
                while (linkedList.size() >= 50) {
                    linkedList.removeFirst();
                }
            }
        }
        flushSoftErrorCacheAsync();
    }

    public static void softReport(int i, String str, String str2, int i2) {
        softReport(i, str, str2, null, i2);
    }
}
