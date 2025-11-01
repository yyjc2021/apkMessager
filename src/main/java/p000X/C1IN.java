package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;

/* renamed from: X.1IN */
/* loaded from: classes2.dex */
public final class C1IN implements C4HM {
    public C4D9 A00;
    public final C29271Ii A01;
    public final C29241If A02;
    public final Callable A03;
    public volatile InterfaceC88944Cu A04;
    public volatile C29201Ib A05;

    public C1IN(AwakeTimeSinceBootClock awakeTimeSinceBootClock, C0K3 c0k3, C77953jk c77953jk, C1GL c1gl, C1FT c1ft, Random random, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, InterfaceC12750aj interfaceC12750aj3, InterfaceC12750aj interfaceC12750aj4, InterfaceC12750aj interfaceC12750aj5, InterfaceC12750aj interfaceC12750aj6, boolean z) {
        this.A03 = new Callable() { // from class: X.1IZ
            public final /* synthetic */ AwakeTimeSinceBootClock A00;
            public final /* synthetic */ C0K3 A01;
            public final /* synthetic */ C77953jk A02;
            public final /* synthetic */ C1GL A03;
            public final /* synthetic */ C1FT A04;
            public final /* synthetic */ Random A05;
            public final /* synthetic */ InterfaceC12750aj A06;
            public final /* synthetic */ InterfaceC12750aj A07;
            public final /* synthetic */ InterfaceC12750aj A08;
            public final /* synthetic */ InterfaceC12750aj A09;
            public final /* synthetic */ InterfaceC12750aj A0A;

            public /* synthetic */ C1IZ(AwakeTimeSinceBootClock awakeTimeSinceBootClock2, C0K3 c0k32, C77953jk c77953jk2, C1GL c1gl2, C1FT c1ft2, Random random2, InterfaceC12750aj interfaceC12750aj7, InterfaceC12750aj interfaceC12750aj22, InterfaceC12750aj interfaceC12750aj32, InterfaceC12750aj interfaceC12750aj42, InterfaceC12750aj interfaceC12750aj52) {
                c0k3 = c0k32;
                interfaceC12750aj = interfaceC12750aj7;
                interfaceC12750aj = interfaceC12750aj22;
                interfaceC12750aj = interfaceC12750aj32;
                interfaceC12750aj = interfaceC12750aj42;
                interfaceC12750aj = interfaceC12750aj52;
                c1gl = c1gl2;
                c1ft = c1ft2;
                random = random2;
                awakeTimeSinceBootClock = awakeTimeSinceBootClock2;
                c77953jk = c77953jk2;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0K3 c0k32 = c0k3;
                InterfaceC12750aj interfaceC12750aj7 = interfaceC12750aj;
                InterfaceC12750aj interfaceC12750aj8 = interfaceC12750aj;
                InterfaceC12750aj interfaceC12750aj9 = interfaceC12750aj;
                InterfaceC12750aj interfaceC12750aj10 = interfaceC12750aj;
                InterfaceC12750aj interfaceC12750aj11 = interfaceC12750aj;
                return new C29201Ib(awakeTimeSinceBootClock, c0k32, c77953jk, c1gl, c1ft, random, interfaceC12750aj7, interfaceC12750aj8, interfaceC12750aj9, interfaceC12750aj10, interfaceC12750aj11);
            }
        };
        if (!z) {
            A00(this);
        }
        this.A02 = new C4DO((C0NH) interfaceC12750aj52.get(), c1ft2, interfaceC12750aj6, new C62302s0(this, 36)) { // from class: X.1If
            public final C29261Ih A00;
            public final InterfaceC12750aj A01;

            public C29241If(C0NH c0nh, C1FT c1ft2, InterfaceC12750aj interfaceC12750aj62, InterfaceC12750aj interfaceC12750aj7) {
                this.A00 = new C29261Ih(c0nh, c1ft2, interfaceC12750aj62);
                this.A01 = interfaceC12750aj7;
            }

            public static String A00(AbstractC38141kx abstractC38141kx, String str) {
                AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G(str);
                if (abstractC38141kxA0G != null) {
                    return abstractC38141kxA0G.A0L();
                }
                return null;
            }

            @Override // p000X.C4DO
            public boolean BQ6(AbstractC38141kx abstractC38141kx, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                String strA00;
                C0NH c0nh;
                C1JH c1jh;
                C1JR c1jr;
                C1JW c1jw;
                C1LT c1lt;
                boolean z2;
                AbstractC78133k5 abstractC78133k5A05;
                AbstractC78133k5 abstractC78133k5A052;
                EnumC39391nP enumC39391nPA22;
                EnumC39391nP enumC39391nP;
                C1HX c1hx;
                C1HX c1hx2;
                AbstractC78133k5 abstractC78133k5A053;
                long jA1f;
                C38441lR c38441lR;
                C1JI c1ji;
                C1JI c1ji2;
                C1JI c1ji3;
                AbstractC78133k5 abstractC78133k5A054;
                EnumC39391nP enumC39391nPA222;
                EnumC39391nP enumC39391nP2;
                EnumC39391nP enumC39391nP3;
                int iA1f;
                if ("v7".equals(A00(abstractC38141kx, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY))) {
                    strA00 = A00(abstractC38141kx, "checksum");
                    C0OO.A00(strA00);
                } else {
                    strA00 = null;
                }
                if (strA00 != null) {
                    InterfaceC12750aj interfaceC12750aj7 = this.A01;
                    C1JU c1ju = (C1JU) ((C29201Ib) interfaceC12750aj7.get()).A04.get();
                    if (!(c1ju == null ? "" : c1ju.A05).equals(strA00)) {
                        String strA002 = A00(abstractC38141kx, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
                        String strA003 = A00(abstractC38141kx, "sampling");
                        String strA004 = A00(abstractC38141kx, "sampling_method");
                        String strA005 = A00(abstractC38141kx, "metadata");
                        String strA006 = A00(abstractC38141kx, "pivots");
                        String strA007 = A00(abstractC38141kx, "event_blocklist");
                        String strA008 = A00(abstractC38141kx, "crash_resiliency");
                        if (strA002 != null && strA003 != null && strA005 != null && strA006 != null && strA007 != null) {
                            if (strA004 == null) {
                                strA004 = "{}";
                            }
                            C29261Ih c29261Ih = this.A00;
                            C1LZ c1lz = null;
                            if ("v7".equals(strA002)) {
                                try {
                                    c38441lR = (C38441lR) c29261Ih.A02.get();
                                    c0nh = c29261Ih.A00;
                                    c1ji = new C1JI();
                                    c1ji2 = new C1JI();
                                    c1ji3 = new C1JI();
                                    abstractC78133k5A054 = c38441lR.A05(strA003);
                                    enumC39391nPA222 = abstractC78133k5A054.A22();
                                    enumC39391nP2 = EnumC39391nP.A06;
                                } catch (IOException | NullPointerException | NumberFormatException e) {
                                    c0nh = c29261Ih.A00;
                                    c0nh.softReport("qpl", "failed to read sampling config", e);
                                    c1jh = new C1JH(null, null, null, 0);
                                }
                                if (enumC39391nPA222 != enumC39391nP2) {
                                    throw new IllegalArgumentException();
                                }
                                abstractC78133k5A054.A1K();
                                int i = 0;
                                while (true) {
                                    EnumC39391nP enumC39391nPA19 = abstractC78133k5A054.A19();
                                    enumC39391nP3 = EnumC39391nP.A02;
                                    if (enumC39391nPA19 == enumC39391nP3) {
                                        break;
                                    }
                                    String strA1q = abstractC78133k5A054.A1q();
                                    if ("*".equals(strA1q)) {
                                        long jA1g = abstractC78133k5A054.A1g();
                                        if (jA1g > 2147483647L) {
                                            c0nh.DBI("IMPACT_LEGACY_FAIL_HARDER::qpl", "We do not support 64 bit integer samples/metadata, change code to support it");
                                        }
                                        i = (int) jA1g;
                                    } else {
                                        short s = Short.parseShort(strA1q);
                                        if (abstractC78133k5A054.A19()._isNumber) {
                                            iA1f = abstractC78133k5A054.A1f();
                                        } else {
                                            abstractC78133k5A054.A1K();
                                            iA1f = -1;
                                            while (abstractC78133k5A054.A19() != enumC39391nP3) {
                                                String strA1q2 = abstractC78133k5A054.A1q();
                                                long jA1g2 = abstractC78133k5A054.A1g();
                                                if (jA1g2 > 2147483647L) {
                                                    c0nh.DBI("qpl", "We do not support 64 bit integer samples/metadata, change code to support it");
                                                }
                                                int i2 = (int) jA1g2;
                                                if ("*".equals(strA1q2)) {
                                                    iA1f = i2;
                                                } else {
                                                    c1ji2.put((s << 16) | Short.parseShort(strA1q2), i2);
                                                }
                                                abstractC78133k5A054.A1K();
                                            }
                                        }
                                        if (iA1f != -1) {
                                            c1ji.put(s, iA1f);
                                        }
                                    }
                                    abstractC78133k5A054.A1K();
                                }
                                AbstractC78133k5 abstractC78133k5A055 = c38441lR.A05(strA004);
                                if (abstractC78133k5A055.A22() != enumC39391nP2) {
                                    throw new IllegalArgumentException();
                                }
                                while (true) {
                                    abstractC78133k5A055.A1K();
                                    if (abstractC78133k5A055.A19() == enumC39391nP3) {
                                        break;
                                    }
                                    short s2 = Short.parseShort(abstractC78133k5A055.A1q());
                                    while (true) {
                                        abstractC78133k5A055.A1K();
                                        if (abstractC78133k5A055.A19() != enumC39391nP3) {
                                            int i3 = (s2 << 16) | Short.parseShort(abstractC78133k5A055.A1q());
                                            abstractC78133k5A055.A1K();
                                            int iA1f2 = 1;
                                            while (abstractC78133k5A055.A19() != enumC39391nP3) {
                                                String strA1q3 = abstractC78133k5A055.A1q();
                                                if (strA1q3.hashCode() == 3575610 && strA1q3.equals("type")) {
                                                    iA1f2 = abstractC78133k5A055.A1f();
                                                }
                                                abstractC78133k5A055.A1K();
                                            }
                                            if (iA1f2 == 3) {
                                                c1ji3.put(i3, iA1f2);
                                            }
                                        }
                                    }
                                }
                                c1jh = new C1JH(c1ji, c1ji2, c1ji3, i);
                                try {
                                    C38441lR c38441lR2 = (C38441lR) c29261Ih.A02.get();
                                    c1hx = new C1HX();
                                    c1hx2 = new C1HX();
                                    abstractC78133k5A053 = c38441lR2.A05(strA005);
                                } catch (IOException | NullPointerException | NumberFormatException e2) {
                                    c0nh.softReport("qpl", "failed to read metadata config", e2);
                                    c1jr = null;
                                }
                                if (abstractC78133k5A053.A22() != EnumC39391nP.A06) {
                                    throw new IllegalArgumentException();
                                }
                                abstractC78133k5A053.A1K();
                                long jLongValue = 0;
                                while (true) {
                                    EnumC39391nP enumC39391nPA192 = abstractC78133k5A053.A19();
                                    EnumC39391nP enumC39391nP4 = EnumC39391nP.A02;
                                    if (enumC39391nPA192 == enumC39391nP4) {
                                        break;
                                    }
                                    String strA1q4 = abstractC78133k5A053.A1q();
                                    if ("*".equals(strA1q4)) {
                                        jLongValue = abstractC78133k5A053.A1s().longValue();
                                    } else {
                                        short s3 = Short.parseShort(strA1q4);
                                        if (abstractC78133k5A053.A19()._isNumber) {
                                            jA1f = abstractC78133k5A053.A1f();
                                        } else {
                                            abstractC78133k5A053.A1K();
                                            jA1f = -1;
                                            while (abstractC78133k5A053.A19() != enumC39391nP4) {
                                                String strA1q5 = abstractC78133k5A053.A1q();
                                                long jLongValue2 = abstractC78133k5A053.A1s().longValue();
                                                if ("*".equals(strA1q5)) {
                                                    jA1f = jLongValue2;
                                                } else {
                                                    c1hx2.put((s3 << 16) | Short.parseShort(strA1q5), jLongValue2);
                                                }
                                                abstractC78133k5A053.A1K();
                                            }
                                        }
                                        if (jA1f != -1) {
                                            c1hx.put(s3, jA1f);
                                        }
                                    }
                                    abstractC78133k5A053.A1K();
                                }
                                c1jr = new C1JR(c1hx, c1hx2, jLongValue);
                                try {
                                    abstractC78133k5A052 = ((C38441lR) c29261Ih.A02.get()).A05(strA006);
                                    enumC39391nPA22 = abstractC78133k5A052.A22();
                                    enumC39391nP = EnumC39391nP.A06;
                                } catch (IOException | IllegalArgumentException | NullPointerException e3) {
                                    c0nh.softReport("qpl", "failed to read pivots mapping", e3);
                                    c1jw = null;
                                }
                                if (enumC39391nPA22 != enumC39391nP) {
                                    throw AnonymousClass001.A0L("Unsupported format for pivots: expecting dict[int => dict[string => int]]");
                                }
                                c1jw = new C1JW();
                                c1jw.A00 = new C1LP();
                                while (true) {
                                    EnumC39391nP enumC39391nPA223 = abstractC78133k5A052.A22();
                                    EnumC39391nP enumC39391nP5 = EnumC39391nP.A02;
                                    if (enumC39391nPA223 != enumC39391nP5) {
                                        String strA1q6 = abstractC78133k5A052.A1q();
                                        if (abstractC78133k5A052.A22() != enumC39391nP) {
                                            throw AnonymousClass001.A0L("Invalid value of pivotHost: expecting dict[string => int]");
                                        }
                                        int i4 = Integer.parseInt(strA1q6);
                                        C1LS c1ls = new C1LS();
                                        c1jw.A00.put(i4, c1ls);
                                        while (abstractC78133k5A052.A22() != enumC39391nP5) {
                                            AnonymousClass001.A1E(abstractC78133k5A052.A1q(), c1ls, abstractC78133k5A052.A15());
                                        }
                                    }
                                    try {
                                        abstractC78133k5A05 = ((C38441lR) c29261Ih.A02.get()).A05(strA007);
                                    } catch (IOException | IllegalArgumentException | NullPointerException e4) {
                                        c0nh.softReport("qpl", "failed to read event blocklist", e4);
                                        c1lt = new C1LT(new int[0]);
                                    }
                                    if (abstractC78133k5A05.A22() != EnumC39391nP.A05) {
                                        throw AnonymousClass001.A0L("Unsupported format for eventBlocklist: expecting array of integers");
                                    }
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    while (abstractC78133k5A05.A22() != EnumC39391nP.A01) {
                                        AnonymousClass001.A1J(arrayListA0t, abstractC78133k5A05.A1y());
                                    }
                                    int[] iArr = new int[arrayListA0t.size()];
                                    for (int i5 = 0; i5 < arrayListA0t.size(); i5++) {
                                        iArr[i5] = AnonymousClass001.A01(arrayListA0t.get(i5));
                                    }
                                    c1lt = new C1LT(iArr);
                                    if (strA008 != null) {
                                        try {
                                            C38441lR c38441lR3 = (C38441lR) c29261Ih.A02.get();
                                            C1FT c1ft2 = c29261Ih.A01;
                                            C1LP c1lp = null;
                                            AbstractC78133k5 abstractC78133k5A056 = c38441lR3.A05(strA008);
                                            EnumC39391nP enumC39391nPA224 = abstractC78133k5A056.A22();
                                            EnumC39391nP enumC39391nP6 = EnumC39391nP.A06;
                                            if (enumC39391nPA224 != enumC39391nP6) {
                                                throw C18Q.A0E(abstractC78133k5A056, "Unsupported format for crashResiliency: expecting object at ", AnonymousClass001.A0k());
                                            }
                                            boolean z3 = false;
                                            while (true) {
                                                EnumC39391nP enumC39391nPA225 = abstractC78133k5A056.A22();
                                                EnumC39391nP enumC39391nP7 = EnumC39391nP.A02;
                                                if (enumC39391nPA225 != enumC39391nP7) {
                                                    if (abstractC78133k5A056.A19() != EnumC39391nP.A03) {
                                                        throw C18Q.A0E(abstractC78133k5A056, "Unsupported format for crashResiliency: expecting field name at ", AnonymousClass001.A0k());
                                                    }
                                                    try {
                                                        int i6 = Integer.parseInt(abstractC78133k5A056.A1q());
                                                        if (abstractC78133k5A056.A22() != enumC39391nP6) {
                                                            throw C18Q.A0E(abstractC78133k5A056, "Invalid value of crashResiliency: expecting dict[?annotations => vec[string], ?points => vec[string]] at ", AnonymousClass001.A0k());
                                                        }
                                                        String[] strArrA00 = null;
                                                        String[] strArrA002 = null;
                                                        while (abstractC78133k5A056.A22() != enumC39391nP7) {
                                                            String strA1q7 = abstractC78133k5A056.A1q();
                                                            if (strA1q7.equals("points")) {
                                                                strArrA002 = C29261Ih.A00(abstractC78133k5A056);
                                                            } else {
                                                                if (!strA1q7.equals("annotations")) {
                                                                    throw C18Q.A0E(abstractC78133k5A056, "Invalid content of the marker config in crash resiliency: only annotations or points are allowed at ", AnonymousClass001.A0k());
                                                                }
                                                                strArrA00 = C29261Ih.A00(abstractC78133k5A056);
                                                            }
                                                        }
                                                        if (!z3) {
                                                            z3 = true;
                                                            C24750yX.A0G(c1ft2, 1);
                                                            c1lp = new C1LP();
                                                        }
                                                        C1LU c1lu = new C1LU();
                                                        c1lu.A00 = C1LV.A00(strArrA00);
                                                        c1lu.A01 = C1LV.A00(strArrA002);
                                                        c1lp.put(i6, c1lu);
                                                    } catch (NumberFormatException unused) {
                                                        throw C18Q.A0E(abstractC78133k5A056, "Invalid format of crashResiliency: each key should be an integer (markerId) at ", AnonymousClass001.A0k());
                                                    }
                                                } else if (z3) {
                                                    c1lp.A00 = true;
                                                    c1lp.size();
                                                    c1lz = new C1LZ(c1lp);
                                                }
                                            }
                                        } catch (IOException | IllegalArgumentException | NullPointerException e5) {
                                            c0nh.softReport("qpl", "failed to read crash resiliency config", e5);
                                        }
                                    }
                                    C1JU c1ju2 = new C1JU(c1lt, c1jr, c1jh, c1jw, c1lz, str, strA00);
                                    C29201Ib c29201Ib = (C29201Ib) interfaceC12750aj7.get();
                                    String strA009 = c29201Ib.A02.A00();
                                    String str2 = c1ju2.A06;
                                    if (strA009 != null ? strA009.equals(str2) : str2 == null) {
                                        c29201Ib.A04.set(c1ju2);
                                    }
                                    AwakeTimeSinceBootClock awakeTimeSinceBootClock2 = c29201Ib.A00;
                                    long jNowNanos = awakeTimeSinceBootClock2.nowNanos();
                                    try {
                                        ObjectOutputStream objectOutputStreamA01 = ((C1J3) c29201Ib.A05.get()).A01(str2 == null ? null : C1J8.A00.A01(str2, Charsets.UTF_8).toString());
                                        try {
                                            objectOutputStreamA01.writeInt(7);
                                            objectOutputStreamA01.writeUTF(c1ju2.A05);
                                            C1JH c1jh2 = c1ju2.A02;
                                            objectOutputStreamA01.writeInt(c1jh2.A00);
                                            C1JH.A02(c1jh2.A03, objectOutputStreamA01);
                                            C1JH.A02(c1jh2.A02, objectOutputStreamA01);
                                            C1JH.A02(c1jh2.A01, objectOutputStreamA01);
                                            C45D c45d = c1ju2.A01;
                                            if (c45d == null) {
                                                objectOutputStreamA01.writeByte(0);
                                            } else {
                                                c45d.A04(objectOutputStreamA01);
                                            }
                                            C1JW c1jw2 = c1ju2.A03;
                                            if (c1jw2 == null) {
                                                objectOutputStreamA01.writeInt(0);
                                            } else {
                                                InterfaceC08480Fn interfaceC08480Fn = c1jw2.A00;
                                                objectOutputStreamA01.writeInt(interfaceC08480Fn.size());
                                                for (int i7 = 0; i7 < interfaceC08480Fn.size(); i7++) {
                                                    int iKeyAt = interfaceC08480Fn.keyAt(i7);
                                                    C1LS c1ls2 = (C1LS) interfaceC08480Fn.valueAt(i7);
                                                    objectOutputStreamA01.writeInt(iKeyAt);
                                                    objectOutputStreamA01.writeInt(c1ls2.size());
                                                    Iterator itA10 = AnonymousClass001.A10(c1ls2);
                                                    while (itA10.hasNext()) {
                                                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                                        objectOutputStreamA01.writeUTF(AnonymousClass001.A0j(entryA13));
                                                        objectOutputStreamA01.writeInt(((Integer) entryA13.getValue()).intValue());
                                                    }
                                                }
                                            }
                                            int[] iArr2 = c1ju2.A00.A00;
                                            int iMin = Math.min(iArr2.length, 1024);
                                            objectOutputStreamA01.writeInt(iMin);
                                            for (int i8 = 0; i8 < iMin; i8++) {
                                                objectOutputStreamA01.writeInt(iArr2[i8]);
                                            }
                                            C1LZ c1lz2 = c1ju2.A04;
                                            if (c1lz2 == null) {
                                                objectOutputStreamA01.writeShort(0);
                                            } else {
                                                InterfaceC08480Fn interfaceC08480Fn2 = c1lz2.A00;
                                                int iMin2 = Math.min(interfaceC08480Fn2.size(), 32767);
                                                objectOutputStreamA01.writeShort(iMin2);
                                                for (int i9 = 0; i9 < iMin2; i9++) {
                                                    objectOutputStreamA01.writeInt(interfaceC08480Fn2.keyAt(i9));
                                                    C1LU c1lu2 = (C1LU) interfaceC08480Fn2.valueAt(i9);
                                                    C24750yX.A0F(c1lu2);
                                                    LinkedHashMap linkedHashMap = c1lu2.A00;
                                                    if (linkedHashMap == null) {
                                                        objectOutputStreamA01.writeShort(0);
                                                    } else {
                                                        objectOutputStreamA01.writeShort(linkedHashMap.size());
                                                        Iterator itA0t = C18O.A0t(linkedHashMap);
                                                        while (itA0t.hasNext()) {
                                                            objectOutputStreamA01.writeUTF(AnonymousClass001.A0h(itA0t));
                                                        }
                                                    }
                                                    LinkedHashMap linkedHashMap2 = c1lu2.A01;
                                                    if (linkedHashMap2 == null) {
                                                        objectOutputStreamA01.writeShort(0);
                                                    } else {
                                                        objectOutputStreamA01.writeShort(linkedHashMap2.size());
                                                        Iterator itA0t2 = C18O.A0t(linkedHashMap2);
                                                        while (itA0t2.hasNext()) {
                                                            objectOutputStreamA01.writeUTF(AnonymousClass001.A0h(itA0t2));
                                                        }
                                                    }
                                                }
                                            }
                                            objectOutputStreamA01.close();
                                            z2 = true;
                                        } finally {
                                        }
                                    } catch (IOException e6) {
                                        C18960nH.A0I("QPLConfig", "failed to save qpl config", e6);
                                        z2 = false;
                                    }
                                    long jNowNanos2 = awakeTimeSinceBootClock2.nowNanos() - jNowNanos;
                                    C4D9 c4d9 = c29201Ib.A0G;
                                    C1JH c1jh3 = c1ju2.A02;
                                    InterfaceC76473fO interfaceC76473fO = c1jh3.A03;
                                    int size = interfaceC76473fO != null ? interfaceC76473fO.size() + 1 : 1;
                                    InterfaceC76473fO interfaceC76473fO2 = c1jh3.A02;
                                    if (interfaceC76473fO2 != null) {
                                        size += interfaceC76473fO2.size();
                                    }
                                    C45D c45d2 = c1ju2.A01;
                                    if (c45d2 != null) {
                                        size += c45d2.A02();
                                    }
                                    if (c4d9 != null) {
                                        c4d9.AHQ(jNowNanos2, size, z2);
                                    }
                                    InterfaceC88944Cu interfaceC88944Cu = c29201Ib.A0H;
                                    if (interfaceC88944Cu != null) {
                                        interfaceC88944Cu.Bwx();
                                    }
                                    if (!z2) {
                                        jNowNanos2 = -jNowNanos2;
                                    }
                                    c29201Ib.A0F = jNowNanos2;
                                    c29201Ib.A0D = size;
                                }
                            }
                        }
                    }
                    return true;
                }
                return false;
            }
        };
        this.A01 = new C29271Ii();
    }

    public static C29201Ib A00(C1IN c1in) {
        if (c1in.A05 == null) {
            synchronized (c1in) {
                if (c1in.A05 == null) {
                    try {
                        C29201Ib c29201Ib = (C29201Ib) c1in.A03.call();
                        if (c29201Ib == null) {
                            Preconditions.checkNotNull(c29201Ib);
                            throw C0RU.createAndThrow();
                        }
                        c1in.A05 = c29201Ib;
                        C4D9 c4d9 = c1in.A00;
                        if (c4d9 != null) {
                            c1in.A05.A00(c4d9);
                        }
                        InterfaceC88944Cu interfaceC88944Cu = c1in.A04;
                        if (interfaceC88944Cu != null) {
                            c1in.A05.A0H = interfaceC88944Cu;
                        }
                    } catch (Exception e) {
                        throw AnonymousClass001.A0U(e);
                    }
                }
            }
        }
        return c1in.A05;
    }

    @Override // p000X.C4HM
    public InterfaceC89204Dz Afp() {
        return A00(this);
    }

    @Override // p000X.C4HM
    public C4DO B5c() {
        return this.A02;
    }

    @Override // p000X.C4HM
    public C4LX B5d() {
        return this.A01;
    }
}
