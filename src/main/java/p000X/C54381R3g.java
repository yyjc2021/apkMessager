package p000X;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* renamed from: X.R3g, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54381R3g implements C48Y {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ C66R A03;
    public final /* synthetic */ InterfaceC55798Rps A04;
    public final /* synthetic */ InterfaceC164947n1 A05;
    public final /* synthetic */ C1291466p A06;
    public final /* synthetic */ C4KV A07;
    public final /* synthetic */ File A08;
    public final /* synthetic */ File A09;
    public final /* synthetic */ String A0A;

    public C54381R3g(Context context, Uri uri, C66R c66r, InterfaceC55798Rps interfaceC55798Rps, InterfaceC164947n1 interfaceC164947n1, C1291466p c1291466p, C4KV c4kv, File file, File file2, String str, long j) {
        this.A01 = context;
        this.A07 = c4kv;
        this.A06 = c1291466p;
        this.A0A = str;
        this.A00 = j;
        this.A02 = uri;
        this.A09 = file;
        this.A08 = file2;
        this.A05 = interfaceC164947n1;
        this.A03 = c66r;
        this.A04 = interfaceC55798Rps;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        Context context;
        C4KV c4kv;
        C1291466p c1291466p;
        String str;
        long j;
        Uri uri;
        File file;
        File file2;
        InterfaceC164947n1 interfaceC164947n1;
        InterfaceC55798Rps r5a;
        Boolean bool = (Boolean) obj;
        if (bool == null || !bool.booleanValue()) {
            context = this.A01;
            c4kv = this.A07;
            c1291466p = this.A06;
            str = this.A0A;
            j = this.A00;
            uri = this.A02;
            file = this.A09;
            file2 = this.A08;
            interfaceC164947n1 = this.A05;
            r5a = this.A04;
        } else {
            context = this.A01;
            c4kv = this.A07;
            c1291466p = this.A06;
            str = this.A0A;
            j = this.A00;
            uri = this.A02;
            file = this.A09;
            file2 = this.A08;
            interfaceC164947n1 = this.A05;
            r5a = new R5A();
        }
        AbstractC53945Qjb.A01(context, uri, this.A03, r5a, interfaceC164947n1, c1291466p, c4kv, file, file2, str, j);
    }
}
