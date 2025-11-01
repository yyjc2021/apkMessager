package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.HtV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37596HtV extends C44C {
    public Emoji A00;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0A(Emoji emoji) {
        ImageView imageView;
        Drawable drawableAbQ;
        this.A00 = emoji;
        if (this instanceof IYQ) {
            IYQ iyq = (IYQ) this;
            C24750yX.A0G(emoji, 0);
            imageView = iyq.A00;
            imageView.setContentDescription(emoji.A00());
            C272118f.A01(98439);
            boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(iyq.A01, 0), 72340842837252051L);
            C42528KBa c42528KBa = iyq.A02;
            if (zA1X) {
                C82U c82u = (C82U) C273418w.A0D(c42528KBa.A03);
                Context context = c42528KBa.A01;
                C24750yX.A0C(context);
                drawableAbQ = c82u.A00(context, emoji, C82T.A03);
                if (drawableAbQ == null) {
                    drawableAbQ = AbstractC165627oS.A0y(c42528KBa.A02).Alb(emoji, c42528KBa.A00);
                }
            }
        } else {
            IYP iyp = (IYP) this;
            imageView = iyp.A00;
            drawableAbQ = ((InterfaceC77103i2) iyp.A01.A00.get()).AbQ(emoji);
        }
        imageView.setImageDrawable(drawableAbQ);
        View view = this.A0I;
        view.setId(R.id._name_removed__res_0x7f0b0793);
        view.setContentDescription(emoji.A00());
    }
}
