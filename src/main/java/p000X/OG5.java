package p000X;

import android.widget.RelativeLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia;
import com.facebook.quicksilver.common.sharing.InstantGameShareMedia;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class OG5 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverFragment$BaseViewEventListener$onShareAsync$1";
    public final /* synthetic */ Nz9 A00;
    public final /* synthetic */ LT8 A01;
    public final /* synthetic */ InstantGameShareMedia A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ boolean A08;

    public OG5(Nz9 nz9, LT8 lt8, InstantGameShareMedia instantGameShareMedia, String str, String str2, String str3, String str4, String str5, boolean z) {
        this.A01 = lt8;
        this.A00 = nz9;
        this.A05 = str;
        this.A02 = instantGameShareMedia;
        this.A07 = str2;
        this.A03 = str3;
        this.A04 = str4;
        this.A06 = str5;
        this.A08 = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        LT8 lt8 = this.A01;
        NH0 nh0 = lt8.A0E;
        C48215Mw4 c48215Mw4 = nh0 != null ? nh0.A09 : null;
        if (lt8.getActivity() == null || c48215Mw4 == null) {
            return;
        }
        C37342HoG c37342HoG = new C37342HoG(lt8.requireActivity());
        if (lt8.A0H != null) {
            lt8.A0G = new C40965JZu(this.A00.A00, c37342HoG);
        }
        C40965JZu c40965JZu = lt8.A0G;
        if (c40965JZu != null) {
            c40965JZu.A00 = lt8.getActivity();
            NH0 nh02 = lt8.A0E;
            c40965JZu.A01 = nh02 != null ? nh02.A0G : null;
            c37342HoG.A02 = new C49793Nyw(lt8);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        C273418w.A07(lt8.A0j).A06(new M00(layoutParams, lt8));
        C40965JZu c40965JZu2 = lt8.A0G;
        if (c40965JZu2 != null) {
            FbUserSession fbUserSession = this.A00.A00;
            AbstractC40275J7u abstractC40275J7u = lt8.A0I;
            String str = this.A05;
            String str2 = c48215Mw4.A0f;
            InstantGameShareMedia instantGameShareMedia = this.A02;
            C24750yX.A0K(instantGameShareMedia, "null cannot be cast to non-null type com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia");
            c40965JZu2.A02(fbUserSession, abstractC40275J7u, str, str2, ((InstantGameImageShareMedia) instantGameShareMedia).A00, this.A07, this.A03, this.A04, this.A06, this.A08);
        }
    }
}
