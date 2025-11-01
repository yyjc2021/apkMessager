package com.facebook.react.bridge;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.MJY;
import p000X.MRO;
import p000X.N99;
import p000X.OSA;
import p000X.OSB;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ReactMarker {
    public static final Queue A02 = new ConcurrentLinkedQueue();
    public static final List A01 = new CopyOnWriteArrayList();
    public static final List A00 = new CopyOnWriteArrayList();

    public static final void addFabricListener(OSA osa) {
        C24750yX.A0G(osa, 0);
        List list = A00;
        if (list.contains(osa)) {
            return;
        }
        list.add(osa);
    }

    public static final void addListener(OSB osb) {
        C24750yX.A0G(osb, 0);
        List list = A01;
        if (list.contains(osb)) {
            return;
        }
        list.add(osb);
    }

    public static final void clearFabricMarkerListeners() {
        A00.clear();
    }

    public static final void clearMarkerListeners() {
        A01.clear();
    }

    public static final void logFabricMarker(MJY mjy, String str, int i, long j) {
        Iterator it = A00.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("logFabricMarker");
        }
    }

    public static final native void nativeLogMarker(String str, long j);

    public static final void notifyNativeMarker(MJY mjy, Long l) {
        if (!mjy.hasMatchingNameMarker) {
            return;
        }
        long jLongValue = l != null ? l.longValue() : SystemClock.uptimeMillis();
        if (!N99.A00) {
            Queue queue = A02;
            String strName = mjy.name();
            C24750yX.A0G(strName, 1);
            MRO mro = new MRO();
            mro.A01 = strName;
            mro.A00 = jLongValue;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            queue.add(mro);
            return;
        }
        nativeLogMarker(mjy.name(), jLongValue);
        while (true) {
            MRO mro2 = (MRO) A02.poll();
            if (mro2 == null) {
                return;
            } else {
                nativeLogMarker(mro2.A01, mro2.A00);
            }
        }
    }

    public static final void removeFabricListener(OSA osa) {
        C24750yX.A0G(osa, 0);
        A00.remove(osa);
    }

    public static final void removeListener(OSB osb) {
        C24750yX.A0G(osb, 0);
        A01.remove(osb);
    }

    public static final void logMarker(MJY mjy, int i) {
        C24750yX.A0G(mjy, 0);
        logMarker(mjy, (String) null, i);
    }

    public static final void logMarker(String str, int i) {
        C24750yX.A0G(str, 0);
        logMarker(str, (String) null, i);
    }

    public static final void logMarker(MJY mjy, String str) {
        C24750yX.A0G(mjy, 0);
        logMarker(mjy, str, 0);
    }

    public static final void logMarker(String str, String str2) {
        C24750yX.A0G(str, 0);
        logMarker(str, str2, 0);
    }

    public static final void logMarker(String str, String str2, int i) {
        C24750yX.A0G(str, 0);
        logMarker(MJY.valueOf(str), str2, i);
    }

    public static final void logMarker(MJY mjy, String str, int i) {
        C24750yX.A0G(mjy, 0);
        logMarker(mjy, str, i, null);
    }

    public static final void logMarker(MJY mjy) {
        C24750yX.A0G(mjy, 0);
        logMarker(mjy, (String) null, 0);
    }

    public static final void logMarker(String str) {
        C24750yX.A0G(str, 0);
        logMarker(str, (String) null, 0);
    }

    public static final void logMarker(MJY mjy, long j) {
        C24750yX.A0G(mjy, 0);
        logMarker(mjy, null, 0, Long.valueOf(j));
    }

    public static final void logMarker(MJY mjy, String str, int i, Long l) {
        C24750yX.A0G(mjy, 0);
        logFabricMarker(mjy, str, i);
        Iterator it = A01.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("logMarker");
        }
        notifyNativeMarker(mjy, l);
    }

    public static final void logFabricMarker(MJY mjy, String str, int i) {
        C24750yX.A0G(mjy, 0);
        logFabricMarker(mjy, str, i, SystemClock.uptimeMillis(), 0);
    }

    public static final void logFabricMarker(MJY mjy, String str, int i, long j, int i2) {
        Iterator it = A00.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("logFabricMarker");
        }
    }
}
