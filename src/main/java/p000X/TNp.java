package p000X;

import android.content.Context;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.dextricks.DalvikInternals;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TNp {
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, FbUserSession fbUserSession, C46929MWs c46929MWs, CWC cwc, String str, Function2 function2, int i, int i2) {
        C58581TYc c58581TYc;
        FbUserSession fbUserSession2 = fbUserSession;
        interfaceC10960Sg.DCg(-1780013177);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, cwc) | i : i;
        if ((i2 & 2) != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A08(interfaceC10960Sg, c46929MWs);
        }
        if ((i2 & 4) != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, str);
        }
        int i3 = i2 & 8;
        if (i3 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0A(interfaceC10960Sg, fbUserSession2);
        }
        if ((i2 & 16) != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56226RyZ.A0B(interfaceC10960Sg, function2);
        }
        if ((iA03 & 9363) == 9362 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                fbUserSession2 = null;
            }
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Context context = (Context) TUZ.A04(c11000Sk, AndroidCompositionLocals_androidKt.A01);
            InterfaceC60178UCi interfaceC60178UCi = (InterfaceC60178UCi) TUZ.A04(c11000Sk, TRj.A00);
            boolean zA1R = AbstractC56225RyY.A1R(interfaceC10960Sg, TUZ.A04(c11000Sk, AndroidCompositionLocals_androidKt.A00), context.getTheme());
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (!zA1R) {
                Object obj = objA0G;
                if (objA0G == C10950Sf.A00) {
                    C59545Ts4 c59545Ts4 = new C59545Ts4();
                    c59545Ts4.A00 = context;
                    C56373S3s c56373S3s = AbstractC57733SuH.A00;
                    c59545Ts4.A01 = new C56373S3s(6);
                    c59545Ts4.A02 = new C56373S3s(6);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C11000Sk.A0n(c11000Sk, c59545Ts4);
                    obj = c59545Ts4;
                }
                boolean zAEg = interfaceC10960Sg.AEg(interfaceC60178UCi);
                Object objA0G2 = C11000Sk.A0G(c11000Sk);
                if (!zAEg) {
                    Object obj2 = objA0G2;
                    if (objA0G2 == C10950Sf.A00) {
                        C24750yX.A0G(interfaceC60178UCi, 0);
                        TNE tneA00 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A0j);
                        TNE tneA002 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A0u);
                        TNE tneA003 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A15);
                        TNE tneA004 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A03);
                        TNE tneA005 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A04);
                        TNE tneA006 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A06);
                        TNE tneA007 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A1G);
                        TNE tneA008 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A00);
                        TNE tneA009 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A01);
                        TNE tneA0010 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A0C);
                        TNE tneA0011 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A0N);
                        TNE tneA0012 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A1O);
                        TNE tneA0013 = AbstractC57487SoK.A00(interfaceC60178UCi, C0RG.A02);
                        C57220Sj5 c57220Sj5 = new C57220Sj5();
                        c57220Sj5.A04 = tneA00;
                        c57220Sj5.A05 = tneA002;
                        c57220Sj5.A06 = tneA003;
                        c57220Sj5.A0A = tneA004;
                        c57220Sj5.A0B = tneA005;
                        c57220Sj5.A0C = tneA006;
                        c57220Sj5.A07 = tneA007;
                        c57220Sj5.A00 = tneA008;
                        c57220Sj5.A01 = tneA009;
                        c57220Sj5.A02 = tneA0010;
                        c57220Sj5.A03 = tneA0011;
                        c57220Sj5.A08 = tneA0012;
                        c57220Sj5.A09 = tneA0013;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C11000Sk.A0n(c11000Sk, c57220Sj5);
                        obj2 = c57220Sj5;
                    }
                    Object objA0G3 = C11000Sk.A0G(c11000Sk);
                    Object obj3 = C10950Sf.A00;
                    if (objA0G3 == obj3) {
                        objA0G3 = C272118f.A01(16710);
                        C11000Sk.A0n(c11000Sk, objA0G3);
                    }
                    S4M s4m = T9S.A03;
                    long j = TVs.A05;
                    if (C59565TsU.A01(Float.NaN, Float.NaN) && j == j) {
                        c58581TYc = T9S.A04;
                    } else {
                        c58581TYc = new C58581TYc();
                        c58581TYc.A01 = true;
                        c58581TYc.A00 = j;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    boolean zA1P = AnonymousClass001.A1P(iA03 & 896, 256);
                    Object objA0G4 = C11000Sk.A0G(c11000Sk);
                    if (zA1P || objA0G4 == obj3) {
                        objA0G4 = new ContextChain((ContextChain) null, MDo.__redex_internal_original_name, str);
                        C11000Sk.A0n(c11000Sk, objA0G4);
                    }
                    TDS[] tdsArr = (TDS[]) AbstractC16250gj.A1I(AbstractC57789SvB.A00.A02(cwc), AbstractC57791SvD.A00.A02(obj2), AbstractC57790SvC.A00.A02(AbstractC57792SvE.A00), T8K.A00.A02(obj), AbstractC57787Sv9.A00.A02(objA0G3), AbstractC57788SvA.A00.A02(c46929MWs), TIY.A00.A02(c58581TYc), AbstractC58494TJn.A00.A02(objA0G4), fbUserSession2 != null ? AbstractC57784Sv6.A00.A02(fbUserSession2) : null).toArray(new TDS[0]);
                    AbstractC58457THa.A01(interfaceC10960Sg, AbstractC58461THe.A00(interfaceC10960Sg, new C22602AoL(function2, 5), 2010004551), (TDS[]) Arrays.copyOf(tdsArr, tdsArr.length), 56);
                }
            }
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60005U3r(cwc, c46929MWs, fbUserSession2, function2, str, i, i2, 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ec  */
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, FbUserSession fbUserSession, String str, Function2 function2, int i, int i2, boolean z) {
        C0K4 c0k4;
        boolean z2 = z;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
        C24750yX.A0G(function2, 3);
        interfaceC10960Sg.DCg(1981960331);
        int iA07 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, fbUserSession) | i : i;
        if ((i2 & 2) != 0) {
            iA07 |= 48;
        } else if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, str);
        }
        int i3 = i2 & 4;
        if (i3 != 0) {
            iA07 |= 384;
        } else if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A0H(interfaceC10960Sg, z2);
        }
        if ((i2 & 8) != 0) {
            iA07 |= 3072;
        } else if ((i & 3072) == 0) {
            iA07 |= AbstractC56226RyZ.A0A(interfaceC10960Sg, function2);
        }
        if ((iA07 & 1171) == 1170 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                z2 = false;
            }
            int i4 = iA07 & 896;
            boolean zAEg = interfaceC10960Sg.AEg(fbUserSession) | AnonymousClass001.A1P(i4, 256);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zAEg || objA0G == C10950Sf.A00) {
                Integer numA00 = ((C33271bb) C1C7.A05(fbUserSession, 68395)).A00();
                C29931Lm c29931Lm = new C29931Lm(fbUserSession, 68393);
                if (!z2) {
                    boolean z3 = ((C33151bO) c29931Lm.get()).A00();
                    int iIntValue = numA00.intValue();
                    if (z3) {
                        if (iIntValue == 0) {
                            c0k4 = TUM.A06;
                        } else if (iIntValue == 2) {
                            c0k4 = TUM.A04;
                        } else if (iIntValue == zA0Q) {
                            c0k4 = TUM.A01;
                        } else {
                            if (iIntValue != 3) {
                                throw C18N.A16();
                            }
                            c0k4 = TUM.A00;
                        }
                    } else if (iIntValue == 0) {
                        c0k4 = TUM.A07;
                    } else if (iIntValue == 2) {
                        c0k4 = TUM.A05;
                    } else if (iIntValue == zA0Q) {
                        c0k4 = TUM.A02;
                    } else {
                        if (iIntValue != 3) {
                            throw C18N.A16();
                        }
                        c0k4 = TUM.A03;
                    }
                    objA0G = (CWC) c0k4.getValue();
                    C11000Sk.A0n(c11000Sk, objA0G);
                }
            }
            CWC cwc = (CWC) objA0G;
            boolean zAEg2 = interfaceC10960Sg.AEg(fbUserSession) | (i4 == 256);
            Object objA0G2 = C11000Sk.A0G(c11000Sk);
            if (!zAEg2) {
                Object obj = objA0G2;
                if (objA0G2 == C10950Sf.A00) {
                    Integer num = C1C7.A00;
                    C29931Lm c29931Lm2 = new C29931Lm(fbUserSession, 68393);
                    if (!z2) {
                        boolean z4 = ((C33151bO) c29931Lm2.get()).A00();
                        C46929MWs c46929MWs = new C46929MWs();
                        c46929MWs.A01 = z4;
                        c46929MWs.A00 = C273518x.A00(69450);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C11000Sk.A0n(c11000Sk, c46929MWs);
                        obj = c46929MWs;
                    }
                }
                int i5 = iA07 << 3;
                A00(interfaceC10960Sg, fbUserSession, (C46929MWs) obj, cwc, str, function2, (i5 & 896) | ((iA07 << 9) & 7168) | (i5 & 57344), 0);
            }
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60000U3m(fbUserSession, function2, str, i, i2, 4, z2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, Function2 function2, int i, boolean z) {
        C24750yX.A0G(function2, 1);
        interfaceC10960Sg.DCg(960539930);
        int iA0C = (i & 6) == 0 ? AbstractC56225RyY.A0C(interfaceC10960Sg.AEh(z) ? 1 : 0) | i : i;
        if ((i & 48) == 0) {
            iA0C |= AbstractC56226RyZ.A08(interfaceC10960Sg, function2);
        }
        if ((iA0C & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            CWC cwc = (CWC) (z ? TUM.A00 : TUM.A03).getValue();
            boolean zA1P = AnonymousClass001.A1P(iA0C & 14, 4);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (!zA1P) {
                Object obj = objA0G;
                if (objA0G == C10950Sf.A00) {
                    C46929MWs c46929MWs = new C46929MWs();
                    c46929MWs.A01 = z;
                    c46929MWs.A00 = C273518x.A00(69450);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C11000Sk.A0n(c11000Sk, c46929MWs);
                    obj = c46929MWs;
                }
                A00(interfaceC10960Sg, null, (C46929MWs) obj, cwc, "MdsPlaygroundSurface", function2, ((iA0C << 9) & 57344) | 384, 8);
            }
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U3X(function2, i, 1, z));
        }
    }
}
