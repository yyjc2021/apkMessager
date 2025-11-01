package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JY2 {
    public Bitmap A00;
    public Canvas A01;
    public C2D2 A02;
    public L0G A03;
    public C53472Zx A04;

    public static final void A00(JY2 jy2) {
        ((Drawable) jy2.A04.A0C).draw(jy2.A01);
        L0G l0g = jy2.A03;
        Bitmap bitmap = jy2.A00;
        Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), false);
        JKG jkg = new JKG();
        jkg.A00 = bitmapCopy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        l0g.Czs(jkg);
    }

    public final void A01() {
        this.A03.remove();
        this.A04.A05();
        this.A02.close();
    }

    public final void A02(UserKey userKey) {
        this.A03.D5A(userKey);
        C53472Zx c53472Zx = this.A04;
        C24750yX.A0F(userKey);
        c53472Zx.A0B(C53512a1.A02(userKey));
        c53472Zx.A04();
        A00(this);
        c53472Zx.A0D = new KH7(this, 0);
    }
}
