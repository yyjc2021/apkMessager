package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Preconditions;

/* renamed from: X.3JW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3JW {
    public final Integer A00;
    public final String A01;
    public final Throwable A02;
    public final boolean A03;

    public C3JW(Integer num, String str, Throwable th, boolean z) {
        this.A02 = th;
        Preconditions.checkNotNull(num);
        this.A00 = num;
        this.A01 = str;
        this.A03 = z;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("exception=");
        Throwable th = this.A02;
        sbA0k.append(th != null ? th.getMessage() : StrictModeDI.empty);
        sbA0k.append(",errorDescription=");
        sbA0k.append(this.A01);
        sbA0k.append(",channel=");
        sbA0k.append(this.A00.intValue() != 0 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "MQTT");
        sbA0k.append(",success=");
        sbA0k.append(this.A03);
        return sbA0k.toString();
    }
}
