package p000X;

import androidx.compose.foundation.layout.OffsetElement;
import com.facebook.orca.R$drawable.C01892;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.SoI, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57485SoI {
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, int i, int i2, boolean z, boolean z2) {
        S4M s4m;
        C11000Sk c11000Sk;
        long j;
        long j2;
        boolean z3 = z;
        boolean z4 = z2;
        interfaceC10960Sg.DCg(721873134);
        int i3 = i2 & 2;
        int iA0D = i3 != 0 ? i | 48 : (i & 48) == 0 ? AbstractC56225RyY.A0D(interfaceC10960Sg.AEh(z3) ? 1 : 0) | i : i;
        int i4 = i2 & 4;
        if (i4 != 0) {
            iA0D |= 384;
        } else if ((i & 384) == 0) {
            iA0D |= AbstractC56226RyZ.A0H(interfaceC10960Sg, z4);
        }
        if ((iA0D & 145) == 144 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if ((i2 & 1) != 0) {
                ucc = UCC.A00;
            }
            if (i3 != 0) {
                z3 = false;
            }
            if (i4 != 0) {
                z4 = true;
            }
            if (z3) {
                interfaceC10960Sg.DCf(1844481700);
                s4m = AbstractC57789SvB.A00;
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                j = TUZ.A02(c11000Sk, s4m).A0c;
            } else {
                interfaceC10960Sg.DCf(1844483364);
                s4m = AbstractC57789SvB.A00;
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                j = TUZ.A02(c11000Sk, s4m).A0b;
            }
            C11000Sk.A0p(c11000Sk, false);
            TYP typ = AbstractC57738SuM.A00;
            long j3 = TVs.A01;
            int i5 = (int) (j & 63);
            TH7[] th7Arr = TUP.A07;
            boolean zAEg = interfaceC10960Sg.AEg(th7Arr[i5]);
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zAEg || objA0G == C10950Sf.A00) {
                objA0G = (InterfaceC60042U5c) AbstractC57736SuK.A00.invoke(th7Arr[i5]);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            U7V u7vA00 = AbstractC58510TKf.A00(typ, (InterfaceC60042U5c) objA0G, interfaceC10960Sg, new TVs(j), null, 8);
            if (z3) {
                interfaceC10960Sg.DCf(1844488068);
                j2 = TUZ.A02(c11000Sk, s4m).A0a;
                C11000Sk.A0p(c11000Sk, false);
            } else {
                interfaceC10960Sg.DCf(1844489732);
                j2 = TUZ.A02(c11000Sk, s4m).A0Z;
                C11000Sk.A0p(c11000Sk, false);
            }
            int i6 = (int) (j2 & 63);
            boolean zAEg2 = interfaceC10960Sg.AEg(th7Arr[i6]);
            Object objA0G2 = C11000Sk.A0G(c11000Sk);
            if (zAEg2 || objA0G2 == C10950Sf.A00) {
                objA0G2 = (InterfaceC60042U5c) AbstractC57736SuK.A00.invoke(th7Arr[i6]);
                C11000Sk.A0n(c11000Sk, objA0G2);
            }
            U7V u7vA002 = AbstractC58510TKf.A00(typ, (InterfaceC60042U5c) objA0G2, interfaceC10960Sg, new TVs(j2), null, 8);
            float f = z3 ? 15.0f : 1.0f;
            TYP typ2 = AbstractC58510TKf.A01;
            C59565TsU c59565TsU = new C59565TsU();
            c59565TsU.A00 = f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            U7V u7vA003 = AbstractC58510TKf.A00(typ2, AbstractC58511TKg.A01, interfaceC10960Sg, c59565TsU, null, 8);
            C58641TaE c58641TaE = UCC.A00;
            UCC uccA00 = AbstractC57384SmO.A00(c58641TaE, z4 ? 1.0f : 0.5f);
            InterfaceC60140UAg interfaceC60140UAgA01 = AbstractC58569TUj.A01(C58514TKj.A09, false);
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA00);
            Function0 function0 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
            TNb.A01(interfaceC10960Sg, interfaceC60140UAgA01, ue0A09);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA01);
            AbstractC57353Slt.A00(interfaceC10960Sg, null, AbstractC57384SmO.A00(TUN.A01(TUN.A03(TNZ.A01(c58641TaE, 4.0f, 0.0f), 33.0f), 14.0f), 0.45f), new S6P(((TVs) u7vA00.getValue()).A00), AbstractC57725Su3.A00(interfaceC10960Sg, C01892.mig_switch_track, 0), C58508TKc.A00, null, 0.0f, 25008, 40);
            THC thcA00 = AbstractC57725Su3.A00(interfaceC10960Sg, C01892.mig_switch_thumb_btn_on, 0);
            S6P s6p = new S6P(((TVs) u7vA002.getValue()).A00);
            UCC uccA012 = TUN.A01(TUN.A03(c58641TaE, 26.0f), 26.0f);
            float f2 = ((C59565TsU) u7vA003.getValue()).A00;
            OffsetElement offsetElement = new OffsetElement();
            offsetElement.A00 = f2;
            offsetElement.A01 = 0.0f;
            offsetElement.A02 = true;
            AbstractC57353Slt.A00(interfaceC10960Sg, null, AbstractC56225RyY.A0X(uccA012, offsetElement), s6p, thcA00, null, null, 0.0f, 48, 56);
            C11000Sk.A0p(c11000Sk, true);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59989U3b(ucc, i, i2, z3, z4));
        }
    }
}
