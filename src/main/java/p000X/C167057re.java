package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.7re */
/* loaded from: classes5.dex */
public final class C167057re {
    public final Context A00;
    public final InterfaceC90234Iy A01;
    public final C1Ae A02;

    public C167057re(C1Ae c1Ae) {
        this.A02 = c1Ae;
        Context context = (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
        this.A00 = context;
        this.A01 = (InterfaceC90234Iy) C273318u.A05(context, 65552);
    }

    public List A00() {
        C03G c03g = new C03G();
        c03g.element = new ArrayList();
        FbUserSession fbUserSession = C19p.A07;
        ((InterfaceC22346Ak7) AbstractC29061Hl.A05(this.A02.A00.A00, C1BN.A06(this.A01), 66588)).B8q(new C187998sv(c03g, 2));
        return (List) c03g.element;
    }

    public List A01() {
        FbUserSession fbUserSession = C19p.A07;
        return AbstractC12100Xa.A0m(((InterfaceC22346Ak7) AbstractC29061Hl.A05(this.A02.A00.A00, C1BN.A06(this.A01), 66588)).AjH());
    }
}
