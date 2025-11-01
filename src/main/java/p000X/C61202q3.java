package p000X;

import android.text.TextUtils;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.base.Objects;
import java.io.IOException;
import java.net.URI;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;

/* renamed from: X.2q3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61202q3 implements InterfaceC75293co {
    public C61462qZ A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public final C0Js A0A;
    public final C60222oI A0B;
    public long A02 = -1;
    public int A00 = -1;
    public long A01 = -1;

    public C61202q3(C0Js c0Js, C60222oI c60222oI) {
        this.A0A = c0Js;
        this.A0B = c60222oI;
    }

    private void A00() {
        C61462qZ c61462qZ;
        String str;
        if (!TextUtils.isEmpty(this.A07) || (c61462qZ = this.A03) == null || (str = c61462qZ.A05) == null) {
            return;
        }
        this.A07 = str;
    }

    public void A01(C61462qZ c61462qZ, HttpRequest httpRequest, HttpContext httpContext) {
        this.A02 = this.A0A.now();
        this.A05 = "inFlight";
        A00();
        this.A08 = C61582qn.A00(httpContext).A01;
        this.A09 = C61582qn.A00(httpContext).A02;
        C61582qn.A00(httpContext);
        URI uri = httpRequest instanceof HttpUriRequest ? ((HttpUriRequest) httpRequest).getURI() : URI.create(httpRequest.getRequestLine().getUri());
        this.A06 = new HttpHost(uri.getHost(), uri.getPort(), uri.getScheme()).toURI();
        this.A03 = c61462qZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(IOException iOException, HttpResponse httpResponse) {
        String strA0Y;
        A00();
        this.A05 = "error";
        this.A01 = this.A0A.now();
        IOException iOException2 = iOException;
        StringBuilder sb = new StringBuilder();
        Throwable th = null;
        IOException iOException3 = iOException;
        while (iOException3 != null) {
            if (th != null) {
                sb.append(AnonymousClass000.A00(33));
                strA0Y = Objects.equal(iOException3.getMessage(), th.getMessage()) ? AnonymousClass001.A0Y(iOException3) : iOException3.toString();
            }
            sb.append(strA0Y);
            Throwable cause = iOException3.getCause();
            th = iOException2;
            iOException2 = cause;
            iOException3 = cause;
        }
        this.A04 = sb.toString();
        if (httpResponse != null) {
            this.A00 = httpResponse.getStatusLine().getStatusCode();
        }
    }

    public void A03(HttpResponse httpResponse) {
        A00();
        this.A00 = httpResponse.getStatusLine().getStatusCode();
        C60222oI.A00(httpResponse);
        if (httpResponse.containsHeader("X-FB-Connection-Quality")) {
            httpResponse.getFirstHeader("X-FB-Connection-Quality").getValue();
        }
    }

    @JsonProperty("creation_to_stage_time")
    public long getCreationToStageTime() {
        return 0L;
    }

    @JsonProperty("end_time")
    public long getEndTime() {
        return this.A01;
    }

    @JsonProperty("exception_text")
    public String getExceptionText() {
        return this.A04;
    }

    @JsonProperty("flow_stage")
    public String getFlowStage() {
        return this.A05;
    }

    @JsonProperty("flow_statistics")
    public C61462qZ getFlowStatistics() {
        return this.A03;
    }

    @JsonProperty(ConstantsKt.DEVICE_ID_HOST)
    public String getHost() {
        return this.A06;
    }

    @JsonProperty(TraceFieldType.IpAddr)
    public String getIpAddress() {
        return this.A07;
    }

    @JsonProperty("request_name")
    public String getRequestName() {
        return this.A08;
    }

    @JsonProperty("request_priority")
    public String getRequestPriority() {
        return this.A09;
    }

    @JsonProperty("response_code")
    public int getResponseCode() {
        return this.A00;
    }

    @JsonProperty(TraceFieldType.StartTime)
    public long getStartTime() {
        return this.A02;
    }
}
