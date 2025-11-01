package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.GKo */
/* loaded from: classes7.dex */
public final class C34375GKo {
    public final C273418w A00 = ECG.A0G();
    public final FbDataConnectionManager A01 = (FbDataConnectionManager) C272118f.A01(16831);

    private final void A00(Pi8 pi8, FbUserSession fbUserSession, C2L6 c2l6, Integer num, String str, List list, long j) {
        String str2;
        C55592e6 c55592e6 = (C55592e6) AbstractC29061Hl.A06(fbUserSession, 65831);
        C2R7 c2r7A0H = ECF.A0H("pages_event");
        c2r7A0H.A0E("pigeon_reserved_keyword_module", "pages_public_view");
        c2r7A0H.A0D("page_id", j);
        switch (num.intValue()) {
            case 1:
                str2 = "CLICK";
                break;
            case 2:
                str2 = "CREATE";
                break;
            case 3:
                str2 = "DELETE";
                break;
            case 4:
                str2 = "DRAG";
                break;
            case 5:
                str2 = "HOVER";
                break;
            default:
                str2 = "IMPRESSION";
                break;
        }
        c2r7A0H.A0E("event", str2);
        c2r7A0H.A0E(AbstractC44809L6o.A00(118), pi8.name());
        c2r7A0H.A0E(C18M.A00(83), this.A01.A06().name());
        c2r7A0H.A0E("attribution_id_v2", c55592e6.A0A());
        c2r7A0H.A0E(AbstractC76793hO.A00(30), str);
        if (list != null && !list.isEmpty()) {
            C77173i9 c77173i9A0i = ECG.A0i();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c77173i9A0i.A0i(AnonymousClass001.A0h(it));
            }
            c2r7A0H.A09(c77173i9A0i, QplEventsProvider.TAG_IDENTIFIER);
        }
        if (c2l6 != null) {
            c2r7A0H.A09(c2l6, "extra_data");
        }
        C35291fi c35291fiA08 = ECH.A08(this.A00);
        if (C30482EPn.A00 == null) {
            synchronized (C30482EPn.class) {
                if (C30482EPn.A00 == null) {
                    C30482EPn.A00 = new C30482EPn(c35291fiA08);
                }
            }
        }
        C30482EPn.A00.A03(c2r7A0H);
    }

    public final void A01(Pi8 pi8, C2L6 c2l6, Integer num, String str, List list, long j) {
        C24750yX.A0G(num, 1);
        A00(pi8, C18P.A0K(), c2l6, num, str, list, j);
    }

    public final void A02(Pi8 pi8, Integer num, String str, Map map, long j) {
        C24750yX.A0G(num, 1);
        if (map == null || map.isEmpty()) {
            A00(pi8, C18P.A0K(), null, num, str, null, j);
            return;
        }
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            AbstractC93764aE.A11(c2l6A0v, itA12);
        }
        A01(pi8, c2l6A0v, num, str, null, j);
    }
}
