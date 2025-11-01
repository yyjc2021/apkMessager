package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.editing.emojilayer.EmojiLayer;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.IaB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38796IaB extends AbstractC42001JtZ {
    public Context A00;
    public ImageView A01;
    public C2D2 A02;
    public C4KU A03;
    public C273418w A04;
    public EmojiLayer A05;
    public InterfaceC77103i2 A06;

    @Override // p000X.AbstractC42001JtZ
    public void A0D() {
        C2FW c2fwA00;
        super.A0D();
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C272118f.A01(98439);
        if (C18N.A1X(AbstractC93734aB.A0o(fbUserSessionA02, 0), 72340842837252051L) && (c2fwA00 = ((C82U) C273418w.A0D(this.A04)).A00(this.A00, this.A05.A00, C82T.A02)) != null) {
            this.A01.setImageDrawable(c2fwA00);
            return;
        }
        InterfaceC77103i2 interfaceC77103i2 = this.A06;
        Emoji emoji = this.A05.A00;
        Drawable drawableAbQ = interfaceC77103i2.AbQ(emoji);
        if (this.A02 != null) {
            this.A01.setImageDrawable(null);
            C2D2.A04(this.A02);
            this.A02 = null;
        }
        C2D2 c2d2A03 = this.A03.A03(128, 128);
        this.A02 = c2d2A03;
        Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2A03);
        Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapA0C);
        drawableAbQ.setBounds(0, 0, 128, 128);
        drawableAbQ.draw(canvasA0S);
        ImageView imageView = this.A01;
        imageView.setContentDescription(emoji.A00());
        imageView.setVisibility(0);
        imageView.setImageBitmap(bitmapA0C);
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0G() {
        super.A0G();
        this.A01.setImageDrawable(null);
        C2D2.A04(this.A02);
        this.A02 = null;
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        C24750yX.A0G(obj, 0);
        super.A0J(obj);
        if ((obj instanceof EnumC39832Ivd) && ((EnumC39832Ivd) obj).ordinal() == 4) {
            this.A01.setVisibility(AbstractC36437HSs.A05(this.A05.A0D ? 1 : 0));
        }
    }
}
