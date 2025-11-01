package p000X;

import android.view.View;
import com.facebook.messaging.photos.editing.ColorAdjustmentControlsLayout;

/* renamed from: X.JzX */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42214JzX implements View.OnClickListener {
    public final /* synthetic */ ColorAdjustmentControlsLayout A00;

    public ViewOnClickListenerC42214JzX(ColorAdjustmentControlsLayout colorAdjustmentControlsLayout) {
        this.A00 = colorAdjustmentControlsLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(1620304051);
        JWC jwc = this.A00.A03;
        if (jwc != null) {
            jwc.A01.A0U();
        }
        C0DX.A0B(1712751872, iA05);
    }
}
