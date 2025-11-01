package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.13l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C260113l extends AbstractC259913j {
    @Override // p000X.AbstractC259913j
    public String A00() {
        return "com.facebook.rti.mqtt.ACTION_WORK_SWITCH";
    }

    @Override // p000X.AbstractC259913j
    public String A01() {
        return "WorkConnectionConfigOverrides";
    }

    @Override // p000X.AbstractC259913j
    public Set A02() {
        return Collections.unmodifiableSet(AnonymousClass001.A0y(new String[]{"facebook.com", "workplace.com"}));
    }

    @Override // p000X.AbstractC259913j
    public void A03() {
    }

    @Override // p000X.AbstractC259913j
    public void A05(String str, String str2) {
        C11S c11sAQE = AbstractC07930Cw.A00(this.A01, this.A05, C0RG.A08).AQE();
        if (str != null) {
            c11sAQE.CkG("work_last_host", str);
        }
        if (str2 != null) {
            c11sAQE.CkG("work_last_analytics_endpoint", str2);
        }
        c11sAQE.AGz();
    }

    @Override // p000X.C12D
    public Integer BDd() {
        return null;
    }
}
