package com.facebook.darts;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.storage.cask.fbapps.FBCask;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC22356AkH;
import p000X.AbstractC29061Hl;
import p000X.AbstractC47492Mj1;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C0GK;
import p000X.C0GM;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.ECH;
import p000X.M1Y;
import p000X.N12;

/* loaded from: classes9.dex */
public final class FileDartsLoggerAppJob {
    public static final void A00() {
        N12 n12 = (N12) AbstractC29061Hl.A06(C18P.A0K(), 131956);
        AtomicBoolean atomicBoolean = n12.A09;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (n12) {
            long jNanoTime = System.nanoTime();
            try {
                FBCask fBCask = (FBCask) C273418w.A0D(n12.A02);
                M1Y m1y = AbstractC47492Mj1.A00;
                C24750yX.A0D(m1y);
                File fileA0F = AnonymousClass001.A0F(fBCask.A04(n12.A00, m1y), "DARTS_EVENTS");
                if (fileA0F.exists()) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(fileA0F));
                    try {
                        Object object = objectInputStream.readObject();
                        objectInputStream.close();
                        C24750yX.A0K(object, "null cannot be cast to non-null type kotlin.collections.Map<com.facebook.darts.EventId, com.facebook.darts.DartsEventList>");
                        Iterator itA12 = AnonymousClass001.A12((Map) object);
                        if (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            entryA13.getKey();
                            entryA13.getValue();
                            throw AnonymousClass001.A0R("monitor-enter");
                        }
                        N12.A00(n12);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C0GM.A00(objectInputStream, th);
                            throw th2;
                        }
                    }
                } else {
                    C18960nH.A0E("FileDartsLogger", "darts event file not found!");
                }
            } catch (IOException unused) {
            }
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            if (n12.A0A) {
                Iterator itA0u = C18O.A0u(n12.A08);
                if (itA0u.hasNext()) {
                    itA0u.next();
                    throw AnonymousClass001.A0R("timestamps");
                }
                C0GK c0gk = new C0GK();
                LinkedHashMap linkedHashMapA00 = N12.A00(n12);
                ArrayList arrayListA11 = ECH.A11(linkedHashMapA00);
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA00);
                while (itA10.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA10);
                    AbstractC22356AkH.A1V(((EventId) entryA132.getKey()).name(), String.valueOf(AnonymousClass001.A01(entryA132.getValue())), arrayListA11);
                }
                C05A.A0F(arrayListA11, c0gk);
                c0gk.put("total_events", String.valueOf(0));
                ((LightweightQuickPerformanceLogger) C273418w.A0D(n12.A06)).markerGenerateWithAnnotations(635571873, (short) 2, jNanoTime2, TimeUnit.NANOSECONDS, c0gk.A06());
            }
        }
        atomicBoolean.set(true);
    }
}
