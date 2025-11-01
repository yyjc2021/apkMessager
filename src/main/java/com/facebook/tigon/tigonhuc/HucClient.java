package com.facebook.tigon.tigonhuc;

import java.security.cert.Certificate;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC85783z5;
import p000X.C07X;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C82033rJ;
import p000X.OFA;

/* loaded from: classes3.dex */
public class HucClient {
    public static final int BODY_UPLOAD_TIMEOUT_SECONDS = 120;
    public static final C82033rJ Companion = new C82033rJ();
    public static final int DEFAULT_CONNECT_TIMEOUT_MILLISECONDS = 10000;
    public static final int DEFAULT_READ_TIMEOUT_MILLISECONDS = 30000;
    public final CertificatePinner certificatePinner;
    public final ExecutorService executor;
    public final HostnameVerifier hostnameVerifier;
    public final SSLSocketFactory sslSocketFactory;

    public interface CertificatePinner {
        void checkCertificates(String str, Certificate[] certificateArr);
    }

    public HucClient(ExecutorService executorService, SSLSocketFactory sSLSocketFactory, CertificatePinner certificatePinner) {
        C24750yX.A0G(executorService, 1);
        this.executor = executorService;
        this.sslSocketFactory = sSLSocketFactory;
        this.certificatePinner = certificatePinner;
        this.hostnameVerifier = new C07X();
    }

    public HucRequestToken startRequest(byte[] bArr, int i, TigonHucBodyProvider tigonHucBodyProvider, TigonHucCallbackForwarder tigonHucCallbackForwarder) {
        C18O.A1L(bArr, 0, tigonHucCallbackForwarder);
        return new HucRequestToken(this.executor.submit(new OFA(AbstractC85783z5.A00.A03(bArr, i), this, tigonHucBodyProvider, tigonHucCallbackForwarder)));
    }

    public /* synthetic */ HucClient(ExecutorService executorService, SSLSocketFactory sSLSocketFactory, CertificatePinner certificatePinner, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(executorService, (i & 2) != 0 ? null : sSLSocketFactory, (i & 4) != 0 ? null : certificatePinner);
    }
}
