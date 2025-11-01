package p000X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.resources.p103ui.FbProgressBar;
import com.facebook.resources.p103ui.FbTextView;
import redex.C$StoreFenceHelper;

/* renamed from: X.AwU */
/* loaded from: classes6.dex */
public final class C23064AwU extends NestedScrollView {
    public View A00;
    public FrameLayout A01;
    public C22862Asu A02;
    public FbUserSession A03;
    public C273418w A04;
    public LithoView A05;
    public C120855mo A06;
    public C26945Cm9 A07;
    public C27459CvT A08;
    public FbProgressBar A09;
    public FbTextView A0A;
    public C41803Jns A0B;
    public D5S A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public static final void A00(C23064AwU c23064AwU) {
        C273418w.A0G(c23064AwU.A04);
        String str = "fbUserSession";
        if (c23064AwU.A03 != null) {
            boolean zA1X = C18N.A1X(C1CO.A08(), 36326528446913678L);
            LithoView lithoView = c23064AwU.A05;
            FbUserSession fbUserSession = c23064AwU.A03;
            if (fbUserSession != null) {
                D5S d5s = c23064AwU.A0C;
                C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(c23064AwU, 92);
                C29093Dn2 c29093Dn2 = new C29093Dn2(c23064AwU);
                C41803Jns c41803Jns = c23064AwU.A0B;
                if (c41803Jns != null) {
                    C29369DrW c29369DrW = C29369DrW.A00;
                    C24750yX.A0G(c29369DrW, 2);
                    E49 e49 = new E49(27, null, c29369DrW, c41803Jns, fbUserSession);
                    C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(c23064AwU, 93);
                    C120855mo c120855mo = c23064AwU.A06;
                    C22862Asu c22862Asu = c23064AwU.A02;
                    C41803Jns c41803Jns2 = c23064AwU.A0B;
                    if (c41803Jns2 != null) {
                        boolean z = c23064AwU.A0F;
                        AbstractC22361AkM.A0z(2, d5s, c120855mo, c22862Asu);
                        C24814Blr c24814Blr = new C24814Blr();
                        c24814Blr.A01 = fbUserSession;
                        c24814Blr.A04 = d5s;
                        c24814Blr.A05 = c22615AoZA0w;
                        c24814Blr.A08 = c29093Dn2;
                        c24814Blr.A07 = e49;
                        c24814Blr.A06 = c22615AoZA0w2;
                        c24814Blr.A02 = c120855mo;
                        c24814Blr.A00 = c22862Asu;
                        c24814Blr.A03 = c41803Jns2;
                        c24814Blr.A0A = z;
                        c24814Blr.A09 = zA1X;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A11(c24814Blr);
                        return;
                    }
                }
                str = "metaAIIntentsLogger";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int iA06 = C0DX.A06(-1657318436);
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 <= 0) {
            i5 = -1548994974;
        } else {
            post(new RunnableC28742Dg3(this, i2));
            i5 = -1933056633;
        }
        C0DX.A0C(i5, iA06);
    }
}
