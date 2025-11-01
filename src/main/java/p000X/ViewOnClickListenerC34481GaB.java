package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.marketplace.plugins.threadsettings.threadsettingsrow.ThreadSettingsMarketplaceViewProfileRow;
import com.facebook.messaging.stella.intents.optinflow.OptInFlowSecondFragment;

/* renamed from: X.GaB */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34481GaB implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1782$t;
    public final Object A00;
    public final String A01;

    public ViewOnClickListenerC34481GaB(String str, Object obj, int i) {
        this.f1782$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f1782$t) {
            case 0:
                iA05 = C0DX.A05(-1080210572);
                ((C34116G7o) this.A00).A00(this.A01, true);
                i = -295428426;
                break;
            case 1:
                iA05 = C0DX.A05(-2019022968);
                C34445GSt c34445GSt = (C34445GSt) this.A00;
                GL8 gl8 = new GL8();
                gl8.A06 = this.A01;
                gl8.A01(FLF.A09);
                c34445GSt.A09(new AdditionalAction(gl8));
                i = -693925233;
                break;
            case 2:
                int iA052 = C0DX.A05(-281069585);
                C34400GPo c34400GPo = (C34400GPo) this.A00;
                try {
                    Uri uriA04 = C0C4.A04(this.A01);
                    if (uriA04 != null) {
                        F4D f4dA00 = C34400GPo.A00(c34400GPo);
                        GTB gtbA0W = AbstractC22359AkK.A0W();
                        FbUserSession fbUserSession = f4dA00.A00;
                        if (fbUserSession == null) {
                            throw AnonymousClass001.A0O();
                        }
                        gtbA0W.A0B(f4dA00.requireContext(), uriA04, fbUserSession);
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                C0DX.A0B(-564953494, iA052);
                return;
            case 3:
                iA05 = C0DX.A05(85690388);
                ThreadSettingsMarketplaceViewProfileRow threadSettingsMarketplaceViewProfileRow = (ThreadSettingsMarketplaceViewProfileRow) this.A00;
                String str = this.A01;
                long j = ThreadSettingsMarketplaceViewProfileRow.A04;
                Fg1 fg1 = (Fg1) C273418w.A0D(threadSettingsMarketplaceViewProfileRow.A02);
                FbUserSession fbUserSession2 = threadSettingsMarketplaceViewProfileRow.A01;
                C24750yX.A0G(fbUserSession2, 0);
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0Z, str, "messenger_thread_details");
                C24750yX.A0C(strLocaleSafe);
                String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("https://facebook.com/marketplace/profile/%s", str, "messenger_thread_details");
                C24750yX.A0C(strLocaleSafe2);
                fg1.A01(fbUserSession2, strLocaleSafe, strLocaleSafe2);
                i = 34843400;
                break;
            case 4:
                iA05 = C0DX.A05(1628656908);
                OptInFlowSecondFragment optInFlowSecondFragment = (OptInFlowSecondFragment) this.A00;
                Context context = optInFlowSecondFragment.getContext();
                context.getClass();
                AnonymousClass466 anonymousClass466 = (AnonymousClass466) AbstractC272018e.A07(context, 67062);
                if (optInFlowSecondFragment.A00 != null) {
                    anonymousClass466.A00((String) AbstractC93744aC.A0f(anonymousClass466.A00, 66274));
                    Intent intentA03 = AbstractC76803hP.A03();
                    String str2 = this.A01;
                    if (str2 != null) {
                        intentA03.putExtra("attempt_id", str2);
                    }
                    optInFlowSecondFragment.requireActivity().setResult(-1, intentA03);
                    optInFlowSecondFragment.requireActivity().finish();
                    i = 1297658357;
                    break;
                } else {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
            case 5:
                iA05 = C0DX.A05(-898689804);
                Activity activity = (Activity) this.A00;
                String str3 = this.A01;
                Intent intentA032 = AbstractC76803hP.A03();
                if (str3 != null) {
                    intentA032.putExtra("attempt_id", str3);
                }
                activity.setResult(0, intentA032);
                activity.finish();
                i = 1623840984;
                break;
            default:
                iA05 = C0DX.A05(2006876144);
                FTI fti = (FTI) this.A00;
                String str4 = this.A01;
                HOZ hozBub = fti.A00.A00.Bub(str4);
                if (hozBub == null) {
                    IllegalArgumentException illegalArgumentExceptionA04 = AbstractC10760Rg.A04("Plugin does not provide click behavior for action with ID ", str4);
                    C0DX.A0B(-853951710, iA05);
                    throw illegalArgumentExceptionA04;
                }
                C24750yX.A0F(view);
                hozBub.onClick(view);
                i = 2121334657;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
