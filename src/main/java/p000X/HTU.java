package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.facebook.messaging.business.inboxads.plugins.inboxads.itemsupplier.InboxAdsItemSupplierImplementation;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class HTU implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f2108$t;
    public final Object A00;

    public HTU(Object obj, int i) {
        this.f2108$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) throws Resources.NotFoundException {
        int iA00;
        int i;
        switch (this.f2108$t) {
            case 0:
                iA00 = C0D8.A00(1951102955);
                C38271IEe c38271IEe = (C38271IEe) this.A00;
                ImmutableList immutableList = C38271IEe.A0A;
                C4EB c4eb = c38271IEe.A01;
                if (c4eb != null) {
                    c4eb.DGl();
                }
                i = -118768427;
                break;
            case 1:
                iA00 = C0D8.A00(263160052);
                C38271IEe c38271IEe2 = (C38271IEe) this.A00;
                ImmutableList immutableList2 = C38271IEe.A0A;
                C4EB c4eb2 = c38271IEe2.A01;
                if (c4eb2 != null) {
                    c4eb2.DGl();
                }
                i = -195495152;
                break;
            case 2:
                iA00 = C0D8.A00(-1417715089);
                C36851iT c36851iT = (C36851iT) this.A00;
                boolean zA00 = C36851iT.A00(c36851iT);
                if (c36851iT.A07 != zA00) {
                    c36851iT.A07 = zA00;
                    C62112rg c62112rgA0A = C18O.A0A(C36831iR.A00((C36831iR) C273418w.A0D(c36851iT.A03)), C18M.A00(1412));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A5N("is_ad_unit_hidden", Boolean.valueOf(zA00));
                        c62112rgA0A.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
                        c62112rgA0A.Beo();
                    }
                    C36981ii c36981ii = c36851iT.A06;
                    if (c36981ii != null) {
                        InboxAdsItemSupplierImplementation inboxAdsItemSupplierImplementation = c36981ii.A00;
                        InboxAdsItemSupplierImplementation.A00(inboxAdsItemSupplierImplementation.A03, inboxAdsItemSupplierImplementation, "Inbox ads zero rating changed");
                    }
                }
                i = 122935473;
                break;
            case 3:
                iA00 = C0D8.A00(1822332447);
                C37807Hxp c37807Hxp = (C37807Hxp) this.A00;
                C37807Hxp.A03(c37807Hxp);
                C37807Hxp.A04(c37807Hxp);
                i = 1144432515;
                break;
            case 4:
                iA00 = C0D8.A00(1692513111);
                Iterator<String> it = intent.getStringArrayListExtra("user_prefs_delta_keys").iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = 1641025159;
                        break;
                    } else {
                        if (AbstractC165597oP.A00(183).equals(it.next())) {
                            C39224Ijo c39224Ijo = (C39224Ijo) this.A00;
                            if (c39224Ijo.A0G != null && c39224Ijo.A01 != ((C201289gp) c39224Ijo.A0M.get()).A00()) {
                                C39224Ijo.A00(c39224Ijo);
                            }
                            i = -496832559;
                            break;
                        }
                    }
                }
                break;
            case 5:
                iA00 = C0D8.A00(-784706892);
                C34406GPw.A01((C34406GPw) this.A00);
                i = 682174668;
                break;
            default:
                iA00 = C0D8.A00(-940303700);
                C36481HUy c36481HUy = (C36481HUy) this.A00;
                c36481HUy.A02 = c36481HUy.A05.A0B(null, false);
                i = -1100154527;
                break;
        }
        C0D8.A01(i, iA00);
    }
}
