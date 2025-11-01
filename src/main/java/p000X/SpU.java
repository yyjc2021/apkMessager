package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SpU {
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, EnumC34131dQ enumC34131dQ, C42271tO c42271tO, MigColorScheme migColorScheme, String str, Function0 function0, Function0 function02, int i, int i2) {
        C11000Sk c11000Sk;
        Context context;
        boolean zAEg;
        boolean z;
        Object objA0G;
        EnumC34131dQ enumC34131dQ2 = enumC34131dQ;
        C24750yX.A0G(c42271tO, 0);
        C18Q.A0W(str, function0, migColorScheme);
        interfaceC10960Sg.DCg(1269808957);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, c42271tO) | i : i;
        if ((i2 & 2) != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, str);
        }
        if ((i2 & 4) != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A09(interfaceC10960Sg, function0);
        }
        if ((i2 & 8) != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0A(interfaceC10960Sg, migColorScheme);
        }
        if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            if ((i2 & 16) == 0) {
                boolean zAEg2 = interfaceC10960Sg.AEg(enumC34131dQ2);
                int i3 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                if (!zAEg2) {
                    i3 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                }
                iA03 |= i3;
            }
        }
        int iA08 = 196608;
        if ((i2 & 32) != 0) {
            iA03 |= iA08;
        } else if ((i & 196608) == 0) {
            iA08 = AbstractC56225RyY.A08(interfaceC10960Sg.AEi(function02) ? 1 : 0);
            iA03 |= iA08;
        }
        if ((74899 & iA03) == 74898 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            interfaceC10960Sg.DBz();
            if ((i & 1) == 0 || interfaceC10960Sg.AjO()) {
                if ((i2 & 16) != 0) {
                    enumC34131dQ2 = EnumC34121dP.A05.iconName;
                    iA03 &= -57345;
                }
                interfaceC10960Sg.ARK();
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                context = (Context) TUZ.A04(c11000Sk, AndroidCompositionLocals_androidKt.A01);
                zAEg = interfaceC10960Sg.AEg(migColorScheme);
                if (((57344 & iA03) ^ DalvikInternals.IOPRIO_BACKGROUND) > 16384 || !interfaceC10960Sg.AEg(enumC34131dQ2)) {
                    boolean z2 = (iA03 & DalvikInternals.IOPRIO_BACKGROUND) == 16384;
                    z = zAEg | z2 | ((iA03 & 14) == 4);
                    objA0G = C11000Sk.A0G(c11000Sk);
                    if (!z || objA0G == C10950Sf.A00) {
                        C42271tO c42271tO2 = c42271tO;
                        if (!C24750yX.areEqual(c42271tO.A01, C18M.A00(MapboxConstants.ANIMATION_DURATION))) {
                            c42271tO2 = C42271tO.A02;
                        }
                        C45901zy c45901zyA00 = AbstractC45891zx.A00(((C45761zk) C272118f.A01(16710)).A0A(enumC34131dQ2, migColorScheme.B7P()), 20, -2, 22, 4);
                        C24750yX.A0F(c42271tO2);
                        objA0G = C2G7.A00(context, c45901zyA00, c42271tO2, migColorScheme);
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    C58940TfO c58940TfO = new C58940TfO((Drawable) objA0G, function02, function0);
                    SU3 su3 = SU3.A03;
                    C56557SHo c56557SHo = new C56557SHo();
                    c56557SHo.A02 = str;
                    c56557SHo.A01 = null;
                    c56557SHo.A00 = su3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC58559TSd.A01(interfaceC10960Sg, null, null, c58940TfO, c56557SHo, 0, 10);
                }
            } else {
                interfaceC10960Sg.DB8();
                if ((i2 & 16) != 0) {
                    iA03 &= -57345;
                }
                interfaceC10960Sg.ARK();
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                context = (Context) TUZ.A04(c11000Sk, AndroidCompositionLocals_androidKt.A01);
                zAEg = interfaceC10960Sg.AEg(migColorScheme);
                if (((57344 & iA03) ^ DalvikInternals.IOPRIO_BACKGROUND) > 16384) {
                    if ((iA03 & DalvikInternals.IOPRIO_BACKGROUND) == 16384) {
                    }
                    z = zAEg | z2 | ((iA03 & 14) == 4);
                    objA0G = C11000Sk.A0G(c11000Sk);
                    if (!z) {
                        C42271tO c42271tO22 = c42271tO;
                        if (!C24750yX.areEqual(c42271tO.A01, C18M.A00(MapboxConstants.ANIMATION_DURATION))) {
                        }
                        C45901zy c45901zyA002 = AbstractC45891zx.A00(((C45761zk) C272118f.A01(16710)).A0A(enumC34131dQ2, migColorScheme.B7P()), 20, -2, 22, 4);
                        C24750yX.A0F(c42271tO22);
                        objA0G = C2G7.A00(context, c45901zyA002, c42271tO22, migColorScheme);
                        C11000Sk.A0n(c11000Sk, objA0G);
                        C58940TfO c58940TfO2 = new C58940TfO((Drawable) objA0G, function02, function0);
                        SU3 su32 = SU3.A03;
                        C56557SHo c56557SHo2 = new C56557SHo();
                        c56557SHo2.A02 = str;
                        c56557SHo2.A01 = null;
                        c56557SHo2.A00 = su32;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC58559TSd.A01(interfaceC10960Sg, null, null, c58940TfO2, c56557SHo2, 0, 10);
                    }
                }
            }
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60003U3p(enumC34131dQ2, c42271tO, migColorScheme, str, function0, function02, i, i2));
        }
    }
}
