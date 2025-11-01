package p000X;

import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TNo, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58552TNo {
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, BTL btl, InterfaceC60067U6c interfaceC60067U6c, int i, int i2) {
        boolean z;
        String str;
        BTL btl2 = btl;
        UCC ucc2 = ucc;
        C24750yX.A0G(interfaceC60067U6c, 0);
        interfaceC10960Sg.DCg(845363713);
        int iA0C = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56225RyY.A0C(AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC60067U6c, i & 8) ? 1 : 0) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA0C |= 48;
        } else if ((i & 48) == 0) {
            iA0C |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            iA0C |= 384;
        } else if ((i & 384) == 0) {
            iA0C |= AbstractC56226RyZ.A0D(interfaceC10960Sg, btl2);
        }
        if ((iA0C & 147) == 146 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            BTL btl3 = i4 == 0 ? btl2 : null;
            UCC uccDEr = TUN.A00(ucc2, 48.0f).DEr(TUN.A02);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (objA0G == C10950Sf.A00) {
                objA0G = C59967U2f.A00;
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            UCC uccA00 = AbstractC58484TIv.A00(uccDEr, (Function1) objA0G, true);
            InterfaceC60140UAg interfaceC60140UAgA00 = TId.A00(TRh.A01, interfaceC10960Sg, C58514TKj.A03, 0);
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA00);
            Function0 function0 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
            TNb.A01(interfaceC10960Sg, interfaceC60140UAgA00, ue0A09);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA01);
            C58528TLd c58528TLd = C58528TLd.A00;
            if (btl3 == null || (str = btl3.A00) == null) {
                z = false;
                C58641TaE c58641TaE = UCC.A00;
                float f = AbstractC58509TKe.A00;
                if (z) {
                    f = AbstractC58509TKe.A02;
                }
                UCC uccA002 = c58528TLd.A00(TNZ.A02(c58641TaE, f, 18.0f, f, 12.0f));
                if (!(interfaceC60067U6c instanceof C56552SHj)) {
                    interfaceC10960Sg.DCf(1944077022);
                    TVj.A06(interfaceC10960Sg, uccA002, TUZ.A03(c11000Sk, AbstractC57791SvD.A00).A01, ((C56552SHj) interfaceC60067U6c).A00, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0T);
                } else {
                    if (!(interfaceC60067U6c instanceof C56551SHi)) {
                        interfaceC10960Sg.DCf(-2015499012);
                        C11000Sk.A0p(c11000Sk, false);
                        throw C18N.A16();
                    }
                    interfaceC10960Sg.DCf(1944356053);
                    TGb tGb = ((C56551SHi) interfaceC60067U6c).A00;
                    TVj.A01(interfaceC10960Sg, uccA002, null, tGb.A00, TUZ.A03(c11000Sk, AbstractC57791SvD.A00).A01, tGb.A01, null, 0, 0, 0, 1, 12582912, 0, 1904, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0T, false);
                }
                C11000Sk.A0p(c11000Sk, false);
                if (btl3 == null && z) {
                    interfaceC10960Sg.DCf(1944699254);
                    AbstractC57483SoG.A00(interfaceC10960Sg, TNZ.A02(c58641TaE, 0.0f, 6.0f, 0.0f, 0.0f), btl3.A00, (Function0) btl3.A02, 48, 0, btl3.A01);
                } else {
                    interfaceC10960Sg.DCf(1944870312);
                }
                C11000Sk.A0p(c11000Sk, false);
                C11000Sk.A0p(c11000Sk, true);
                btl2 = btl3;
            } else {
                z = true;
                if (str.length() <= 0) {
                }
                C58641TaE c58641TaE2 = UCC.A00;
                float f2 = AbstractC58509TKe.A00;
                if (z) {
                }
                UCC uccA0022 = c58528TLd.A00(TNZ.A02(c58641TaE2, f2, 18.0f, f2, 12.0f));
                if (!(interfaceC60067U6c instanceof C56552SHj)) {
                }
                C11000Sk.A0p(c11000Sk, false);
                if (btl3 == null) {
                    interfaceC10960Sg.DCf(1944870312);
                    C11000Sk.A0p(c11000Sk, false);
                    C11000Sk.A0p(c11000Sk, true);
                    btl2 = btl3;
                }
            }
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C44001Kow(interfaceC60067U6c, ucc2, btl2, i, i2, 2));
        }
    }

    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, BTL btl, String str, int i, int i2) {
        BTL btl2 = btl;
        UCC ucc2 = ucc;
        C24750yX.A0G(str, 0);
        interfaceC10960Sg.DCg(-642188191);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, str) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc);
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, btl2);
        }
        if ((iA03 & 147) == 146 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                btl2 = null;
            }
            C56552SHj c56552SHj = new C56552SHj();
            c56552SHj.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A00(interfaceC10960Sg, ucc2, btl2, c56552SHj, (iA03 & 112) | (iA03 & 896), 0);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59988U3a(ucc2, btl2, str, i, i2));
        }
    }

    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, String str) {
        A01(interfaceC10960Sg, null, null, str, 6, 6);
    }
}
