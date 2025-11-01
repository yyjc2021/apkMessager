package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.DefaultLazyKey;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TZF implements InterfaceC60162UBs {
    public TBV A00;
    public TZI A01;
    public LazyListState A02;
    public UBO A03;

    @Override // p000X.UA5
    public void A3T(InterfaceC10960Sg interfaceC10960Sg, final Object obj, final int i, final int i2) {
        interfaceC10960Sg.DCg(-462424778);
        int iA0C = (i2 & 6) == 0 ? AbstractC56225RyY.A0C(interfaceC10960Sg.AEe(i) ? 1 : 0) | i2 : i2;
        if ((i2 & 48) == 0) {
            iA0C |= AbstractC56226RyZ.A08(interfaceC10960Sg, obj);
        }
        if ((i2 & 384) == 0) {
            iA0C |= AbstractC56226RyZ.A0D(interfaceC10960Sg, this);
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA0C, AbstractC93754aD.A1U(iA0C & 147, 146))) {
            AbstractC57365Sm5.A00(this.A02.A0D, interfaceC10960Sg, obj, AbstractC58461THe.A00(interfaceC10960Sg, new C59833TyP(i, 2, this), -824725566), i, ((iA0C >> 3) & 14) | 3072 | ((iA0C << 3) & 112));
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new Function2() { // from class: X.Tyr
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    InterfaceC10960Sg interfaceC10960Sg2 = (InterfaceC10960Sg) obj2;
                    this.A02.A3T(interfaceC10960Sg2, obj, i, AbstractC58458THb.A00(i2));
                    return C0Es.A00;
                }
            });
        }
    }

    @Override // p000X.UA5
    public Object AgP(int i) {
        Sfz sfzA00 = this.A01.A00.A00(i);
        return ((TZK) ((InterfaceC60057U5r) sfzA00.A02)).A01.invoke(Integer.valueOf(i - sfzA00.A01));
    }

    @Override // p000X.UA5
    public Object Av0(int i) {
        Object objInvoke;
        TZL tzl = (TZL) this.A03;
        Object[] objArr = tzl.A02;
        int i2 = i - tzl.A00;
        if (i2 < 0 || i2 >= objArr.length || (objInvoke = objArr[i2]) == null) {
            Sfz sfzA00 = this.A01.A00.A00(i);
            int i3 = i - sfzA00.A01;
            Function1 function1 = ((TZK) ((InterfaceC60057U5r) sfzA00.A02)).A00;
            if (function1 == null || (objInvoke = function1.invoke(Integer.valueOf(i3))) == null) {
                DefaultLazyKey defaultLazyKey = new DefaultLazyKey();
                defaultLazyKey.A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return defaultLazyKey;
            }
        }
        return objInvoke;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TZF) {
            return C24750yX.areEqual(this.A01, ((TZF) obj).A01);
        }
        return false;
    }

    public int hashCode() {
        return this.A01.hashCode();
    }
}
