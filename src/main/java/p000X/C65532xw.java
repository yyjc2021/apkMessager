package p000X;

import org.apache.http.client.methods.HttpUriRequest;

/* renamed from: X.2xw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65532xw {
    public C61402qR A00;
    public HttpUriRequest A01;

    public synchronized void A00(HttpUriRequest httpUriRequest) {
        this.A01 = httpUriRequest;
    }

    public synchronized boolean A01() {
        HttpUriRequest httpUriRequest = this.A01;
        if (httpUriRequest == null) {
            return false;
        }
        httpUriRequest.abort();
        this.A01 = null;
        return true;
    }
}
