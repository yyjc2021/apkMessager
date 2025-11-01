package com.facebook.storage.cask.fbapps;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC17300kB;
import p000X.AbstractC72213Tn;
import p000X.AbstractC874645f;
import p000X.AbstractC90264Jc;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C103254sC;
import p000X.C1HD;
import p000X.C1HE;
import p000X.C1HG;
import p000X.C1HJ;
import p000X.C1S2;
import p000X.C1S3;
import p000X.C1S5;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28871Gq;
import p000X.C2OR;
import p000X.C2OZ;
import p000X.C32411Zu;
import p000X.C32441Zx;
import p000X.C32461a0;
import p000X.C32471a2;
import p000X.C4DH;
import p000X.C4KT;
import p000X.C50732Lk;
import p000X.C53B;
import p000X.C5PB;
import p000X.C5PI;
import p000X.InterfaceC883849v;
import p000X.InterfaceC884049y;
import p000X.M1W;
import p000X.M1Y;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class FBCask extends AbstractC90264Jc implements InterfaceC884049y {
    public C1HE A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final String A0B;

    public FBCask(int i) {
    }

    public final File A01(FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 1);
        return A03(fbUserSession, null, i);
    }

    public final File A02(FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 1);
        C273418w.A0G(this.A06);
        C1S3 c1s3A02 = C1S2.A02(i);
        if (c1s3A02 != null && c1s3A02.A02) {
            C32441Zx.A00.A00(fbUserSession, (LightweightQuickPerformanceLogger) C273418w.A0D(this.A08), ((C32461a0) C272118f.A01(67164)).A00, this.A0B, C1S2.A03(i));
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        return BOn(null, new C32471a2(fbUserSessionImpl.A02, fbUserSessionImpl.A01), i);
    }

    public final File A03(FbUserSession fbUserSession, C2OR c2or, int i) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06.A00.get();
        C1S3 c1s3A02 = C1S2.A02(i);
        if (c1s3A02 != null && c1s3A02.A02) {
            C32441Zx.A00.A00(fbUserSession, (LightweightQuickPerformanceLogger) this.A08.A00.get(), ((C32461a0) C272118f.A01(67164)).A00, this.A0B, C1S2.A03(i));
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        return AWZ(c2or, new C32471a2(fbUserSessionImpl.A02, fbUserSessionImpl.A01), i);
    }

    @NeverInline
    public final File A04(FbUserSession fbUserSession, M1Y m1y) {
        C24750yX.A0G(fbUserSession, 1);
        return A03(fbUserSession, null, m1y.A00);
    }

    public final void A05() {
        ((AbstractC874645f) C273418w.A0D(this.A01)).A03();
        final C103254sC c103254sC = (C103254sC) C273418w.A0D(this.A02);
        C32411Zu c32411Zu = c103254sC.A02;
        Integer num = C0RG.A00;
        c32411Zu.A03(num).execute(new Runnable() { // from class: X.5P9
            public static final String __redex_internal_original_name = "FBMaxSizePluginController$requestCleanup$1";

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C103254sC c103254sC2 = c103254sC;
                    C103254sC.A00(c103254sC2).markerStart(38469641);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    C2O5 c2o5 = c103254sC2.A01;
                    Iterator itA10 = AnonymousClass001.A10(c2o5.A00());
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        JSONObject jSONObject = (JSONObject) entryA13.getValue();
                        if (strA0j != null && strA0j.length() != 0) {
                            C1S6 c1s6A00 = C1S6.A05.A00(jSONObject);
                            if (c1s6A00 == null) {
                                c2o5.A00.Co2(strA0j);
                            } else {
                                C24750yX.A0G(jSONObject, 0);
                                String strOptString = jSONObject.optString(C18M.A00(184));
                                if (strOptString == null || strOptString.length() == 0) {
                                    strOptString = "n/a";
                                }
                                mapA0w.put(strA0j, new C63422tx(c1s6A00, strOptString));
                            }
                        }
                    }
                    int[] iArrA04 = C1S2.A04();
                    int i = 0;
                    do {
                        int i2 = iArrA04[i];
                        String strA03 = C1S2.A03(i2);
                        C1S6 c1s6A002 = C1S2.A00(i2);
                        if (c1s6A002 != null && strA03 != null && !c1s6A002.A04) {
                            Iterator itA0v = C18O.A0v(c103254sC2.A02.A08.A04(null, i2));
                            while (itA0v.hasNext()) {
                                String strA00 = C1SX.A00((File) itA0v.next());
                                if (!mapA0w.containsKey(strA00)) {
                                    mapA0w.put(strA00, new C63422tx(c1s6A002, strA03));
                                }
                            }
                        }
                        i++;
                    } while (i < 222);
                    Iterator itA102 = AnonymousClass001.A10(mapA0w);
                    long j = 0;
                    while (itA102.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                        if (c103254sC2.A02((C63422tx) entryA132.getValue(), AnonymousClass001.A0j(entryA132)) > 0) {
                            j++;
                        }
                    }
                    C103254sC.A00(c103254sC2).markerAnnotate(38469641, "removalCount", j);
                    C103254sC.A00(c103254sC2).markerEnd(38469641, (short) 2);
                } catch (Throwable th) {
                    C103254sC c103254sC3 = c103254sC;
                    C103254sC.A00(c103254sC3).markerAnnotate(38469641, "removalCount", -1L);
                    C103254sC.A00(c103254sC3).markerEnd(38469641, (short) 2);
                    throw th;
                }
            }
        });
        final C5PB c5pb = (C5PB) C273418w.A0D(this.A04);
        c5pb.A02.A03(num).execute(new Runnable() { // from class: X.5PF
            public static final String __redex_internal_original_name = "FBStaleRemovalPluginController$requestCleanup$1";

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C5PB c5pb2 = c5pb;
                    ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pb2.A00)).markerStart(38469642);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    C2O5 c2o5 = ((AbstractC159207dG) c5pb2).A00;
                    Iterator itA10 = AnonymousClass001.A10(c2o5.A00());
                    while (true) {
                        if (!itA10.hasNext()) {
                            break;
                        }
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        JSONObject jSONObject = (JSONObject) entryA13.getValue();
                        if (strA0j != null && strA0j.length() != 0) {
                            C24750yX.A0G(jSONObject, 0);
                            long jOptLong = jSONObject.optLong(C18M.A00(581), -1L);
                            if (jOptLong < 0) {
                                c2o5.A00.Co2(strA0j);
                            } else {
                                C1S7 c1s7 = new C1S7(jOptLong, jSONObject.optBoolean(C18M.A00(464), false));
                                String strOptString = jSONObject.optString(C18M.A00(184));
                                if (strOptString == null || strOptString.length() == 0) {
                                    strOptString = "n/a";
                                }
                                long jOptLong2 = jSONObject.optLong(C18M.A00(2212), -1L);
                                C5PO c5po = new C5PO(c1s7, strOptString);
                                c5po.A00 = jOptLong2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                mapA0w.put(strA0j, c5po);
                            }
                        }
                    }
                    int[] iArrA04 = C1S2.A04();
                    int i = 0;
                    do {
                        int i2 = iArrA04[i];
                        String strA03 = C1S2.A03(i2);
                        C1S7 c1s7A01 = C1S2.A01(i2);
                        if (c1s7A01 != null && strA03 != null && !c1s7A01.A01) {
                            Iterator itA0v = C18O.A0v(c5pb2.A02.A08.A04(null, i2));
                            while (itA0v.hasNext()) {
                                String strA00 = C1SX.A00((File) itA0v.next());
                                if (!mapA0w.containsKey(strA00)) {
                                    C5PO c5po2 = new C5PO(c1s7A01, strA03);
                                    c5po2.A00 = -1L;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    mapA0w.put(strA00, c5po2);
                                }
                            }
                        }
                        i++;
                    } while (i < 222);
                    Iterator itA102 = AnonymousClass001.A10(mapA0w);
                    long j = 0;
                    while (itA102.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                        String strA0j2 = AnonymousClass001.A0j(entryA132);
                        C5PO c5po3 = (C5PO) entryA132.getValue();
                        boolean zA0V = C24750yX.A0V(strA0j2, c5po3);
                        try {
                            ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pb2.A00)).markerStart(38469644);
                            File fileA0G = AnonymousClass001.A0G(strA0j2);
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            long jLastModified = c5po3.A00;
                            long j2 = 0;
                            if (jLastModified <= 0) {
                                jLastModified = fileA0G.lastModified() / 1000;
                            }
                            if (jLastModified > 0 && jCurrentTimeMillis < jLastModified) {
                                j2 = -1;
                            } else if (jLastModified > 0) {
                                long j3 = ((C1S7) ((C63422tx) c5po3).A00).A00;
                                long j4 = jLastModified + j3;
                                if (j4 > 0 && j4 < jCurrentTimeMillis) {
                                    c5pb2.A02.A05(fileA0G);
                                    ((AbstractC159207dG) c5pb2).A00.A00.Co2(strA0j2);
                                    fileA0G.mkdirs();
                                    j2 = jCurrentTimeMillis - (j4 - j3);
                                }
                            }
                            if (((LightweightQuickPerformanceLogger) C273418w.A0D(c5pb2.A00)).isMarkerOn(38469644, zA0V)) {
                                ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pb2.A00)).markerAnnotate(38469644, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, String.valueOf(c5po3.A01));
                                ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pb2.A00)).markerAnnotate(38469644, "staleAgeS", ((C1S7) ((C63422tx) c5po3).A00).A00);
                                ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pb2.A00)).markerAnnotate(38469644, "pathStaleness", j2);
                                ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pb2.A00)).markerAnnotate(38469644, "resultCode", (int) Math.signum(j2));
                            }
                            ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pb2.A00)).markerEnd(38469644, (short) 2);
                            if (j2 > 0) {
                                j++;
                            }
                        } finally {
                        }
                    }
                    ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pb2.A00)).markerAnnotate(38469642, "removalCount", j);
                    ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pb2.A00)).markerEnd(38469642, (short) 2);
                } catch (Throwable th) {
                    C5PB c5pb3 = c5pb;
                    ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pb3.A00)).markerAnnotate(38469642, "removalCount", -1L);
                    ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pb3.A00)).markerEnd(38469642, (short) 2);
                    throw th;
                }
            }
        });
        final C53B c53b = (C53B) C273418w.A0D(this.A05);
        c53b.A01.A03(num).execute(new Runnable() { // from class: X.5PG
            public static final String __redex_internal_original_name = "FBTempFilePluginController$requestCleanup$1";

            @Override // java.lang.Runnable
            public final void run() {
                int iOptInt;
                C53B c53b2 = c53b;
                C2O5 c2o5 = c53b2.A00;
                Iterator itA10 = AnonymousClass001.A10(c2o5.A00());
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    JSONObject jSONObject = (JSONObject) entryA13.getValue();
                    if (strA0j != null && strA0j.length() != 0 && (iOptInt = jSONObject.optInt("retention_d", -1)) >= 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - (iOptInt * 86400000);
                        File fileA0G = AnonymousClass001.A0G(strA0j);
                        File[] fileArrListFiles = fileA0G.listFiles();
                        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                            c53b2.A01.A05(fileA0G);
                            c2o5.A00.Co2(strA0j);
                        } else {
                            C09U c09u = new C09U(fileArrListFiles);
                            while (c09u.hasNext()) {
                                File file = (File) c09u.next();
                                if (iOptInt == 0 || file.lastModified() < jCurrentTimeMillis) {
                                    C32411Zu c32411Zu2 = c53b2.A01;
                                    C24750yX.A0F(file);
                                    c32411Zu2.A05(file);
                                }
                            }
                        }
                    }
                }
            }
        });
        final C50732Lk c50732Lk = (C50732Lk) C273418w.A0D(this.A06);
        c50732Lk.A03.A03(num).execute(new Runnable() { // from class: X.5PH
            public static final String __redex_internal_original_name = "FBUserScopePluginController$requestCleanup$1";

            @Override // java.lang.Runnable
            public final void run() {
                C50732Lk c50732Lk2 = c50732Lk;
                c50732Lk2.A04(c50732Lk2.A03.A02());
            }
        });
        final C5PI c5pi = (C5PI) C273418w.A0D(this.A03);
        ((AbstractC72213Tn) c5pi).A02.A03(num).execute(new Runnable() { // from class: X.5PL
            public static final String __redex_internal_original_name = "FBRemoteWipeController$requestCleanup$1";

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C5PI c5pi2 = c5pi;
                    ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pi2.A01)).markerStart(38484667);
                    Iterator itA10 = AnonymousClass001.A10(new HashMap(c5pi2.A01()));
                    int i = 0;
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        String strA0i = AnonymousClass001.A0i(entryA13);
                        int length = strA0j.length() - 1;
                        int i2 = 0;
                        boolean z = false;
                        while (i2 <= length) {
                            int i3 = length;
                            if (!z) {
                                i3 = i2;
                            }
                            boolean z2 = C24750yX.A00(strA0j.charAt(i3), 32) <= 0;
                            if (z) {
                                if (!z2) {
                                    break;
                                } else {
                                    length--;
                                }
                            } else if (z2) {
                                i2++;
                            } else {
                                z = true;
                            }
                        }
                        String strA0o = AbstractC93754aD.A0o(length, i2, strA0j);
                        int length2 = strA0i.length() - 1;
                        int i4 = 0;
                        boolean z3 = false;
                        while (i4 <= length2) {
                            int i5 = length2;
                            if (!z3) {
                                i5 = i4;
                            }
                            boolean z4 = C24750yX.A00(strA0i.charAt(i5), 32) <= 0;
                            if (z3) {
                                if (z4) {
                                    length2--;
                                }
                            } else if (z4) {
                                i4++;
                            } else {
                                z3 = true;
                            }
                        }
                        i += c5pi2.A02(strA0o, AbstractC93754aD.A0o(length2, i4, strA0i)) ? 1 : 0;
                    }
                    ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pi2.A01)).markerAnnotate(38484667, "removalCount", i);
                    ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pi2.A01)).markerEnd(38484667, (short) 2);
                } catch (Throwable th) {
                    C5PI c5pi3 = c5pi;
                    ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pi3.A01)).markerAnnotate(38484667, "removalCount", -1L);
                    ((LightweightQuickPerformanceLogger) C273418w.A0D(c5pi3.A01)).markerEnd(38484667, (short) 2);
                    throw th;
                }
            }
        });
    }

    @Override // p000X.InterfaceC89024Dd
    public InterfaceC883849v AII(C4KT c4kt) {
        InterfaceC883849v interfaceC883849v;
        C24750yX.A0G(c4kt, 0);
        String identifier = c4kt.getIdentifier();
        switch (identifier.hashCode()) {
            case -2068468576:
                if (!identifier.equals("remote_wipe")) {
                    return null;
                }
                interfaceC883849v = (C5PI) C273418w.A0D(this.A03);
                break;
            case 101264299:
                if (!identifier.equals("eviction.v2")) {
                    return null;
                }
                interfaceC883849v = (C2OZ) this.A01.A00.get();
                break;
            case 351608024:
                if (!identifier.equals(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY)) {
                    return null;
                }
                interfaceC883849v = (M1W) C273418w.A0D(this.A07);
                break;
            case 408072700:
                if (!identifier.equals("max_size")) {
                    return null;
                }
                interfaceC883849v = (C103254sC) this.A02.A00.get();
                break;
            case 1738660166:
                if (!identifier.equals("stale_removal")) {
                    return null;
                }
                interfaceC883849v = (C5PB) C273418w.A0D(this.A04);
                break;
            case 1934313696:
                if (!identifier.equals("user_scope")) {
                    return null;
                }
                interfaceC883849v = (C50732Lk) this.A06.A00.get();
                break;
            case 1976417059:
                if (!identifier.equals("tempfiles")) {
                    return null;
                }
                interfaceC883849v = (C53B) C273418w.A0D(this.A05);
                break;
            default:
                return null;
        }
        if (interfaceC883849v != null) {
            return interfaceC883849v;
        }
        C24750yX.A0K(interfaceC883849v, "null cannot be cast to non-null type com.facebook.storage.cask.core.ICaskPluginController<com.facebook.storage.config.cask.CaskPluginData>");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC90264Jc, p000X.AbstractC89554Fs, p000X.C46H
    public File AWZ(C2OR c2or, C32471a2 c32471a2, int i) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) this.A08.A00.get();
        String strA03 = C1S2.A03(i);
        if (strA03 == null) {
            throw AbstractC10760Rg.A03("Invalid storage config id: ", i);
        }
        int iHashCode = strA03.hashCode();
        lightweightQuickPerformanceLogger.markerStart(38469633, iHashCode);
        lightweightQuickPerformanceLogger.markerAnnotate(38469633, iHashCode, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, strA03);
        File fileAWZ = super.AWZ(c2or, c32471a2, i);
        if (lightweightQuickPerformanceLogger.isMarkerOn(38469633, true)) {
            lightweightQuickPerformanceLogger.markerAnnotate(38469633, "exists", fileAWZ.exists());
        }
        lightweightQuickPerformanceLogger.markerEnd(38469633, iHashCode, (short) 2);
        return fileAWZ;
    }

    @Override // p000X.InterfaceC884049y
    public C4DH Aw0() {
        C1HE c1he = this.A00;
        if (c1he != null) {
            return c1he;
        }
        C24750yX.A0O("_legacyCask");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C46H
    public String BC0() {
        return ((C32411Zu) C273418w.A0D(this.A0A)).A02().A01;
    }

    @Override // p000X.AbstractC89554Fs, p000X.C46H
    public File BOp(C2OR c2or, int i) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) this.A08.A00.get();
        String strA03 = C1S2.A03(i);
        if (strA03 == null) {
            throw AbstractC10760Rg.A03("Invalid storage config id: ", i);
        }
        int iHashCode = strA03.hashCode();
        lightweightQuickPerformanceLogger.markerStart(38469635, iHashCode);
        lightweightQuickPerformanceLogger.markerAnnotate(38469635, iHashCode, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, strA03);
        File fileBOp = super.BOp(c2or, i);
        lightweightQuickPerformanceLogger.markerEnd(38469635, iHashCode, (short) 2);
        return fileBOp;
    }

    @Override // p000X.InterfaceC89024Dd
    public void Cc2(C1S5 c1s5, C4KT c4kt) {
        C24750yX.A0G(c4kt, 1);
        AbstractC17300kB.A07("Cask", AbstractC10760Rg.A0x("PathConfig of '", c1s5.A03, "' tried to use unhandled plugin : ", c4kt.getIdentifier()));
    }

    public FBCask() {
        Context contextA00;
        this.A0B = "FBCask";
        this.A0A = C273318u.A00(67165);
        this.A08 = C273518x.A00(131128);
        this.A06 = C273518x.A00(131134);
        this.A02 = C273518x.A00(131133);
        this.A04 = C273518x.A00(131846);
        this.A07 = C273518x.A00(131848);
        this.A01 = C273518x.A00(131132);
        this.A03 = C273518x.A00(131845);
        this.A05 = C273518x.A00(131847);
        this.A09 = C273318u.A00(131135);
        if (FbInjector.A02 == null) {
            contextA00 = FbInjector.A00();
        } else {
            contextA00 = FbInjector.A02;
        }
        if (contextA00 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) this.A08.A00.get();
        try {
            lightweightQuickPerformanceLogger.markerStart(38469638);
            C1HD c1hd = (C1HD) this.A09.A00.get();
            C24750yX.A0G(c1hd, 1);
            ((AbstractC90264Jc) this).A00 = C28871Gq.A04.A01(contextA00);
            super.A01 = this;
            super.A02 = c1hd;
            C1HE c1he = new C1HE();
            c1he.A01 = this;
            c1he.A00 = new C1HG(contextA00);
            c1he.A02 = C1HJ.A00;
            this.A00 = c1he;
        } finally {
            lightweightQuickPerformanceLogger.markerEnd(38469638, (short) 2);
        }
    }
}
