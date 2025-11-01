package p000X;

import android.content.Context;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.AAd */
/* loaded from: classes5.dex */
public final class C21147AAd implements InterfaceC22165Agt {
    public final /* synthetic */ C200659fR A00;

    public C21147AAd(C200659fR c200659fR) {
        this.A00 = c200659fR;
    }

    @Override // p000X.InterfaceC22165Agt
    public void Bvs() {
        DialogC39082Ift dialogC39082Ift = this.A00.A02;
        if (dialogC39082Ift != null) {
            dialogC39082Ift.dismiss();
        }
    }

    @Override // p000X.InterfaceC22165Agt
    public void CMk(EffectItem effectItem, Integer num) {
    }

    @Override // p000X.InterfaceC22165Agt
    public void CU9(Context context, EffectItem effectItem) {
        ((C201129gS) C273418w.A0D(this.A00.A04)).A00(context, effectItem);
    }
}
