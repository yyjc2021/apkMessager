package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.fbavatar.FbAvatarEditorBaseActivity;
import com.facebook.fbavatar.navigation.NavigationParams;
import com.google.common.collect.ImmutableList;

/* renamed from: X.N2k */
/* loaded from: classes9.dex */
public final class C48393N2k {
    public C47914MqP A00;

    public final void A00() {
        C47914MqP c47914MqP = this.A00;
        if (c47914MqP == null) {
            C24750yX.A0O("delegate");
            throw C0RU.createAndThrow();
        }
        Context context = C48674NGj.A00(c47914MqP.A00).A00;
        C24750yX.A0K(context, "null cannot be cast to non-null type com.facebook.fbavatar.FbAvatarEditorBaseActivity");
        ((FbAvatarEditorBaseActivity) context).A3G();
    }

    public final void A01() {
        C47914MqP c47914MqP = this.A00;
        if (c47914MqP == null) {
            C24750yX.A0O("delegate");
            throw C0RU.createAndThrow();
        }
        C48674NGj c48674NGj = c47914MqP.A01;
        NavigationParams navigationParams = c48674NGj.A02;
        C48182MvS c48182MvS = new C48182MvS();
        C2N6.A06(navigationParams);
        if (navigationParams == null) {
            throw AnonymousClass001.A0R("mInitialCategoryId");
        }
        c48182MvS.A00 = navigationParams.A00;
        c48182MvS.A05 = navigationParams.A05;
        c48182MvS.A01 = navigationParams.A01;
        c48182MvS.A02 = navigationParams.A02;
        c48182MvS.A03 = navigationParams.A03;
        c48182MvS.A04 = navigationParams.A04;
        c48182MvS.A06 = navigationParams.A06;
        c48182MvS.A07 = navigationParams.A07;
        c48182MvS.A05 = false;
        NavigationParams navigationParams2 = new NavigationParams(c48182MvS);
        c48674NGj.A02 = navigationParams2;
        String str = navigationParams2.A03;
        C24750yX.A0C(str);
        String str2 = c48674NGj.A02.A04;
        C48674NGj c48674NGj2 = c47914MqP.A01;
        c48674NGj2.A05("editor_from_home", str, str2, null, null, 6, Math.max(((N1O) C273418w.A0D(c48674NGj2.A05)).A00(c48674NGj2.A02.A00), 0));
    }

    public final void A02(ImmutableList immutableList) {
        C47914MqP c47914MqP = this.A00;
        if (c47914MqP == null) {
            C24750yX.A0O("delegate");
            throw C0RU.createAndThrow();
        }
        C48392N2j c48392N2jA00 = C48674NGj.A00(c47914MqP.A01);
        C37774HxE c37774HxE = new C37774HxE();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("source_location", 1);
        bundleA0G.putStringArrayList("new_stickers_template_ids", AnonymousClass001.A0v(immutableList));
        bundleA0G.putBoolean("show_exit_button", false);
        c37774HxE.setArguments(bundleA0G);
        c48392N2jA00.A02(c37774HxE, null, 1, true);
    }
}
