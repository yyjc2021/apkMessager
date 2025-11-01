package p000X;

import androidx.compose.p002ui.Alignment;
import androidx.compose.p002ui.draw.PainterElement;
import androidx.compose.p002ui.graphics.GraphicsLayerElement;
import com.facebook.common.dextricks.DalvikInternals;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Slt */
/* loaded from: classes11.dex */
public abstract class AbstractC57353Slt {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, Alignment alignment, UCC ucc, AbstractC57097Sdo abstractC57097Sdo, final THC thc, UBR ubr, final String str, float f, final int i, final int i2) {
        C11000Sk c11000Sk;
        UCC uccA00;
        AbstractC57097Sdo abstractC57097Sdo2 = abstractC57097Sdo;
        float f2 = f;
        UBR ubr2 = ubr;
        Alignment alignment2 = alignment;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(1142754848);
        int iA07 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, thc) | i : i;
        if ((i2 & 2) != 0) {
            iA07 |= 48;
        } else if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, str);
        }
        int i3 = i2 & 4;
        if (i3 != 0) {
            iA07 |= 384;
        } else if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, ucc2);
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            iA07 |= 3072;
        } else if ((i & 3072) == 0) {
            iA07 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, alignment2);
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            iA07 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA07 |= AbstractC56226RyZ.A0F(interfaceC10960Sg, ubr2);
        }
        int i6 = i2 & 32;
        int iA08 = 196608;
        if (i6 != 0) {
            iA07 |= iA08;
        } else if ((i & 196608) == 0) {
            iA08 = AbstractC56225RyY.A08(interfaceC10960Sg.AEd(f2) ? 1 : 0);
            iA07 |= iA08;
        }
        int i7 = i2 & 64;
        int iA06 = 1572864;
        if (i7 != 0) {
            iA07 |= iA06;
        } else if ((i & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEg(abstractC57097Sdo2) ? 1 : 0);
            iA07 |= iA06;
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA07, AbstractC93754aD.A1U(599187 & iA07, 599186))) {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                alignment2 = C58514TKj.A07;
            }
            if (i5 != 0) {
                ubr2 = C58508TKc.A01;
            }
            if (i6 != 0) {
                f2 = 1.0f;
            }
            AbstractC57097Sdo abstractC57097Sdo3 = i7 == 0 ? abstractC57097Sdo2 : null;
            if (str != null) {
                interfaceC10960Sg.DCf(1899234820);
                C58641TaE c58641TaE = UCC.A00;
                boolean zA1P = AnonymousClass001.A1P(iA07 & 112, 32);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                Object objA0G = C11000Sk.A0G(c11000Sk);
                if (zA1P || objA0G == C10950Sf.A00) {
                    objA0G = new C44820L7b(str, 0);
                    C11000Sk.A0n(c11000Sk, objA0G);
                }
                uccA00 = AbstractC58484TIv.A00(c58641TaE, (Function1) objA0G, false);
                C11000Sk.A0p(c11000Sk, false);
            } else {
                interfaceC10960Sg.DCf(1899393602);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                C11000Sk.A0p(c11000Sk, false);
                uccA00 = UCC.A00;
            }
            UCC uccDEr = ucc2.DEr(uccA00);
            long j = TGS.A01;
            InterfaceC60085U7f interfaceC60085U7f = AbstractC57760Sui.A00;
            long j2 = AbstractC57759Suh.A00;
            GraphicsLayerElement graphicsLayerElement = new GraphicsLayerElement();
            graphicsLayerElement.A02 = 1.0f;
            graphicsLayerElement.A03 = 1.0f;
            graphicsLayerElement.A00 = 1.0f;
            graphicsLayerElement.A01 = 8.0f;
            graphicsLayerElement.A07 = j;
            graphicsLayerElement.A08 = interfaceC60085U7f;
            graphicsLayerElement.A09 = true;
            graphicsLayerElement.A05 = j2;
            graphicsLayerElement.A06 = j2;
            graphicsLayerElement.A04 = 3;
            UCC uccA0X = AbstractC56225RyY.A0X(uccDEr, graphicsLayerElement);
            PainterElement painterElement = new PainterElement();
            painterElement.A03 = thc;
            painterElement.A05 = true;
            painterElement.A01 = alignment2;
            painterElement.A04 = ubr2;
            painterElement.A00 = f2;
            painterElement.A02 = abstractC57097Sdo3;
            UCC uccA0X2 = AbstractC56225RyY.A0X(uccA0X, painterElement);
            Object objA0G2 = C11000Sk.A0G(c11000Sk);
            if (objA0G2 == C10950Sf.A00) {
                objA0G2 = C58697Tb9.A00;
                C11000Sk.A0n(c11000Sk, objA0G2);
            }
            int iA0B = AbstractC56224RyX.A0B(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA0X2);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            Function0 function0 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
            TNb.A01(interfaceC10960Sg, objA0G2, ue0A09);
            TNb.A00(interfaceC10960Sg, uccA01);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0B)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0B);
            }
            C11000Sk.A0p(c11000Sk, true);
            abstractC57097Sdo2 = abstractC57097Sdo3;
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            final UBR ubr3 = ubr2;
            final float f3 = f2;
            final Alignment alignment3 = alignment2;
            final UCC ucc3 = ucc2;
            final AbstractC57097Sdo abstractC57097Sdo4 = abstractC57097Sdo2;
            C58610TZj.A00(u61ARR, new Function2() { // from class: X.Tyv
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    THC thc2 = thc;
                    String str2 = str;
                    UCC ucc4 = ucc3;
                    Alignment alignment4 = alignment3;
                    UBR ubr4 = ubr3;
                    float f4 = f3;
                    AbstractC57097Sdo abstractC57097Sdo5 = abstractC57097Sdo4;
                    int i8 = i;
                    AbstractC57353Slt.A00((InterfaceC10960Sg) obj, alignment4, ucc4, abstractC57097Sdo5, thc2, ubr4, str2, f4, AbstractC58458THb.A00(i8), i2);
                    return C0Es.A00;
                }
            });
        }
    }
}
