package p000X;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetElement;
import androidx.compose.p002ui.Alignment;
import androidx.compose.p002ui.ZIndexElement;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.SoD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57480SoD {
    /* JADX WARN: Removed duplicated region for block: B:37:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, AbstractC26053CPw abstractC26053CPw, String str, String str2, InterfaceC60216UDy interfaceC60216UDy, int i) {
        C58641TaE c58641TaE;
        C11000Sk c11000Sk;
        Function0 function0;
        Function2 function2;
        Function2 function22;
        Function2 function23;
        Function2 function24;
        int iA0B;
        Iterator<E> it;
        EnumC56754SUo enumC56754SUo;
        boolean zA0Q = C24750yX.A0Q(0, str, str2);
        int iA0A = AbstractC165627oS.A0A(abstractC26053CPw, interfaceC60216UDy, 2);
        interfaceC10960Sg.DCg(504472027);
        int iA03 = (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, str) | i : i;
        if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, str2);
        }
        if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A09(interfaceC10960Sg, abstractC26053CPw);
        }
        if ((i & 3072) == 0) {
            iA03 |= AbstractC56225RyY.A05(AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC60216UDy, i & 4096) ? 1 : 0);
        }
        if ((iA03 & 1171) != 1170 || !interfaceC10960Sg.BEM()) {
            if (!(abstractC26053CPw instanceof CAX)) {
                interfaceC10960Sg.DCf(1155978324);
                InterfaceC60084U7b interfaceC60084U7b = C58514TKj.A00;
                c58641TaE = UCC.A00;
                InterfaceC60140UAg interfaceC60140UAgA00 = TIb.A00(TRh.A05, interfaceC10960Sg, interfaceC60084U7b, 48);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                long j = c11000Sk.A03;
                int i2 = (int) (j ^ (j >>> 32));
                UE0 ue0A09 = C11000Sk.A09(c11000Sk);
                UCC uccA01 = TNd.A01(interfaceC10960Sg, c58641TaE);
                function0 = C58513TKi.A00;
                if (c11000Sk.A06 != null) {
                    AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
                    function2 = C58513TKi.A02;
                    TNb.A02(interfaceC10960Sg, interfaceC60140UAgA00, function2);
                    function22 = C58513TKi.A04;
                    TNb.A02(interfaceC10960Sg, ue0A09, function22);
                    function23 = C58513TKi.A01;
                    if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, i2)) {
                        AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, i2);
                    }
                    function24 = C58513TKi.A03;
                    TNb.A02(interfaceC10960Sg, uccA01, function24);
                    C58529TLe.A00.A00(interfaceC10960Sg, null, null, 0, 7, false);
                    AbstractC58550TNm.A02(interfaceC10960Sg, null, abstractC26053CPw, (iA03 >> 6) & 14, 2);
                    C11000Sk.A0p(c11000Sk, zA0Q);
                    C11000Sk.A0p(c11000Sk, false);
                    InterfaceC60084U7b interfaceC60084U7b2 = C58514TKj.A00;
                    float f = AbstractC58509TKe.A05;
                    UCC uccA012 = TNZ.A01(c58641TaE, f, 0.0f);
                    FillElement fillElement = TUN.A02;
                    UCC uccDEr = uccA012.DEr(fillElement);
                    InterfaceC60140UAg interfaceC60140UAgA002 = TIb.A00(TRh.A05, interfaceC10960Sg, interfaceC60084U7b2, 48);
                    iA0B = AbstractC56224RyX.A0B(c11000Sk);
                    UE0 ue0A092 = C11000Sk.A09(c11000Sk);
                    UCC uccA013 = TNd.A01(interfaceC10960Sg, uccDEr);
                    AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
                    TNb.A02(interfaceC10960Sg, interfaceC60140UAgA002, function2);
                    TNb.A02(interfaceC10960Sg, ue0A092, function22);
                    if (!c11000Sk.A0W) {
                        AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, iA0B);
                        TNb.A02(interfaceC10960Sg, uccA013, function24);
                        UCC uccA02 = TNZ.A02(c58641TaE, 0.0f, AbstractC58509TKe.A00, 0.0f, 0.0f);
                        S4M s4m = AbstractC57791SvD.A00;
                        TVj.A03(interfaceC10960Sg, uccA02, TUZ.A03(c11000Sk, s4m).A05, str, iA0A, 0, iA03 & 14, 2024, 0L);
                        TVj.A03(interfaceC10960Sg, uccA02, TUZ.A03(c11000Sk, s4m).A00, str2, iA0A, 0, (iA03 >> 3) & 14, 2016, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0T);
                        AbstractC57360Sm0.A00(interfaceC10960Sg, TNZ.A02(c58641TaE, 0.0f, f, 0.0f, 0.0f));
                        Object objA04 = TUZ.A04(c11000Sk, AbstractC58498TJr.A00);
                        interfaceC10960Sg.DCf(1017538760);
                        it = interfaceC60216UDy.iterator();
                        while (it.hasNext()) {
                        }
                        C11000Sk.A0p(c11000Sk, false);
                        AbstractC57360Sm0.A00(interfaceC10960Sg, TNZ.A02(c58641TaE, 0.0f, AbstractC58509TKe.A02, 0.0f, 0.0f));
                        C11000Sk.A0p(c11000Sk, zA0Q);
                    }
                }
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            interfaceC10960Sg.DCf(1155703943);
            Alignment alignment = C58514TKj.A0A;
            c58641TaE = UCC.A00;
            OffsetElement offsetElement = new OffsetElement();
            offsetElement.A00 = 0.0f;
            offsetElement.A01 = -17.0f;
            offsetElement.A02 = zA0Q;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ZIndexElement zIndexElement = new ZIndexElement();
            zIndexElement.A00 = -1.0f;
            UCC uccA0X = AbstractC56225RyY.A0X(offsetElement, zIndexElement);
            InterfaceC60140UAg interfaceC60140UAgA01 = AbstractC58569TUj.A01(alignment, false);
            c11000Sk = (C11000Sk) interfaceC10960Sg;
            long j2 = c11000Sk.A03;
            int i3 = (int) (j2 ^ (j2 >>> 32));
            UE0 ue0A093 = C11000Sk.A09(c11000Sk);
            UCC uccA014 = TNd.A01(interfaceC10960Sg, uccA0X);
            function0 = C58513TKi.A00;
            if (c11000Sk.A06 != null) {
                AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
                function2 = C58513TKi.A02;
                TNb.A02(interfaceC10960Sg, interfaceC60140UAgA01, function2);
                function22 = C58513TKi.A04;
                TNb.A02(interfaceC10960Sg, ue0A093, function22);
                function23 = C58513TKi.A01;
                if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, i3)) {
                    AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, i3);
                }
                function24 = C58513TKi.A03;
                TNb.A02(interfaceC10960Sg, uccA014, function24);
                C58529TLe c58529TLe = C58529TLe.A00;
                UCC uccA022 = TNZ.A02(c58641TaE, 0.0f, AbstractC58509TKe.A02, 0.0f, 0.0f);
                ZIndexElement zIndexElement2 = new ZIndexElement();
                zIndexElement2.A00 = 1.0f;
                c58529TLe.A00(interfaceC10960Sg, AbstractC56225RyY.A0X(uccA022, zIndexElement2), null, 0, 6, false);
                AbstractC58550TNm.A02(interfaceC10960Sg, null, abstractC26053CPw, (iA03 >> 6) & 14, 2);
                C11000Sk.A0p(c11000Sk, zA0Q);
                C11000Sk.A0p(c11000Sk, false);
                InterfaceC60084U7b interfaceC60084U7b22 = C58514TKj.A00;
                float f2 = AbstractC58509TKe.A05;
                UCC uccA0122 = TNZ.A01(c58641TaE, f2, 0.0f);
                FillElement fillElement2 = TUN.A02;
                UCC uccDEr2 = uccA0122.DEr(fillElement2);
                InterfaceC60140UAg interfaceC60140UAgA0022 = TIb.A00(TRh.A05, interfaceC10960Sg, interfaceC60084U7b22, 48);
                iA0B = AbstractC56224RyX.A0B(c11000Sk);
                UE0 ue0A0922 = C11000Sk.A09(c11000Sk);
                UCC uccA0132 = TNd.A01(interfaceC10960Sg, uccDEr2);
                AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
                TNb.A02(interfaceC10960Sg, interfaceC60140UAgA0022, function2);
                TNb.A02(interfaceC10960Sg, ue0A0922, function22);
                if (!c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0B)) {
                    AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function23, iA0B);
                }
                TNb.A02(interfaceC10960Sg, uccA0132, function24);
                UCC uccA023 = TNZ.A02(c58641TaE, 0.0f, AbstractC58509TKe.A00, 0.0f, 0.0f);
                S4M s4m2 = AbstractC57791SvD.A00;
                TVj.A03(interfaceC10960Sg, uccA023, TUZ.A03(c11000Sk, s4m2).A05, str, iA0A, 0, iA03 & 14, 2024, 0L);
                TVj.A03(interfaceC10960Sg, uccA023, TUZ.A03(c11000Sk, s4m2).A00, str2, iA0A, 0, (iA03 >> 3) & 14, 2016, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0T);
                AbstractC57360Sm0.A00(interfaceC10960Sg, TNZ.A02(c58641TaE, 0.0f, f2, 0.0f, 0.0f));
                Object objA042 = TUZ.A04(c11000Sk, AbstractC58498TJr.A00);
                interfaceC10960Sg.DCf(1017538760);
                it = interfaceC60216UDy.iterator();
                while (it.hasNext()) {
                    BR3 br3 = (BR3) it.next();
                    AbstractC57360Sm0.A00(interfaceC10960Sg, TNZ.A02(c58641TaE, 0.0f, AbstractC58509TKe.A02, 0.0f, 0.0f));
                    if (br3 == null) {
                        interfaceC10960Sg.DCf(1474040615);
                        C11000Sk.A0p(c11000Sk, false);
                        throw C18N.A16();
                    }
                    interfaceC10960Sg.DCf(-1549312245);
                    String str3 = br3.A01;
                    int iIntValue = br3.A00.intValue();
                    if (iIntValue == 0) {
                        enumC56754SUo = EnumC56754SUo.A02;
                    } else {
                        if (iIntValue != zA0Q) {
                            throw C18N.A16();
                        }
                        enumC56754SUo = EnumC56754SUo.A0F;
                    }
                    boolean zAEi = interfaceC10960Sg.AEi(br3) | interfaceC10960Sg.AEi(objA042);
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    if (zAEi || objA0G == C10950Sf.A00) {
                        objA0G = new C22532AnB(17, br3, objA042);
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    TNj.A01(interfaceC10960Sg, fillElement2, enumC56754SUo, str3, (Function0) objA0G, 48);
                    C11000Sk.A0p(c11000Sk, false);
                }
                C11000Sk.A0p(c11000Sk, false);
                AbstractC57360Sm0.A00(interfaceC10960Sg, TNZ.A02(c58641TaE, 0.0f, AbstractC58509TKe.A02, 0.0f, 0.0f));
                C11000Sk.A0p(c11000Sk, zA0Q);
            }
            AbstractC57372SmC.A00();
            throw C0RU.createAndThrow();
        }
        interfaceC10960Sg.DB8();
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U3Z(abstractC26053CPw, str, str2, interfaceC60216UDy, i));
        }
    }
}
