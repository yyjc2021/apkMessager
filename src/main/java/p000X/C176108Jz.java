package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.contentpager.NonSwipeableViewPager;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Set;

/* renamed from: X.8Jz */
/* loaded from: classes5.dex */
public final class C176108Jz extends FrameLayout implements InterfaceC21975AdY, InterfaceC21877Abw {
    public FrameLayout A00;
    public LithoView A01;
    public InterfaceC22286Aj6 A02;
    public C8K1 A03;
    public NonSwipeableViewPager A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C0K4 A07;

    public C176108Jz(Context context) throws Resources.NotFoundException {
        super(context);
        this.A05 = C273318u.A01(context, 66204);
        this.A07 = AnonymousClass016.A01(new C186688qS(37, context, this));
        this.A06 = C273518x.A00(131091);
        View.inflate(context, C01932._name_removed__res_0x7f1e01b4, this);
        this.A04 = (NonSwipeableViewPager) findViewById(R.id._name_removed__res_0x7f0b186b);
        this.A01 = (LithoView) findViewById(R.id._name_removed__res_0x7f0b02ca);
        this.A00 = (FrameLayout) findViewById(R.id._name_removed__res_0x7f0b1370);
        C8K1 c8k1 = new C8K1(context);
        this.A03 = c8k1;
        this.A04.A0T(c8k1);
        this.A04.A0N((int) ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A06.A00.get())).AxI(36596866573471247L));
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C93D c93d = (C93D) interfaceC21880Abz;
        C24750yX.A0G(c93d, 0);
        List<InterfaceC22286Aj6> listA00 = c93d.A00();
        if (listA00.isEmpty()) {
            return;
        }
        if (!c93d.A04) {
            this.A01.A12(null);
            return;
        }
        this.A02 = c93d.A00;
        Context context = getContext();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        boolean z = c93d.A03;
        LithoView lithoView = this.A01;
        if (z) {
            lithoView.setVisibility(0);
            new C41681s6(context);
            C176218Ko c176218Ko = (C176218Ko) this.A07.getValue();
            InterfaceC22286Aj6 interfaceC22286Aj6 = this.A02;
            String strA01 = C8J1.A01(this);
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A05);
            C29Y c29y = C29X.A02;
            lithoView.A10(new C38583IQz(fbUserSessionA0G, C61672qw.A00(AbstractC165637oT.A0J(null, context.getResources().getDimensionPixelSize(2132344944), 0), C0RG.A01, 1.0f, 1), interfaceC22286Aj6, c176218Ko, migColorSchemeA0o, strA01, listA00));
        } else {
            lithoView.A12(null);
            lithoView.setVisibility(8);
        }
        InterfaceC22286Aj6 interfaceC22286Aj62 = this.A02;
        if (interfaceC22286Aj62 != null && interfaceC22286Aj62.getType() == 21) {
            FrameLayout frameLayout = this.A00;
            if (frameLayout.getChildCount() == 0) {
                InterfaceC22286Aj6 interfaceC22286Aj63 = this.A02;
                frameLayout.addView(interfaceC22286Aj63 != null ? interfaceC22286Aj63.B1r(context) : null);
            }
            this.A04.setVisibility(8);
            frameLayout.setVisibility(0);
            C8K1 c8k1 = this.A03;
            ImmutableList immutableListA0c = C18N.A0c();
            if (C24750yX.areEqual(c8k1.A00, immutableListA0c)) {
                return;
            }
            c8k1.A00 = immutableListA0c;
            c8k1.A06();
            return;
        }
        NonSwipeableViewPager nonSwipeableViewPager = this.A04;
        nonSwipeableViewPager.setVisibility(0);
        this.A00.setVisibility(8);
        C8K1 c8k12 = this.A03;
        if (!C24750yX.areEqual(c8k12.A00, listA00)) {
            c8k12.A00 = listA00;
            c8k12.A06();
        }
        nonSwipeableViewPager.A0M(listA00.indexOf(this.A02));
        C176218Ko c176218Ko2 = (C176218Ko) this.A07.getValue();
        for (InterfaceC22286Aj6 interfaceC22286Aj64 : listA00) {
            Set set = c176218Ko2.A08;
            if (!set.contains(interfaceC22286Aj64)) {
                set.add(interfaceC22286Aj64);
                InterfaceC22288Aj8 interfaceC22288Aj8A0m = AbstractC165627oS.A0m(c176218Ko2.A05);
                String strB1W = interfaceC22286Aj64.B1W();
                C24750yX.A0G(strB1W, 0);
                AbstractC165637oT.A0n().A01(((C191188zH) interfaceC22288Aj8A0m).A01, new AGJ(ImmutableMap.m424of((Object) "plugin_name", (Object) strB1W), "halo_nav_button_impression"), "halo_nav_button_impression");
                if (interfaceC22286Aj64.getType() == 11) {
                    C27792D4l c27792D4lA03 = ((C22539AnJ) C273418w.A0D(c176218Ko2.A03)).A03(c176218Ko2.A01);
                    c27792D4lA03.A01 = EnumC26023CNx.A0D;
                    c27792D4lA03.A00 = CO3.A04;
                    c27792D4lA03.A01();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(365304396);
        super.onAttachedToWindow();
        ((C8r3) this.A07.getValue()).A0Z(this);
        C0DX.A0C(-1493842017, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1764233915);
        ((C8r3) this.A07.getValue()).A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(507273448, iA06);
    }
}
