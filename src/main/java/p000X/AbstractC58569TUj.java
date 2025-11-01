package p000X;

import androidx.compose.p002ui.Alignment;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TUj */
/* loaded from: classes11.dex */
public abstract class AbstractC58569TUj {
    public static final C42121sv A00 = A00(true);
    public static final C42121sv A01 = A00(false);
    public static final InterfaceC60140UAg A02;
    public static final InterfaceC60140UAg A03;

    static {
        Alignment alignment = C58514TKj.A0C;
        C58696Tb8 c58696Tb8 = new C58696Tb8();
        c58696Tb8.A00 = alignment;
        c58696Tb8.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c58696Tb8;
        A03 = C58698TbA.A00;
    }

    public static final C42121sv A00(boolean z) {
        C42121sv c42121sv = new C42121sv(9);
        A02(c42121sv, C58514TKj.A0C, z);
        A02(c42121sv, C58514TKj.A0A, z);
        A02(c42121sv, C58514TKj.A0B, z);
        A02(c42121sv, C58514TKj.A09, z);
        A02(c42121sv, C58514TKj.A07, z);
        A02(c42121sv, C58514TKj.A08, z);
        A02(c42121sv, C58514TKj.A06, z);
        A02(c42121sv, C58514TKj.A04, z);
        A02(c42121sv, C58514TKj.A05, z);
        return c42121sv;
    }

    public static final InterfaceC60140UAg A01(Alignment alignment, boolean z) {
        InterfaceC60140UAg interfaceC60140UAg = (InterfaceC60140UAg) (z ? A00 : A01).A04(alignment);
        if (interfaceC60140UAg != null) {
            return interfaceC60140UAg;
        }
        C58696Tb8 c58696Tb8 = new C58696Tb8();
        c58696Tb8.A00 = alignment;
        c58696Tb8.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58696Tb8;
    }

    public static void A02(C42121sv c42121sv, Alignment alignment, boolean z) {
        c42121sv.A0E(alignment, new C58696Tb8(alignment, z));
    }

    public static final void A03(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, int i) {
        interfaceC10960Sg.DCg(-211209833);
        int iA03 = (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc) | i : i;
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA03, AbstractC93754aD.A1U(iA03 & 3, 2))) {
            InterfaceC60140UAg interfaceC60140UAg = A03;
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, ucc);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            Function0 function0 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
            TNb.A01(interfaceC10960Sg, interfaceC60140UAg, ue0A09);
            TNb.A00(interfaceC10960Sg, uccA01);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
            }
            C11000Sk.A0p(c11000Sk, true);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59833TyP(i, 1, ucc));
        }
    }

    public static final void A04(Alignment alignment, UCI uci, AbstractC58758TcA abstractC58758TcA, TUX tux, EnumC56738STv enumC56738STv, int i, int i2) {
        Alignment alignment2;
        S68 s68;
        Object objB4Q = uci.B4Q();
        if (!(objB4Q instanceof S68) || (s68 = (S68) objB4Q) == null || (alignment2 = s68.A00) == null) {
            alignment2 = alignment;
        }
        abstractC58758TcA.A07(tux, 0.0f, alignment2.A88(enumC56738STv, (tux.A01 << 32) | (tux.A00 & KeyPairVersion.UINT32MAX), (i << 32) | (KeyPairVersion.UINT32MAX & i2)));
    }
}
