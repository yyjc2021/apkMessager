package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.JmH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41712JmH {
    public long A00;
    public final C273418w A01 = C273518x.A00(65687);

    public static final UserFlowLogger A00(C41712JmH c41712JmH) {
        return AbstractC93744aC.A0O(c41712JmH.A01);
    }

    public final void A01(String str) {
        AbstractC93744aC.A0O(this.A01).flowMarkPoint(this.A00, str);
        AbstractC93744aC.A0O(this.A01).flowEndSuccess(this.A00);
        this.A00 = 0L;
    }

    public final void A02(String str) {
        AbstractC93744aC.A0O(this.A01).flowMarkPoint(this.A00, str);
    }
}
