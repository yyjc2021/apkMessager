package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0yw */
/* loaded from: classes.dex */
public final class C24940yw implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f20$t;
    public final Object A00;

    @NeverInline
    public C24940yw(Object obj, int i) {
        this.f20$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strValueOf;
        StringBuilder sbA0k;
        String str;
        switch (this.f20$t) {
            case 0:
                return Boolean.valueOf(C11000Sk.A0u(this.A00, obj));
            case 1:
                return obj == this.A00 ? "(this Collection)" : String.valueOf(obj);
            case 2:
                Object obj2 = this.A00;
                Map.Entry entry = (Map.Entry) obj;
                C24750yX.A0G(entry, 1);
                Object key = entry.getKey();
                String strValueOf2 = key == obj2 ? "(this Map)" : String.valueOf(key);
                Object value = entry.getValue();
                return AbstractC10760Rg.A0b(strValueOf2, value == obj2 ? "(this Map)" : String.valueOf(value), '=');
            case 3:
                AbstractCollection abstractCollection = (AbstractCollection) this.A00;
                C24750yX.A0G(obj, 1);
                abstractCollection.add(obj);
                return C0Es.A00;
            case 4:
                C21190rF c21190rF = (C21190rF) obj;
                C24750yX.A0G(c21190rF, 1);
                Integer num = c21190rF.A00;
                if (num == null) {
                    return "*";
                }
                InterfaceC24730yV interfaceC24730yV = c21190rF.A01;
                C23500vC c23500vC = interfaceC24730yV instanceof C23500vC ? (C23500vC) interfaceC24730yV : null;
                if (c23500vC == null || (strValueOf = C23500vC.A00(c23500vC, true)) == null) {
                    strValueOf = String.valueOf(interfaceC24730yV);
                }
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    return strValueOf;
                }
                if (iIntValue == 1) {
                    sbA0k = AnonymousClass001.A0k();
                    str = "in ";
                } else {
                    if (iIntValue != 2) {
                        throw new C0zg();
                    }
                    sbA0k = AnonymousClass001.A0k();
                    str = "out ";
                }
                sbA0k.append(str);
                return AnonymousClass001.A0e(strValueOf, sbA0k);
            case 5:
                return ((Function0) this.A00).invoke();
            case 6:
                return ((C18510mM) this.A00).A09(AnonymousClass001.A01(obj));
            default:
                CharSequence charSequence = (CharSequence) this.A00;
                C09710Mg c09710Mg = (C09710Mg) obj;
                C24750yX.A0G(c09710Mg, 1);
                return charSequence.subSequence(c09710Mg.A00, c09710Mg.A01 + 1).toString();
        }
    }
}
