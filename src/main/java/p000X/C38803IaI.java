package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.messaging.photos.editing.LocationSmartStickerLayer;
import com.facebook.messaging.photos.editing.SmartStickerLayer;
import com.facebook.resources.p103ui.FbTextView;
import java.util.Locale;

/* renamed from: X.IaI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38803IaI extends AbstractC42001JtZ {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Drawable A06;
    public ImageView A07;
    public LinearLayout A08;
    public LocationSmartStickerLayer A09;
    public FbTextView A0A;
    public Locale A0B;

    private void A00() {
        FbTextView fbTextView;
        Drawable drawable;
        ImageView imageView = this.A07;
        if (imageView == null || (fbTextView = this.A0A) == null || (drawable = this.A06) == null) {
            return;
        }
        imageView.setColorFilter(this.A02);
        fbTextView.setTextColor(this.A05);
        drawable.setColorFilter(-1, PorterDuff.Mode.SRC);
    }

    private void A01() {
        String upperCase = this.A09.A01.toUpperCase(this.A0B);
        FbTextView fbTextView = this.A0A;
        if (fbTextView != null) {
            int iA06 = AbstractC22358AkJ.A06(upperCase.trim());
            float f = this.A00;
            float f2 = this.A01;
            float f3 = (f - f2) / 10.0f;
            while (f > f2 && iA06 * f > this.A03) {
                f -= f3;
            }
            fbTextView.setTextSize(0, f);
            fbTextView.setText(upperCase);
        }
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0D() {
        super.A0D();
        if (!TextUtils.isEmpty(this.A09.A01)) {
            A01();
        }
        A00();
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        ImageView imageView;
        FbTextView fbTextView;
        Drawable drawable;
        super.A0J(obj);
        if (obj instanceof EnumC39740Iu9) {
            int iOrdinal = ((EnumC39740Iu9) obj).ordinal();
            if (iOrdinal == 1) {
                A01();
                this.A08.setVisibility(AbstractC36437HSs.A05(this.A09.A0D ? 1 : 0));
                return;
            }
            if (iOrdinal == 0) {
                Integer num = ((SmartStickerLayer) this.A09).A01;
                if (num == C0RG.A00) {
                    A00();
                    return;
                }
                if (num != C0RG.A01 || (imageView = this.A07) == null || (fbTextView = this.A0A) == null || (drawable = this.A06) == null) {
                    return;
                }
                imageView.setColorFilter(-1);
                fbTextView.setTextColor(-1);
                drawable.setColorFilter(this.A04, PorterDuff.Mode.SRC);
            }
        }
    }
}
