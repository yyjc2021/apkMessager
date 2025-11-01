package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.help.plugins.helpcenter.mesetting.HelpSetting;
import com.facebook.messaging.storagemanagement.mediamanager.activity.MediaManagerActivity;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes6.dex */
public final class DRM implements UBW {

    /* renamed from: $t */
    public final int f1289$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public DRM(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f1289$t = i;
        this.A00 = obj;
        this.A05 = obj6;
        this.A02 = obj5;
        this.A04 = obj2;
        this.A03 = obj3;
        this.A01 = obj4;
    }

    @Override // p000X.UBW
    public final void onClick(View view) throws NumberFormatException {
        if (this.f1289$t == 0) {
            C1SJ c1sj = (C1SJ) AbstractC165617oR.A0o(this.A03);
            HelpSetting helpSetting = (HelpSetting) this.A05;
            FbUserSession fbUserSession = helpSetting.A01;
            c1sj.A0C(fbUserSession, "help_setting");
            ((C35221fa) AbstractC165617oR.A0o(this.A04)).A07(C18M.A00(77), "help_setting");
            C140926iV c140926iV = (C140926iV) AbstractC165617oR.A0o(this.A01);
            Context context = helpSetting.A00;
            C3JO c3jo = (C3JO) AbstractC165617oR.A0o(this.A00);
            C1D3 c1d3 = (C1D3) AbstractC165617oR.A0o(this.A02);
            C24750yX.A0I(c3jo, c1d3);
            Uri uriA0A = AbstractC22356AkH.A0A(new Uri.Builder().scheme("https").authority(c3jo.A00()).appendEncodedPath("mobile/messenger/help").appendQueryParameter(ECE.A00(94), "messenger").appendQueryParameter(ECE.A00(93), "me-setting"), "locale", c1d3.A01());
            C24750yX.A0C(uriA0A);
            c140926iV.A0M(context, uriA0A, fbUserSession, "HelpSetting.createSettingsRowItem");
            return;
        }
        C27171Cq2 c27171Cq2 = (C27171Cq2) AbstractC165617oR.A0o(this.A04);
        C0M4 c0m4 = ((C273418w) this.A03).A00;
        C27504CwJ c27504CwJ = (C27504CwJ) c0m4.get();
        String strA0q = AbstractC93754aD.A0q(C273418w.A0B(c27504CwJ.A00), AbstractC93754aD.A0a(c27504CwJ.A01, C1DM.A7i));
        Long l = c27171Cq2.A00;
        if (l != null) {
            AbstractC93744aC.A0O(c27171Cq2.A01).markPointWithEditor(l.longValue(), "THREAD_MANAGER_THREAD_CLICKED").addPointData("SORT_ORDER", strA0q).markerEditingCompleted();
        }
        C27504CwJ c27504CwJ2 = (C27504CwJ) c0m4.get();
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c27504CwJ2.A00);
        C28061Ce c28061Ce = C1DM.A7j;
        String strBGH = fbSharedPreferencesA0B.BGH(AbstractC93754aD.A0a(c27504CwJ2.A01, c28061Ce));
        if (strBGH == null) {
            strBGH = "";
        }
        C27504CwJ c27504CwJ3 = (C27504CwJ) c0m4.get();
        BQQ bqq = ((C24288BdN) this.A05).A01;
        String strA0i = AbstractC10760Rg.A0i(strBGH, ", ", bqq.A00);
        C24750yX.A0G(strA0i, 0);
        C48c c48cA0A = C273418w.A0A(c27504CwJ3.A00);
        c48cA0A.CkF(AbstractC93754aD.A0a(c27504CwJ3.A01, c28061Ce), strA0i);
        c48cA0A.commitImmediately();
        Context contextA09 = AbstractC22359AkK.A09(this.A02);
        Intent intentA0E = C18N.A0E(contextA09, MediaManagerActivity.class);
        intentA0E.putExtra("thread_pk_key", bqq.A03);
        intentA0E.putExtra("thread_name_key", bqq.A07);
        AbstractC22362AkN.A15(contextA09, intentA0E, (C273418w) this.A01);
    }
}
