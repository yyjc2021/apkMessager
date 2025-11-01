package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.7vq */
/* loaded from: classes5.dex */
public final class C169377vq extends C1H4 {
    public final int A00;
    public final int A01;
    public final InterfaceC22278Aiy A02;
    public final String A03;
    public final List A04;
    public final FbUserSession A05;
    public final C1GB A06;
    public final C44101wk A07;

    public C169377vq(FbUserSession fbUserSession, C1GB c1gb, C44101wk c44101wk, InterfaceC22278Aiy interfaceC22278Aiy, String str, List list, int i, int i2) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c1gb, 3);
        C24750yX.A0G(str, 5);
        C24750yX.A0G(list, 6);
        C24750yX.A0G(interfaceC22278Aiy, 7);
        this.A05 = fbUserSession;
        this.A07 = c44101wk;
        this.A06 = c1gb;
        this.A01 = i;
        this.A03 = str;
        this.A04 = list;
        this.A02 = interfaceC22278Aiy;
        this.A00 = i2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A03;
        int i = this.A01;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C186528qB(this, 24), new Object[]{str, Integer.valueOf(i), this.A04});
        C2JI.A00(c479229a, new C186528qB(drawable, 23), new Object[]{new Object()});
        C2GO c2goA00 = C2GL.A00(this.A07);
        c2goA00.A0Y(1.0f);
        c2goA00.A2P(this.A06);
        if (drawable == null) {
            c2goA00.A15(AbstractC43351vP.A06(i, this.A00));
        } else {
            c2goA00.A1Q(drawable);
        }
        return c2goA00.A2N();
    }
}
