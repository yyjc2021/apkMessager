package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.TRx */
/* loaded from: classes11.dex */
public final class C58557TRx {
    public static final C58557TRx A00 = new C58557TRx();

    public static final S4H A00() {
        TZW tzw = new TZW();
        tzw.A00 = 28.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TZW tzw2 = new TZW();
        tzw2.A00 = 28.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TZW tzw3 = new TZW();
        tzw3.A00 = 0.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TZW tzw4 = new TZW();
        tzw4.A00 = 0.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        S4H s4h = new S4H();
        s4h.A03 = tzw;
        s4h.A02 = tzw2;
        s4h.A00 = tzw3;
        s4h.A01 = tzw4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s4h;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, InterfaceC60085U7f interfaceC60085U7f, float f, float f2, float f3, int i, int i2, long j) {
        String strA00;
        boolean zAEg;
        C11000Sk c11000Sk;
        Object objA0G;
        InterfaceC60085U7f interfaceC60085U7fA00 = interfaceC60085U7f;
        float f4 = f3;
        float f5 = f2;
        float f6 = f;
        long jA02 = j;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(-960734937);
        int i3 = i2 & 1;
        int iA03 = i3 != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc2) | i : i;
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                int i4 = interfaceC10960Sg.AEf(jA02) ? 32 : 16;
                iA03 |= i4;
            }
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56225RyY.A0I(interfaceC10960Sg, f6);
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56225RyY.A05(interfaceC10960Sg.AEd(f5) ? 1 : 0);
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56225RyY.A0A(interfaceC10960Sg.AEd(f4) ? 1 : 0);
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                int i8 = interfaceC10960Sg.AEg(interfaceC60085U7fA00) ? 131072 : 65536;
                iA03 |= i8;
            }
        }
        int iA06 = 1572864;
        if ((i2 & 64) != 0) {
            iA03 |= iA06;
        } else if ((i & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEg(this) ? 1 : 0);
            iA03 |= iA06;
        }
        if ((599187 & iA03) == 599186 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            interfaceC10960Sg.DBz();
            if ((i & 1) == 0 || interfaceC10960Sg.AjO()) {
                if (i3 != 0) {
                    ucc2 = UCC.A00;
                }
                if ((i2 & 2) != 0) {
                    jA02 = TSS.A02(0.5f, TVs.A01);
                    iA03 &= -113;
                }
                if (i5 != 0) {
                    U7F u7f = T8J.A00;
                    f6 = 22.0f;
                }
                if (i6 != 0) {
                    f5 = 32.0f;
                }
                if (i7 != 0) {
                    f4 = 4.0f;
                }
                if ((i2 & 32) != 0) {
                    interfaceC60085U7fA00 = AbstractC58476TIf.A00(28.0f);
                    iA03 &= -458753;
                }
                interfaceC10960Sg.ARK();
                strA00 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132019380);
                UCC uccA01 = TNZ.A01(ucc2, 0.0f, f6);
                zAEg = interfaceC10960Sg.AEg(strA00);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                objA0G = C11000Sk.A0G(c11000Sk);
                if (!zAEg || objA0G == C10950Sf.A00) {
                    objA0G = new C22373AkZ(strA00, 38);
                    C11000Sk.A0n(c11000Sk, objA0G);
                }
                AbstractC57724Su2.A00(null, null, interfaceC10960Sg, AbstractC58484TIv.A00(uccA01, (Function1) objA0G, false), interfaceC60085U7fA00, null, null, AbstractC58461THe.A00(interfaceC10960Sg, new U3Q(f5, f4), -371284783), null, 0.0f, ((iA03 >> 6) & 7168) | ((iA03 << 9) & 57344), 48, 2022, jA02, false);
            } else {
                interfaceC10960Sg.DB8();
                if ((i2 & 2) != 0) {
                    iA03 &= -113;
                }
                if ((i2 & 32) != 0) {
                    iA03 &= -458753;
                }
                interfaceC10960Sg.ARK();
                strA00 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132019380);
                UCC uccA012 = TNZ.A01(ucc2, 0.0f, f6);
                zAEg = interfaceC10960Sg.AEg(strA00);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                objA0G = C11000Sk.A0G(c11000Sk);
                if (!zAEg) {
                    objA0G = new C22373AkZ(strA00, 38);
                    C11000Sk.A0n(c11000Sk, objA0G);
                    AbstractC57724Su2.A00(null, null, interfaceC10960Sg, AbstractC58484TIv.A00(uccA012, (Function1) objA0G, false), interfaceC60085U7fA00, null, null, AbstractC58461THe.A00(interfaceC10960Sg, new U3Q(f5, f4), -371284783), null, 0.0f, ((iA03 >> 6) & 7168) | ((iA03 << 9) & 57344), 48, 2022, jA02, false);
                }
            }
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60011U3x(ucc2, interfaceC60085U7fA00, this, f6, f5, f4, i, i2, jA02));
        }
    }
}
