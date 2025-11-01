package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Su2, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57724Su2 {
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC60043U5d interfaceC60043U5d, InterfaceC60160UBq interfaceC60160UBq, InterfaceC10960Sg interfaceC10960Sg, UCC ucc, InterfaceC60085U7f interfaceC60085U7f, Function0 function0, Function0 function02, Function2 function2, TDS[] tdsArr, float f, int i, int i2, int i3, long j, boolean z) {
        Function0 function03 = function0;
        Function0 function04 = function02;
        InterfaceC60085U7f interfaceC60085U7f2 = interfaceC60085U7f;
        InterfaceC60043U5d interfaceC60043U5d2 = interfaceC60043U5d;
        long j2 = j;
        boolean z2 = z;
        InterfaceC60160UBq interfaceC60160UBq2 = interfaceC60160UBq;
        TDS[] tdsArr2 = tdsArr;
        UCC ucc2 = ucc;
        float f2 = f;
        C24750yX.A0G(function2, 11);
        interfaceC10960Sg.DCg(259302042);
        int i4 = i3 & 1;
        int iA03 = i4 != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc2) | i : i;
        int i5 = i3 & 2;
        if (i5 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A08(interfaceC10960Sg, function03);
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A09(interfaceC10960Sg, function04);
        }
        int i7 = i3 & 8;
        if (i7 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, interfaceC60085U7f2);
        }
        int i8 = i3 & 16;
        if (i8 != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56225RyY.A0A(interfaceC10960Sg.AEf(j2) ? 1 : 0);
        }
        if ((i3 & 32) != 0) {
            iA03 |= 196608;
        } else if ((i & 196608) == 0) {
            iA03 |= AbstractC56226RyZ.A0G(interfaceC10960Sg, null);
        }
        int i9 = i3 & 64;
        int iA06 = 1572864;
        if (i9 != 0) {
            iA03 |= iA06;
        } else if ((i & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEg(interfaceC60160UBq2) ? 1 : 0);
            iA03 |= iA06;
        }
        if ((i & 12582912) == 0) {
            if ((i3 & 128) == 0) {
                boolean zAEg = interfaceC10960Sg.AEg(interfaceC60043U5d2);
                int i10 = DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE;
                if (!zAEg) {
                    i10 = 4194304;
                }
                iA03 |= i10;
            }
        }
        int i11 = i3 & 256;
        if (i11 != 0) {
            iA03 |= 100663296;
        } else if ((i & 100663296) == 0) {
            iA03 |= AbstractC56225RyY.A09(interfaceC10960Sg.AEh(z2) ? 1 : 0);
        }
        if ((i & 805306368) == 0) {
            if ((i3 & 512) == 0) {
                boolean zAEi = interfaceC10960Sg.AEi(tdsArr2);
                int i12 = Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION;
                if (!zAEi) {
                    i12 = 268435456;
                }
                iA03 |= i12;
            }
        }
        int i13 = i3 & 1024;
        int iA0C = i13 != 0 ? i2 | 6 : (i2 & 6) == 0 ? i2 | AbstractC56225RyY.A0C(interfaceC10960Sg.AEd(f2) ? 1 : 0) : i2;
        if ((i3 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            iA0C |= 48;
        } else if ((i2 & 48) == 0) {
            iA0C |= AbstractC56226RyZ.A08(interfaceC10960Sg, function2);
        }
        if ((iA03 & 306783379) == 306783378 && (iA0C & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            interfaceC10960Sg.DBz();
            if ((i & 1) == 0 || interfaceC10960Sg.AjO()) {
                if (i4 != 0) {
                    ucc2 = UCC.A00;
                }
                if (i5 != 0) {
                    function03 = null;
                }
                if (i6 != 0) {
                    function04 = null;
                }
                if (i7 != 0) {
                    interfaceC60085U7f2 = AbstractC57760Sui.A00;
                }
                if (i8 != 0) {
                    j2 = TVs.A04;
                }
                if (i9 != 0) {
                    C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    if (objA0G == C10950Sf.A00) {
                        objA0G = new C58601TYz();
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    interfaceC60160UBq2 = (InterfaceC60160UBq) objA0G;
                }
                if ((i3 & 128) != 0) {
                    interfaceC60043U5d2 = (InterfaceC60043U5d) TUZ.A04((C11000Sk) interfaceC10960Sg, TIY.A00);
                }
                if (i11 != 0) {
                    z2 = true;
                }
                if ((i3 & 512) != 0) {
                    tdsArr2 = new TDS[0];
                }
                if (i13 != 0) {
                    f2 = 0.0f;
                }
            } else {
                interfaceC10960Sg.DB8();
            }
            interfaceC10960Sg.ARK();
            AbstractC58457THa.A01(interfaceC10960Sg, AbstractC58461THe.A00(interfaceC10960Sg, new U45(interfaceC60043U5d2, interfaceC60160UBq2, ucc2, interfaceC60085U7f2, function03, function04, function2, f2, j2, z2), -803834022), (TDS[]) Arrays.copyOf(tdsArr2, tdsArr2.length), 56);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U4A(interfaceC60043U5d2, interfaceC60160UBq2, ucc2, interfaceC60085U7f2, function03, function04, function2, tdsArr2, f2, i, i2, i3, j2, z2));
        }
    }
}
