package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.sdk.json.JSONObjectImpl;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: X.1Ny */
/* loaded from: classes2.dex */
public final class C30461Ny {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final C0M4 A0B;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C0M4 A0I;
    public final C0M4 A0J;
    public final C0M4 A05 = new C271918d(16936);
    public final C0M4 A03 = new C271818c(66262);
    public final C0M4 A0D = new C271818c(163875);
    public final C0M4 A08 = new C271918d(163966);
    public final C0M4 A0Q = new C271818c(163965);
    public final C0M4 A04 = new C271918d(163968);
    public final C0M4 A0O = new C271918d(163967);
    public final C0M4 A07 = new C271818c(163844);
    public final C0M4 A0A = new C271818c(163964);
    public final C0M4 A0P = new C271818c(49165);
    public final C0M4 A09 = new C271818c(68604);
    public final C0M4 A0C = new C271818c(163961);
    public final C0M4 A0E = new C271818c(163962);
    public final C0M4 A0K = new C271818c(163963);
    public final C0M4 A0N = new C271818c(163972);
    public final C0M4 A0R = new C271918d(163973);
    public final C0M4 A06 = new C271918d(163976);
    public final C0M4 A0M = new C271918d(163975);
    public final C0M4 A0L = new C271918d(163974);

    public C30461Ny() {
        this.A0H = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 163955);
        this.A0F = new C271918d(163969);
        this.A0G = new C271818c(163845);
        this.A0I = new C271918d(163970);
        this.A0J = new C271918d(163971);
        this.A0B = new C271918d(163959);
    }

    public InterfaceC78003jp A00(FbUserSession fbUserSession, C30421Nt c30421Nt) {
        String strA04;
        String strA042;
        String strA043;
        String strA044;
        String strA045;
        String strA046;
        String strA047;
        boolean zA05;
        C57256Sjo c57256Sjo;
        String strA048;
        String strA049;
        boolean zA052;
        String strA0410;
        C30471Nz c30471NzA06 = ((C61612qq) this.A05.get()).A06(((C4BJ) this.A03.get()).BLl());
        C30441Nv c30441Nv = new C30441Nv();
        TD6 td6A00 = null;
        TLR tlr = null;
        String strA0411 = null;
        tlr = null;
        TL3 tl3 = null;
        C1O0 c1o0 = new C1O0();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean zA1X = false;
        TlW tlW = null;
        TlZ tlZ = null;
        TlY tlY = null;
        C59286Tla c59286Tla = null;
        C0M4 c0m4 = this.A09;
        c0m4.get();
        C24750yX.A0G(fbUserSession, 0);
        U8Y u8y = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313609185467875L) ? (U8Y) this.A0B.get() : null;
        c0m4.get();
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312844681156531L);
        this.A00 = zAc4;
        if (zAc4) {
            C59342Tme c59342Tme = new C59342Tme(c30471NzA06, (TRn) this.A0K.get(), (C47989Mre) this.A0C.get(), (ND7) this.A0E.get());
            tlW = new TlW();
            td6A00 = c59342Tme.A00();
            z2 = true;
            c30441Nv.A00(c59342Tme);
        }
        c0m4.get();
        boolean zAc42 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155974153935049L);
        this.A01 = zAc42;
        if (zAc42) {
            C59340Tmc c59340Tmc = new C59340Tmc(c30471NzA06, (C48066Mt0) this.A0N.get(), (TM3) this.A08.get());
            tlZ = new TlZ();
            String strA00 = c59340Tmc.A00.A00("status_update");
            if (strA00 != null) {
                try {
                    JSONObjectImpl jSONObjectImplA00 = C3LH.A01.A00(strA00);
                    try {
                        C30441Nv c30441NvA02 = jSONObjectImplA00.A02("configs");
                        C1O1 c1o1 = new C1O1();
                        Iterator it = c30441NvA02.iterator();
                        while (it.hasNext()) {
                            JSONObjectImpl jSONObjectImplA002 = ((C3CX) it.next()).A00();
                            c1o1.A00.put(jSONObjectImplA002.A04("key"), TG0.A00(jSONObjectImplA002.A00("value")));
                        }
                        C30441Nv c30441NvA022 = jSONObjectImplA00.A02("states");
                        C1O1 c1o12 = new C1O1();
                        Iterator it2 = c30441NvA022.iterator();
                        while (it2.hasNext()) {
                            JSONObjectImpl jSONObjectImplA003 = ((C3CX) it2.next()).A00();
                            String strA0412 = jSONObjectImplA003.A04("key");
                            JSONObjectImpl jSONObjectImplA004 = jSONObjectImplA003.A00("value");
                            c1o12.A00.put(strA0412, new TF0(jSONObjectImplA004.A03("last_displayed").longValue(), jSONObjectImplA004.A05("was_acked"), jSONObjectImplA004.A05("was_notified"), jSONObjectImplA004.A05("within_cooldown")));
                        }
                        tl3 = new TL3(c1o1, c1o12, jSONObjectImplA00.A05("enabled"));
                    } catch (IOException | NullPointerException unused) {
                    }
                } catch (IOException e) {
                    c59340Tmc.A02.A01("StatusUpdateComponentProvider", "failed to deserialize persisted state", e);
                }
                z4 = true;
                c30441Nv.A00(c59340Tmc);
            } else {
                tl3 = new TL3();
                z4 = true;
                c30441Nv.A00(c59340Tmc);
            }
        }
        c0m4.get();
        boolean zA01 = C30451Nw.A01(fbUserSession);
        this.A02 = zA01;
        if (zA01) {
            C59344Tmg c59344Tmg = new C59344Tmg((TCA) this.A04.get(), (C57704Ste) this.A06.get(), c30471NzA06, (C3IV) this.A0R.get(), (C58519TKp) this.A0L.get(), (C3I1) this.A0M.get(), new C1O3());
            c59286Tla = new C59286Tla();
            c1o0 = C59344Tmg.A00(c59344Tmg.A00, c59344Tmg.A01, c59344Tmg.A02, c59344Tmg.A03);
            z3 = true;
            c30441Nv.A00(c59344Tmg);
            zA1X = C18N.A1X(C1CO.A09(c0m4), 36313609185402338L);
        }
        C0M4 c0m42 = this.A07;
        if (((C4BJ) ((C1O4) c0m42.get()).A00.get()).BYw()) {
            c0m4.get();
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156360700992606L)) {
                C59341Tmd c59341Tmd = new C59341Tmd(c30471NzA06, (TM3) this.A08.get(), (TCB) this.A0F.get(), (TLI) this.A0H.get(), (C47859MpU) this.A0I.get(), (FYO) this.A0J.get());
                c59341Tmd.A00 = (TCC) this.A0G.get();
                tlY = new TlY();
                String strA002 = c59341Tmd.A01.A00("headers");
                if (strA002 == null) {
                    tlr = new TLR();
                } else {
                    try {
                        JSONObjectImpl jSONObjectImplA005 = C3LH.A01.A00(strA002);
                        try {
                            strA04 = jSONObjectImplA005.A04("cursor");
                        } catch (IOException unused2) {
                            strA04 = null;
                        }
                        long jLongValue = jSONObjectImplA005.A03(AbstractC93724aA.A00(1081)).longValue();
                        long jLongValue2 = jSONObjectImplA005.A03(AbstractC93724aA.A00(1080)).longValue();
                        long jLongValue3 = jSONObjectImplA005.A03("lastRunAt").longValue();
                        boolean zA053 = jSONObjectImplA005.A05(AbstractC93724aA.A00(1708));
                        try {
                            strA042 = jSONObjectImplA005.A04(AbstractC93724aA.A00(1679));
                        } catch (IOException unused3) {
                            strA042 = null;
                        }
                        try {
                            strA043 = jSONObjectImplA005.A04(AbstractC93724aA.A00(1678));
                        } catch (IOException unused4) {
                            strA043 = null;
                        }
                        try {
                            strA044 = jSONObjectImplA005.A04(AbstractC56223RyW.A00(227));
                        } catch (IOException unused5) {
                            strA044 = null;
                        }
                        try {
                            strA045 = jSONObjectImplA005.A04(AbstractC93724aA.A00(1663));
                        } catch (IOException unused6) {
                            strA045 = null;
                        }
                        int iIntValue = jSONObjectImplA005.A03(AbstractC93724aA.A00(1662)).intValue();
                        JSONObjectImpl jSONObjectImplA006 = jSONObjectImplA005.A00(AbstractC93724aA.A00(483));
                        C1O1 c1o13 = new C1O1();
                        Iterator it3 = jSONObjectImplA006.A01().iterator();
                        while (it3.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it3);
                            c1o13.A00.put(strA0h, jSONObjectImplA006.A04(strA0h));
                        }
                        JSONObjectImpl jSONObjectImplA007 = jSONObjectImplA005.A00("entries");
                        C1O1 c1o14 = new C1O1();
                        Iterator it4 = jSONObjectImplA007.A01().iterator();
                        while (it4.hasNext()) {
                            String strA0h2 = AnonymousClass001.A0h(it4);
                            JSONObjectImpl jSONObjectImplA008 = jSONObjectImplA007.A00(strA0h2);
                            long jLongValue4 = jSONObjectImplA008.A03("createdAt").longValue();
                            String strA0413 = jSONObjectImplA008.A04("encrypted");
                            String strA0414 = jSONObjectImplA008.A04("masked");
                            int iIntValue2 = jSONObjectImplA008.A03("entryTtlDays").intValue();
                            C57261Sjt c57261Sjt = new C57261Sjt();
                            c57261Sjt.A01 = jLongValue4;
                            c57261Sjt.A02 = strA0413;
                            c57261Sjt.A03 = strA0414;
                            c57261Sjt.A00 = iIntValue2;
                            c1o14.A00.put(strA0h2, c57261Sjt);
                        }
                        try {
                            strA046 = jSONObjectImplA005.A04("carrierName");
                        } catch (IOException unused7) {
                            strA046 = null;
                        }
                        boolean zA054 = jSONObjectImplA005.A05(AbstractC93724aA.A00(1071));
                        boolean zA055 = jSONObjectImplA005.A05(AbstractC93724aA.A00(1681));
                        int iIntValue3 = jSONObjectImplA005.A03("carrierID").intValue();
                        try {
                            strA047 = jSONObjectImplA005.A04(AbstractC93724aA.A00(1189));
                        } catch (IOException unused8) {
                            strA047 = null;
                        }
                        try {
                            zA05 = jSONObjectImplA005.A05(AbstractC93724aA.A00(1680));
                        } catch (IOException unused9) {
                            zA05 = false;
                        }
                        try {
                            JSONObjectImpl jSONObjectImplA009 = jSONObjectImplA005.A00(AbstractC93724aA.A00(1712));
                            try {
                                zA052 = jSONObjectImplA009.A05("wifiBannerEnabled");
                            } catch (IOException unused10) {
                                zA052 = false;
                            }
                            String strA0415 = "";
                            try {
                                strA0410 = jSONObjectImplA009.A04("wifiBannerText");
                            } catch (IOException unused11) {
                                strA0410 = "";
                            }
                            try {
                                strA0415 = jSONObjectImplA009.A04("bannerPromotionText");
                            } catch (IOException unused12) {
                            }
                            c57256Sjo = new C57256Sjo();
                            c57256Sjo.A02 = zA052;
                            c57256Sjo.A01 = strA0410;
                            c57256Sjo.A00 = strA0415;
                        } catch (IOException unused13) {
                            c57256Sjo = null;
                        }
                        C1O1 c1o15 = new C1O1();
                        C30441Nv c30441NvA00 = C3KT.A00(jSONObjectImplA005, "deferredStringReasons");
                        try {
                            strA048 = jSONObjectImplA005.A04(AbstractC56223RyW.A00(133));
                        } catch (IOException unused14) {
                            strA048 = null;
                        }
                        try {
                            strA049 = jSONObjectImplA005.A04(AbstractC56223RyW.A00(131));
                        } catch (IOException unused15) {
                            strA049 = null;
                        }
                        try {
                            strA0411 = jSONObjectImplA005.A04(AbstractC56223RyW.A00(132));
                        } catch (IOException unused16) {
                        }
                        Long lA0Z = C18O.A0Z();
                        try {
                            lA0Z = jSONObjectImplA005.A03(AbstractC56223RyW.A00(130));
                        } catch (IOException unused17) {
                        }
                        tlr = new TLR(c57256Sjo, c30441NvA00, c1o13, c1o14, c1o15, strA04, strA042, strA043, strA044, strA045, strA046, strA047, strA048, strA049, strA0411, iIntValue, iIntValue3, jLongValue, jLongValue2, jLongValue3, lA0Z.longValue(), zA053, zA054, zA055, false, zA05);
                    } catch (IOException e2) {
                        c59341Tmd.A02.A01("HeadersComponentProvider", "Failed to deserialize headers state", e2);
                        tlr = new TLR();
                    }
                }
                if (c59341Tmd.A00 != null) {
                    TFN tfn = new TFN(tlr);
                    tfn.A0M = true;
                    tlr = tfn.A00();
                }
                z = true;
                c30441Nv.A00(c59341Tmd);
            }
        } else {
            c0m4.get();
        }
        if (c30441Nv.A00.isEmpty()) {
            return null;
        }
        C59343Tmf c59343Tmf = new C59343Tmf((TCA) this.A04.get(), (C98784jW) this.A0P.get(), (TBJ) this.A0A.get(), (TDL) this.A0D.get(), (C57705Stf) this.A0O.get(), (C1O4) c0m42.get(), (TL6) this.A0Q.get());
        c30441Nv.A00(c59343Tmf);
        return AbstractC57702Stc.A00(u8y, c30421Nt, new C59287Tlb(tlW, tlZ, tlY, c59286Tla), new C58412TDu(td6A00, c59343Tmf.A00(), tlr, tl3, c1o0, z, z2, z3, z4, zA1X), (TM3) this.A08.get(), c30441Nv);
    }
}
