package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class IZF extends AbstractC41979JtA {
    public Context A00;
    public ImageView A01;
    public FbUserSession A02;
    public J8Q A03;

    private void A00(Drawable drawable) {
        if (drawable == null || this.A05.A02.A06.A05 != EnumC131556Ha.A06) {
            return;
        }
        this.A00.getResources();
        drawable.setColorFilter(-16089857, PorterDuff.Mode.SRC_ATOP);
    }

    @Override // p000X.AbstractC41979JtA
    public void A0C() {
        super.A0C();
        J8Q j8q = this.A05;
        EnumC131556Ha enumC131556Ha = j8q.A02.A06.A05;
        if (enumC131556Ha == null || ((enumC131556Ha.drawableResId == -1 && enumC131556Ha.recordDrawableResId == -1) || this.A01 == null)) {
            ImageView imageView = this.A01;
            Preconditions.checkNotNull(imageView);
            imageView.setVisibility(8);
            return;
        }
        Context context = this.A00;
        C24750yX.A0G(context, 0);
        int i = enumC131556Ha.drawableResId;
        if (i != -1 && enumC131556Ha.drawable == null) {
            enumC131556Ha.drawable = context.getDrawable(i);
        }
        Drawable drawable = enumC131556Ha.drawable;
        EnumC131556Ha enumC131556Ha2 = j8q.A02.A06.A05;
        int i2 = enumC131556Ha2.recordDrawableResId;
        if (i2 != -1 && enumC131556Ha2.recordDrawable == null) {
            enumC131556Ha2.recordDrawable = context.getDrawable(i2);
        }
        Drawable drawable2 = enumC131556Ha2.recordDrawable;
        A00(drawable);
        A00(drawable2);
        KDA kda = j8q.A02;
        if (!kda.A0B.A0F) {
            ImageView imageView2 = this.A01;
            Preconditions.checkNotNull(imageView2);
            imageView2.setImageDrawable(drawable);
        } else if (kda.A06.A05 == EnumC131556Ha.A09) {
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawable, drawable2});
            transitionDrawable.setCrossFadeEnabled(true);
            transitionDrawable.startTransition(0);
            ImageView imageView3 = this.A01;
            Preconditions.checkNotNull(imageView3);
            imageView3.setImageDrawable(transitionDrawable);
        } else {
            ImageView imageView4 = this.A01;
            Preconditions.checkNotNull(imageView4);
            imageView4.setImageDrawable(drawable2);
        }
        ImageView imageView5 = this.A01;
        Preconditions.checkNotNull(imageView5);
        imageView5.setVisibility(0);
    }
}
