package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Set;

/* renamed from: X.NLu */
/* loaded from: classes9.dex */
public final class C48707NLu {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public Set A07;

    public static final C49946O5f A00(String str) {
        C36537HXq c36537HXq = new C36537HXq(null, 13784, 10);
        c36537HXq.A06.put(45, str);
        C48198Mvn c48198Mvn = new C48198Mvn();
        c48198Mvn.A06 = c36537HXq;
        return new C49946O5f(c48198Mvn);
    }

    private final String A01() {
        C273418w.A0G(this.A05);
        FbUserSession fbUserSession = this.A00;
        return C18N.A1V(C1DO.A0A, C1CO.A0A(fbUserSession), 36325355920906547L) ? C18O.A0k(C273418w.A09(this.A05), 36888305874503447L) : ((FbUserSessionImpl) fbUserSession).A02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [boolean] */
    public static final void A02(Context context, C48707NLu c48707NLu, CLQ clq, EnumC25889CIj enumC25889CIj, String str, boolean z) {
        HashMap mapA0w;
        HashMap mapA0w2;
        C49946O5f c49946O5fA00;
        HashMap mapA01;
        String str2;
        ?? A1a = AbstractC22361AkM.A1a(context, clq, enumC25889CIj);
        C1tP c1tP = (C1tP) C273418w.A0D(c48707NLu.A02);
        FbUserSession fbUserSession = c48707NLu.A00;
        if (c1tP.A02(fbUserSession, A1a) || clq == CLQ.A08) {
            if (z) {
                ((C3LC) C273418w.A0D(c48707NLu.A01)).A01(fbUserSession, clq, enumC25889CIj);
            }
            if (enumC25889CIj == EnumC25889CIj.A02) {
                C273418w.A0C(c48707NLu.A06).markerStart(9903568, 111);
                HashMap mapA0w3 = AnonymousClass001.A0w();
                mapA0w = AnonymousClass001.A0w();
                mapA0w2 = AnonymousClass001.A0w();
                BitSet bitSetA1D = AbstractC93734aB.A1D(A1a == true ? 1 : 0);
                mapA0w3.put("page_id", c48707NLu.A01());
                bitSetA1D.set(0);
                mapA0w3.put("boosted_item_picker", "boosted_post_picker");
                mapA0w3.put("entry_point", clq.serverValue);
                mapA0w3.put("target_id", str);
                AbstractC93734aB.A1T("qpl_instance_id", mapA0w3, 111L);
                c49946O5fA00 = A00("bloks_lwi_ad_creation_base_client");
                if (bitSetA1D.nextClearBit(0) < A1a) {
                    throw AnonymousClass001.A0P("Missing Required Props");
                }
                mapA01 = C3K5.A01(mapA0w3);
                str2 = "com.bloks.www.ads.legos.messenger.create_ad";
            } else {
                if (enumC25889CIj != EnumC25889CIj.A03) {
                    return;
                }
                C273418w.A0G(c48707NLu.A02);
                if (!C18N.A1X(C1CO.A0B(c48707NLu.A00, 0), 36320055931322309L)) {
                    return;
                }
                C273418w.A0C(c48707NLu.A06).markerStart(9900226, 222);
                HashMap mapA0w4 = AnonymousClass001.A0w();
                mapA0w = AnonymousClass001.A0w();
                mapA0w2 = AnonymousClass001.A0w();
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(A1a == true ? 1 : 0);
                mapA0w4.put("page_id", c48707NLu.A01());
                bitSetA1D2.set(0);
                mapA0w4.put("entry_point", clq.serverValue);
                mapA0w4.put("target_id", str);
                AbstractC93734aB.A1T("qpl_instance_id", mapA0w4, 222L);
                c49946O5fA00 = A00("bloks_lwi_ads_management_base_client");
                if (bitSetA1D2.nextClearBit(0) < A1a) {
                    throw AnonymousClass001.A0P("Missing Required Props");
                }
                mapA01 = C3K5.A01(mapA0w4);
                str2 = "com.bloks.www.ads.legos.messenger.manage_ad";
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            HashMap mapA0w5 = AnonymousClass001.A0w();
            mapA0w5.putAll(mapA0w2);
            L7Y.A02(context, c49946O5fA00, str2, arrayListA0t, mapA0w5, mapA0w, mapA01);
        }
    }

    public final String A03(Context context, CLQ clq) {
        String str;
        C24750yX.A0G(context, 0);
        Intent launchIntentForPackage = ((PackageManager) C273418w.A0D(this.A04)).getLaunchIntentForPackage("com.facebook.adsmanager");
        if (launchIntentForPackage != null) {
            C09a.A00().A0B().A0B(context, launchIntentForPackage);
            str = "ads_manager_app";
        } else {
            ((C111455Kn) C273418w.A0D(this.A03)).A06(context, "com.facebook.adsmanager");
            str = "ads_manager_playstore";
        }
        ((C3LC) C273418w.A0D(this.A01)).A01(this.A00, clq, EnumC25889CIj.A02);
        return str;
    }

    public final void A04(Context context, CLQ clq) {
        C24750yX.A0G(context, 0);
        if (((C1tP) C273418w.A0D(this.A02)).A02(this.A00, true) || clq == CLQ.A08) {
            A05(context, clq);
        }
    }

    public final void A05(Context context, CLQ clq) {
        Set set = this.A07;
        if (set.isEmpty()) {
            HXU.A00(context);
        }
        if (set.contains(clq)) {
            return;
        }
        set.add(clq);
        HashMap mapA0w = AnonymousClass001.A0w();
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        mapA0w.put("page_id", A01());
        bitSetA1D.set(0);
        mapA0w.put("boosted_item_picker", "boosted_post_picker");
        mapA0w.put("entry_point", clq.serverValue);
        AbstractC93734aB.A1T("qpl_instance_id", mapA0w, 111L);
        A00("bloks_lwi_ad_creation_base_client");
        if (bitSetA1D.nextClearBit(0) < 1) {
            throw AnonymousClass001.A0P("Missing Required Props");
        }
        AbstractC48679NHa.A02(context, "com.bloks.www.ads.legos.messenger.create_ad", null, C3K5.A01(mapA0w), 360L);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(1);
        mapA0w2.put("page_id", A01());
        bitSetA1D2.set(0);
        mapA0w2.put("entry_point", clq.serverValue);
        AbstractC93734aB.A1T("qpl_instance_id", mapA0w2, 222L);
        A00("bloks_lwi_ads_management_base_client");
        if (bitSetA1D2.nextClearBit(0) < 1) {
            throw AnonymousClass001.A0P("Missing Required Props");
        }
        AbstractC48679NHa.A02(context, "com.bloks.www.ads.legos.messenger.manage_ad", null, C3K5.A01(mapA0w2), 360L);
        C273418w.A0G(this.A02);
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC272018e.A05(67912);
        if (C18N.A1X(C1CO.A08(), 36320055931453383L) || C18N.A1X(C1CO.A08(), 36325355921365303L)) {
            LAo lAoA00 = AbstractC44889LAi.A00(context, fbUserSession);
            HashMap mapA0w3 = AnonymousClass001.A0w();
            HashMap mapA0w4 = AnonymousClass001.A0w();
            BitSet bitSetA1D3 = AbstractC93734aB.A1D(1);
            mapA0w3.put("page_id", A01());
            bitSetA1D3.set(0);
            C49943O5c c49943O5c = new C49943O5c(5);
            if (bitSetA1D3.nextClearBit(0) < 1) {
                throw AnonymousClass001.A0P("Missing Required Props");
            }
            AbstractC165637oT.A0s(c49943O5c, "com.bloks.www.ads.legos.async_action.post_picker.prefetch", mapA0w3, mapA0w4).A00(context, lAoA00);
        }
    }
}
