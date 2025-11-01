package p000X;

import android.widget.ImageView;

/* loaded from: classes11.dex */
public final class SAA extends AbstractC56627SMd implements U88 {
    public ImageView A00;

    @Override // p000X.U88
    public void Cwl(boolean z) {
        this.A00.setSelected(z);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(734470675);
        super.onAttachedToWindow();
        C2KC.A01(this, C0RG.A01);
        setContentDescription(getContext().getString(2132019988));
        C0DX.A0C(-14553918, iA06);
    }
}
