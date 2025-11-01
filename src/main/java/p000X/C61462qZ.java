package p000X;

import com.facebook.common.util.TriState;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.base.Absent;
import com.google.common.base.Present;

/* renamed from: X.2qZ */
/* loaded from: classes2.dex */
public final class C61462qZ implements InterfaceC75673dR {
    public long A00;
    public long A01;
    public long A02;
    public C48S A0A;

    @JsonProperty("bytes_read_by_app")
    public final C61522qh bytesReadByApp;

    @JsonProperty("request_body")
    public final C61522qh requestBodyBytes;

    @JsonProperty("request_header")
    public final C61522qh requestHeaderBytes;

    @JsonProperty("response_body")
    public final C61522qh responseBodyBytes;

    @JsonProperty("response_header")
    public final C61522qh responseHeaderBytes;
    public TriState A03 = TriState.UNSET;
    public String A05 = null;
    public String A07 = null;
    public String A06 = null;
    public String A08 = null;
    public boolean A09 = false;
    public String A04 = "";

    public C61462qZ(C0Js c0Js, C48S c48s, C57662i9 c57662i9) {
        Absent absent = Absent.INSTANCE;
        this.bytesReadByApp = new C61522qh(absent);
        this.requestBodyBytes = new C61522qh(absent);
        this.requestHeaderBytes = new C61522qh(absent);
        this.responseHeaderBytes = new C61522qh(absent);
        this.responseBodyBytes = new C61522qh(new Present(new C60292oP(c0Js, c57662i9)));
        this.A0A = c48s;
    }

    @Override // p000X.InterfaceC75673dR
    @JsonProperty("required_connection")
    public TriState getRequiredNewSession() {
        return this.A03;
    }
}
