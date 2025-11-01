package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.memmediautils.mca.MailboxMEMMediaUtils$StreamingDownloadCompletionHandlerCallback;
import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public final class P1m extends MailboxMEMMediaUtils$StreamingDownloadCompletionHandlerCallback {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ InterfaceC55932Rsi A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ ExecutorService A05;

    public P1m(Context context, Uri uri, Uri uri2, InterfaceC55932Rsi interfaceC55932Rsi, String str, ExecutorService executorService) {
        this.A05 = executorService;
        this.A00 = context;
        this.A04 = str;
        this.A02 = uri;
        this.A01 = uri2;
        this.A03 = interfaceC55932Rsi;
    }
}
