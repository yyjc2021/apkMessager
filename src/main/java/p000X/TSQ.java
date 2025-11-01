package p000X;

import android.graphics.RectF;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikInternals;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TSQ {
    public static final ArrayList A00(List list, Function0 function0) {
        int i;
        int i2;
        Function0 function0A00;
        Sg0 sg0;
        if (!AbstractC165627oS.A1a(function0)) {
            return null;
        }
        ArrayList arrayListA0r = C18O.A0r(list);
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            UCI uci = (UCI) list.get(i3);
            Object objB4Q = uci.B4Q();
            C24750yX.A0K(objB4Q, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier");
            TZY tzy = (TZY) ((C58712TbP) objB4Q).A00;
            C58426TEu c58426TEu = tzy.A00;
            TSL tsl = tzy.A01;
            TNS tns = (TNS) c58426TEu.A00.getValue();
            if (tns == null) {
                i = 5;
            } else {
                int iA01 = tns.A03.A01(r1.A02 - 1);
                int i4 = tsl.A01;
                if (i4 < iA01) {
                    TSL tsl2 = new TSL(tsl.A02, tsl.A03, i4, Math.min(tsl.A00, iA01));
                    C58657TaU c58657TaUA06 = tns.A06(tsl2.A01, tsl2.A00);
                    RectF rectF = c58657TaUA06.A01;
                    if (rectF == null) {
                        rectF = new RectF();
                        c58657TaUA06.A01 = rectF;
                    }
                    c58657TaUA06.A00.computeBounds(rectF, true);
                    TN4 tn4A00 = AbstractC57429Sn8.A00(new TNO(rectF.left, rectF.top, rectF.right, rectF.bottom));
                    int i5 = tn4A00.A02 - tn4A00.A01;
                    i2 = tn4A00.A00 - tn4A00.A03;
                    function0A00 = C59819TyB.A00(tn4A00, 24);
                    sg0 = new Sg0();
                    sg0.A01 = i5;
                    sg0.A00 = i2;
                    sg0.A02 = function0A00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    int i6 = sg0.A01;
                    AbstractC22356AkH.A1V(uci.Bju(THp.A01(i6, i6, i2, i2)), sg0.A02, arrayListA0r);
                } else {
                    i = 6;
                }
            }
            function0A00 = new C59815Ty7(i);
            i2 = 0;
            sg0 = new Sg0();
            sg0.A01 = 0;
            sg0.A00 = i2;
            sg0.A02 = function0A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            int i62 = sg0.A01;
            AbstractC22356AkH.A1V(uci.Bju(THp.A01(i62, i62, i2, i2)), sg0.A02, arrayListA0r);
        }
        return arrayListA0r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:326:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x016f  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v8, types: [X.Tb6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r19v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r19v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r19v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [X.TEu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r55v0, types: [X.0Sg] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, final UCC ucc, final U7d u7d, final C59557TsM c59557TsM, final TNE tne, final U6H u6h, Map map, final Function1 function1, final Function1 function12, final int i, final int i2, final int i3, final int i4, final int i5, final int i6, final boolean z, final boolean z2) {
        boolean z3;
        C11000Sk c11000Sk;
        ?? r10;
        ?? r3;
        Function0 function0;
        C03R c03r;
        Object objA0G;
        C58695Tb7 c58695Tb7;
        List listA0r;
        TSL[] tslArr;
        Map mapA0E = map;
        Function1 function13 = null;
        interfaceC10960Sg.DCg(-2118572703);
        int iA03 = (i6 & 1) != 0 ? i4 | 6 : (i4 & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc) | i4 : i4;
        if ((i6 & 2) != 0) {
            iA03 |= 48;
        } else if ((i4 & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, c59557TsM);
        }
        if ((i6 & 4) != 0) {
            iA03 |= 384;
        } else if ((i4 & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A09(interfaceC10960Sg, function1);
        }
        int i7 = i6 & 8;
        int i8 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        if (i7 != 0) {
            iA03 |= 3072;
        } else if ((i4 & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0I(interfaceC10960Sg, z);
        }
        int i9 = i6 & 16;
        int i10 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        if (i9 != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i4 & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56226RyZ.A0B(interfaceC10960Sg, mapA0E);
        }
        int iA0G = 196608;
        if ((i6 & 32) != 0) {
            iA03 |= iA0G;
        } else if ((i4 & 196608) == 0) {
            iA0G = AbstractC56226RyZ.A0G(interfaceC10960Sg, tne);
            iA03 |= iA0G;
        }
        int iA06 = 1572864;
        if ((i6 & 64) != 0) {
            iA03 |= iA06;
        } else if ((i4 & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEe(i) ? 1 : 0);
            iA03 |= iA06;
        }
        int iA0E = 12582912;
        if ((i6 & 128) != 0) {
            iA03 |= iA0E;
        } else if ((12582912 & i4) == 0) {
            iA0E = AbstractC56225RyY.A0E(interfaceC10960Sg.AEh(z2) ? 1 : 0);
            iA03 |= iA0E;
        }
        int iA09 = 100663296;
        if ((i6 & 256) != 0) {
            iA03 |= iA09;
        } else if ((100663296 & i4) == 0) {
            iA09 = AbstractC56225RyY.A09(interfaceC10960Sg.AEe(i2) ? 1 : 0);
            iA03 |= iA09;
        }
        int iA07 = 805306368;
        if ((i6 & 512) != 0) {
            iA03 |= iA07;
        } else if ((805306368 & i4) == 0) {
            iA07 = AbstractC56225RyY.A07(interfaceC10960Sg.AEe(i3) ? 1 : 0);
            iA03 |= iA07;
        }
        int iA072 = (i6 & 1024) != 0 ? i5 | 6 : (i5 & 6) == 0 ? i5 | AbstractC56226RyZ.A07(interfaceC10960Sg, u6h) : i5;
        if ((i6 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            iA072 |= 48;
        } else if ((i5 & 48) == 0) {
            iA072 |= AbstractC56226RyZ.A08(interfaceC10960Sg, null);
        }
        if ((i6 & 4096) != 0) {
            iA072 |= 384;
        } else if ((i5 & 384) == 0) {
            iA072 |= interfaceC10960Sg.AEi(u7d) ? 256 : 128;
        }
        if ((i6 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            iA072 |= 3072;
        } else if ((i5 & 3072) == 0) {
            if (!interfaceC10960Sg.AEi(function12)) {
                i8 = 1024;
            }
            iA072 |= i8;
        }
        if ((i6 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
            iA072 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i5 & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            if (!AbstractC56225RyY.A1Q(interfaceC10960Sg, null, 32768 & i5)) {
                i10 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
            }
            iA072 |= i10;
        }
        if ((306783379 & iA03) == 306783378) {
            z3 = (iA072 & 9363) != 9362;
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA03, z3)) {
            if (i9 != 0) {
                mapA0E = C05A.A0E();
            }
            if (AbstractC57371SmB.A00(c59557TsM)) {
                interfaceC10960Sg.DCf(145661411);
                boolean zA1P = AnonymousClass001.A1P(iA03 & 112, 32);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                Object objA0G2 = C11000Sk.A0G(c11000Sk);
                if (!zA1P) {
                    Object obj = objA0G2;
                    if (objA0G2 == C10950Sf.A00) {
                        C58426TEu c58426TEu = new C58426TEu();
                        c58426TEu.A02 = c59557TsM;
                        c58426TEu.A00 = AbstractC58634Ta7.A03(null);
                        C59556TsL c59556TsL = new C59556TsL(16);
                        C59556TsL.A00(c59556TsL, c59557TsM);
                        List list = c59556TsL.A01;
                        ArrayList arrayListA0r = C18O.A0r(list);
                        int size = list.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            TSL tslA00 = ((C58456TGx) list.get(i11)).A00(Integer.MIN_VALUE);
                            Object obj2 = tslA00.A02;
                            if (obj2 instanceof AbstractC58737Tbo) {
                                C24750yX.A0K(obj2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
                                TFq tFqA00 = ((AbstractC58737Tbo) obj2).A00();
                                if (tFqA00 == null || (tFqA00.A03 == null && tFqA00.A00 == null && tFqA00.A01 == null && tFqA00.A02 == null)) {
                                    tslArr = new TSL[]{tslA00};
                                } else {
                                    C24750yX.A0K(obj2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
                                    C58741Tbs c58741Tbs = tFqA00.A03;
                                    if (c58741Tbs == null) {
                                        long j = TVs.A05;
                                        long j2 = C58567TSv.A01;
                                        c58741Tbs = new C58741Tbs(null, null, null, null, null, null, null, null, null, C58555TNz.A00(j), null, null, j2, j2, j);
                                    }
                                    tslArr = new TSL[]{tslA00, new TSL(c58741Tbs, "", tslA00.A01, tslA00.A00)};
                                }
                            }
                            ArrayList arrayListA1D = AbstractC16250gj.A1D(tslArr);
                            ArrayList arrayListA0r2 = C18O.A0r(arrayListA1D);
                            int size2 = arrayListA1D.size();
                            for (int i12 = 0; i12 < size2; i12++) {
                                TSL tslA0a = AbstractC56225RyY.A0a(arrayListA1D, i12);
                                arrayListA0r2.add(new C58456TGx(tslA0a.A02, tslA0a.A03, tslA0a.A01, tslA0a.A00));
                            }
                            AbstractC11850Vz.A05(arrayListA0r2, arrayListA0r);
                        }
                        list.clear();
                        list.addAll(arrayListA0r);
                        c58426TEu.A03 = c59556TsL.A02();
                        c58426TEu.A01 = new SnapshotStateList();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C11000Sk.A0n(c11000Sk, c58426TEu);
                        obj = c58426TEu;
                    }
                    r10 = 0;
                    C11000Sk.A0p(c11000Sk, false);
                    r3 = (C58426TEu) obj;
                }
            } else {
                interfaceC10960Sg.DCf(145727068);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                r10 = 0;
                C11000Sk.A0p(c11000Sk, false);
                r3 = 0;
            }
            if (AbstractC57371SmB.A00(c59557TsM)) {
                interfaceC10960Sg.DCf(145925283);
                boolean zA1P2 = AnonymousClass001.A1P(iA03 & 112, 32) | interfaceC10960Sg.AEg(r3);
                Object objA0G3 = C11000Sk.A0G(c11000Sk);
                if (zA1P2 || objA0G3 == C10950Sf.A00) {
                    objA0G3 = new C59816Ty8(r3, c59557TsM, 4);
                    C11000Sk.A0n(c11000Sk, objA0G3);
                }
                function0 = (Function0) objA0G3;
                C11000Sk.A0p(c11000Sk, r10);
            } else {
                interfaceC10960Sg.DCf(146022561);
                boolean zA1P3 = AnonymousClass001.A1P(iA03 & 112, 32);
                Object objA0G4 = C11000Sk.A0G(c11000Sk);
                if (zA1P3 || objA0G4 == C10950Sf.A00) {
                    objA0G4 = C59819TyB.A00(c59557TsM, 20);
                    C11000Sk.A0n(c11000Sk, objA0G4);
                }
                function0 = (Function0) objA0G4;
                C11000Sk.A0p(c11000Sk, r10);
            }
            if (!z) {
                c03r = new C03R(null, null);
            } else if (mapA0E == null || mapA0E.isEmpty()) {
                c03r = TIg.A00;
            } else {
                int length = c59557TsM.A00.length();
                int i13 = 0;
                List list2 = c59557TsM.A01;
                if (list2 != null) {
                    listA0r = C18O.A0r(list2);
                    int size3 = list2.size();
                    int i14 = 0;
                    while (true) {
                        int i15 = i14;
                        if (i15 >= size3) {
                            break;
                        }
                        Object obj3 = list2.get(i15);
                        TSL tsl = (TSL) obj3;
                        if ((tsl.A02 instanceof C58738Tbp) && "androidx.compose.foundation.text.inlineContent".equals(tsl.A03) && TSL.A01(tsl, r10, length)) {
                            TSL tsl2 = (TSL) obj3;
                            Object obj4 = tsl2.A02;
                            C24750yX.A0K(obj4, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                            listA0r.add(new TSL(((C58738Tbp) obj4).A00, tsl2.A03, tsl2.A01, tsl2.A00));
                        }
                        i14++;
                    }
                } else {
                    listA0r = C17700kr.A00;
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                int size4 = listA0r.size();
                while (true) {
                    int i16 = i13;
                    if (i16 >= size4) {
                        break;
                    }
                    TSL tslA0a2 = AbstractC56225RyY.A0a(listA0r, i16);
                    Seo seo = (Seo) mapA0E.get(tslA0a2.A02);
                    if (seo != null) {
                        Sl8 sl8 = seo.A00;
                        int i17 = tslA0a2.A01;
                        int i18 = tslA0a2.A00;
                        TSL.A00(sl8, arrayListA0t, i17, i18);
                        TSL.A00(seo.A01, arrayListA0t2, i17, i18);
                    }
                    i13++;
                }
                c03r = C18N.A17(arrayListA0t, arrayListA0t2);
            }
            List list3 = (List) c03r.first;
            List list4 = (List) c03r.second;
            if (z) {
                interfaceC10960Sg.DCf(146338668);
                objA0G = C11000Sk.A0G(c11000Sk);
                Object obj5 = C10950Sf.A00;
                if (objA0G == obj5) {
                    objA0G = AbstractC58634Ta7.A03(null);
                    C11000Sk.A0n(c11000Sk, objA0G);
                }
                C11000Sk.A0p(c11000Sk, r10);
                interfaceC10960Sg.DCf(146519677);
                boolean zAEg = interfaceC10960Sg.AEg(objA0G);
                Object objA0G5 = C11000Sk.A0G(c11000Sk);
                if (zAEg || objA0G5 == obj5) {
                    objA0G5 = C59831TyN.A00(objA0G, 23);
                    C11000Sk.A0n(c11000Sk, objA0G5);
                }
                function13 = (Function1) objA0G5;
                C11000Sk.A0p(c11000Sk, r10);
            } else {
                interfaceC10960Sg.DCf(146426428);
                C11000Sk.A0p(c11000Sk, r10);
                objA0G = null;
                interfaceC10960Sg.DCf(146591100);
                C11000Sk.A0p(c11000Sk, r10);
            }
            int i19 = (iA03 >> 3) & 14;
            TRY.A00(interfaceC10960Sg, c59557TsM, tne, u6h, list3, i19 | ((iA03 >> 12) & 112) | ((iA072 << 6) & 896));
            C59557TsM c59557TsM2 = (C59557TsM) function0.invoke();
            boolean zAEi = interfaceC10960Sg.AEi(r3) | ((iA03 & 896) == 256);
            Object objA0G6 = C11000Sk.A0G(c11000Sk);
            if (zAEi || objA0G6 == C10950Sf.A00) {
                objA0G6 = new C59830TyM((Object) r3, function1, 10);
                C11000Sk.A0n(c11000Sk, objA0G6);
            }
            TextAnnotatedStringElement textAnnotatedStringElement = new TextAnnotatedStringElement();
            textAnnotatedStringElement.A04 = c59557TsM2;
            textAnnotatedStringElement.A05 = tne;
            textAnnotatedStringElement.A06 = u6h;
            textAnnotatedStringElement.A0A = (Function1) objA0G6;
            textAnnotatedStringElement.A02 = i;
            textAnnotatedStringElement.A0B = z2;
            textAnnotatedStringElement.A00 = i2;
            textAnnotatedStringElement.A01 = i3;
            textAnnotatedStringElement.A07 = list3;
            textAnnotatedStringElement.A08 = function13;
            textAnnotatedStringElement.A03 = u7d;
            textAnnotatedStringElement.A09 = function12;
            C$StoreFenceHelper.DUMMY_VOLATILE = r10;
            UCC uccDEr = ucc.DEr(UCC.A00).DEr(textAnnotatedStringElement);
            if (z) {
                interfaceC10960Sg.DCf(147947537);
                boolean zAEi2 = interfaceC10960Sg.AEi(r3);
                Object objA0G7 = C11000Sk.A0G(c11000Sk);
                if (zAEi2 || objA0G7 == C10950Sf.A00) {
                    objA0G7 = C59819TyB.A00(r3, 22);
                    C11000Sk.A0n(c11000Sk, objA0G7);
                }
                Function0 function02 = (Function0) objA0G7;
                boolean zAEg2 = interfaceC10960Sg.AEg(objA0G);
                Object objA0G8 = C11000Sk.A0G(c11000Sk);
                if (zAEg2 || objA0G8 == C10950Sf.A00) {
                    objA0G8 = C59819TyB.A00(objA0G, 23);
                    C11000Sk.A0n(c11000Sk, objA0G8);
                }
                C58695Tb7 c58695Tb72 = new C58695Tb7();
                c58695Tb72.A01 = function02;
                c58695Tb72.A00 = (Function0) objA0G8;
                c58695Tb7 = c58695Tb72;
            } else {
                interfaceC10960Sg.DCf(147770775);
                boolean zAEi3 = interfaceC10960Sg.AEi(r3);
                Object objA0G9 = C11000Sk.A0G(c11000Sk);
                if (zAEi3 || objA0G9 == C10950Sf.A00) {
                    objA0G9 = C59819TyB.A00(r3, 21);
                    C11000Sk.A0n(c11000Sk, objA0G9);
                }
                ?? c58694Tb6 = new C58694Tb6();
                c58694Tb6.A00 = (Function0) objA0G9;
                c58695Tb7 = c58694Tb6;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = r10;
            C11000Sk.A0p(c11000Sk, r10);
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccDEr);
            Function0 function03 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function03);
            TNb.A01(interfaceC10960Sg, c58695Tb7, ue0A09);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA01);
            if (r3 == 0) {
                interfaceC10960Sg.DCf(-433557001);
            } else {
                interfaceC10960Sg.DCf(-291080374);
                r3.A01(interfaceC10960Sg, r10);
            }
            C11000Sk.A0p(c11000Sk, r10);
            if (list4 == null) {
                interfaceC10960Sg.DCf(-433506223);
            } else {
                interfaceC10960Sg.DCf(-433506222);
                TIg.A00(interfaceC10960Sg, c59557TsM, list4, i19);
            }
            C11000Sk.A0p(c11000Sk, r10);
            C11000Sk.A0p(c11000Sk, true);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            final Map map2 = mapA0E;
            C58610TZj.A00(u61ARR, new Function2() { // from class: X.Tz0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    UCC ucc2 = ucc;
                    C59557TsM c59557TsM3 = c59557TsM;
                    Function1 function14 = function1;
                    boolean z4 = z;
                    Map map3 = map2;
                    TNE tne2 = tne;
                    int i20 = i;
                    boolean z5 = z2;
                    int i21 = i2;
                    int i22 = i3;
                    U6H u6h2 = u6h;
                    U7d u7d2 = u7d;
                    Function1 function15 = function12;
                    int i23 = i4;
                    int i24 = i5;
                    TSQ.A01((InterfaceC10960Sg) obj6, ucc2, u7d2, c59557TsM3, tne2, u6h2, map3, function14, function15, i20, i21, i22, AbstractC58458THb.A00(i23), AbstractC58458THb.A01(i24), i6, z4, z5);
                    return C0Es.A00;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, U7d u7d, final C59557TsM c59557TsM, TNE tne, Map map, Function1 function1, int i, int i2, int i3, final int i4, final int i5, final int i6, boolean z) {
        boolean z2;
        UCC ucc2 = ucc;
        TNE tne2 = tne;
        Function1 function12 = function1;
        int i7 = i;
        boolean z3 = z;
        int i8 = i2;
        int i9 = i3;
        Map mapA0E = map;
        U7d u7d2 = u7d;
        interfaceC10960Sg.DCg(-1343466571);
        int iA03 = (i6 & 1) != 0 ? i4 | 6 : (i4 & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, c59557TsM) | i4 : i4;
        int i10 = i6 & 2;
        if (i10 != 0) {
            iA03 |= 48;
        } else if ((i4 & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        int i11 = i6 & 4;
        if (i11 != 0) {
            iA03 |= 384;
        } else if ((i4 & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, tne2);
        }
        int i12 = i6 & 8;
        if (i12 != 0) {
            iA03 |= 3072;
        } else if ((i4 & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0A(interfaceC10960Sg, function12);
        }
        int i13 = i6 & 16;
        if (i13 != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i4 & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56225RyY.A0A(interfaceC10960Sg.AEe(i7) ? 1 : 0);
        }
        int i14 = i6 & 32;
        int iA0J = 196608;
        if (i14 != 0) {
            iA03 |= iA0J;
        } else if ((196608 & i4) == 0) {
            iA0J = AbstractC56226RyZ.A0J(interfaceC10960Sg, z3);
            iA03 |= iA0J;
        }
        int i15 = i6 & 64;
        int iA06 = 1572864;
        if (i15 != 0) {
            iA03 |= iA06;
        } else if ((1572864 & i4) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEe(i8) ? 1 : 0);
            iA03 |= iA06;
        }
        int i16 = i6 & 128;
        int iA0E = 12582912;
        if (i16 != 0) {
            iA03 |= iA0E;
        } else if ((12582912 & i4) == 0) {
            iA0E = AbstractC56225RyY.A0E(interfaceC10960Sg.AEe(i9) ? 1 : 0);
            iA03 |= iA0E;
        }
        int i17 = i6 & 256;
        int iA09 = 100663296;
        if (i17 != 0) {
            iA03 |= iA09;
        } else if ((100663296 & i4) == 0) {
            iA09 = AbstractC56225RyY.A09(interfaceC10960Sg.AEi(mapA0E) ? 1 : 0);
            iA03 |= iA09;
        }
        int i18 = i6 & 512;
        int iA07 = 805306368;
        if (i18 != 0) {
            iA03 |= iA07;
        } else if ((805306368 & i4) == 0) {
            iA07 = AbstractC56225RyY.A07(interfaceC10960Sg.AEi(u7d2) ? 1 : 0);
            iA03 |= iA07;
        }
        int iA0C = (i6 & 1024) != 0 ? i5 | 6 : (i5 & 6) == 0 ? i5 | AbstractC56225RyY.A0C(AbstractC56225RyY.A1Q(interfaceC10960Sg, null, i5 & 8) ? 1 : 0) : i5;
        if ((iA03 & 306783379) == 306783378) {
            z2 = (iA0C & 3) != 2;
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA03, z2)) {
            if (i10 != 0) {
                ucc2 = UCC.A00;
            }
            if (i11 != 0) {
                tne2 = TNE.A03;
            }
            if (i12 != 0) {
                function12 = null;
            }
            if (i13 != 0) {
                i7 = 1;
            }
            if (i14 != 0) {
                z3 = true;
            }
            if (i15 != 0) {
                i8 = Integer.MAX_VALUE;
            }
            if (i16 != 0) {
                i9 = 1;
            }
            if (i17 != 0) {
                mapA0E = C05A.A0E();
            }
            if (i18 != 0) {
                u7d2 = null;
            }
            AbstractC57368Sm8.A00(i9, i8);
            interfaceC10960Sg.AHs(AbstractC57748SuW.A00);
            interfaceC10960Sg.DCf(1588771313);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            C11000Sk.A0p(c11000Sk, false);
            int length = c59557TsM.A00.length();
            List list = c59557TsM.A01;
            boolean z4 = false;
            if (list != null) {
                int size = list.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size) {
                        break;
                    }
                    TSL tslA0a = AbstractC56225RyY.A0a(list, i19);
                    if ((tslA0a.A02 instanceof C58738Tbp) && "androidx.compose.foundation.text.inlineContent".equals(tslA0a.A03) && TSL.A01(tslA0a, 0, length)) {
                        z4 = true;
                        break;
                    }
                    i19++;
                }
            }
            boolean zA00 = AbstractC57371SmB.A00(c59557TsM);
            U6H u6h = (U6H) TUZ.A04(c11000Sk, TRj.A01);
            if (z4 || zA00) {
                interfaceC10960Sg.DCf(1590033974);
                boolean z5 = (iA03 & 14) == 4;
                Object objA0G = C11000Sk.A0G(c11000Sk);
                if (z5 || objA0G == C10950Sf.A00) {
                    objA0G = AbstractC58634Ta7.A03(c59557TsM);
                    C11000Sk.A0n(c11000Sk, objA0G);
                }
                MutableState mutableState = (MutableState) objA0G;
                C59557TsM c59557TsM2 = (C59557TsM) mutableState.getValue();
                boolean zAEg = interfaceC10960Sg.AEg(mutableState);
                Object objA0G2 = C11000Sk.A0G(c11000Sk);
                if (zAEg || objA0G2 == C10950Sf.A00) {
                    objA0G2 = C59831TyN.A00(mutableState, 24);
                    C11000Sk.A0n(c11000Sk, objA0G2);
                }
                int i20 = iA03 >> 3;
                int i21 = iA03 << 6;
                A01(interfaceC10960Sg, ucc2, u7d2, c59557TsM2, tne2, u6h, mapA0E, function12, (Function1) objA0G2, i7, i8, i9, (i20 & 14) | (i20 & 896) | ((iA03 >> 12) & 57344) | ((iA03 << 9) & 458752) | (3670016 & i21) | (29360128 & i21) | (234881024 & i21) | (1879048192 & i21), ((iA03 >> 21) & 896) | ((iA0C << 12) & 57344), 0, z4, z3);
            } else {
                interfaceC10960Sg.DCf(1589018166);
                TRY.A00(interfaceC10960Sg, c59557TsM, tne2, u6h, null, (iA03 & 14) | 3072 | ((iA03 >> 3) & 112));
                TextAnnotatedStringElement textAnnotatedStringElement = new TextAnnotatedStringElement();
                textAnnotatedStringElement.A04 = c59557TsM;
                textAnnotatedStringElement.A05 = tne2;
                textAnnotatedStringElement.A06 = u6h;
                textAnnotatedStringElement.A0A = function12;
                textAnnotatedStringElement.A02 = i7;
                textAnnotatedStringElement.A0B = z3;
                textAnnotatedStringElement.A00 = i8;
                textAnnotatedStringElement.A01 = i9;
                textAnnotatedStringElement.A07 = null;
                textAnnotatedStringElement.A08 = null;
                textAnnotatedStringElement.A03 = u7d2;
                textAnnotatedStringElement.A09 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                UCC uccDEr = ucc2.DEr(UCC.A00).DEr(textAnnotatedStringElement);
                C58701TbD c58701TbD = C58701TbD.A00;
                int iA0J2 = AbstractC56225RyY.A0J(c11000Sk);
                UCC uccA01 = TNd.A01(interfaceC10960Sg, uccDEr);
                UE0 ue0A09 = C11000Sk.A09(c11000Sk);
                Function0 function0 = C58513TKi.A00;
                if (c11000Sk.A06 == null) {
                    AbstractC57372SmC.A00();
                    throw C0RU.createAndThrow();
                }
                AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
                TNb.A01(interfaceC10960Sg, c58701TbD, ue0A09);
                TNb.A00(interfaceC10960Sg, uccA01);
                Function2 function2 = C58513TKi.A01;
                if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J2)) {
                    AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J2);
                }
                C11000Sk.A0p(c11000Sk, true);
            }
            C11000Sk.A0p(c11000Sk, false);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            final UCC ucc3 = ucc2;
            final U7d u7d3 = u7d2;
            final TNE tne3 = tne2;
            final Map map2 = mapA0E;
            final Function1 function13 = function12;
            final int i22 = i7;
            final int i23 = i8;
            final int i24 = i9;
            final boolean z6 = z3;
            C58610TZj.A00(u61ARR, new Function2() { // from class: X.Tyy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C59557TsM c59557TsM3 = c59557TsM;
                    UCC ucc4 = ucc3;
                    TNE tne4 = tne3;
                    Function1 function14 = function13;
                    int i25 = i22;
                    boolean z7 = z6;
                    int i26 = i23;
                    int i27 = i24;
                    Map map3 = map2;
                    U7d u7d4 = u7d3;
                    int i28 = i4;
                    int i29 = i5;
                    TSQ.A02((InterfaceC10960Sg) obj, ucc4, u7d4, c59557TsM3, tne4, map3, function14, i25, i26, i27, AbstractC58458THb.A00(i28), AbstractC58458THb.A01(i29), i6, z7);
                    return C0Es.A00;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x017b A[Catch: RejectedExecutionException -> 0x01cf, TryCatch #0 {RejectedExecutionException -> 0x01cf, blocks: (B:220:0x017b, B:223:0x0184, B:225:0x0198, B:230:0x01a7, B:232:0x01b7, B:235:0x01ca, B:234:0x01bb, B:227:0x019e, B:218:0x0175), top: B:257:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0183  */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, U7d u7d, TNE tne, final String str, Function1 function1, int i, int i2, int i3, final int i4, final int i5, boolean z) {
        UCC uccDEr;
        U7d u7d2 = u7d;
        int i6 = i3;
        int i7 = i2;
        boolean z2 = z;
        int i8 = i;
        Function1 function12 = function1;
        TNE tne2 = tne;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(-1040751001);
        int iA03 = (i5 & 1) != 0 ? i4 | 6 : (i4 & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, str) | i4 : i4;
        int i9 = i5 & 2;
        if (i9 != 0) {
            iA03 |= 48;
        } else if ((i4 & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        int i10 = i5 & 4;
        if (i10 != 0) {
            iA03 |= 384;
        } else if ((i4 & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, tne2);
        }
        int i11 = i5 & 8;
        if (i11 != 0) {
            iA03 |= 3072;
        } else if ((i4 & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0A(interfaceC10960Sg, function12);
        }
        int i12 = i5 & 16;
        if (i12 != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i4 & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56225RyY.A0A(interfaceC10960Sg.AEe(i8) ? 1 : 0);
        }
        int i13 = i5 & 32;
        int iA0J = 196608;
        if (i13 != 0) {
            iA03 |= iA0J;
        } else if ((i4 & 196608) == 0) {
            iA0J = AbstractC56226RyZ.A0J(interfaceC10960Sg, z2);
            iA03 |= iA0J;
        }
        int i14 = i5 & 64;
        int iA06 = 1572864;
        if (i14 != 0) {
            iA03 |= iA06;
        } else if ((i4 & 1572864) == 0) {
            iA06 = AbstractC56225RyY.A06(interfaceC10960Sg.AEe(i7) ? 1 : 0);
            iA03 |= iA06;
        }
        int i15 = i5 & 128;
        int iA0E = 12582912;
        if (i15 != 0) {
            iA03 |= iA0E;
        } else if ((i4 & 12582912) == 0) {
            iA0E = AbstractC56225RyY.A0E(interfaceC10960Sg.AEe(i6) ? 1 : 0);
            iA03 |= iA0E;
        }
        int i16 = i5 & 256;
        int iA09 = 100663296;
        if (i16 != 0) {
            iA03 |= iA09;
        } else if ((100663296 & i4) == 0) {
            iA09 = AbstractC56225RyY.A09(interfaceC10960Sg.AEi(u7d2) ? 1 : 0);
            iA03 |= iA09;
        }
        int iA07 = 805306368;
        if ((i5 & 512) != 0) {
            iA03 |= iA07;
        } else if ((805306368 & i4) == 0) {
            iA07 = AbstractC56225RyY.A07(AbstractC56225RyY.A1Q(interfaceC10960Sg, null, 1073741824 & i4) ? 1 : 0);
            iA03 |= iA07;
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA03, AbstractC93754aD.A1U(306783379 & iA03, 306783378))) {
            if (i9 != 0) {
                ucc2 = UCC.A00;
            }
            if (i10 != 0) {
                tne2 = TNE.A03;
            }
            if (i11 != 0) {
                function12 = null;
            }
            if (i12 != 0) {
                i8 = 1;
            }
            if (i13 != 0) {
                z2 = true;
            }
            if (i14 != 0) {
                i7 = Integer.MAX_VALUE;
            }
            if (i15 != 0) {
                i6 = 1;
            }
            if (i16 != 0) {
                u7d2 = null;
            }
            AbstractC57368Sm8.A00(i6, i7);
            interfaceC10960Sg.AHs(AbstractC57748SuW.A00);
            interfaceC10960Sg.DCf(356926143);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            ?? r11 = 0;
            C11000Sk.A0p(c11000Sk, false);
            S4M s4m = TRj.A01;
            final U6H u6h = (U6H) TUZ.A04(c11000Sk, s4m);
            int i17 = ((iA03 >> 3) & 112) | (iA03 & 14);
            Executor executor = (Executor) TUZ.A04(c11000Sk, TRY.A01);
            if (executor == null || !TRY.A01(str.length())) {
                interfaceC10960Sg.DCf(1255196839);
                C11000Sk.A0p(c11000Sk, false);
            } else {
                interfaceC10960Sg.DCf(1254328095);
                final EnumC56738STv enumC56738STv = (EnumC56738STv) TUZ.A04(c11000Sk, TRj.A05);
                final InterfaceC60178UCi interfaceC60178UCi = (InterfaceC60178UCi) TUZ.A04(c11000Sk, TRj.A00);
                if (((i17 & 112) ^ 48) > 32) {
                    if (!interfaceC10960Sg.AEg(tne2)) {
                        boolean z3 = (i17 & 48) == 32;
                        boolean zA1S = AbstractC56225RyY.A1S(interfaceC10960Sg, u6h, z3 | interfaceC10960Sg.AEe(enumC56738STv.ordinal()) | ((((i17 & 14) ^ 6) > 4 && interfaceC10960Sg.AEg(str)) || (i17 & 6) == 4), interfaceC10960Sg.AEg(interfaceC60178UCi));
                        Object objA0G = C11000Sk.A0G(c11000Sk);
                        if (zA1S || objA0G == C10950Sf.A00) {
                            final TNE tne3 = tne2;
                            objA0G = new Runnable() { // from class: X.TwK
                                public static final String __redex_internal_original_name = "BasicText_androidKt$$ExternalSyntheticLambda2";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    TNE tne4 = tne3;
                                    EnumC56738STv enumC56738STv2 = enumC56738STv;
                                    String str2 = str;
                                    InterfaceC60178UCi interfaceC60178UCi2 = interfaceC60178UCi;
                                    U6H u6h2 = u6h;
                                    C0T6.A01("BackgroundTextMeasurement", 610589340);
                                    try {
                                        S5M s5mA00 = TUt.A00(null, null);
                                        try {
                                            C58531TMa c58531TMa = TWG.A05;
                                            Snapshot snapshotA00 = C58531TMa.A00(c58531TMa, s5mA00);
                                            try {
                                                TNE tneA00 = AbstractC57421Smz.A00(tne4, enumC56738STv2);
                                                C17700kr c17700kr = C17700kr.A00;
                                                new C58745Tbw(tneA00, u6h2, interfaceC60178UCi2, str2, c17700kr, c17700kr).Ay1();
                                                SZ4 sz4A0M = s5mA00.A0M();
                                                if (sz4A0M instanceof S5O) {
                                                    s5mA00.A0A();
                                                    C0T6.A00(-2109268353);
                                                    return;
                                                }
                                                Snapshot snapshot = ((S5N) sz4A0M).A00;
                                                snapshot.A0A();
                                                C56845SYi c56845SYi = new C56845SYi();
                                                c56845SYi.snapshot = snapshot;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                throw c56845SYi;
                                            } finally {
                                                c58531TMa.A02(snapshotA00);
                                            }
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                s5mA00.A0A();
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        C0T6.A00(1908860091);
                                        throw th3;
                                    }
                                }
                            };
                            C11000Sk.A0n(c11000Sk, objA0G);
                        }
                        executor.execute((Runnable) objA0G);
                        r11 = 0;
                        C11000Sk.A0p(c11000Sk, false);
                    }
                }
            }
            if (function12 == null) {
                interfaceC10960Sg.DCf(357887763);
                C11000Sk.A0p(c11000Sk, r11);
                TextStringSimpleElement textStringSimpleElement = new TextStringSimpleElement();
                textStringSimpleElement.A06 = str;
                textStringSimpleElement.A04 = tne2;
                textStringSimpleElement.A05 = u6h;
                textStringSimpleElement.A02 = i8;
                textStringSimpleElement.A07 = z2;
                textStringSimpleElement.A00 = i7;
                textStringSimpleElement.A01 = i6;
                textStringSimpleElement.A03 = u7d2;
                uccDEr = AbstractC56225RyY.A0X(ucc2, textStringSimpleElement);
            } else {
                interfaceC10960Sg.DCf(357244017);
                C59557TsM c59557TsM = new C59557TsM(str, C17700kr.A00);
                U6H u6h2 = (U6H) TUZ.A04(c11000Sk, s4m);
                TextAnnotatedStringElement textAnnotatedStringElement = new TextAnnotatedStringElement();
                textAnnotatedStringElement.A04 = c59557TsM;
                textAnnotatedStringElement.A05 = tne2;
                textAnnotatedStringElement.A06 = u6h2;
                textAnnotatedStringElement.A0A = function12;
                textAnnotatedStringElement.A02 = i8;
                textAnnotatedStringElement.A0B = z2;
                textAnnotatedStringElement.A00 = i7;
                textAnnotatedStringElement.A01 = i6;
                textAnnotatedStringElement.A07 = null;
                textAnnotatedStringElement.A08 = null;
                textAnnotatedStringElement.A03 = u7d2;
                textAnnotatedStringElement.A09 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = r11;
                uccDEr = ucc2.DEr(UCC.A00).DEr(textAnnotatedStringElement);
                C11000Sk.A0p(c11000Sk, r11);
            }
            C58701TbD c58701TbD = C58701TbD.A00;
            int iA0J2 = AbstractC56225RyY.A0J(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccDEr);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            Function0 function0 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
            TNb.A01(interfaceC10960Sg, c58701TbD, ue0A09);
            TNb.A00(interfaceC10960Sg, uccA01);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J2)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J2);
            }
            C11000Sk.A0p(c11000Sk, true);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            final Function1 function13 = function12;
            final int i18 = i8;
            final int i19 = i7;
            final int i20 = i6;
            final boolean z4 = z2;
            final UCC ucc3 = ucc2;
            final U7d u7d3 = u7d2;
            final TNE tne4 = tne2;
            C58610TZj.A00(u61ARR, new Function2() { // from class: X.Tyw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    String str2 = str;
                    UCC ucc4 = ucc3;
                    TNE tne5 = tne4;
                    Function1 function14 = function13;
                    int i21 = i18;
                    boolean z5 = z4;
                    int i22 = i19;
                    int i23 = i20;
                    U7d u7d4 = u7d3;
                    int i24 = i4;
                    TSQ.A03((InterfaceC10960Sg) obj, ucc4, u7d4, tne5, str2, function14, i21, i22, i23, AbstractC58458THb.A00(i24), i5, z5);
                    return C0Es.A00;
                }
            });
        }
    }
}
