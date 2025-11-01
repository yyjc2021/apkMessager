package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RVN implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$33";
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C50921Oh3 A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ byte[] A04;

    public RVN(C50921Oh3 c50921Oh3, String str, byte[] bArr, long j, long j2) {
        this.A02 = c50921Oh3;
        this.A04 = bArr;
        this.A03 = str;
        this.A00 = j;
        this.A01 = j2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A02);
        while (itA00.hasNext()) {
            ((InterfaceC56032Rue) itA00.next()).CBo(this.A03, this.A04, this.A00, this.A01);
        }
    }
}
