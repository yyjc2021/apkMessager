package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.widget.RoundedCornersFrameLayout;
import redex.C$StoreFenceHelper;

/* renamed from: X.9W4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9W4 extends RoundedCornersFrameLayout implements InterfaceC22308AjV {
    public FbUserSession A00;
    public C273418w A01;
    public C176278Kw A02;
    public String A03;
    public boolean A04;

    public C9W4(Context context) {
        super(context);
        this.A01 = C273318u.A00(164034);
        this.A00 = AbstractC175878It.A01(this, "RtcMediaGridParticipantContainerView");
        AbstractC272018e.A05(164035);
        Context context2 = getContext();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C24750yX.A0G(context2, 1);
        C176278Kw c176278Kw = new C176278Kw("RtcMediaGridParticipantContainerPresenter");
        c176278Kw.A02 = AbstractC29061Hl.A00(context2, fbUserSession, 68146);
        c176278Kw.A03 = new C9RE(c176278Kw, 3);
        c176278Kw.A04 = new C9RK(c176278Kw);
        c176278Kw.A06 = new C190518y8(c176278Kw, 4);
        c176278Kw.A07 = new C9RN(c176278Kw, 1);
        c176278Kw.A05 = new C9RL(c176278Kw, 2);
        c176278Kw.A01 = fbUserSession;
        c176278Kw.A00 = context2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c176278Kw;
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        String str;
        C21228ADj c21228ADj = (C21228ADj) interfaceC21880Abz;
        C24750yX.A0G(c21228ADj, 0);
        C273418w c273418w = this.A01;
        if (c273418w == null) {
            str = "rtcMediaGridLayoutHelperFactory";
        } else {
            c273418w.get();
            int i = c21228ADj.A00;
            boolean z = c21228ADj.A07;
            boolean z2 = c21228ADj.A06;
            boolean z3 = c21228ADj.A05;
            Point pointA00 = c21228ADj.A00();
            int i2 = pointA00.x;
            int i3 = pointA00.y;
            Rect rectA01 = c21228ADj.A01();
            C24750yX.A0C(rectA01);
            Rect rect = c21228ADj.A02;
            Context contextA0B = AbstractC93734aB.A0B(this);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                InterfaceC22257Aid interfaceC22257AidA01 = TNq.A01(contextA0B, rectA01, rect, fbUserSession, i, i2, i3, z, z2, z3);
                setCornerRadius(interfaceC22257AidA01.B4b());
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ((ViewGroup.LayoutParams) marginLayoutParams).height = interfaceC22257AidA01.B4e();
                ((ViewGroup.LayoutParams) marginLayoutParams).width = interfaceC22257AidA01.B4g();
                if (!this.A04) {
                    marginLayoutParams.leftMargin = interfaceC22257AidA01.B4f();
                }
                marginLayoutParams.bottomMargin = interfaceC22257AidA01.B4d();
                requestLayout();
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(836535420);
        super.onAttachedToWindow();
        C176278Kw c176278Kw = this.A02;
        if (c176278Kw == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c176278Kw.A0Z(this);
        C0DX.A0C(1006503514, iA06);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        C176278Kw c176278Kw = this.A02;
        if (c176278Kw == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        C176278Kw.A00(c176278Kw);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1309433226);
        C176278Kw c176278Kw = this.A02;
        if (c176278Kw == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c176278Kw.A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(-808907243, iA06);
    }
}
