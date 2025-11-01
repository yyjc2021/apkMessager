package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.widget.reboundhorizontalscrollview.ReboundHorizontalScrollView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.resources.p103ui.FbTextView;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SKM extends N3y {
    public int A00;
    public Context A01;
    public Handler A02;
    public View.OnClickListener A03;
    public View A04;
    public ViewGroup A05;
    public LinearLayout A06;
    public LinearLayout A07;
    public ViewPager A08;
    public CallerContext A09;
    public C0M4 A0A;
    public InterfaceC76673fl A0B;
    public LithoView A0C;
    public LithoView A0D;
    public AbstractC40274J7t A0E;
    public ReboundHorizontalScrollView A0F;
    public SeT A0G;
    public SeU A0H;
    public FbTextView A0I;
    public Drawable A0J;
    public Drawable A0K;
    public Drawable A0L;
    public C0X0 A0M;
    public MYY A0N;
    public P2pPaymentConfig A0O;

    static {
        new C28051Cd("GIFT_WRAP_BOTTOM_SHEET_SEEN_PREF_KEY");
    }

    public static final SKM A00(C45U c45u) {
        SKM skm = new SKM();
        skm.A00 = 0;
        AbstractC272018e.A0E(101163);
        skm.A0A = new C271918d((InterfaceC76673fl) null, 66203);
        AbstractC272018e.A0E(68409);
        skm.A09 = CallerContext.A0B("ThemeExtension");
        skm.A02 = new Handler(Looper.getMainLooper(), new C42119Jvm(skm, 0));
        skm.A0E = new SIY(skm);
        skm.A03 = new TXt(skm, 15);
        TB9 tb9 = new TB9(skm);
        SeU seU = new SeU();
        seU.A00 = tb9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        skm.A0H = seU;
        TBA tba = new TBA(skm);
        SeT seT = new SeT();
        seT.A00 = tba;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        skm.A0G = seT;
        skm.A0B = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return skm;
    }

    @Override // p000X.N3y
    public View A0D(Context context, ViewGroup viewGroup) {
        return this.A07;
    }

    @Override // p000X.N3y
    public Integer A0F() {
        return C0RG.A0N;
    }

    @Override // p000X.N3y
    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        super.A00 = true;
        this.A01 = context;
        this.A0N = myy;
        this.A0M = c62082rd.mFragmentManager;
        this.A07 = (LinearLayout) LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e05e4, (ViewGroup) null, false);
        View view = c62082rd.mView;
        if (view != null) {
            this.A06 = (LinearLayout) view.findViewById(R.id._name_removed__res_0x7f0b10ea);
        }
        LinearLayout linearLayout = this.A07;
        if (linearLayout != null) {
            linearLayout.getViewTreeObserver().addOnPreDrawListener(new TY2(this, 1));
        }
        this.A08 = (ViewPager) this.A07.findViewById(R.id._name_removed__res_0x7f0b16c4);
        this.A04 = this.A07.requireViewById(R.id._name_removed__res_0x7f0b176d);
        ReboundHorizontalScrollView reboundHorizontalScrollView = (ReboundHorizontalScrollView) this.A07.requireViewById(R.id._name_removed__res_0x7f0b16c3);
        this.A0F = reboundHorizontalScrollView;
        AbstractC40274J7t abstractC40274J7t = this.A0E;
        C24750yX.A0G(abstractC40274J7t, 0);
        List list = reboundHorizontalScrollView.A0H;
        if (!list.contains(abstractC40274J7t)) {
            list.add(abstractC40274J7t);
        }
        LinearLayout linearLayout2 = this.A07;
        if (linearLayout2 != null) {
            this.A05 = (ViewGroup) linearLayout2.findViewById(R.id._name_removed__res_0x7f0b16bf);
            this.A0D = (LithoView) this.A07.findViewById(R.id._name_removed__res_0x7f0b16c0);
            this.A0C = new LithoView(this.A01);
            FbTextView fbTextView = (FbTextView) this.A07.findViewById(R.id._name_removed__res_0x7f0b16be);
            this.A0I = fbTextView;
            if (fbTextView != null) {
                C0M4 c0m4 = this.A0A;
                AbstractC165617oR.A11(fbTextView, ((MigColorScheme) c0m4.get()).Abd());
                this.A0I.setTextColor(((MigColorScheme) c0m4.get()).BOd());
                this.A0I.setVisibility(8);
            }
        }
        this.A0K = this.A01.getDrawable(C01903.theme_selector_item_border_selected);
        this.A0L = this.A01.getDrawable(C01903.theme_selector_item_border_unselected);
        this.A0J = this.A01.getDrawable(C01903.remove_theme_icon_drawable_24);
        this.A0F.setVisibility(0);
        this.A04.setVisibility(0);
        this.A0F.A07 = true;
        ViewPager viewPager = this.A08;
        if (viewPager != null) {
            viewPager.getViewTreeObserver().addOnGlobalLayoutListener(new TY1(this, 2));
        }
        this.A0O = p2pPaymentConfig;
    }
}
