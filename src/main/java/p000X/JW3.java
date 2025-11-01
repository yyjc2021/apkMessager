package p000X;

import com.facebook.common.util.StringLocaleUtil;
import com.fasterxml.jackson.annotation.JsonProperty;

/* loaded from: classes8.dex */
public final class JW3 {

    @JsonProperty("recvd")
    public long recvd;

    @JsonProperty("sent")
    public long sent;

    public String toString() {
        return StringLocaleUtil.A00("%s sent, %s recvd", JD6.A00(this.sent), JD6.A00(this.recvd));
    }
}
