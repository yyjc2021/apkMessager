package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class IZD extends AbstractC41979JtA {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public KDA A03;
    public InterfaceC44291KuC A04;
    public JY3 A05;
    public boolean A06;

    public static void A00(IZD izd) {
        View viewA04 = izd.A04();
        if (viewA04 != null) {
            viewA04.setFocusable(true);
            AbstractC165607oQ.A1E(viewA04.getContext(), viewA04, izd.A05.A03 ? 2132027202 : 2132027203);
            viewA04.setSelected(izd.A05.A03);
        }
    }
}
