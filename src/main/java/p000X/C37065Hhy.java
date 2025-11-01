package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;

/* renamed from: X.Hhy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37065Hhy extends Drawable {
    public int A00;
    public Paint A01;
    public FbUserSession A02;
    public C40150J2o A03;
    public AbstractC90794Lp A04;
    public boolean A05;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iA03;
        int iA032;
        AbstractC90794Lp abstractC90794Lp = this.A04;
        if (abstractC90794Lp.A0U()) {
            Rect bounds = getBounds();
            Paint paint = this.A01;
            AbstractC36435HSq.A1R(paint);
            boolean z = this.A05;
            AbstractC36439HSu.A13(canvas, paint, bounds, z ? this.A00 : (AbstractC93734aB.A0t(((C41801sJ) abstractC90794Lp).A0B).A06("video_screencap") && this.A03.A00.equals(EnumC36520HWx.VIDEO)) ? Color.argb(StringTreeSet.OFFSET_BASE_ENCODING, 0, 0, 0) : this.A03.A00.equals(EnumC36520HWx.MESSENGER_DAY) ? Color.argb(0, 255, 255, 255) : AbstractC22353AkE.A03(abstractC90794Lp.A0B(), EnumC41571rt.A0K));
            float f = (bounds.left + bounds.right) / 2.0f;
            float f2 = (bounds.top + bounds.bottom) / 2.0f;
            paint.setColor(Color.argb(255, 0, 0, 0));
            C40150J2o c40150J2o = this.A03;
            C1BN.A0B();
            J43 j43 = (J43) ((C41801sJ) abstractC90794Lp).A0G.get();
            boolean zEquals = c40150J2o.A00.equals(EnumC36520HWx.LINK);
            int i = C01903.fb_ic_photo_16;
            boolean z2 = false;
            if (zEquals) {
                i = C01903.fb_ic_leave_24;
                z2 = true;
            }
            View viewInflate = j43.A01.inflate(C01932._name_removed__res_0x7f1e01a3, (ViewGroup) null, false);
            View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b12ae);
            C45801zo c45801zo = j43.A02;
            Resources resources = j43.A00;
            Drawable drawableA01 = c45801zo.A01(i, -1979711488);
            Preconditions.checkNotNull(viewFindViewById);
            TextView textView = (TextView) viewFindViewById;
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawableA01, (Drawable) null, (Drawable) null);
            if (z2) {
                iA03 = C0CS.A03(j43.A00, 208.0f);
                iA032 = C0CS.A03(j43.A00, 82.0f);
            } else {
                Preconditions.checkNotNull(viewFindViewById);
                textView.setText("");
                iA03 = C0CS.A03(resources, 50.0f);
                iA032 = C0CS.A03(resources, 50.0f);
            }
            viewInflate.measure(iA03, iA032);
            viewInflate.layout(0, 0, iA03, iA032);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iA03, iA032, Bitmap.Config.ARGB_8888);
            viewInflate.draw(AbstractC36435HSq.A0S(bitmapCreateBitmap));
            if (z) {
                if (bitmapCreateBitmap == null) {
                    return;
                }
            } else {
                if (bitmapCreateBitmap == null) {
                    return;
                }
                if (!bitmapCreateBitmap.isRecycled() || !C18N.A1X(C1CO.A08(), 36310632780727241L)) {
                    canvas.drawBitmap(bitmapCreateBitmap, f - (bitmapCreateBitmap.getWidth() / 2.0f), f2 - (bitmapCreateBitmap.getHeight() / (c40150J2o.A00.equals(EnumC36520HWx.MESSENGER_DAY) ? 1.5f : 2.0f)), paint);
                }
            }
            bitmapCreateBitmap.recycle();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
