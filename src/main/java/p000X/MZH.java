package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public final class MZH {
    public Context A00;
    public C273418w A01;

    public final void A00(Double d, String str, long j) {
        C24750yX.A0G(str, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "fb_threads_social_proof_tap");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("container_module", "fb_threads_social_proof_preloads");
            c62112rgA0A.A0J("media_id");
            c62112rgA0A.A7f("interaction_source", str);
            c62112rgA0A.A6X("social_proof_friends", Long.valueOf(j));
            c62112rgA0A.A5g("sum_duration_ms", d);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(String str, long j) {
        C24750yX.A0G(str, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "fb_threads_social_proof_impression");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("container_module", "fb_threads_social_proof_preloads");
            c62112rgA0A.A0J("media_id");
            c62112rgA0A.A7f("interaction_source", str);
            c62112rgA0A.A6X("social_proof_friends", Long.valueOf(j));
            c62112rgA0A.Beo();
        }
    }

    public final void A02(String str, String str2, String str3, String str4, String str5) {
        C24750yX.A0G(str5, 5);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "preloads_install_funnel_redirect");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("package_name", "com.instagram.barcelona");
            c62112rgA0A.A7f("utm_source", str);
            c62112rgA0A.A7f("utm_medium", str2);
            c62112rgA0A.A7f("utm_campaign", str3);
            c62112rgA0A.A7f("utm_impression_id", str4);
            c62112rgA0A.A7f("waterfall_id", str4);
            c62112rgA0A.A7f("redirect_destination", "play_store");
            c62112rgA0A.A7f("redirect_reason", str5);
            c62112rgA0A.Beo();
        }
    }
}
