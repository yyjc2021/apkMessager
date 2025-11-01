package p000X;

import androidx.compose.p002ui.Alignment;
import androidx.compose.p002ui.draw.PainterElement;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.DalvikInternals;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public abstract class TKH {
    public static final UCC A00 = TUN.A02(UCC.A00, 24.0f);

    /* JADX WARN: Removed duplicated region for block: B:145:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, THC thc, UBR ubr, String str, int i, int i2, long j, boolean z) {
        UCC uccA00;
        UCC ucc2;
        boolean z2 = z;
        UBR ubr2 = ubr;
        UCC ucc3 = ucc;
        C24750yX.A0G(thc, 0);
        interfaceC10960Sg.DCg(706538929);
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
            iA07 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, ucc3);
        }
        if ((i2 & 8) != 0) {
            iA07 |= 3072;
        } else if ((i & 3072) == 0) {
            iA07 |= AbstractC56225RyY.A05(interfaceC10960Sg.AEf(j) ? 1 : 0);
        }
        int i4 = i2 & 16;
        if (i4 != 0) {
            iA07 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA07 |= AbstractC56226RyZ.A0F(interfaceC10960Sg, ubr2);
        }
        int i5 = i2 & 32;
        int iA0J = 196608;
        if (i5 != 0) {
            iA07 |= iA0J;
        } else if ((i & 196608) == 0) {
            iA0J = AbstractC56226RyZ.A0J(interfaceC10960Sg, z2);
            iA07 |= iA0J;
        }
        if ((74899 & iA07) == 74898 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc3 = UCC.A00;
            }
            if (i4 != 0) {
                ubr2 = C58508TKc.A01;
            }
            if (i5 != 0) {
                z2 = false;
            }
            boolean zA1P = AnonymousClass001.A1P(iA07 & 7168, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zA1P || objA0G == C10950Sf.A00) {
                S6P s6p = j != TVs.A05 ? new S6P(j) : null;
                objA0G = s6p;
                C11000Sk.A0n(c11000Sk, s6p);
            }
            AbstractC57097Sdo abstractC57097Sdo = (AbstractC57097Sdo) objA0G;
            if (str != null) {
                interfaceC10960Sg.DCf(-81334401);
                ucc2 = UCC.A00;
                boolean zA1P2 = AnonymousClass001.A1P(iA07 & 112, 32);
                Object objA0G2 = C11000Sk.A0G(c11000Sk);
                if (zA1P2 || objA0G2 == C10950Sf.A00) {
                    objA0G2 = new C22373AkZ(str, 37);
                    C11000Sk.A0n(c11000Sk, objA0G2);
                }
                uccA00 = AbstractC58484TIv.A00(ucc2, (Function1) objA0G2, false);
                C11000Sk.A0p(c11000Sk, false);
            } else {
                interfaceC10960Sg.DCf(-81196947);
                C11000Sk.A0p(c11000Sk, false);
                uccA00 = UCC.A00;
                ucc2 = uccA00;
            }
            UCC uccDEr = ucc3;
            if (!z2) {
                C24750yX.A0G(ucc2, 0);
                if (thc.A01() != 9205357640488583168L) {
                    long jA01 = thc.A01();
                    if (Float.isInfinite(AbstractC36439HSu.A01(jA01)) && Float.isInfinite(AbstractC56224RyX.A03(jA01))) {
                        ucc2 = A00;
                    }
                    uccDEr = ucc3.DEr(ucc2);
                }
            }
            Alignment alignment = C58514TKj.A07;
            PainterElement painterElement = new PainterElement();
            painterElement.A03 = thc;
            painterElement.A05 = true;
            painterElement.A01 = alignment;
            painterElement.A04 = ubr2;
            painterElement.A00 = 1.0f;
            painterElement.A02 = abstractC57097Sdo;
            AbstractC58569TUj.A03(interfaceC10960Sg, AbstractC56225RyY.A0X(uccDEr, painterElement).DEr(uccA00), 0);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60004U3q(ucc3, thc, ubr2, str, i, i2, j, z2));
        }
    }
}
