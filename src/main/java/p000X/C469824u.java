package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.24u */
/* loaded from: classes2.dex */
public final class C469824u {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C469824u(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = C273518x.A00(67219);
        this.A04 = C273318u.A00(67914);
        this.A01 = C273518x.A00(67915);
        this.A03 = C273318u.A00(82263);
    }

    public final AbstractC63672uT A00() {
        EnumC469924v enumC469924v;
        int iOrdinal;
        MHK mhk;
        CLT clt;
        C463021w c463021w = new C463021w();
        try {
            C21n c21nA01 = ((C462121l) this.A01.A00.get()).A01();
            if (c21nA01 == null || (iOrdinal = c21nA01.ordinal()) == -1 || iOrdinal == 3) {
                enumC469924v = EnumC469924v.A0A;
            } else {
                if (iOrdinal != 2 && iOrdinal != 1) {
                    if (iOrdinal != 0) {
                        throw C18N.A16();
                    }
                    C0M4 c0m4 = this.A02.A00;
                    InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) c0m4.get()).A06();
                    C1DO c1do = C1DO.A07;
                    C24750yX.A0D(c1do);
                    if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 36315726626433156L)) {
                        C0M4 c0m42 = this.A04.A00;
                        C22F c22f = (C22F) c0m42.get();
                        String strBGH = C22F.A03(c22f).BGH(AbstractC462821t.A00(c22f, C1DM.A6G));
                        if (strBGH != null) {
                            MHK[] mhkArrValues = MHK.values();
                            int length = mhkArrValues.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    mhk = MHK.A04;
                                    break;
                                }
                                mhk = mhkArrValues[i];
                                if (C24750yX.areEqual(mhk.value, strBGH)) {
                                    break;
                                }
                                i++;
                            }
                        } else {
                            mhk = MHK.A04;
                        }
                        int iOrdinal2 = mhk.ordinal();
                        if (iOrdinal2 == 2) {
                            C22F c22f2 = (C22F) c0m42.get();
                            if (!C22F.A03(c22f2).Ac7(AbstractC462821t.A00(c22f2, C1DM.A5K), false)) {
                                clt = CLT.A02;
                                c463021w.A00();
                                return new C22X(clt);
                            }
                            c463021w.Cka(EnumC469924v.A06);
                        } else if (iOrdinal2 == 3) {
                            C22F c22f3 = (C22F) c0m42.get();
                            if (!C22F.A03(c22f3).Ac7(AbstractC462821t.A00(c22f3, C1DM.A5L), false)) {
                                clt = CLT.A05;
                                c463021w.A00();
                                return new C22X(clt);
                            }
                            c463021w.Cka(EnumC469924v.A07);
                        } else if (iOrdinal2 == 1) {
                            C24750yX.A0G((C22F) c0m42.get(), 0);
                            if (!C22F.A03(r3).Ac7(AbstractC462821t.A00(r3, C1DM.A5M), false)) {
                                C22F c22f4 = (C22F) c0m42.get();
                                AnonymousClass223 anonymousClass223 = (AnonymousClass223) c0m4.get();
                                C24750yX.A0G(c22f4, 0);
                                C24750yX.A0G(anonymousClass223, 1);
                                if (C22F.A03(c22f4).Atr(AbstractC462821t.A00(c22f4, C1DM.A5J), 0) < C18N.A0A(c1do, anonymousClass223.A06(), 36597201603268340L)) {
                                    clt = CLT.A03;
                                    c463021w.A00();
                                    return new C22X(clt);
                                }
                                C0M4 c0m43 = this.A03.A00;
                                if (!((C100514mk) c0m43.get()).A05()) {
                                    ((C100514mk) c0m43.get()).A03(true);
                                }
                                c463021w.Cka(EnumC469924v.A08);
                            } else {
                                c463021w.Cka(EnumC469924v.A03);
                            }
                        } else {
                            if (iOrdinal2 != 0) {
                                throw C18N.A16();
                            }
                            c463021w.Cka(EnumC469924v.A05);
                        }
                    } else {
                        c463021w.Cka(EnumC469924v.A04);
                    }
                    throw C0RU.createAndThrow();
                }
                enumC469924v = EnumC469924v.A02;
            }
            c463021w.Cka(enumC469924v);
            throw C0RU.createAndThrow();
        } catch (AbstractC79343mQ e) {
            c463021w.A00();
            return new C22W(C22V.A00(c463021w, e));
        } catch (Throwable th) {
            c463021w.A00();
            Ma7.A00(th);
            throw th;
        }
    }
}
