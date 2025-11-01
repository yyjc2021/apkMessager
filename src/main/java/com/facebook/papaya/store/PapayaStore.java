package com.facebook.papaya.store;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC53186Q6c;
import p000X.AnonymousClass001;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2AA;
import p000X.C2AH;
import p000X.C54494R8b;
import p000X.C54617RDz;
import p000X.EnumC52174Pee;
import p000X.EnumC52204Pfr;
import p000X.H8L;
import p000X.InterfaceC55539Rk6;

/* loaded from: classes10.dex */
public final class PapayaStore {
    public static final AtomicInteger sSequenceId;
    public final InterfaceC55539Rk6 mEventListener;
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("papaya-store");
        sSequenceId = AbstractC50863Ofy.A18(1);
    }

    public PapayaStore(HybridData hybridData) {
        this.mHybridData = hybridData;
        this.mEventListener = null;
    }

    public static native HybridData initHybrid(String str, String str2, ScheduledExecutorService scheduledExecutorService, Map map, String str3, Long l);

    private native void nativeCleanup(Callback callback);

    private native void nativeErase(Query query, Callback callback);

    private native void nativeEraseAll(Callback callback);

    private native void nativeNormalize(Callback callback);

    private native void nativeRead(Query query, Callback callback);

    private native void nativeRegisterProperty(long j, int i, long j2, String str, Callback callback);

    private native void nativeRegisterRecord(long j, Set set, long j2, String str, Callback callback);

    private native void nativeWrite(long j, Map map, String str, long j2, Callback callback);

    private void notifyListener(EnumC52174Pee enumC52174Pee, Map map, ListenableFuture listenableFuture) {
        if (this.mEventListener != null) {
            int iIncrementAndGet = sSequenceId.incrementAndGet();
            C54494R8b c54494R8b = (C54494R8b) this.mEventListener;
            C24750yX.A0H(enumC52174Pee, 0, map);
            QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c54494R8b.A01);
            int iA00 = AbstractC53186Q6c.A00(enumC52174Pee);
            quickPerformanceLoggerA0C.markerStart(iA00, iIncrementAndGet, false);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C273418w.A0C(c54494R8b.A01).markerAnnotate(iA00, iIncrementAndGet, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
            C1E6.A0D(new H8L(iIncrementAndGet, 4, enumC52174Pee, this), listenableFuture);
        }
    }

    public ListenableFuture registerProperty(long j, EnumC52204Pfr enumC52204Pfr, long j2, String str) {
        Callback callback = new Callback();
        nativeRegisterProperty(j, enumC52204Pfr.value, j2, "", callback);
        C2AH c2ahA01 = C2AA.A01(new C54617RDz(callback, 2), callback.mFuture);
        notifyListener(EnumC52174Pee.REGISTER_PROPERTY, RegularImmutableMap.A03, c2ahA01);
        return c2ahA01;
    }

    public ListenableFuture registerRecord(long j, ImmutableSet immutableSet, long j2, String str) {
        Callback callback = new Callback();
        nativeRegisterRecord(j, immutableSet, j2, "", callback);
        C2AH c2ahA01 = C2AA.A01(new C54617RDz(callback, 2), callback.mFuture);
        notifyListener(EnumC52174Pee.REGISTER_RECORD, ImmutableMap.m424of((Object) "record_id", (Object) String.valueOf(j)), c2ahA01);
        return c2ahA01;
    }

    public ListenableFuture write(long j, ImmutableMap immutableMap, String str, long j2) {
        String str2 = str;
        Callback callback = new Callback();
        if (str == null) {
            str2 = "";
        }
        nativeWrite(j, immutableMap, str2, 0L, callback);
        C2AH c2ahA01 = C2AA.A01(new C54617RDz(callback, 2), callback.mFuture);
        notifyListener(EnumC52174Pee.WRITE, ImmutableMap.m424of((Object) "record_id", (Object) String.valueOf(j)), c2ahA01);
        return c2ahA01;
    }

    public PapayaStore(String str, String str2, ScheduledExecutorService scheduledExecutorService, Map map, String str3, Long l, InterfaceC55539Rk6 interfaceC55539Rk6) {
        this.mHybridData = initHybrid(str, str2, scheduledExecutorService, map, str3, l);
        this.mEventListener = interfaceC55539Rk6;
        if (interfaceC55539Rk6 != null) {
            File file = new File(str, AbstractC10760Rg.A0Z(str2, ".db"));
            EnumC52174Pee enumC52174Pee = EnumC52174Pee.INIT;
            ImmutableMap immutableMapM425of = ImmutableMap.m425of((Object) "size_kb", (Object) String.valueOf(file.length() / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED), (Object) "db_name", (Object) str2);
            C24750yX.A0G(immutableMapM425of, 1);
            EventBuilder eventBuilderMarkEventBuilder = C273418w.A0C(((C54494R8b) interfaceC55539Rk6).A01).markEventBuilder(AbstractC53186Q6c.A00(enumC52174Pee), "INIT");
            Iterator it = immutableMapM425of.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                eventBuilderMarkEventBuilder.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
            eventBuilderMarkEventBuilder.annotate("experiment_name", ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36875743096078940L));
            eventBuilderMarkEventBuilder.report();
        }
    }
}
