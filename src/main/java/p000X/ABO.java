package p000X;

import android.view.View;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;

/* loaded from: classes5.dex */
public final class ABO implements InterfaceC22330Ajr {
    public final /* synthetic */ View A00;
    public final /* synthetic */ CallToAction A01;

    public ABO(View view, CallToAction callToAction) {
        this.A01 = callToAction;
        this.A00 = view;
    }

    @Override // p000X.InterfaceC22330Ajr
    public void BsN() {
        C3jX c3jX = this.A01.A07;
        if (c3jX == null || c3jX != C3jX.A0N) {
            return;
        }
        this.A00.setEnabled(false);
    }
}
