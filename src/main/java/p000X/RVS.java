package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class RVS implements Runnable {
    public static final String __redex_internal_original_name = "ResponseAsyncHandler$onFailure$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ RC8 A01;
    public final /* synthetic */ Exception A02;
    public final /* synthetic */ Map A03;
    public final /* synthetic */ boolean A04;

    public RVS(RC8 rc8, Exception exc, Map map, int i, boolean z) {
        this.A01 = rc8;
        this.A02 = exc;
        this.A04 = z;
        this.A00 = i;
        this.A03 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC55827RqN interfaceC55827RqN = this.A01.A00;
        Exception exc = this.A02;
        boolean z = this.A04;
        interfaceC55827RqN.C4m(exc, this.A03, this.A00, z);
    }
}
