package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestFacepileItem;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestItem;
import com.facebook.messaging.aibot.digest.p023ui.composer.MetaAiDigestComposerLayout;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3Z extends C62082rd {
    public static final String __redex_internal_original_name = "MetaAiDigestItemFragment";
    public C43961wV A00;
    public final C273418w A01 = AbstractC22354AkF.A0W(this);
    public final C273418w A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public B3Z() {
        Integer num = C0RG.A0C;
        this.A03 = C22782ArZ.A00(num, this, 8);
        this.A02 = AbstractC165607oQ.A0M();
        C22782ArZ c22782ArZA01 = C22782ArZ.A01(this, 12);
        C29213Doy c29213Doy = C29213Doy.A00;
        C0K4 c0k4A00 = C22782ArZ.A00(num, c22782ArZA01, 9);
        this.A05 = AbstractC22352AkD.A0C(C22782ArZ.A01(c0k4A00, 10), c29213Doy, C29676DwV.A00(c0k4A00, null, 20), AbstractC93734aB.A1G(C23127Axe.class));
        this.A04 = C22782ArZ.A00(num, this, 11);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1030394619);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0441, false);
        C0DX.A08(522417722, iA02);
        return viewA0F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24780BlJ c24780BlJ;
        MetaAiDigestComposerLayout metaAiDigestComposerLayout;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = (LithoView) AbstractC22353AkE.A0G(view, R.id._name_removed__res_0x7f0b06c8);
        C30360EJs c30360EJs = new C30360EJs(this, 0);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = AnonymousClass016.A00(num, C29676DwV.A00(this, c30360EJs, 19));
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            throw C18N.A0j();
        }
        MetaAiDigestItem metaAiDigestItem = (MetaAiDigestItem) AbstractC069908w.A01(bundle2, MetaAiDigestItem.class, "extra_digest_item");
        if (metaAiDigestItem != null) {
            if (metaAiDigestItem.A02 == C0RG.A01) {
                long j = C25076Bq5.A09;
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A01);
                C45761zk c45761zkA0D = AbstractC165617oR.A0D(this.A02);
                C29962E3d c29962E3dA00 = C29962E3d.A00(c0k4A00, 24);
                C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this, 65);
                C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(this, 27);
                C22433AlX c22433AlXA0v2 = AbstractC22352AkD.A0v(this, 28);
                C22433AlX c22433AlXA0v3 = AbstractC22352AkD.A0v(this, 29);
                C24750yX.A0J(migColorSchemeA0o, c45761zkA0D);
                C25076Bq5 c25076Bq5 = new C25076Bq5();
                c25076Bq5.A01 = metaAiDigestItem;
                c25076Bq5.A02 = migColorSchemeA0o;
                c25076Bq5.A00 = c45761zkA0D;
                c25076Bq5.A06 = c29962E3dA00;
                c25076Bq5.A03 = c22615AoZA0w;
                c25076Bq5.A07 = c22433AlXA0v;
                c25076Bq5.A04 = c22433AlXA0v2;
                c25076Bq5.A05 = c22433AlXA0v3;
                c24780BlJ = c25076Bq5;
            } else {
                MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(this.A01);
                FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A03);
                C45761zk c45761zkA0D2 = AbstractC165617oR.A0D(this.A02);
                C29067Dmc c29067Dmc = new C29067Dmc(this, 3);
                C29962E3d c29962E3dA002 = C29962E3d.A00(c0k4A00, 25);
                C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(this, 66);
                C29962E3d c29962E3dA003 = C29962E3d.A00(this, 26);
                C22433AlX c22433AlXA0v4 = AbstractC22352AkD.A0v(this, 25);
                C22433AlX c22433AlXA0v5 = AbstractC22352AkD.A0v(this, 26);
                C24750yX.A0G(migColorSchemeA0o2, 2);
                C18O.A1M(fbUserSessionA0C, 3, c45761zkA0D2);
                C24780BlJ c24780BlJ2 = new C24780BlJ();
                c24780BlJ2.A02 = metaAiDigestItem;
                c24780BlJ2.A03 = migColorSchemeA0o2;
                c24780BlJ2.A00 = fbUserSessionA0C;
                c24780BlJ2.A01 = c45761zkA0D2;
                c24780BlJ2.A09 = c29067Dmc;
                c24780BlJ2.A08 = c29962E3dA002;
                c24780BlJ2.A04 = c22615AoZA0w2;
                c24780BlJ2.A05 = c29962E3dA003;
                c24780BlJ2.A06 = c22433AlXA0v4;
                c24780BlJ2.A07 = c22433AlXA0v5;
                c24780BlJ = c24780BlJ2;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24780BlJ);
            C43961wV c43961wVA0a = AbstractC22364AkP.A0a(view, R.id._name_removed__res_0x7f0b0e4c);
            this.A00 = c43961wVA0a;
            if (metaAiDigestItem.A02 == num) {
                c43961wVA0a.A04();
                C43961wV c43961wV = this.A00;
                if (c43961wV != null && (metaAiDigestComposerLayout = (MetaAiDigestComposerLayout) c43961wV.A01()) != null) {
                    MetaAiDigestFacepileItem metaAiDigestFacepileItem = (MetaAiDigestFacepileItem) AbstractC12100Xa.A0a(metaAiDigestItem.A07, 0);
                    String str = metaAiDigestFacepileItem != null ? metaAiDigestFacepileItem.A01 : null;
                    LifecycleCoroutineScope lifecycleCoroutineScopeA0D = AbstractC22355AkG.A0D(this);
                    FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(this.A03);
                    if (str == null) {
                        throw C18N.A0j();
                    }
                    C24750yX.A0G(fbUserSessionA0C2, 1);
                    metaAiDigestComposerLayout.A0D = lifecycleCoroutineScopeA0D;
                    metaAiDigestComposerLayout.A00 = fbUserSessionA0C2;
                    metaAiDigestComposerLayout.A0C = str;
                    Context contextA0B = AbstractC93734aB.A0B(metaAiDigestComposerLayout);
                    CYX cyx = new CYX();
                    cyx.A00 = fbUserSessionA0C2;
                    cyx.A05 = AbstractC93754aD.A10();
                    cyx.A01 = C273318u.A01(contextA0B, 99188);
                    cyx.A04 = C27791Ba.A00(contextA0B, 65901);
                    cyx.A02 = C27791Ba.A00(contextA0B, 69572);
                    cyx.A03 = AbstractC29061Hl.A02(fbUserSessionA0C2, 49653);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    metaAiDigestComposerLayout.A01 = cyx;
                    metaAiDigestComposerLayout.A02 = new C22518Amw(this, 1);
                }
            } else {
                c43961wVA0a.A03();
            }
        }
        C22436Ala.A03(this, AbstractC22355AkG.A0D(this), 15);
    }
}
