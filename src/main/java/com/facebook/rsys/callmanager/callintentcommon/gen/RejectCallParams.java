package com.facebook.rsys.callmanager.callintentcommon.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.callintent.gen.CallIntent;
import p000X.AbstractC165597oP;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class RejectCallParams {
    public static InterfaceC881448s CONVERTER = S1J.A00(6);
    public static long sMcfTypeId;
    public final CallIntent callIntent;
    public final int reason;
    public final boolean shouldInformPeer;
    public final String subReason;

    public class Builder {
        public CallIntent callIntent;
        public int reason;
        public boolean shouldInformPeer;
        public String subReason;

        public RejectCallParams build() {
            return new RejectCallParams(this);
        }
    }

    public RejectCallParams(Builder builder) {
        C1RM.A00(builder.callIntent);
        AbstractC56225RyY.A15(builder.reason);
        C1RM.A00(builder.subReason);
        AbstractC165607oQ.A1W(builder.shouldInformPeer);
        this.callIntent = builder.callIntent;
        this.reason = builder.reason;
        this.subReason = builder.subReason;
        this.shouldInformPeer = builder.shouldInformPeer;
    }

    public static native RejectCallParams createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RejectCallParams) {
                RejectCallParams rejectCallParams = (RejectCallParams) obj;
                if (!this.callIntent.equals(rejectCallParams.callIntent) || this.reason != rejectCallParams.reason || !this.subReason.equals(rejectCallParams.subReason) || this.shouldInformPeer != rejectCallParams.shouldInformPeer) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.subReason, (AnonymousClass002.A03(this.callIntent, 527) + this.reason) * 31) + (this.shouldInformPeer ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RejectCallParams{callIntent=");
        sbA0k.append(this.callIntent);
        sbA0k.append(",reason=");
        sbA0k.append(this.reason);
        sbA0k.append(",subReason=");
        sbA0k.append(this.subReason);
        sbA0k.append(AbstractC165597oP.A00(265));
        return AbstractC165647oU.A0c(sbA0k, this.shouldInformPeer);
    }
}
