package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.AdsConversionsQPData;
import com.facebook.messaging.nativepagereply.plugins.orders.threadviewbanner.BusinessInboxOrdersUpsellBanner;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.Nra */
/* loaded from: classes9.dex */
public final class C49619Nra implements E8G {

    /* renamed from: $t */
    public final int f2902$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C49619Nra(int i, Object obj, Object obj2, Object obj3) {
        this.f2902$t = i;
        this.A00 = obj3;
        this.A02 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.E8G
    public final void onDismiss() {
        if (3 - this.f2902$t != 0) {
            NM5 nm5 = (NM5) this.A00;
            nm5.A06(null);
            if (AbstractC33474FqD.A00(nm5.A0B.dismissAction)) {
                LC1 lc1 = (LC1) this.A01;
                nm5.A03();
                lc1.A00();
                return;
            }
            return;
        }
        BusinessInboxOrdersUpsellBanner businessInboxOrdersUpsellBanner = (BusinessInboxOrdersUpsellBanner) this.A02;
        C47766Mnq c47766Mnq = (C47766Mnq) C273418w.A0D(businessInboxOrdersUpsellBanner.A02);
        ThreadKey threadKey = (ThreadKey) this.A01;
        long j = threadKey.A05;
        long j2 = threadKey.A02;
        AdsConversionsQPData adsConversionsQPData = (AdsConversionsQPData) this.A00;
        String str = adsConversionsQPData.A09;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c47766Mnq.A00), "smart_suggestion_dismiss");
        if (c62112rgA0A.isSampled()) {
            AbstractC44815L6u.A1C(c62112rgA0A, j, j2);
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f(TraceFieldType.RequestID, str);
            c62112rgA0A.A7f("channel", "MESSENGER");
            c62112rgA0A.Beo();
        }
        BusinessInboxOrdersUpsellBanner.A00(threadKey, adsConversionsQPData, businessInboxOrdersUpsellBanner);
    }
}
