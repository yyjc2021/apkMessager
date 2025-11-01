package p000X;

import android.content.Context;

/* renamed from: X.0Cu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C07910Cu extends AbstractC259913j {
    public final C07900Ct A00;

    public C07910Cu(Context context, C0NH c0nh, C07870Cq c07870Cq, C07900Ct c07900Ct, C0NB c0nb, Integer num) {
        super(context, c0nh, c07870Cq, c0nb, num);
        this.A00 = c07900Ct;
        Context context2 = this.A01;
        if (c07870Cq.A00(context2, "com.instagram.lite").getBoolean("use_instagram_free_endpoint_fbns", false)) {
            return;
        }
        C11T c11tA00 = this.A05.A00(context2, AbstractC10760Rg.A0Z("rti.mqtt.", AbstractC07930Cw.A01(C0RG.A08)));
        if (System.currentTimeMillis() - c11tA00.getLong("zero_rating_last_host_timestamp", 0L) < 86400000) {
            this.A07 = c11tA00.getString("zero_rating_last_host", "");
        }
    }

    @Override // p000X.AbstractC259913j
    public String A00() {
        return "com.facebook.rti.mqtt.ACTION_ZR_SWITCH";
    }

    @Override // p000X.AbstractC259913j
    public String A01() {
        return "ZeroRatingConnectionConfigOverrides";
    }

    @Override // p000X.AbstractC259913j
    public void A05(String str, String str2) {
        C07870Cq c07870Cq;
        if (str == null || (c07870Cq = this.A05) == null || str.isEmpty()) {
            return;
        }
        C11S c11sAQE = AbstractC07930Cw.A00(this.A01, c07870Cq, C0RG.A08).AQE();
        c11sAQE.CkG("zero_rating_last_host", str);
        c11sAQE.CkC("zero_rating_last_host_timestamp", System.currentTimeMillis());
        c11sAQE.AGz();
    }

    @Override // p000X.C12D
    public Integer BDd() {
        return null;
    }
}
