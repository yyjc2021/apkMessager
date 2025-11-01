package p000X;

import java.util.Map;

/* renamed from: X.PkR */
/* loaded from: classes10.dex */
public final class C52312PkR extends Exception {
    public final long bytesTransferred;
    public final String failureReason;
    public final Exception innerException;
    public final boolean isCancellation;
    public final boolean isRetriable;
    public final EnumC52156Pdg requestMethod;
    public final Map responseHeaders;
    public final int statusCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C52312PkR(EnumC52156Pdg enumC52156Pdg, Exception exc, String str, Map map, int i, long j, boolean z, boolean z2) {
        super(str, exc);
        AbstractC165617oR.A1U(str, 1, map);
        this.failureReason = str;
        this.bytesTransferred = j;
        this.isCancellation = z;
        this.innerException = exc;
        this.isRetriable = z2;
        this.requestMethod = enumC52156Pdg;
        this.statusCode = i;
        this.responseHeaders = map;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str = this.failureReason;
        String str2 = this.isCancellation ? " (Cancellation), " : ", ";
        Exception exc = this.innerException;
        return AbstractC10760Rg.A12("Failure Reason: ", str, str2, "InnerException: ", exc != null ? exc.getMessage() : "None");
    }
}
