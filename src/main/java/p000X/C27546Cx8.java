package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Cx8 */
/* loaded from: classes6.dex */
public final class C27546Cx8 {
    public CLT A00;
    public final C273418w A01 = C273518x.A00(82223);
    public final C273418w A03 = C273518x.A00(82224);
    public final C273418w A05 = C273518x.A00(82225);
    public final C273418w A04 = AbstractC22354AkF.A0E();
    public final C273418w A02 = C273318u.A00(82170);

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0143, code lost:
    
        if (p000X.D9b.A02(r7) != false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0175, code lost:
    
        if (p000X.D9b.A00(r7) != false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0179, code lost:
    
        return p000X.CLT.A0B;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x018a, code lost:
    
        if (p000X.D9b.A01(r7) != false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x019f, code lost:
    
        if (p000X.D9b.A00(r7) != false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x01ac, code lost:
    
        if (p000X.D9b.A01(r7) != false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x01d9, code lost:
    
        if ((p000X.C18O.A06(p000X.C22F.A03(r2), p000X.AbstractC462821t.A00(r2, p000X.C1DM.A7N)) + r5) < p000X.C273418w.A00(r7.A00)) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x01dd, code lost:
    
        return p000X.CLT.A09;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0243, code lost:
    
        if (p000X.D8R.A00(r4) != false) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0266, code lost:
    
        if (p000X.D8R.A00(r4) == false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0268, code lost:
    
        r1 = p000X.AbstractC22361AkM.A03(p000X.AbstractC62132rj.A03(), p000X.AbstractC22361AkM.A0b(r4.A01), 36597201583673023L);
        r0 = p000X.C0RG.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0281, code lost:
    
        if (p000X.D8R.A01(r4, r0, r1) != false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x02a9, code lost:
    
        if (p000X.D8R.A01(r4, p000X.C0RG.A00, p000X.AbstractC22361AkM.A03(p000X.AbstractC62132rj.A03(), p000X.AbstractC22361AkM.A0b(r4.A01), 36597201583673023L)) != false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0308, code lost:
    
        if (p000X.D8R.A01(r4, p000X.C0RG.A00, p000X.AbstractC22361AkM.A03(r5, p000X.AnonymousClass223.A01(r6), 36597201583083198L)) != false) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x030c, code lost:
    
        return p000X.CLT.A0I;
     */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CLT A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A00 != null) {
            C18960nH.A0F("SetupNuxTouchPointProvider", "Using override touch point");
            CLT clt = this.A00;
            if (clt == null) {
                throw C18N.A0j();
            }
            return clt;
        }
        C0M4 c0m4 = this.A04.A00;
        if (AnonymousClass223.A00((AnonymousClass223) c0m4.get()) != EnumC25954CLa.A02) {
            C27278Crr c27278Crr = (C27278Crr) C273418w.A0D(this.A05);
            C0M4 c0m42 = c27278Crr.A03.A00;
            Long lA0C = AbstractC22355AkG.A0S(c0m42).A0C();
            long jA00 = C273418w.A00(c27278Crr.A01) - (lA0C != null ? lA0C.longValue() : C273418w.A00(c27278Crr.A01));
            C0M4 c0m43 = c27278Crr.A02.A00;
            InterfaceC90164Io interfaceC90164IoA01 = AnonymousClass223.A01(c0m43);
            C1DO c1doA03 = AbstractC62132rj.A03();
            if (jA00 <= AbstractC22361AkM.A03(c1doA03, interfaceC90164IoA01, 36597201596059355L)) {
                return C18N.A1V(c1doA03, AnonymousClass223.A01(c0m43), 36315726626629766L) ? CLT.A04 : AnonymousClass223.A00((AnonymousClass223) c0m43.get()).screenType == CJS.A02 ? CLT.A0D : CLT.A0E;
            }
            AbstractC22355AkG.A0S(c0m42).A0F();
            C22F c22fA0S = AbstractC22355AkG.A0S(c0m42);
            FbSharedPreferences fbSharedPreferencesA03 = C22F.A03(c22fA0S);
            C28061Ce c28061Ce = C1DM.A5y;
            if (!fbSharedPreferencesA03.BRj(AbstractC462821t.A00(c22fA0S, c28061Ce))) {
                C48c c48cA02 = C22F.A02(c22fA0S);
                AbstractC22362AkN.A1R(c22fA0S, c48cA02, c28061Ce);
                c48cA02.commitImmediately();
            }
            ((C100514mk) C273418w.A0D(c27278Crr.A00)).A04(true);
            return CLT.A0F;
        }
        C27442CvB c27442CvB = (C27442CvB) C273418w.A0D(this.A02);
        InterfaceC90164Io interfaceC90164IoA0b = AbstractC22361AkM.A0b(c27442CvB.A00);
        C1DO c1doA032 = AbstractC62132rj.A03();
        if (!C18N.A1V(c1doA032, interfaceC90164IoA0b, 36315726611556369L) && c27442CvB.A00(fbUserSession)) {
            D9b d9b = (D9b) C273418w.A0D(this.A03);
            C0M4 c0m44 = d9b.A01.A00;
            InterfaceC90164Io interfaceC90164IoA012 = AnonymousClass223.A01(c0m44);
            C24750yX.A0D(c1doA032);
            if (C18N.A1V(c1doA032, interfaceC90164IoA012, 2342158735828002849L)) {
                C0M4 c0m45 = d9b.A02.A00;
                if (!AbstractC22355AkG.A0S(c0m45).A0M()) {
                    Long lA0D = AbstractC22355AkG.A0S(c0m45).A0D();
                    if (lA0D == null || lA0D.longValue() + AbstractC22361AkM.A03(c1doA032, AnonymousClass223.A01(c0m44), 36597201583673023L) >= C273418w.A00(d9b.A00)) {
                    }
                } else if (C18N.A1V(c1doA032, AnonymousClass223.A01(c0m44), 2342158735827347484L)) {
                }
                return CLT.A08;
            }
            if (C18N.A1V(c1doA032, AnonymousClass223.A01(c0m44), 2342158735827675166L)) {
                if (AbstractC22356AkH.A0U(d9b.A02).A0M()) {
                    if (C18N.A1V(c1doA032, AnonymousClass223.A01(c0m44), 2342158735827347484L)) {
                    }
                } else if (!D9b.A02(d9b)) {
                }
            } else if (!D9b.A02(d9b)) {
                if (!D9b.A02(d9b)) {
                }
            }
            long jA03 = AbstractC22361AkM.A03(c1doA032, AnonymousClass223.A01(c0m44), 36597201583083198L);
            C22F c22fA0U = AbstractC22356AkH.A0U(d9b.A02);
        } else if (((AnonymousClass223) c0m4.get()).A0O(fbUserSession)) {
            D8R d8r = (D8R) C273418w.A0D(this.A01);
            C0M4 c0m46 = d8r.A01.A00;
            InterfaceC90164Io interfaceC90164IoA013 = AnonymousClass223.A01(c0m46);
            C24750yX.A0D(c1doA032);
            if (C18N.A1V(c1doA032, interfaceC90164IoA013, 2342158735828002849L)) {
                C0M4 c0m47 = d8r.A02.A00;
                if (!AbstractC22355AkG.A0S(c0m47).A0M()) {
                    Long lA0D2 = AbstractC22355AkG.A0S(c0m47).A0D();
                    if (lA0D2 == null || lA0D2.longValue() + AbstractC22361AkM.A03(c1doA032, AnonymousClass223.A01(c0m46), 36597201583673023L) >= C273418w.A00(d8r.A00)) {
                    }
                    return CLT.A0A;
                }
                if (C18N.A1V(c1doA032, AnonymousClass223.A01(c0m46), 2342158735827347484L)) {
                    long jA032 = AbstractC22361AkM.A03(c1doA032, AnonymousClass223.A01(c0m46), 36597201590292173L);
                    Long lA0C2 = AbstractC22356AkH.A0U(d8r.A02).A0C();
                    if (lA0C2 != null && lA0C2.longValue() + jA032 < C273418w.A00(d8r.A00)) {
                        return CLT.A0C;
                    }
                }
                long jA033 = AbstractC22361AkM.A03(c1doA032, AnonymousClass223.A01(c0m46), 36597201583083198L);
                Integer num = C0RG.A01;
            } else if (C18N.A1V(c1doA032, AnonymousClass223.A01(c0m46), 2342158735827675166L)) {
                if (!AbstractC22356AkH.A0U(d8r.A02).A0M()) {
                }
                if (C18N.A1V(c1doA032, AnonymousClass223.A01(c0m46), 2342158735827347484L)) {
                }
                long jA0332 = AbstractC22361AkM.A03(c1doA032, AnonymousClass223.A01(c0m46), 36597201583083198L);
                Integer num2 = C0RG.A01;
            } else if (!D8R.A00(d8r)) {
                if (!D8R.A00(d8r)) {
                }
            }
        }
        return CLT.A0F;
    }
}
