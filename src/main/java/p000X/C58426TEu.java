package p000X;

import androidx.compose.foundation.CombinedClickableElement;
import androidx.compose.foundation.HoverableElement;
import androidx.compose.p002ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TEu */
/* loaded from: classes11.dex */
public final class C58426TEu {
    public MutableState A00;
    public SnapshotStateList A01;
    public C59557TsM A02;
    public C59557TsM A03;

    public static final void A00(C58426TEu c58426TEu, InterfaceC10960Sg interfaceC10960Sg, Function1 function1, Object[] objArr, int i) {
        interfaceC10960Sg.DCg(-2083052099);
        int iA08 = (i & 48) == 0 ? AbstractC56226RyZ.A08(interfaceC10960Sg, function1) | i : i;
        if ((i & 384) == 0) {
            iA08 |= AbstractC56226RyZ.A09(interfaceC10960Sg, c58426TEu);
        }
        int length = objArr.length;
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        C11000Sk.A0o(c11000Sk, Integer.valueOf(length), null, -358305778, 0);
        int i2 = iA08 | (interfaceC10960Sg.AEe(length) ? 4 : 0);
        for (Object obj : objArr) {
            int i3 = 0;
            if (interfaceC10960Sg.AEi(obj)) {
                i3 = 4;
            }
            i2 |= i3;
        }
        C11000Sk.A0p(c11000Sk, false);
        if ((i2 & 14) == 0) {
            i2 |= 2;
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, i2, AbstractC93754aD.A1U(i2 & 147, 146))) {
            ArrayList arrayListA0u = AnonymousClass001.A0u(2);
            arrayListA0u.add(function1);
            C0MG.A00(objArr, arrayListA0u);
            Object[] array = arrayListA0u.toArray(new Object[arrayListA0u.size()]);
            boolean zAEi = interfaceC10960Sg.AEi(c58426TEu) | ((i2 & 112) == 32);
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zAEi || objA0G == C10950Sf.A00) {
                objA0G = new C59830TyM(c58426TEu, function1, 13);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            TUE.A03(interfaceC10960Sg, (Function1) objA0G, array);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59836TyS(i, 1, c58426TEu, objArr, function1));
        }
    }

    public final void A01(InterfaceC10960Sg interfaceC10960Sg, int i) {
        interfaceC10960Sg.DCg(1154651354);
        int iA07 = (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, this) | i : i;
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA07, AbstractC93754aD.A1U(iA07 & 3, 2))) {
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA04 = TUZ.A04(c11000Sk, TRj.A08);
            C59557TsM c59557TsM = this.A03;
            List listA01 = c59557TsM.A01(c59557TsM.length());
            int size = listA01.size();
            for (int i2 = 0; i2 < size; i2++) {
                TSL tslA0a = AbstractC56225RyY.A0a(listA01, i2);
                if (tslA0a.A01 != tslA0a.A00) {
                    interfaceC10960Sg.DCf(725478935);
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    Object obj = C10950Sf.A00;
                    if (objA0G == obj) {
                        objA0G = new C58601TYz();
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    InterfaceC60160UBq interfaceC60160UBq = (InterfaceC60160UBq) objA0G;
                    UCC uccA00 = AbstractC57395SmZ.A00(UCC.A00, new C59830TyM(this, tslA0a, 12));
                    Object objA0G2 = C11000Sk.A0G(c11000Sk);
                    if (objA0G2 == obj) {
                        objA0G2 = new C59820TyC(35);
                        C11000Sk.A0n(c11000Sk, objA0G2);
                    }
                    UCC uccA002 = AbstractC58484TIv.A00(uccA00, (Function1) objA0G2, false);
                    TZY tzy = new TZY(this, tslA0a);
                    C58712TbP c58712TbP = new C58712TbP();
                    c58712TbP.A00 = tzy;
                    UCC uccA0X = AbstractC56225RyY.A0X(uccA002, c58712TbP);
                    HoverableElement hoverableElement = new HoverableElement();
                    hoverableElement.A00 = interfaceC60160UBq;
                    UCC uccA0X2 = AbstractC56225RyY.A0X(uccA0X, hoverableElement);
                    InterfaceC56034Rui interfaceC56034Rui = QVR.A01;
                    PointerHoverIconModifierElement pointerHoverIconModifierElement = new PointerHoverIconModifierElement();
                    pointerHoverIconModifierElement.A00 = interfaceC56034Rui;
                    UCC uccA0X3 = AbstractC56225RyY.A0X(uccA0X2, pointerHoverIconModifierElement);
                    boolean zA1S = AbstractC56225RyY.A1S(interfaceC10960Sg, objA04, interfaceC10960Sg.AEi(this), interfaceC10960Sg.AEg(tslA0a));
                    Object objA0G3 = C11000Sk.A0G(c11000Sk);
                    if (zA1S || objA0G3 == obj) {
                        objA0G3 = new C59817Ty9(3, objA04, this, tslA0a);
                        C11000Sk.A0n(c11000Sk, objA0G3);
                    }
                    AbstractC58569TUj.A03(interfaceC10960Sg, uccA0X3.DEr(new CombinedClickableElement(null, interfaceC60160UBq, null, (Function0) objA0G3, null, false, true)), 0);
                    TFq tFqA00 = ((AbstractC58737Tbo) tslA0a.A02).A00();
                    if (tFqA00 == null || (tFqA00.A03 == null && tFqA00.A00 == null && tFqA00.A01 == null && tFqA00.A02 == null)) {
                        interfaceC10960Sg.DCf(728331710);
                    } else {
                        interfaceC10960Sg.DCf(726303039);
                        Object objA0G4 = C11000Sk.A0G(c11000Sk);
                        Object obj2 = objA0G4;
                        if (objA0G4 == obj) {
                            Sep sep = new Sep();
                            sep.A00 = interfaceC60160UBq;
                            sep.A01 = new ParcelableSnapshotMutableIntState(0);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C11000Sk.A0n(c11000Sk, sep);
                            obj2 = sep;
                        }
                        Sep sep2 = (Sep) obj2;
                        C0Es c0Es = C0Es.A00;
                        Object objA0G5 = C11000Sk.A0G(c11000Sk);
                        if (objA0G5 == obj) {
                            objA0G5 = new C44832L7p(sep2, null, 20);
                            C11000Sk.A0n(c11000Sk, objA0G5);
                        }
                        TUE.A02(interfaceC10960Sg, c0Es, (Function2) objA0G5);
                        Boolean boolValueOf = Boolean.valueOf(AnonymousClass001.A1N(sep2.A01.Atu() & 2));
                        Boolean boolValueOf2 = Boolean.valueOf(AnonymousClass001.A1N(sep2.A01.Atu() & 1));
                        Boolean boolValueOf3 = Boolean.valueOf(AnonymousClass001.A1N(sep2.A01.Atu() & 4));
                        TFq tFqA002 = ((AbstractC58737Tbo) tslA0a.A02).A00();
                        C58741Tbs c58741Tbs = tFqA002 != null ? tFqA002.A03 : null;
                        TFq tFqA003 = ((AbstractC58737Tbo) tslA0a.A02).A00();
                        C58741Tbs c58741Tbs2 = tFqA003 != null ? tFqA003.A00 : null;
                        TFq tFqA004 = ((AbstractC58737Tbo) tslA0a.A02).A00();
                        C58741Tbs c58741Tbs3 = tFqA004 != null ? tFqA004.A01 : null;
                        TFq tFqA005 = ((AbstractC58737Tbo) tslA0a.A02).A00();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, c58741Tbs, c58741Tbs2, c58741Tbs3, tFqA005 != null ? tFqA005.A02 : null};
                        boolean zAEi = interfaceC10960Sg.AEi(this) | interfaceC10960Sg.AEg(tslA0a);
                        Object objA0G6 = C11000Sk.A0G(c11000Sk);
                        if (zAEi || objA0G6 == obj) {
                            objA0G6 = new C59824TyG(1, sep2, tslA0a, this);
                            C11000Sk.A0n(c11000Sk, objA0G6);
                        }
                        A00(this, interfaceC10960Sg, (Function1) objA0G6, objArr, (iA07 << 6) & 896);
                    }
                    C11000Sk.A0p(c11000Sk, false);
                } else {
                    interfaceC10960Sg.DCf(728345598);
                }
                C11000Sk.A0p(c11000Sk, false);
            }
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59833TyP(i, 4, this));
        }
    }
}
