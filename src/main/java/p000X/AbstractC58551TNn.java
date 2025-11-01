package p000X;

import android.content.Context;
import android.graphics.Path;
import android.net.Uri;
import androidx.compose.foundation.layout.BoxChildDataElement;
import androidx.compose.p002ui.Alignment;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TNn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58551TNn {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, SHT sht, InterfaceC60066U6b interfaceC60066U6b, C53292Zf c53292Zf, int i, int i2) {
        C56550SHh c56550SHh;
        C53512a1 c53512a1;
        UCC ucc2 = ucc;
        boolean zA1a = AbstractC22361AkM.A1a(interfaceC60066U6b, c53292Zf, sht);
        interfaceC10960Sg.DCg(-683907920);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, interfaceC60066U6b) | i : i;
        if ((i2 & 2) != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A08(interfaceC10960Sg, c53292Zf);
        }
        if ((i2 & 4) != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, sht);
        }
        int i3 = i2 & 8;
        if (i3 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, ucc2);
        }
        if ((iA03 & 1171) == 1170 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            boolean z = interfaceC60066U6b instanceof C56550SHh;
            if (z) {
                boolean z2 = ((C56550SHh) interfaceC60066U6b).f3323$t == zA1a;
                if (z2) {
                    interfaceC10960Sg.DCf(-1507693224);
                    c56550SHh = (C56550SHh) interfaceC60066U6b;
                    c53512a1 = C53512a1.A04((UserKey) c56550SHh.A00, sht.A00.tileBadge);
                } else {
                    if (!(interfaceC60066U6b instanceof C56549SHg)) {
                        if (z) {
                            c56550SHh = (C56550SHh) interfaceC60066U6b;
                            if (c56550SHh.f3323$t == 0) {
                                interfaceC10960Sg.DCf(-1506251941);
                                c53512a1 = new C53512a1((Uri) c56550SHh.A00, null, null, EnumC53502a0.USER_URI, null, sht.A00.tileBadge, null, 0);
                            }
                        }
                        throw AbstractC56226RyZ.A15(interfaceC10960Sg, -741371929);
                    }
                    interfaceC10960Sg.DCf(-1507329811);
                    InterfaceC60216UDy interfaceC60216UDy = ((C56549SHg) interfaceC60066U6b).A00;
                    int size = interfaceC60216UDy.size();
                    if (size == 0) {
                        interfaceC10960Sg.DCf(-741359870);
                        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                        Object objA0G = C11000Sk.A0G(c11000Sk);
                        if (objA0G == C10950Sf.A00) {
                            objA0G = C59949U1n.A00;
                            C11000Sk.A0n(c11000Sk, objA0G);
                        }
                        throw AbstractC50864Ofz.A0q(objA0G);
                    }
                    if (size != zA1a) {
                        interfaceC10960Sg.DCf(-1506754482);
                        A01(interfaceC10960Sg, ucc2, sht, c53292Zf, C53512a1.A02((UserKey) ((C56550SHh) interfaceC60216UDy.get(zA1a ? 1 : 0)).A00), C53512a1.A02((UserKey) ((C56550SHh) interfaceC60216UDy.get(0)).A00), ((C56550SHh) interfaceC60216UDy.get(zA1a ? 1 : 0)).A01, ((C56550SHh) interfaceC60216UDy.get(0)).A01, ((iA03 << 3) & 896) | (iA03 & 7168) | ((iA03 << 12) & 3670016), 0);
                    } else {
                        interfaceC10960Sg.DCf(-1507231665);
                        A02(interfaceC10960Sg, ucc2, sht, c53292Zf, C53512a1.A04((UserKey) ((C56550SHh) interfaceC60216UDy.get(0)).A00, sht.A00.tileBadge), ((C56550SHh) interfaceC60216UDy.get(0)).A01, ((iA03 << 3) & 896) | (iA03 & 7168) | ((iA03 << 6) & 57344), 0);
                    }
                    C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
                    C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
                }
                A02(interfaceC10960Sg, ucc2, sht, c53292Zf, c53512a1, c56550SHh.A01, ((iA03 << 3) & 896) | (iA03 & 7168) | ((iA03 << 6) & 57344), 0);
                C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
            }
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59999U3l(i, i2, zA1a ? 1 : 0, interfaceC60066U6b, ucc2, c53292Zf, sht));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, SHT sht, C53292Zf c53292Zf, C53512a1 c53512a1, C53512a1 c53512a12, String str, String str2, int i, int i2) {
        String str3 = str2;
        SHT sht2 = sht;
        String str4 = str;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(1701328143);
        int iA07 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, c53512a1) | i : i;
        if ((i2 & 2) != 0) {
            iA07 |= 48;
        } else if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A08(interfaceC10960Sg, c53512a12);
        }
        if ((i2 & 4) != 0) {
            iA07 |= 384;
        } else if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A09(interfaceC10960Sg, c53292Zf);
        }
        int i3 = i2 & 8;
        if (i3 != 0) {
            iA07 |= 3072;
        } else if ((i & 3072) == 0) {
            iA07 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, ucc2);
        }
        int i4 = i2 & 16;
        if (i4 != 0) {
            iA07 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA07 |= AbstractC56226RyZ.A0F(interfaceC10960Sg, str4);
        }
        int i5 = i2 & 32;
        int iA0G = 196608;
        if (i5 != 0) {
            iA07 |= iA0G;
        } else if ((i & 196608) == 0) {
            iA0G = AbstractC56226RyZ.A0G(interfaceC10960Sg, str3);
            iA07 |= iA0G;
        }
        int i6 = i2 & 64;
        int iA06 = 1572864;
        if (i6 != 0) {
            iA07 |= iA06;
        } else if ((i & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEg(sht2) ? 1 : 0);
            iA07 |= iA06;
        }
        if ((599187 & iA07) == 599186 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                str4 = null;
            }
            String str5 = i5 == 0 ? str3 : null;
            if (i6 != 0) {
                sht2 = SHT.A02;
            }
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Context context = (Context) TUZ.A04(c11000Sk, AndroidCompositionLocals_androidKt.A01);
            float f = c53292Zf.A06;
            UCC uccA03 = TUN.A03(TUN.A01(ucc2, f), f);
            InterfaceC60140UAg interfaceC60140UAgA01 = AbstractC58569TUj.A01(C58514TKj.A0C, false);
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA03);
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
            String str6 = str4;
            if (str4 == null) {
                str6 = "";
            }
            C58641TaE c58641TaE = UCC.A00;
            Alignment alignment = C58514TKj.A0B;
            Function1 function1 = AbstractC57772Suu.A00;
            BoxChildDataElement boxChildDataElement = new BoxChildDataElement();
            boxChildDataElement.A00 = alignment;
            boxChildDataElement.A01 = function1;
            UCC uccA0X = AbstractC56225RyY.A0X(c58641TaE, boxChildDataElement);
            float f2 = c53292Zf.A09;
            boolean zAEg = interfaceC10960Sg.AEg(c53292Zf);
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (!zAEg) {
                Object obj = objA0G;
                if (objA0G == C10950Sf.A00) {
                    Path pathA00 = AbstractC53432Zt.A00(context, c53292Zf, EnumC53302Zg.CIRCULAR);
                    C24750yX.A0C(pathA00);
                    C58936TfK c58936TfK = new C58936TfK();
                    c58936TfK.A00 = pathA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C11000Sk.A0n(c11000Sk, c58936TfK);
                    obj = c58936TfK;
                }
                Path path = ((C58936TfK) obj).A00;
                C58936TfK c58936TfK2 = new C58936TfK();
                c58936TfK2.A00 = path;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                S4M s4m = AbstractC57789SvB.A00;
                AbstractC57478SoB.A00(interfaceC10960Sg, uccA0X, c58936TfK2, c53512a1, null, str6, f2, iA07 & 14, 64, TUZ.A02(c11000Sk, s4m).A0F);
                String str7 = str5;
                if (str5 == null) {
                    str7 = "";
                }
                Alignment alignment2 = C58514TKj.A06;
                BoxChildDataElement boxChildDataElement2 = new BoxChildDataElement();
                boxChildDataElement2.A00 = alignment2;
                boxChildDataElement2.A01 = function1;
                int i7 = iA07 >> 3;
                AbstractC57478SoB.A00(interfaceC10960Sg, AbstractC56225RyY.A0X(c58641TaE, boxChildDataElement2), C58937TfL.A00, c53512a12, null, str7, f2, (i7 & 14) | DalvikInternals.IOPRIO_BACKGROUND, 64, TUZ.A02(c11000Sk, s4m).A0F);
                THz.A01(interfaceC10960Sg, null, sht2, c53292Zf, null, ((iA07 >> 18) & 14) | (i7 & 112), 12);
                C11000Sk.A0p(c11000Sk, true);
                str3 = str5;
            }
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U43(c53512a12, ucc2, c53292Zf, c53512a1, sht2, str4, str3, i, i2, 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, SHT sht, C53292Zf c53292Zf, C53512a1 c53512a1, String str, int i, int i2) {
        SHT sht2 = sht;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(-480434726);
        int iA07 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, c53512a1) | i : i;
        if ((i2 & 2) != 0) {
            iA07 |= 48;
        } else if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, str);
        }
        if ((i2 & 4) != 0) {
            iA07 |= 384;
        } else if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A09(interfaceC10960Sg, c53292Zf);
        }
        int i3 = i2 & 8;
        if (i3 != 0) {
            iA07 |= 3072;
        } else if ((i & 3072) == 0) {
            iA07 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, ucc2);
        }
        int i4 = i2 & 16;
        if (i4 != 0) {
            iA07 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA07 |= AbstractC56226RyZ.A0F(interfaceC10960Sg, sht2);
        }
        if ((iA07 & 9363) == 9362 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                sht2 = SHT.A02;
            }
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Context context = (Context) TUZ.A04(c11000Sk, AndroidCompositionLocals_androidKt.A01);
            boolean zA1R = AbstractC56225RyY.A1R(interfaceC10960Sg, context, c53292Zf) | AnonymousClass001.A1P(57344 & iA07, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zA1R || objA0G == C10950Sf.A00) {
                objA0G = THz.A00(context, sht2, c53292Zf);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            C53612aB c53612aB = (C53612aB) objA0G;
            String str2 = str == null ? "" : str;
            float f = c53292Zf.A06;
            boolean zAEg = interfaceC10960Sg.AEg(c53292Zf);
            Object objA0G2 = C11000Sk.A0G(c11000Sk);
            if (!zAEg) {
                Object obj = objA0G2;
                if (objA0G2 == C10950Sf.A00) {
                    Path pathA01 = AbstractC53432Zt.A01(context, c53292Zf, null, sht2.A00, EnumC53342Zk.A0G, EnumC53392Zp.A04, TSS.A01(TVs.A04));
                    C24750yX.A0C(pathA01);
                    C58936TfK c58936TfK = new C58936TfK();
                    c58936TfK.A00 = pathA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C11000Sk.A0n(c11000Sk, c58936TfK);
                    obj = c58936TfK;
                }
                Path path = ((C58936TfK) obj).A00;
                C58936TfK c58936TfK2 = new C58936TfK();
                c58936TfK2.A00 = path;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC57478SoB.A00(interfaceC10960Sg, ucc2, c58936TfK2, c53512a1, c53612aB, str2, f, (iA07 & 14) | ((iA07 >> 3) & 896), 0, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0F);
            }
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60005U3r(sht2, c53512a1, c53292Zf, ucc2, str, i, i2, 0));
        }
    }
}
