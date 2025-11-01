package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.85J, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85J extends C1H4 {
    public final C168127ti A00;
    public final String A01;
    public final List A02;
    public final FbUserSession A03;
    public final C1GB A04;

    public C85J(FbUserSession fbUserSession, C1GB c1gb, C168127ti c168127ti, String str, List list) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(str, 2);
        C24750yX.A0G(list, 4);
        C24750yX.A0G(c168127ti, 5);
        this.A03 = fbUserSession;
        this.A01 = str;
        this.A02 = list;
        this.A00 = c168127ti;
        this.A04 = c1gb;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C186528qB(this, 27), new Object[]{this.A01, this.A02});
        C2JI.A00(c479229a, new C186528qB(drawable, 26), new Object[]{new Object()});
        C2GO c2goA00 = C2GL.A00(c479229a.A06);
        c2goA00.A2P(this.A04);
        c2goA00.A1R(drawable);
        C2G8 c2g8A01 = AnonymousClass205.A01(((AbstractC88894Cm) c2goA00).A00.A0J());
        c2g8A01.A03 = 1;
        c2g8A01.A06 = null;
        return c2goA00.A2N();
    }
}
