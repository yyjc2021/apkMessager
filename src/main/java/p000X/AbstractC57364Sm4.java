package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Sm4, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57364Sm4 {
    public static final void A00(final InterfaceC60058U5s interfaceC60058U5s, TDQ tdq, InterfaceC10960Sg interfaceC10960Sg, UCC ucc, final Function0 function0, final int i, final int i2) {
        final TDQ tdq2 = tdq;
        final UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(1055276397);
        int iA07 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, function0) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA07 |= 48;
        } else if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc);
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            iA07 |= 384;
        } else if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, tdq);
        }
        if ((i2 & 8) != 0) {
            iA07 |= 3072;
        } else if ((i & 3072) == 0) {
            iA07 |= AbstractC56225RyY.A05(AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC60058U5s, i & 4096) ? 1 : 0);
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA07, AbstractC93754aD.A1U(iA07 & 1171, 1170))) {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                tdq2 = null;
            }
            AbstractC57366Sm6.A00(interfaceC10960Sg, AbstractC58461THe.A00(interfaceC10960Sg, new C59875Tz6(interfaceC60058U5s, tdq2, AbstractC57376SmG.A00(interfaceC10960Sg, function0), ucc2), -933153643), 6);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new Function2() { // from class: X.Tyt
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Function0 function02 = function0;
                    UCC ucc3 = ucc2;
                    TDQ tdq3 = tdq2;
                    InterfaceC60058U5s interfaceC60058U5s2 = interfaceC60058U5s;
                    int i5 = i;
                    AbstractC57364Sm4.A00(interfaceC60058U5s2, tdq3, (InterfaceC10960Sg) obj, ucc3, function02, AbstractC58458THb.A00(i5), i2);
                    return C0Es.A00;
                }
            });
        }
    }
}
