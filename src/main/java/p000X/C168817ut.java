package p000X;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.7ut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168817ut {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public FrameLayout A05;
    public LithoView A06;
    public final FbUserSession A07;

    public C168817ut(FbUserSession fbUserSession) {
        this.A07 = fbUserSession;
    }

    public static final LithoView A00(C168817ut c168817ut) {
        FrameLayout frameLayout;
        if (c168817ut.A06 == null && (frameLayout = c168817ut.A05) != null) {
            C41681s6 c41681s6 = new C41681s6(frameLayout.getContext());
            int[] iArr = new int[2];
            frameLayout.getLocationInWindow(iArr);
            c168817ut.A01 = iArr[1];
            LithoView lithoView = new LithoView(c41681s6);
            c168817ut.A06 = lithoView;
            int i = c168817ut.A04;
            frameLayout.addView(lithoView, new ViewGroup.LayoutParams(i, i));
        }
        return c168817ut.A06;
    }

    public static final void A01(LithoView lithoView, C168817ut c168817ut, Integer num) {
        C41681s6 c41681s6 = lithoView.A0A;
        if (c41681s6 != null) {
            C271918d c271918d = new C271918d(C41681s6.A00(c41681s6), 66203);
            FbUserSession fbUserSession = c168817ut.A07;
            MigColorScheme migColorScheme = (MigColorScheme) c271918d.get();
            C18Q.A0W(fbUserSession, num, migColorScheme);
            C9KE c9ke = new C9KE();
            c9ke.A00 = fbUserSession;
            c9ke.A02 = num;
            c9ke.A01 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c9ke);
        }
    }
}
