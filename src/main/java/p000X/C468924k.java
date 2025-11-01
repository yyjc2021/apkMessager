package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.24k */
/* loaded from: classes2.dex */
public final class C468924k {
    public final C273418w A02 = C273518x.A00(67219);
    public final C273418w A03 = C273318u.A00(67914);
    public final C273418w A01 = C273518x.A00(131160);
    public final C273418w A00 = C273518x.A00(67915);

    /* JADX WARN: Removed duplicated region for block: B:57:0x0031 A[PHI: r8
      0x0031: PHI (r8v1 X.0M4) = (r8v0 X.0M4), (r8v2 X.0M4) binds: [B:99:0x015c, B:56:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(FbUserSession fbUserSession, Integer num) {
        long jA0A;
        int iIntValue;
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A00.A00;
        if (C24750yX.areEqual(((C462121l) c0m4.get()).A03(), true)) {
            C0M4 c0m42 = this.A02.A00;
            if (((AnonymousClass223) c0m42.get()).A0P(fbUserSession)) {
                C0M4 c0m43 = this.A03.A00;
                if (((C22F) c0m43.get()).A0N()) {
                    C22F c22f = (C22F) c0m43.get();
                    if (!C22F.A03(c22f).Ac7(AbstractC462821t.A00(c22f, C1DM.A5z), false)) {
                        boolean zAreEqual = C24750yX.areEqual(((C462121l) c0m4.get()).A03(), true);
                        C22F c22f2 = (C22F) c0m43.get();
                        long jAxM = C22F.A03(c22f2).AxM(AbstractC462821t.A00(c22f2, C1DM.A61), 0L);
                        C22F c22f3 = (C22F) c0m43.get();
                        long jA06 = C18O.A06(C22F.A03(c22f3), AbstractC462821t.A00(c22f3, C1DM.A60));
                        if (jAxM != 0 || jA06 != 0) {
                            if (!zAreEqual) {
                                if (jA06 >= C18N.A0A(AbstractC62132rj.A03(), AnonymousClass223.A01(c0m42), 36597201589964492L)) {
                                    return false;
                                }
                            }
                            if (zAreEqual) {
                                jA0A = 0;
                                if (jA06 != 0) {
                                    InterfaceC90164Io interfaceC90164IoA01 = AnonymousClass223.A01(c0m42);
                                    C1DO c1doA03 = AbstractC62132rj.A03();
                                    long jA0A2 = C18N.A0A(c1doA03, interfaceC90164IoA01, 36597201588588232L);
                                    InterfaceC90164Io interfaceC90164IoA012 = AnonymousClass223.A01(c0m42);
                                    long j = jA06 <= jA0A2 ? 36597201588457159L : 36597201588326086L;
                                    C24750yX.A0D(c1doA03);
                                    jA0A = C18N.A0A(c1doA03, interfaceC90164IoA012, j);
                                }
                            } else {
                                jA0A = C18N.A0A(AbstractC62132rj.A03(), AnonymousClass223.A01(c0m42), 36597201589112522L);
                            }
                            if (C273418w.A00(this.A01) < jAxM + (jA0A * 60000)) {
                                return false;
                            }
                        }
                        if (num == null || (iIntValue = num.intValue()) == -1 || iIntValue == 3 || iIntValue == 4) {
                            return true;
                        }
                        if (iIntValue == 1) {
                            ((C22F) c0m43.get()).A0E();
                        }
                    }
                }
            } else if (C24750yX.areEqual(((C462121l) c0m4.get()).A02(), true)) {
                c0m42 = this.A02.A00;
                if (((AnonymousClass223) c0m42.get()).A0P(fbUserSession)) {
                    AnonymousClass223 anonymousClass223 = (AnonymousClass223) c0m42.get();
                    if (anonymousClass223.A0I(fbUserSession)) {
                        if (C18N.A1V(AbstractC62132rj.A03(), anonymousClass223.A06(), 36315726613194779L)) {
                        }
                    }
                }
            }
        }
        return false;
    }
}
