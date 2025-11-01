package p000X;

import java.util.HashMap;

/* renamed from: X.RRw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54897RRw implements Runnable {
    public static final String __redex_internal_original_name = "ARFrameLiteRenderer$disableTrack$1";
    public final /* synthetic */ RBR A00;
    public final /* synthetic */ String A01;

    public RunnableC54897RRw(RBR rbr, String str) {
        this.A00 = rbr;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RBR rbr = this.A00;
        InterfaceC56156Rwv interfaceC56156Rwv = ((C51665OxI) rbr.A0A).A07.A00;
        if (interfaceC56156Rwv instanceof InterfaceC56155Rwu) {
            HashMap mapA0D = rbr.A0b.A0D(PfR.A05);
            String str = this.A01;
            RBR.A02(str, mapA0D);
            ((InterfaceC56155Rwu) interfaceC56156Rwv).Cpg(str);
        }
    }
}
