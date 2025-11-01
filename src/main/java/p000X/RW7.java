package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class RW7 implements Runnable {
    public static final String __redex_internal_original_name = "TransferProgressAsyncListener$onFailRequest$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ R4W A02;
    public final /* synthetic */ Exception A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ Map A06;
    public final /* synthetic */ boolean A07;

    public RW7(R4W r4w, Exception exc, String str, String str2, Map map, int i, long j, boolean z) {
        this.A02 = r4w;
        this.A01 = j;
        this.A04 = str;
        this.A03 = exc;
        this.A07 = z;
        this.A05 = str2;
        this.A00 = i;
        this.A06 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC56120RwL interfaceC56120RwL = this.A02.A00;
        long j = this.A01;
        String str = this.A04;
        Exception exc = this.A03;
        boolean z = this.A07;
        interfaceC56120RwL.C4J(exc, str, this.A05, this.A06, this.A00, j, z);
    }
}
