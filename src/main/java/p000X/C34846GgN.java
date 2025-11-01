package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.GgN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34846GgN implements HMQ {

    /* renamed from: $t */
    public final int f1832$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    public C34846GgN(Object obj, Object obj2, Object obj3, Object obj4, String str, String str2, int i) {
        this.f1832$t = i;
        this.A03 = obj4;
        this.A02 = obj;
        this.A04 = str;
        this.A05 = str2;
        this.A01 = obj3;
        this.A00 = obj2;
    }

    @Override // p000X.HMQ
    public void CaN(I04 i04) {
        if (this.f1832$t != 0) {
            C34302GHg c34302GHg = (C34302GHg) this.A03;
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            String str = this.A04;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            String str2 = this.A05;
            C34302GHg.A00(fbUserSession, c34302GHg, "location_sticker_popover_tapped", str);
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0t, str2);
            String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/%s", str2);
            ((C45611zV) this.A01).A0E(AbstractC22354AkF.A03(this.A00), AbstractC93734aB.A0G(strLocaleSafe), Uri.parse(strLocaleSafe2), fbUserSession, C0RG.A03);
            return;
        }
        String str3 = this.A05;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "stories_fundraiser_sticker_consumption_click");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("fundraiser_sticker_id", str3);
            c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, "messenger_stories");
            c62112rgA0A.Beo();
        }
        String str4 = this.A04;
        if (str4 != null) {
            C27501CwE c27501CwE = (C27501CwE) this.A00;
            String strLocaleSafe3 = StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/donate/%1$s?fundraiser_source=%2$s", str4, "messenger_stories");
            String strLocaleSafe4 = StringFormatUtil.formatStrLocaleSafe("donate/?fundraiser_campaign_id=%1$s&source=%2$s", str4, "messenger_stories");
            MontageViewerFragment montageViewerFragment = c27501CwE.A01;
            ((C45611zV) montageViewerFragment.A1E.get()).A0C(montageViewerFragment.getContext(), AbstractC93734aB.A0H(strLocaleSafe4), Uri.parse(strLocaleSafe3), ECF.A0K(montageViewerFragment), C0RG.A0u);
            EGJ egjA0B = MontageViewerFragment.A0B(montageViewerFragment);
            if (egjA0B != null) {
                egjA0B.A1b();
            }
        }
    }
}
