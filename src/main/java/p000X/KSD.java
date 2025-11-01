package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.photos.editing.photolayer.PhotoLayer;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KSD implements Runnable {
    public static final String __redex_internal_original_name = "PhotoLayerPresenter$render$1";
    public final /* synthetic */ C38795IaA A00;

    public KSD(C38795IaA c38795IaA) {
        this.A00 = c38795IaA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C38795IaA c38795IaA = this.A00;
        LithoView lithoView = c38795IaA.A02;
        AnonymousClass209 anonymousClass209 = new AnonymousClass209(lithoView.A0A);
        anonymousClass209.A08 = AnonymousClass050.A00(null, AnonymousClass050.defaultInstance, null, null, null, null, null, null, null, null, null, -33, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        lithoView.A12(anonymousClass209.A00());
        FbUserSession fbUserSession = c38795IaA.A00;
        PhotoLayer photoLayer = c38795IaA.A04;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c38795IaA.A01);
        C40659JNb c40659JNb = c38795IaA.A03;
        C18Q.A0W(fbUserSession, photoLayer, migColorSchemeA0o);
        C24395Bf6 c24395Bf6 = new C24395Bf6();
        c24395Bf6.A00 = fbUserSession;
        c24395Bf6.A02 = photoLayer;
        c24395Bf6.A03 = migColorSchemeA0o;
        c24395Bf6.A01 = c40659JNb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c24395Bf6);
    }
}
