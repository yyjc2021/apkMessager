package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.invoice.creation.p087v2.model.ImageData;
import java.util.ArrayList;

/* renamed from: X.Hrn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37492Hrn extends C4K7 {
    public ArrayList A00;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        String str = ((ImageData) this.A00.get(i)).A02;
        ImageView imageViewA0k = AbstractC36435HSq.A0k(((C37581HtF) c44c).A00, R.id._name_removed__res_0x7f0b0a36);
        if (imageViewA0k != null) {
            imageViewA0k.setImageURI(C0C4.A04(str));
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        View viewA0C = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e029a);
        C37581HtF c37581HtF = new C37581HtF(viewA0C);
        c37581HtF.A00 = viewA0C;
        return c37581HtF;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A00.size();
    }
}
