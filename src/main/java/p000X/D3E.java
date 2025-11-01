package p000X;

import android.view.View;
import com.facebook.messaging.montage.model.art.EffectItem;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D3E {
    public View A00;
    public AbstractC1919993c A01;
    public C118825ig A02;
    public String A03;

    public D3E() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final void A00(D3E d3e) {
        View view = d3e.A00;
        if (view != null) {
            EffectItem effectItem = ((C8HU) AbstractC29061Hl.A06(AbstractC165637oT.A0G(d3e.A02.A00), 66018)).A05;
            view.setVisibility(AbstractC165627oS.A01(C24750yX.areEqual(effectItem != null ? AbstractC165617oR.A0r(effectItem.A01()) : null, d3e.A03) ? 1 : 0));
        }
    }
}
