package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LJU extends FrameLayout implements OZ1, CallerContextable {
    public static final CallerContext A0I = CallerContext.A06(LJU.class);
    public static final String __redex_internal_original_name = "QuicksilverScrolledLoadingView";
    public Context A00;
    public ViewGroup A01;
    public ImageView A02;
    public HTL A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public LithoView A07;
    public LithoView A08;
    public LithoView A09;
    public InterfaceC50540OXo A0A;
    public OZ1 A0B;
    public OX1 A0C;
    public Boolean A0D;
    public Boolean A0E;
    public Boolean A0F;
    public String A0G;
    public OZ1 A0H;

    private OZ1 A00() {
        OZ1 oz1 = this.A0H;
        if (oz1 != null) {
            return oz1;
        }
        OZ1 oz12 = this.A0B;
        if (oz12 != null) {
            return oz12;
        }
        AbstractC44810L6p.A0Q(this.A04).A0J("start_screen_view_not_ready", "getActiveLoadingContent() called when loading content is not initialized");
        return null;
    }

    public void A01() {
        ViewStub viewStub = (ViewStub) findViewById(R.id._name_removed__res_0x7f0b092c);
        OZ1 oz1 = (OZ1) (viewStub != null ? viewStub.inflate() : findViewById(R.id._name_removed__res_0x7f0b1524));
        this.A0H = oz1;
        InterfaceC50540OXo interfaceC50540OXo = this.A0A;
        Preconditions.checkNotNull(interfaceC50540OXo);
        oz1.Cwt(interfaceC50540OXo);
    }

    /* JADX WARN: Finally extract failed */
    public void A02() {
        String str = this.A0G;
        if (str == null || str.isEmpty() || this.A0F.booleanValue()) {
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(getContext());
            HTL htl = this.A03;
            Context context = this.A00;
            ViewStub viewStub = (ViewStub) findViewById(R.id._name_removed__res_0x7f0b092b);
            InterfaceC50477OUo interfaceC50477OUo = (InterfaceC50477OUo) (viewStub != null ? viewStub.inflate() : findViewById(R.id._name_removed__res_0x7f0b0404));
            AbstractC272018e.A0F(htl);
            try {
                Nz6 nz6 = new Nz6();
                nz6.A00 = fbUserSessionA0N;
                C27801Bb c27801BbA0U = ECF.A0U(context, 132801);
                nz6.A01 = ECF.A0U(context, 132804);
                nz6.A02 = ECF.A0U(context, 132780);
                nz6.A04 = interfaceC50477OUo;
                nz6.A03 = ((C47838Mp9) c27801BbA0U.get()).A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A0B = nz6;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        } else {
            Context context2 = getContext();
            C24750yX.A0G(context2, 1);
            Ls2 ls2 = new Ls2(context2);
            ls2.A00 = str;
            C195409Jn c195409Jn = new C195409Jn();
            c195409Jn.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ls2.A10(c195409Jn);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0B = ls2;
            addView(ls2, new FrameLayout.LayoutParams(-1, -1));
        }
        InterfaceC50540OXo interfaceC50540OXo = this.A0A;
        if (interfaceC50540OXo != null) {
            this.A0B.Cwt(interfaceC50540OXo);
        }
    }

    @Override // p000X.OZ1
    public View BNo() {
        return this;
    }

    @Override // p000X.OZ1
    public void BSW(boolean z) {
        AbstractC44812L6r.A1F(this.A00);
        OZ1 oz1A00 = A00();
        if (oz1A00 != null) {
            oz1A00.BSW(z);
        }
    }

    @Override // p000X.OZ1
    public void By5() {
        AbstractC44812L6r.A1F(this.A00);
        OZ1 oz1A00 = A00();
        if (oz1A00 != null) {
            oz1A00.By5();
            oz1A00.BNo().setVisibility(0);
        }
    }

    @Override // p000X.OZ1
    public void C7J() {
        AbstractC44812L6r.A1F(this.A00);
        OZ1 oz1A00 = A00();
        if (oz1A00 != null) {
            oz1A00.C7J();
        }
    }

    @Override // p000X.OZ1
    public void C7N() {
        AbstractC44812L6r.A1F(this.A00);
        OZ1 oz1A00 = A00();
        if (oz1A00 != null) {
            oz1A00.C7N();
        }
    }

    @Override // p000X.OZ1
    public void Cwt(InterfaceC50540OXo interfaceC50540OXo) {
        Boolean bool;
        this.A0A = interfaceC50540OXo;
        Boolean bool2 = this.A0E;
        if (bool2 == null || !bool2.booleanValue()) {
            this.A05.get();
            C1BN.A09();
            if (!C18N.A1X(C1CO.A03(), 72341723306597956L) || (bool = this.A0D) == null || !bool.booleanValue()) {
                return;
            }
        }
        interfaceC50540OXo.CVR();
    }

    @Override // p000X.OZ1
    public void CzW(boolean z) {
        AbstractC44812L6r.A1F(this.A00);
        OZ1 oz1A00 = A00();
        if (oz1A00 != null) {
            oz1A00.CzW(z);
        }
    }

    @Override // p000X.OZ1
    public void D0x(int i) {
        AbstractC44812L6r.A1F(this.A00);
        OZ1 oz1A00 = A00();
        if (oz1A00 != null) {
            oz1A00.D0x(i);
        }
    }

    @Override // p000X.OZ1
    public void D18(int i) {
        AbstractC44812L6r.A1F(this.A00);
        OZ1 oz1A00 = A00();
        if (oz1A00 != null) {
            oz1A00.D18(i);
        }
    }

    @Override // p000X.OZ1
    public void D3e(boolean z, boolean z2) {
        AbstractC44812L6r.A1F(this.A00);
        OZ1 oz1A00 = A00();
        if (oz1A00 != null) {
            oz1A00.D3e(z, z2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-565259390);
        super.onDetachedFromWindow();
        OX1 ox1 = this.A0C;
        if (ox1 != null) {
            ox1.onDetachedFromWindow();
        }
        C0DX.A0C(-1461943286, iA06);
    }

    @Override // p000X.OZ1
    public void reset() {
        OZ1 oz1 = this.A0B;
        if (oz1 != null) {
            oz1.reset();
            this.A0B.BNo().setVisibility(8);
            this.A0B = null;
        }
        OZ1 oz12 = this.A0H;
        if (oz12 != null) {
            oz12.reset();
            this.A0H.BNo().setVisibility(8);
            this.A0H = null;
        }
    }
}
