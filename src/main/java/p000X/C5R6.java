package p000X;

import com.facebook.sync.analytics.FullRefreshReason;

/* renamed from: X.5R6 */
/* loaded from: classes4.dex */
public final class C5R6 {
    public final C0M4 A03 = C271818c.A00(65723);
    public final C0M4 A01 = AbstractC93744aC.A0H();
    public final C1XE A02 = (C1XE) C272118f.A01(114737);
    public final C0M4 A00 = C271818c.A00(16750);

    public void A00(C2R7 c2r7, FLP flp) {
        c2r7.A0A(flp, "queue_type");
        c2r7.A0E("pigeon_reserved_keyword_module", "android_sync");
        C193319Ah.A00((C35291fi) this.A03.get()).A03(c2r7);
    }

    public void A01(FullRefreshReason fullRefreshReason, FLP flp) {
        C1XE c1xe = this.A02;
        C28R c28r = AbstractC71243Pk.A02;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("full_refresh (");
        sbA0k.append(flp.apiString);
        c1xe.A04(c28r, AnonymousClass001.A0Z(fullRefreshReason, "): ", sbA0k));
        C2R7 c2r7 = new C2R7(C18M.A00(2152));
        c2r7.A0E("queue_type", flp.apiString);
        c2r7.A0E("reason_type", fullRefreshReason.A00.name());
        c2r7.A0E("reason_msg", fullRefreshReason.A01);
        c2r7.A0E("pigeon_reserved_keyword_module", "android_sync");
        C193319Ah.A00((C35291fi) this.A03.get()).A03(c2r7);
    }
}
