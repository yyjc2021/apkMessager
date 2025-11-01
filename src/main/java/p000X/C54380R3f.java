package p000X;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* renamed from: X.R3f */
/* loaded from: classes10.dex */
public final class C54380R3f implements C48Y {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ InterfaceC55798Rps A03;
    public final /* synthetic */ InterfaceC164947n1 A04;
    public final /* synthetic */ C1291466p A05;
    public final /* synthetic */ C4KV A06;
    public final /* synthetic */ File A07;
    public final /* synthetic */ String A08;

    public C54380R3f(Context context, Uri uri, InterfaceC55798Rps interfaceC55798Rps, InterfaceC164947n1 interfaceC164947n1, C1291466p c1291466p, C4KV c4kv, File file, String str, long j) {
        this.A04 = interfaceC164947n1;
        this.A00 = j;
        this.A03 = interfaceC55798Rps;
        this.A07 = file;
        this.A01 = context;
        this.A06 = c4kv;
        this.A08 = str;
        this.A05 = c1291466p;
        this.A02 = uri;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        Boolean bool = (Boolean) obj;
        InterfaceC164947n1 interfaceC164947n1 = this.A04;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint((int) this.A00, "handle_disk_cache_end");
        }
        if (bool == null || !bool.booleanValue()) {
            InterfaceC55798Rps interfaceC55798Rps = this.A03;
            if (interfaceC55798Rps != null) {
                interfaceC55798Rps.Ccn(null);
                return;
            }
            return;
        }
        InterfaceC55798Rps interfaceC55798Rps2 = this.A03;
        if (interfaceC55798Rps2 != null) {
            interfaceC55798Rps2.Ccn(Uri.fromFile(this.A07));
        }
        Context context = this.A01;
        C4KV c4kv = this.A06;
        String str = this.A08;
        long j = this.A00;
        AbstractC53945Qjb.A03(context, this.A02, interfaceC164947n1, c4kv, this.A07, str, this.A05.A02, j);
    }
}
