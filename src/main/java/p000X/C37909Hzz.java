package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.popover.PopoverViewFlipper;
import com.facebook.orca.R$style.C01942;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

@Deprecated(message = "New designs should not use Popovers. Consider FDSBottomSheet instead.")
/* renamed from: X.Hzz */
/* loaded from: classes8.dex */
public final class C37909Hzz extends I03 implements C0LR {
    public Drawable A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public static final C865641e A05 = C865641e.A03(15.0d, 7.0d);
    public static final C865641e A04 = C865641e.A03(80.0d, 7.0d);

    public C37909Hzz(Context context) {
        super(context);
        this.A03 = AbstractC36436HSr.A0f(context);
        this.A01 = C273518x.A00(114840);
        this.A02 = C273318u.A00(49282);
        this.A0F = new ContextThemeWrapper(this.A0F, C01942._name_removed__res_0x7f1f04d0);
        C42019Jtv.A04(this);
        this.A00 = this.A0I.getBackground();
    }

    @Override // p000X.C42019Jtv
    public void A07() {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A03);
        C113475Ty c113475TyA0a = AbstractC36439HSu.A0a(this.A02);
        c113475TyA0a.A09(A04);
        c113475TyA0a.A05 = false;
        c113475TyA0a.A06(1.0d);
        c113475TyA0a.A07(1.0d);
        c113475TyA0a.A02();
        c113475TyA0a.A0A(new C39046IfI(this));
        c113475TyA0a.A0A(new C39049IfL(this));
        PopoverViewFlipper popoverViewFlipper = this.A0I;
        C42376K5e c42376K5e = new C42376K5e();
        c42376K5e.A00 = c113475TyA0a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        popoverViewFlipper.A03 = c42376K5e;
        super.A07();
    }

    @Override // p000X.I03, p000X.C42019Jtv
    public void A08() {
        C113475Ty c113475TyA0a = AbstractC36439HSu.A0a(this.A02);
        c113475TyA0a.A09(A05);
        c113475TyA0a.A05 = false;
        c113475TyA0a.A06(0.0d);
        c113475TyA0a.A07(0.0d);
        c113475TyA0a.A02();
        c113475TyA0a.A0A(new C39046IfI(this));
        c113475TyA0a.A0A(new C39049IfL(this));
        PopoverViewFlipper popoverViewFlipper = this.A0I;
        AbstractC36438HSt.A19(popoverViewFlipper);
        C42378K5g c42378K5g = new C42378K5g();
        c42378K5g.A00 = c113475TyA0a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        popoverViewFlipper.A04 = c42378K5g;
        super.A08();
    }
}
