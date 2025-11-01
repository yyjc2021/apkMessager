package p000X;

import com.facebook.orca.R;
import java.util.Map;

/* renamed from: X.KJz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42752KJz implements InterfaceC44484KxQ {
    public Map A00;

    @Override // p000X.InterfaceC44484KxQ
    public Runnable AH2(C118825ig c118825ig, HYP hyp, String str) {
        C18P.A1I(str, hyp);
        if (c118825ig == null) {
            return null;
        }
        C42885KPh c42885KPh = new C42885KPh(c118825ig, hyp, str);
        ((C36602HaD) c118825ig.A00(R.id._name_removed__res_0x7f0b0242)).A00.add(c42885KPh);
        return new KU5(c42885KPh, c118825ig);
    }

    @Override // p000X.InterfaceC44484KxQ
    public /* bridge */ /* synthetic */ Object At8() {
        return this.A00;
    }
}
