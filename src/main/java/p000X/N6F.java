package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public abstract class N6F {
    public static final void A00(Context context, String str, String str2) {
        C24750yX.A0G(context, 4);
        N3I n3i = new N3I(AbstractC165597oP.A00(464));
        n3i.A02("offer_item_id", str);
        n3i.A02("should_hide_footer", "true");
        if (str2 != null) {
            n3i.A02("entry_point", str2);
        }
        C44827L7j.A08(context, n3i);
    }

    public static final void A01(Context context, String str, String str2, boolean z, boolean z2) {
        C24750yX.A0G(context, 1);
        N3I n3i = new N3I("com.bloks.www.p2p.payment.referraldetails");
        n3i.A02("is_receiver", Boolean.valueOf(z).toString());
        n3i.A02("force_accept", Boolean.valueOf(z2).toString());
        if (str != null) {
            n3i.A02("referral_id", str);
        }
        if (str2 != null) {
            n3i.A02("entry_point", str2);
        }
        C44827L7j.A08(context, n3i);
    }
}
