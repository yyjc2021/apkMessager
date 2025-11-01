package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.popover.PopoverViewFlipper;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I02 extends C42019Jtv {
    public ImageView A00;
    public LinearLayout A01;
    public View A02;
    public LinearLayout A03;
    public MigColorScheme A04;
    public C43961wV A05;
    public final Context A06;
    public final FbUserSession A07;

    public I02(Context context, FbUserSession fbUserSession, C113465Tw c113465Tw, boolean z) {
        super(context, 0);
        this.A04 = LightColorScheme.A00();
        this.A07 = fbUserSession;
        this.A06 = context;
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A03();
        c113475Ty.A02();
        PopoverViewFlipper popoverViewFlipper = this.A0I;
        AbstractC36438HSt.A19(popoverViewFlipper);
        C42378K5g c42378K5g = new C42378K5g();
        c42378K5g.A00 = c113475Ty;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        popoverViewFlipper.A04 = c42378K5g;
        this.A0I.setBackgroundDrawable(AbstractC22352AkD.A06(0));
        this.A0I.setPadding(0, 0, 0, 0);
        if (super.A00 != 0.0f) {
            super.A00 = 0.0f;
        }
        View viewInflate = LayoutInflater.from(this.A0F).inflate(C01932._name_removed__res_0x7f1e01c9, (ViewGroup) null);
        this.A02 = viewInflate;
        this.A01 = (LinearLayout) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0581);
        this.A03 = (LinearLayout) this.A02.requireViewById(R.id._name_removed__res_0x7f0b078f);
        this.A00 = AbstractC36436HSr.A0Q(this.A02, R.id._name_removed__res_0x7f0b0790);
        C43961wV c43961wVA0a = AbstractC22364AkP.A0a(this.A02, R.id._name_removed__res_0x7f0b0796);
        this.A05 = c43961wVA0a;
        if (z) {
            c43961wVA0a.A04();
        }
        A0B(this.A02);
        ViewOnTouchListenerC42255K0m.A00(this.A02, this, 4);
    }

    public void A0J(Drawable drawable, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener, View.OnTouchListener onTouchListener, String str, int i, boolean z) {
        Drawable drawableA03;
        ImageView imageView = (ImageView) this.A03.getChildAt(i);
        Context context = this.A06;
        int iA02 = AbstractC165627oS.A02(context);
        int iA0A = AbstractC36436HSr.A0A(context.getResources());
        if (z) {
            drawableA03 = AbstractC50172Iv.A05(iA0A, this.A04.BCk());
        } else {
            drawableA03 = AbstractC50172Iv.A03(iA0A, 0, this.A04.BCk());
        }
        imageView.setBackground(drawableA03);
        imageView.setOnClickListener(onClickListener);
        imageView.setImageDrawable(drawable);
        imageView.setPadding(iA02, iA02, iA02, iA02);
        imageView.setContentDescription(str);
        if (onLongClickListener != null) {
            imageView.setOnLongClickListener(onLongClickListener);
        }
        if (onTouchListener != null) {
            imageView.setOnTouchListener(onTouchListener);
        }
    }

    public void A0K(MigColorScheme migColorScheme) {
        TextView textView;
        this.A04 = migColorScheme;
        LinearLayout linearLayout = this.A01;
        Drawable drawable = this.A0F.getDrawable(C01903.emoji_skin_tone_picker_bg_shadowless);
        int iAeB = migColorScheme.AeB();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(iAeB, mode);
        linearLayout.setBackground(drawable);
        ImageView imageView = this.A00;
        Drawable drawable2 = this.A0F.getDrawable(C01892.m4_tooltip_above_nub);
        drawable2.setColorFilter(migColorScheme.AeB(), mode);
        imageView.setBackground(drawable2);
        C43961wV c43961wV = this.A05;
        if (!c43961wV.A05() || (textView = (TextView) c43961wV.A01()) == null) {
            return;
        }
        ECG.A1B(textView, migColorScheme);
    }
}
