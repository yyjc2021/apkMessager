package p000X;

import android.view.View;
import androidx.lifecycle.LiveData;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.HGr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36153HGr implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f2070$t;
    public final Object A00;

    @NeverInline
    public C36153HGr(Object obj, int i) {
        this.f2070$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C51137Okl c51137Okl;
        int i;
        List list;
        switch (this.f2070$t) {
            case 0:
                ((LiveData) this.A00).setValue(obj);
                return C0Es.A00;
            case 1:
                Function1 function1 = (Function1) this.A00;
                C44871L9k c44871L9k = (C44871L9k) obj;
                Object obj2 = c44871L9k != null ? c44871L9k.A00.get(0) : null;
                C24750yX.A0K(obj2, C18M.A00(1));
                function1.invoke(obj2);
                return C0Es.A00;
            case 2:
            case 3:
            default:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 4:
                String str = (String) obj;
                FhG fhG = ((EGJ) this.A00).A0c;
                if (fhG == null) {
                    return null;
                }
                fhG.A09(C5QV.A0x, str);
                return null;
            case 5:
                FQX fqx = (FQX) obj;
                C24750yX.A0G(fqx, 0);
                C30316EHw c30316EHw = ((C30313EHt) this.A00).A0C.A00.A01;
                if (c30316EHw != null) {
                    c30316EHw.A02(fqx, C0RG.A01);
                }
                return C0Es.A00;
            case 6:
                List list2 = (List) obj;
                C24750yX.A0G(list2, 0);
                C30316EHw c30316EHw2 = ((C30313EHt) this.A00).A01;
                if (c30316EHw2 != null) {
                    c30316EHw2.A03(list2);
                }
                return C0Es.A00;
            case 7:
                C4b5 c4b5 = (C4b5) obj;
                View.OnClickListener onClickListener = ((C34229GDq) this.A00).A01;
                if (onClickListener == null) {
                    return null;
                }
                onClickListener.onClick(c4b5.A00);
                return null;
            case 8:
                C30605EVv c30605EVv = (C30605EVv) this.A00;
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    str2 = null;
                }
                c30605EVv.A09 = str2;
                C30605EVv.A03(c30605EVv);
                return null;
            case 9:
                PolymorphicSerializer polymorphicSerializer = (PolymorphicSerializer) this.A00;
                c51137Okl = (C51137Okl) obj;
                C24750yX.A0G(c51137Okl, 1);
                SerialDescriptor serialDescriptor = C5IV.A00;
                i = 0;
                C17700kr c17700kr = C17700kr.A00;
                c51137Okl.A00("type", c17700kr, serialDescriptor);
                c51137Okl.A00("value", c17700kr, AbstractC51136Okk.A01(AbstractC10760Rg.A0a("kotlinx.serialization.Polymorphic<", AbstractC069208n.A01(((C08O) polymorphicSerializer.A01).A00), '>'), new C51134Oki(31), C5J0.A00));
                list = polymorphicSerializer.A00;
                break;
            case 10:
                C36259HLk c36259HLk = (C36259HLk) this.A00;
                c51137Okl = (C51137Okl) obj;
                C24750yX.A0G(c51137Okl, 1);
                SerialDescriptor serialDescriptor2 = C5IV.A00;
                i = 0;
                C17700kr c17700kr2 = C17700kr.A00;
                c51137Okl.A00("type", c17700kr2, serialDescriptor2);
                c51137Okl.A00("value", c17700kr2, AbstractC51136Okk.A01(AbstractC10760Rg.A0a("kotlinx.serialization.Sealed<", AbstractC069208n.A01(((C08O) c36259HLk.A03).A00), '>'), new C36153HGr(c36259HLk, 11), C5J0.A00));
                list = c36259HLk.A00;
                break;
            case 11:
                C36259HLk c36259HLk2 = (C36259HLk) this.A00;
                C51137Okl c51137Okl2 = (C51137Okl) obj;
                C24750yX.A0G(c51137Okl2, 1);
                Iterator itA12 = AnonymousClass001.A12(c36259HLk2.A01);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    c51137Okl2.A00((String) entryA13.getKey(), C17700kr.A00, ((C47R) entryA13.getValue()).getDescriptor());
                }
                return C0Es.A00;
        }
        C24750yX.A0G(list, i);
        c51137Okl.A00 = list;
        return C0Es.A00;
    }
}
