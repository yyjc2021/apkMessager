package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import androidx.compose.p002ui.draw.DrawWithContentElement;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TNk {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, float f, float f2, float f3, int i, int i2) {
        interfaceC10960Sg.DCg(-657114995);
        int iA0C = (i2 & 6) == 0 ? AbstractC56225RyY.A0C(interfaceC10960Sg.AEe(i) ? 1 : 0) | i2 : i2;
        if ((i2 & 48) == 0) {
            iA0C |= AbstractC56225RyY.A0D(interfaceC10960Sg.AEd(f) ? 1 : 0);
        }
        if ((i2 & 384) == 0) {
            iA0C |= AbstractC56225RyY.A0I(interfaceC10960Sg, f2);
        }
        if ((i2 & 3072) == 0) {
            iA0C |= AbstractC56225RyY.A05(interfaceC10960Sg.AEd(f3) ? 1 : 0);
        }
        if ((iA0C & 1171) == 1170 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Resources resources = ((Context) TUZ.A04(c11000Sk, AndroidCompositionLocals_androidKt.A01)).getResources();
            boolean zA1P = AnonymousClass001.A1P(iA0C & 14, 4) | interfaceC10960Sg.AEg(resources);
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zA1P || objA0G == C10950Sf.A00) {
                Integer numValueOf = Integer.valueOf(i);
                C24750yX.A0F(resources);
                objA0G = AbstractC10760Rg.A0N(C0RB.A00(resources, numValueOf, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false), '+');
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            String str = (String) objA0G;
            U27 u27 = new U27(5, f3, f2);
            DrawWithContentElement drawWithContentElement = new DrawWithContentElement();
            drawWithContentElement.A00 = u27;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            UCC uccA02 = TUN.A02(drawWithContentElement, f);
            S4M s4m = AbstractC57789SvB.A00;
            UCC uccA00 = AbstractC57347Sln.A00(uccA02, AbstractC58476TIf.A00, TUZ.A02(c11000Sk, s4m).A0F);
            U64 u64 = C58514TKj.A02;
            UCC uccDEr = uccA00.DEr(C24750yX.areEqual(u64, u64) ? TUN.A03 : C24750yX.areEqual(u64, C58514TKj.A03) ? TUN.A04 : AbstractC58639TaC.A00(C0RG.A00, u64, 2));
            TNE tne = TUZ.A03(c11000Sk, AbstractC57791SvD.A00).A01;
            long j = TUZ.A02(c11000Sk, s4m).A0O;
            long jA00 = AbstractC58470THr.A00(f / 3.0f, 4294967296L);
            TNE tne2 = TNE.A03;
            long j2 = C58567TSv.A01;
            long j3 = TVs.A05;
            C58741Tbs c58741Tbs = tne.A02;
            C58741Tbs c58741TbsA01 = TRg.A01(c58741Tbs, j, jA00, j2, j3);
            C58740Tbr c58740Tbr = tne.A00;
            C58740Tbr c58740TbrA00 = AbstractC58554TNy.A00(c58740Tbr, 3, j2);
            if (c58741Tbs != c58741TbsA01 || c58740Tbr != c58740TbrA00) {
                tne = new TNE(c58740TbrA00, c58741TbsA01);
            }
            AbstractC57486SoJ.A00(interfaceC10960Sg, uccDEr, tne, str, null, 0, 0, 1, 196608, 216, false);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U3Y(f, f2, f3, i, i2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cf  */
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, SHU shu, Integer num, float f, float f2, float f3, int i, int i2, int i3, boolean z) {
        ArrayList arrayListA1S;
        U61 u61ARR;
        boolean zA1S = z;
        Integer num2 = num;
        int i4 = i;
        float f4 = f3;
        float f5 = f2;
        float f6 = f;
        UCC ucc2 = ucc;
        int i5 = 0;
        C24750yX.A0G(shu, 0);
        interfaceC10960Sg.DCg(-1533068718);
        int iA03 = (i3 & 1) != 0 ? i2 | 6 : (i2 & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, shu) | i2 : i2;
        int i6 = i3 & 2;
        if (i6 != 0) {
            iA03 |= 48;
        } else if ((i2 & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            iA03 |= 384;
        } else if ((i2 & 384) == 0) {
            iA03 |= AbstractC56225RyY.A0I(interfaceC10960Sg, f6);
        }
        int i8 = i3 & 8;
        if (i8 != 0) {
            iA03 |= 3072;
        } else if ((i2 & 3072) == 0) {
            iA03 |= AbstractC56225RyY.A05(interfaceC10960Sg.AEd(f5) ? 1 : 0);
        }
        int i9 = i3 & 16;
        if (i9 != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i2 & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56225RyY.A0A(interfaceC10960Sg.AEd(f4) ? 1 : 0);
        }
        int i10 = i3 & 32;
        int iA08 = 196608;
        if (i10 != 0) {
            iA03 |= iA08;
        } else if ((i2 & 196608) == 0) {
            iA08 = AbstractC56225RyY.A08(interfaceC10960Sg.AEe(i4) ? 1 : 0);
            iA03 |= iA08;
        }
        int i11 = i3 & 64;
        int iA06 = 1572864;
        if (i11 != 0) {
            iA03 |= iA06;
        } else if ((i2 & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEg(num2) ? 1 : 0);
            iA03 |= iA06;
        }
        if ((12582912 & i2) == 0) {
            if ((i3 & 128) == 0) {
                boolean zAEh = interfaceC10960Sg.AEh(zA1S);
                int i12 = DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE;
                if (!zAEh) {
                    i12 = 4194304;
                }
                iA03 |= i12;
            }
        }
        if ((iA03 & 4793491) != 4793490 || !interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DBz();
            if ((i2 & 1) == 0 || interfaceC10960Sg.AjO()) {
                if (i6 != 0) {
                    ucc2 = UCC.A00;
                }
                if (i7 != 0) {
                    f6 = 16.0f;
                }
                if (i8 != 0) {
                    f5 = 2.0f;
                }
                if (i9 != 0) {
                    f4 = 4.0f;
                }
                if (i10 != 0) {
                    i4 = 3;
                }
                if (i11 != 0) {
                    num2 = null;
                }
                if ((i3 & 128) != 0) {
                    zA1S = AnonymousClass001.A1S(num2);
                    iA03 &= -29360129;
                }
                interfaceC10960Sg.ARK();
                if (i4 > 0) {
                    throw AnonymousClass001.A0P("maxTiles must be greater than 0");
                }
                int i13 = shu.A00;
                if (i13 != 0) {
                    boolean z2 = false;
                    if (zA1S) {
                        if (Math.max(i13, num2 != null ? num2.intValue() : -1) > i4) {
                            z2 = true;
                        }
                    }
                    int iMin = z2 ? Math.min(i4 - 1, i13) : Math.min(i13, i4);
                    int i14 = shu.f3320$t;
                    if (AnonymousClass001.A1P(i14, 1)) {
                        List listA0p = AbstractC12100Xa.A0p((Iterable) shu.A01, iMin);
                        arrayListA1S = AnonymousClass177.A1S(listA0p);
                        Iterator it = listA0p.iterator();
                        while (it.hasNext()) {
                            arrayListA1S.add(C53512a1.A03((UserKey) it.next()));
                        }
                    } else {
                        if (i14 != 0) {
                            throw C18N.A16();
                        }
                        List listA0p2 = AbstractC12100Xa.A0p((Iterable) shu.A01, iMin);
                        arrayListA1S = AnonymousClass177.A1S(listA0p2);
                        Iterator it2 = listA0p2.iterator();
                        while (it2.hasNext()) {
                            arrayListA1S.add(C53512a1.A00((Uri) it2.next()));
                        }
                    }
                    int i15 = iA03 >> 3;
                    InterfaceC60140UAg interfaceC60140UAgA00 = TId.A00(TRh.A00(-f4), interfaceC10960Sg, C58514TKj.A03, 0);
                    C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                    int iA0J = AbstractC56225RyY.A0J(c11000Sk);
                    UE0 ue0A09 = C11000Sk.A09(c11000Sk);
                    UCC uccA01 = TNd.A01(interfaceC10960Sg, ucc2);
                    Function0 function0 = C58513TKi.A00;
                    if (c11000Sk.A06 == null) {
                        AbstractC57372SmC.A00();
                    } else {
                        AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
                        TNb.A01(interfaceC10960Sg, interfaceC60140UAgA00, ue0A09);
                        Function2 function2 = C58513TKi.A01;
                        if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                            AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
                        }
                        TNb.A00(interfaceC10960Sg, uccA01);
                        interfaceC10960Sg.DCf(-1939423670);
                        int i16 = 0;
                        for (Object obj : arrayListA1S) {
                            int i17 = i16 + 1;
                            if (i16 < 0) {
                                AbstractC16250gj.A1L();
                            } else {
                                A02(interfaceC10960Sg, (C53512a1) obj, f6, f4, f5, i16, (i15 & 112) | ((iA03 >> 6) & 896) | (iA03 & 7168));
                                i16 = i17;
                            }
                        }
                        C11000Sk.A0p(c11000Sk, false);
                        if (z2) {
                            interfaceC10960Sg.DCf(7648254);
                            A00(interfaceC10960Sg, f6, f4, f5, Math.max(i13, num2 != null ? num2.intValue() : -1) - iMin, (i15 & 112) | ((iA03 >> 6) & 896) | (iA03 & 7168));
                        } else {
                            interfaceC10960Sg.DCf(7878894);
                        }
                        C11000Sk.A0p(c11000Sk, false);
                        C11000Sk.A0p(c11000Sk, true);
                    }
                    throw C0RU.createAndThrow();
                }
                u61ARR = interfaceC10960Sg.ARR();
                if (u61ARR == null) {
                    return;
                }
            } else {
                interfaceC10960Sg.DB8();
                if ((i3 & 128) != 0) {
                    iA03 &= -29360129;
                }
                interfaceC10960Sg.ARK();
                if (i4 > 0) {
                }
            }
            C58610TZj.A00(u61ARR, new U46(ucc2, shu, num2, f6, f5, f4, i4, i2, i3, i5, zA1S));
        }
        interfaceC10960Sg.DB8();
        u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            i5 = 1;
            C58610TZj.A00(u61ARR, new U46(ucc2, shu, num2, f6, f5, f4, i4, i2, i3, i5, zA1S));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, C53512a1 c53512a1, float f, float f2, float f3, int i, int i2) {
        interfaceC10960Sg.DCg(161075831);
        int iA07 = (i2 & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, c53512a1) | i2 : i2;
        if ((i2 & 48) == 0) {
            iA07 |= AbstractC56225RyY.A0D(interfaceC10960Sg.AEd(f) ? 1 : 0);
        }
        if ((i2 & 384) == 0) {
            iA07 |= AbstractC56225RyY.A0I(interfaceC10960Sg, f2);
        }
        if ((i2 & 3072) == 0) {
            iA07 |= AbstractC56225RyY.A05(interfaceC10960Sg.AEd(f3) ? 1 : 0);
        }
        if ((i2 & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA07 |= AbstractC56225RyY.A0A(interfaceC10960Sg.AEe(i) ? 1 : 0);
        }
        if ((iA07 & 9363) == 9362 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            C58641TaE c58641TaE = UCC.A00;
            if (i > 0) {
                U27 u27 = new U27(5, f3, f2);
                DrawWithContentElement drawWithContentElement = new DrawWithContentElement();
                drawWithContentElement.A00 = u27;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c58641TaE = drawWithContentElement;
            }
            AbstractC57478SoB.A00(interfaceC10960Sg, c58641TaE, null, c53512a1, null, "", f, (iA07 & 14) | 48 | ((iA07 << 6) & 7168), 112, 0L);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59992U3e(c53512a1, f, f2, f3, i, i2));
        }
    }
}
