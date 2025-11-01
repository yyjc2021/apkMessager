package p000X;

import java.io.IOException;
import java.net.HttpURLConnection;

/* loaded from: classes10.dex */
public final class RTL implements Runnable {
    public static final String __redex_internal_original_name = "HttpUrlConnectionNetworkFetcher$1";
    public final /* synthetic */ P08 A00;
    public final /* synthetic */ P05 A01;
    public final /* synthetic */ InterfaceC55861RrF A02;

    public RTL(P08 p08, P05 p05, InterfaceC55861RrF interfaceC55861RrF) {
        this.A01 = p05;
        this.A00 = p08;
        this.A02 = interfaceC55861RrF;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        HttpURLConnection httpURLConnectionA00;
        P05 p05 = this.A01;
        P08 p08 = this.A00;
        InterfaceC55861RrF interfaceC55861RrF = this.A02;
        C0FV c0fvA00 = null;
        try {
            httpURLConnectionA00 = P05.A00(p08.A00(), p05, 5);
        } catch (IOException e) {
            e = e;
            httpURLConnectionA00 = null;
        } catch (Throwable th) {
            throw th;
        }
        try {
            try {
                p08.A01 = p05.A01.now();
            } finally {
            }
        } catch (IOException e2) {
            e = e2;
            interfaceC55861RrF.onFailure(e);
            if (c0fvA00 != null) {
                try {
                    c0fvA00.close();
                } catch (IOException unused) {
                }
            }
            if (httpURLConnectionA00 == null) {
                return;
            }
            httpURLConnectionA00.disconnect();
        }
        if (httpURLConnectionA00 != null) {
            c0fvA00 = C0F9.A00(httpURLConnectionA00, 232074496);
            interfaceC55861RrF.CQ5(c0fvA00, -1);
            try {
                c0fvA00.close();
            } catch (IOException unused2) {
            }
            httpURLConnectionA00.disconnect();
        }
    }
}
