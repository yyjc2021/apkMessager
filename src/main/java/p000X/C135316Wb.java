package p000X;

import android.view.View;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.Iterator;

/* renamed from: X.6Wb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135316Wb {
    public InterstitialTriggerContext A00;
    public LithoView A01;
    public MigColorScheme A02;
    public C135376Wi A03;
    public QuickPromotionDefinition A04;
    public NM5 A05;
    public C47847MpI A06;
    public C43961wV A07;
    public boolean A08;
    public final C273418w A0A = C273518x.A00(66042);
    public final C273418w A0C = C273318u.A00(448);
    public final C273418w A0B = C273318u.A00(69398);
    public final C273418w A09 = C273318u.A00(69067);

    public final void A00() {
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            lithoView.setVisibility(8);
            C135376Wi c135376Wi = this.A03;
            if (c135376Wi != null) {
                Iterator it = ((C40191pC) c135376Wi.A00.A0A.get()).A08.iterator();
                while (it.hasNext()) {
                    ((InterfaceC89984Hr) it.next()).BrA();
                }
            }
        }
    }

    public final void A01() {
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            if (this.A06 != null) {
                ((C3J9) C273418w.A0D(this.A09)).A00(lithoView, null);
            }
            LithoView lithoView2 = this.A01;
            if (lithoView2 != null) {
                lithoView2.setVisibility(0);
            }
            C135376Wi c135376Wi = this.A03;
            if (c135376Wi != null) {
                LithoView lithoView3 = this.A01;
                C24750yX.A0K(lithoView3, C18M.A00(0));
                Iterator it = ((C40191pC) c135376Wi.A00.A0A.get()).A08.iterator();
                while (it.hasNext()) {
                    ((InterfaceC89984Hr) it.next()).BrB(lithoView3, AbstractC135366Wg.class);
                }
            }
        }
    }

    public final void A02(View.OnClickListener onClickListener, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, QuickPromotionDefinition quickPromotionDefinition, String str) {
        C24750yX.A0G(fbUserSession, 0);
        InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger != null ? interstitialTrigger.A01 : null;
        if ((quickPromotionDefinition == null || quickPromotionDefinition.equals(this.A04)) && (interstitialTriggerContext == null || interstitialTriggerContext.equals(this.A00))) {
            return;
        }
        this.A04 = quickPromotionDefinition;
        QuickPromotionDefinition.Creative creativeA05 = quickPromotionDefinition != null ? quickPromotionDefinition.A05() : null;
        this.A00 = interstitialTriggerContext;
        this.A05 = ((HTL) C273418w.A0D(this.A0C)).A1H(FbInjector.A00(), fbUserSession, interstitialTrigger, creativeA05, this.A04, str);
        C43961wV c43961wV = this.A07;
        if (c43961wV == null) {
            throw AnonymousClass001.A0P("setLithoBannerViewStub() must be called before showing the banner");
        }
        c43961wV.A02();
        if (this.A02 == null) {
            this.A02 = LightColorScheme.A00();
        }
        LithoView lithoView = this.A01;
        if (lithoView == null) {
            C43961wV c43961wV2 = this.A07;
            View viewA02 = c43961wV2 != null ? c43961wV2.A02() : null;
            C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
            ViewStub viewStub = (ViewStub) viewA02;
            viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e0688);
            viewStub.setInflatedId(R.id._name_removed__res_0x7f0b1263);
            View viewInflate = viewStub.inflate();
            C24750yX.A0K(viewInflate, ECE.A00(186));
            lithoView = (LithoView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0d12);
            this.A01 = lithoView;
            if (lithoView == null) {
                return;
            }
        }
        MVj mVjA00 = AbstractC47224MeX.A00(onClickListener, this.A00, this.A04, this.A05);
        boolean z = this.A08;
        MigColorScheme migColorScheme = this.A02;
        if (migColorScheme == null) {
            throw AnonymousClass001.A0O();
        }
        lithoView.A10(new Ls1(fbUserSession, C29X.A02, null, mVjA00, null, null, migColorScheme, false, z));
    }
}
