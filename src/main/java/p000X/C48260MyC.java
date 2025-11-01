package p000X;

import com.facebook.messaging.payments.plugins.core.threadsettingssecondarydata.ThreadSettingsPaymentInfoData;
import redex.C$StoreFenceHelper;

/* renamed from: X.MyC, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48260MyC {
    public final /* synthetic */ ThreadSettingsPaymentInfoData A00;

    public C48260MyC(ThreadSettingsPaymentInfoData threadSettingsPaymentInfoData) {
        this.A00 = threadSettingsPaymentInfoData;
    }

    public final void A00(String str, String str2) {
        C34131G8i c34131G8i = this.A00.A04;
        C46802MQq c46802MQq = new C46802MQq();
        c46802MQq.A00 = str;
        c46802MQq.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c34131G8i.A00(c46802MQq, null);
    }
}
