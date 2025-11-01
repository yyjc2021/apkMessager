package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;

/* renamed from: X.GgO, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34847GgO implements HMQ {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ G9Y A01;
    public final /* synthetic */ C27501CwE A02;
    public final /* synthetic */ InterfaceC36408HRi A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public C34847GgO(FbUserSession fbUserSession, G9Y g9y, C27501CwE c27501CwE, InterfaceC36408HRi interfaceC36408HRi, String str, String str2, String str3, String str4, String str5) {
        this.A01 = g9y;
        this.A00 = fbUserSession;
        this.A08 = str;
        this.A03 = interfaceC36408HRi;
        this.A05 = str2;
        this.A06 = str3;
        this.A02 = c27501CwE;
        this.A04 = str4;
        this.A07 = str5;
    }

    @Override // p000X.HMQ
    public void CaN(I04 i04) {
        String str = this.A08;
        InterfaceC36408HRi interfaceC36408HRi = this.A03;
        EIM eimAyG = interfaceC36408HRi.AyG();
        String str2 = eimAyG != null ? eimAyG.A05 : null;
        String strAaJ = interfaceC36408HRi.AaJ();
        String str3 = this.A05;
        String str4 = this.A06;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "visit_profile_from_fb_stories_tag");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("viewer_session_id", str);
            c62112rgA0A.A7f("client_viewer_session_id", str);
            c62112rgA0A.A7f("media_id", str2);
            ECH.A1G(c62112rgA0A, "story_owner", strAaJ, str3);
            c62112rgA0A.A7f("target_id", str4);
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "snacks_actions");
            c62112rgA0A.Beo();
        }
        C27501CwE c27501CwE = this.A02;
        String strLocaleSafe = this.A04;
        if (!"PAGE".equals(this.A07)) {
            MontageViewerFragment.A0X(c27501CwE.A01, C18N.A0a(str4));
            return;
        }
        String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/%s", str4);
        if (strLocaleSafe == null && (strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0t, str4)) == null) {
            return;
        }
        try {
            if (C0C4.A04(strLocaleSafe) != null) {
                MontageViewerFragment montageViewerFragment = c27501CwE.A01;
                C45611zV c45611zV = (C45611zV) montageViewerFragment.A1E.get();
                FbUserSession fbUserSessionA0K = ECF.A0K(montageViewerFragment);
                Integer num = C0RG.A06;
                Context context = montageViewerFragment.getContext();
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(strLocaleSafe);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                c45611zV.A0C(context, uriA04, Uri.parse(strLocaleSafe2), fbUserSessionA0K, num);
            }
        } catch (SecurityException | UnsupportedOperationException unused2) {
        }
    }
}
