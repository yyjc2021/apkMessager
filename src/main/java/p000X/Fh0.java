package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.MoreObjects;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class Fh0 {
    public int A00;
    public EnumC28011By A01;
    public C34303GHh A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                Fh0 fh0 = (Fh0) obj;
                if (this.A00 != fh0.A00 || this.A01 != fh0.A01 || this.A02 != fh0.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A00), null, this.A01, this.A02});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        int i = this.A00;
        stringHelper.add("changeType", i != 1 ? i != 2 ? i != 4 ? i != 7 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "CHANGE_TYPE_ALL" : "CHANGE_TYPE_THREAD_READ" : "CHANGE_TYPE_THREAD_REMOVED" : "CHANGE_TYPE_THREAD_UPDATED");
        stringHelper.add("threadKey", (Object) null);
        stringHelper.add("folderName", this.A01);
        stringHelper.add("observer", this.A02);
        return stringHelper.toString();
    }
}
