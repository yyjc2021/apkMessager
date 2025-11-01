package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.4QM */
/* loaded from: classes3.dex */
public final class C4QM extends C1H4 {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public ThreadKey A04;
    public C54022as A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C188018sx(15, c479229a, this), new Object[]{Long.valueOf(this.A02)});
        C49312Fh c49312FhA05 = C49302Fg.A05(c479229a.A06, 0);
        c49312FhA05.A2S(drawable);
        c49312FhA05.A0h(drawable.getIntrinsicWidth());
        c49312FhA05.A0g(20.0f);
        return c49312FhA05.A2N();
    }
}
