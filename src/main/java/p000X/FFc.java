package p000X;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.widget.tile.MontageTileView;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.widget.CustomLinearLayout;

/* loaded from: classes7.dex */
public final class FFc extends CustomLinearLayout {
    public ViewGroup A00;
    public ImageView A01;
    public TextView A02;
    public TextView A03;
    public TextView A04;
    public C1CI A05;
    public C78543ks A06;
    public EP4 A07;
    public MontageBucketPreview A08;
    public MontageTileView A09;
    public AbstractC89004Da A0A;
    public C46M A0B;

    public static final void A00(FFc fFc) {
        TextView textView = fFc.A03;
        MontageBucketPreview montageBucketPreview = fFc.A08;
        textView.setCompoundDrawablesWithIntrinsicBounds((montageBucketPreview == null || !fFc.A0B.BcN(montageBucketPreview.A06)) ? null : fFc.getContext().getDrawable(C01892.orca_active_now), (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1730704335);
        super.onAttachedToWindow();
        MontageBucketPreview montageBucketPreview = this.A08;
        if (montageBucketPreview != null) {
            this.A0B.A6w(this.A0A, montageBucketPreview.A06);
        }
        C0DX.A0C(1350000754, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1701726341);
        super.onDetachedFromWindow();
        MontageBucketPreview montageBucketPreview = this.A08;
        if (montageBucketPreview != null) {
            this.A0B.CpB(this.A0A, montageBucketPreview.A06);
        }
        C0DX.A0C(-1384451803, iA06);
    }
}
