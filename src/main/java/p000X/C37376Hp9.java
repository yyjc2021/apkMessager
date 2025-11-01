package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.orca.R;

/* renamed from: X.Hp9 */
/* loaded from: classes8.dex */
public final class C37376Hp9 extends AppCompatImageView implements InterfaceC44408KwC {
    public final /* synthetic */ K23 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37376Hp9(Context context, K23 k23) {
        super(context, null, R.attr._name_removed__res_0x7f04003a);
        this.A00 = k23;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        setTooltipText(getContentDescription());
        setOnTouchListener(new C37386HpM(this, this, k23));
    }

    @Override // p000X.InterfaceC44408KwC
    public boolean Bl4() {
        return false;
    }

    @Override // p000X.InterfaceC44408KwC
    public boolean Bl5() {
        return false;
    }

    @Override // android.view.View
    public boolean performClick() {
        if (!super.performClick()) {
            playSoundEffect(0);
            this.A00.A03();
        }
        return true;
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int iA0B = (height + AbstractC36436HSr.A0B(this, getPaddingTop())) / 2;
            background.setHotspotBounds(paddingLeft - iMax, iA0B - iMax, paddingLeft + iMax, iA0B + iMax);
        }
        return frame;
    }
}
