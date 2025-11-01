package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.banner.BasicBannerNotificationView;
import com.facebook.litho.LithoView;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Hxt */
/* loaded from: classes8.dex */
public final class C37811Hxt extends C4LP {
    public int A00;
    public int A01;
    public Context A02;
    public BasicBannerNotificationView A03;
    public C0M4 A04;
    public C0M4 A05;
    public InterfaceC76673fl A06;

    @Override // p000X.AnonymousClass482
    public View BNq(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        String string = this.A01 == 0 ? "" : context.getResources().getString(this.A01);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        this.A05.get();
        if (NPR.A05()) {
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
            LithoView lithoView = (LithoView) ((LayoutInflater) this.A04.get()).inflate(C01932._name_removed__res_0x7f1e029f, viewGroup, false);
            C38387IJk c38387IJkA05 = IVL.A05(c41681s6A0L);
            c38387IJkA05.A2P(fbUserSessionA0N);
            c38387IJkA05.A2Q(string);
            c38387IJkA05.A2S(false);
            c38387IJkA05.A2R(true);
            ECI.A1N(c38387IJkA05.A2N(), c41681s6A0L, lithoView);
            return lithoView;
        }
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        Integer num = C0RG.A01;
        int iA03 = AbstractC22353AkE.A03(context, EnumC41571rt.A1Y);
        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(context.getColor(this.A00));
        BasicBannerNotificationView basicBannerNotificationView = this.A03;
        if (basicBannerNotificationView == null) {
            BasicBannerNotificationView basicBannerNotificationView2 = new BasicBannerNotificationView(context);
            this.A03 = basicBannerNotificationView2;
            ECG.A1A(basicBannerNotificationView2, -1, -2);
            this.A03.setOrientation(1);
            basicBannerNotificationView = this.A03;
        }
        Preconditions.checkNotNull(string);
        basicBannerNotificationView.A0F(new C79693n5(colorDrawableA06, null, immutableListM410of2, immutableListM410of, string, num, 0.0f, 0, iA03));
        return basicBannerNotificationView;
    }
}
