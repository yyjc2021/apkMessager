package p000X;

import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.p070ui.name.ThreadNameView;
import com.facebook.user.model.UserKey;
import com.facebook.widget.CustomFrameLayout;

/* loaded from: classes7.dex */
public final class FFS extends CustomFrameLayout {
    public TextView A00;
    public C35261ff A01;
    public FbUserSession A02;
    public C1CI A03;
    public ThreadNameView A04;
    public HO6 A05;
    public C136096Zp A06;
    public G1E A07;
    public C56K A08;
    public C48332Ba A09;
    public UserKey A0A;
    public boolean A0B;
    public boolean A0C;

    public static final void A00(FbUserSession fbUserSession, FFS ffs) {
        C136096Zp c136096Zp = ffs.A06;
        C24750yX.A0F(c136096Zp);
        if (c136096Zp.A00 == null || ffs.A0B) {
            ffs.A02(false);
        } else {
            ffs.A02(true);
            C136096Zp c136096Zp2 = ffs.A06;
            C24750yX.A0F(c136096Zp2);
            ffs.A08 = c136096Zp2.A02;
            if (ffs.A00 != null) {
                A01(fbUserSession, ffs);
            }
        }
        if (ffs.A00 != null) {
            A01(fbUserSession, ffs);
        }
    }

    public static final void A01(FbUserSession fbUserSession, FFS ffs) {
        C1CI c1ci = ffs.A03;
        if (c1ci == null) {
            C24750yX.A0O("androidThreadUtil");
            throw C0RU.createAndThrow();
        }
        c1ci.A06(new HDC(fbUserSession, ffs));
    }

    private final void A02(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        int i;
        if (!z || this.A0B) {
            ThreadNameView threadNameView = this.A04;
            C24750yX.A0F(threadNameView);
            threadNameView.setMaxLines(2);
            ThreadNameView threadNameView2 = this.A04;
            C24750yX.A0F(threadNameView2);
            layoutParams = threadNameView2.getLayoutParams();
            i = -1;
        } else {
            ThreadNameView threadNameView3 = this.A04;
            C24750yX.A0F(threadNameView3);
            threadNameView3.setMaxLines(1);
            ThreadNameView threadNameView4 = this.A04;
            C24750yX.A0F(threadNameView4);
            layoutParams = threadNameView4.getLayoutParams();
            i = -2;
        }
        layoutParams.height = i;
        TextView textView = this.A00;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1591449917);
        super.onAttachedToWindow();
        C136096Zp c136096Zp = this.A06;
        C24750yX.A0F(c136096Zp);
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession != null) {
            c136096Zp.A07(fbUserSession, true);
            C136096Zp c136096Zp2 = this.A06;
            C24750yX.A0F(c136096Zp2);
            c136096Zp2.A01 = this.A05;
            FbUserSession fbUserSession2 = this.A02;
            if (fbUserSession2 != null) {
                A00(fbUserSession2, this);
                C0DX.A0C(1468048365, iA06);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1717729840);
        super.onDetachedFromWindow();
        C136096Zp c136096Zp = this.A06;
        if (c136096Zp != null) {
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            c136096Zp.A07(fbUserSession, true);
        }
        C136096Zp c136096Zp2 = this.A06;
        if (c136096Zp2 != null) {
            c136096Zp2.A01 = null;
        }
        A02(false);
        C0DX.A0C(-1113246965, iA06);
    }
}
