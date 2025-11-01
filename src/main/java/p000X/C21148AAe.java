package p000X;

import android.content.Context;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.AAe, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21148AAe implements InterfaceC22165Agt {
    public final /* synthetic */ C8Km A00;

    public C21148AAe(C8Km c8Km) {
        this.A00 = c8Km;
    }

    @Override // p000X.InterfaceC22165Agt
    public void Bvs() {
        DialogC39082Ift dialogC39082Ift = this.A00.A00;
        if (dialogC39082Ift != null) {
            dialogC39082Ift.dismiss();
        }
    }

    @Override // p000X.InterfaceC22165Agt
    public void CMk(EffectItem effectItem, Integer num) {
        C24750yX.A0G(num, 1);
        C8Km.A01(effectItem, this.A00, num);
    }

    @Override // p000X.InterfaceC22165Agt
    public void CU9(Context context, EffectItem effectItem) {
        C8Km c8Km = this.A00;
        if (((C201129gS) C273418w.A0D(c8Km.A04)).A00(context, effectItem)) {
            ((C91K) C273418w.A0D(c8Km.A07)).A02 = true;
        }
    }
}
