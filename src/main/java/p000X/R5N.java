package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.msys.mca.MailboxCallback;
import java.io.File;

/* loaded from: classes10.dex */
public final class R5N implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ Uri A03;
    public final /* synthetic */ InterfaceC55798Rps A04;
    public final /* synthetic */ InterfaceC164947n1 A05;
    public final /* synthetic */ C1291466p A06;
    public final /* synthetic */ C4KV A07;
    public final /* synthetic */ File A08;
    public final /* synthetic */ String A09;

    public R5N(Context context, Uri uri, InterfaceC55798Rps interfaceC55798Rps, InterfaceC164947n1 interfaceC164947n1, C1291466p c1291466p, C4KV c4kv, File file, String str, int i, long j) {
        this.A05 = interfaceC164947n1;
        this.A00 = i;
        this.A04 = interfaceC55798Rps;
        this.A08 = file;
        this.A02 = context;
        this.A07 = c4kv;
        this.A09 = str;
        this.A01 = j;
        this.A06 = c1291466p;
        this.A03 = uri;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C52583Ppq c52583Ppq = (C52583Ppq) obj;
        InterfaceC164947n1 interfaceC164947n1 = this.A05;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(this.A00, "handle_legacy_fallback_end");
        }
        if (!c52583Ppq.A03) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Download fallback uri failed, errorCode: ");
            sbA0k.append(c52583Ppq.A00);
            sbA0k.append(", failureReason: ");
            sbA0k.append(c52583Ppq.A01);
            sbA0k.append(", underlyingFailureReason: ");
            C18960nH.A0E("[MP] LegacyAttachmentHandler", AnonymousClass001.A0e(c52583Ppq.A02, sbA0k));
            this.A04.Ccn(null);
            return;
        }
        InterfaceC55798Rps interfaceC55798Rps = this.A04;
        File file = this.A08;
        interfaceC55798Rps.Ccn(Uri.fromFile(file));
        Context context = this.A02;
        C4KV c4kv = this.A07;
        String str = this.A09;
        long j = this.A01;
        AbstractC53945Qjb.A03(context, this.A03, interfaceC164947n1, c4kv, file, str, this.A06.A02, j);
    }
}
