package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.banner.BasicBannerNotificationView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.1pd */
/* loaded from: classes2.dex */
public final class C40431pd extends C4LP {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C1Ae A04;

    public C40431pd(C1Ae c1Ae) {
        super("HMPSBannerNotification");
        this.A04 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A02 = C273318u.A03(interfaceC76673fl, 66203);
        this.A03 = C273318u.A03(interfaceC76673fl, 65552);
        this.A00 = C273518x.A00(68094);
        this.A01 = C273318u.A03(interfaceC76673fl, 69064);
    }

    @Override // p000X.AnonymousClass482
    public View BNq(ViewGroup viewGroup) throws Resources.NotFoundException {
        C24750yX.A0G(viewGroup, 0);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA04 = C273418w.A04(this.A03);
        Context context = viewGroup.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e00a0, viewGroup, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.common.banner.BasicBannerNotificationView");
        final BasicBannerNotificationView basicBannerNotificationView = (BasicBannerNotificationView) viewInflate;
        C24750yX.A0C(context);
        ImmutableList.m410of();
        ImmutableList.m410of();
        String string = context.getResources().getString(2132023539);
        C0M4 c0m4 = this.A02.A00;
        int iBOd = ((MigColorScheme) c0m4.get()).BOd();
        float dimension = context.getResources().getDimension(C2IH.A06.textSizeResId);
        ColorDrawable colorDrawable = new ColorDrawable(((MigColorScheme) c0m4.get()).Arn());
        Integer num = C0RG.A00;
        String string2 = context.getResources().getString(2132023542);
        ImmutableList immutableListM410of = string2 == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) string2);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) 0);
        int iBOd2 = ((MigColorScheme) c0m4.get()).BOd();
        Preconditions.checkNotNull(string);
        basicBannerNotificationView.A0F(new C79693n5(colorDrawable, null, immutableListM411of, immutableListM410of, string, num, dimension, iBOd2, iBOd));
        basicBannerNotificationView.A00 = new InterfaceC93264Ym() { // from class: X.3OC
            @Override // p000X.InterfaceC93264Ym
            public final void Br5() {
                C205829pb c205829pb = (C205829pb) C273418w.A0D(this.A01);
                FbUserSession fbUserSession2 = fbUserSessionA04;
                C24750yX.A0G(fbUserSession2, 0);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205829pb.A00), "messenger_business_high_messages_per_second_status_banner_click");
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "business_high_messages_per_second");
                    C62112rg.A03(new C66502ze(), c62112rgA0A, fbUserSession2);
                }
                Context context2 = basicBannerNotificationView.getContext();
                C24750yX.A0C(context2);
                AbstractC68983Dw.A00(context2);
            }
        };
        C205829pb c205829pb = (C205829pb) C273418w.A0D(this.A01);
        C24750yX.A0G(fbUserSessionA04, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205829pb.A00), "messenger_business_high_messages_per_second_status_banner_impression");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business_high_messages_per_second");
            C62112rg.A03(new C66512zf(), c62112rgA0A, fbUserSessionA04);
        }
        return basicBannerNotificationView;
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onPause() {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A03.A00.get());
        this.A00.A00.get();
        if (AnonymousClass235.A00(fbUserSessionA06)) {
            C58453TGs c58453TGs = (C58453TGs) AbstractC29061Hl.A05(this.A04.A00.A00, fbUserSessionA06, 163929);
            c58453TGs.A0G = null;
            F54 f54 = (F54) c58453TGs.A05.A00.get();
            f54.A01 = null;
            if (f54.A01 != null) {
                C33839Fwh c33839Fwh = f54.A01;
                c33839Fwh.A00.A03(f54.A02, false);
            }
        }
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onResume() {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A03.A00.get());
        this.A00.A00.get();
        if (AnonymousClass235.A00(fbUserSessionA06)) {
            C58453TGs c58453TGs = (C58453TGs) AbstractC29061Hl.A05(this.A04.A00.A00, fbUserSessionA06, 163929);
            c58453TGs.A0G = this;
            c58453TGs.A07.A00.get();
            if (!((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                F54 f54 = (F54) C273418w.A0D(c58453TGs.A05);
                f54.A01 = c58453TGs.A0H;
                if (f54.A01 != null) {
                    C33839Fwh c33839Fwh = f54.A01;
                    c33839Fwh.A00.A03(f54.A02, false);
                }
            }
            boolean z = c58453TGs.A0L;
            C24750yX.A0G(fbUserSessionA06, 0);
            C40191pC c40191pC = super.A00;
            if (c40191pC != null) {
                if (z) {
                    c40191pC.A09(this);
                } else {
                    c40191pC.A05(this);
                }
            }
        }
    }
}
