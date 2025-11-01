package p000X;

/* renamed from: X.R3e, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54379R3e implements C48Y {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC164947n1 A01;
    public final /* synthetic */ InterfaceC55862RrG A02;
    public final /* synthetic */ R5E A03;
    public final /* synthetic */ C1291466p A04;
    public final /* synthetic */ String A05;

    public C54379R3e(InterfaceC164947n1 interfaceC164947n1, InterfaceC55862RrG interfaceC55862RrG, R5E r5e, C1291466p c1291466p, String str, int i) {
        this.A01 = interfaceC164947n1;
        this.A00 = i;
        this.A03 = r5e;
        this.A02 = interfaceC55862RrG;
        this.A04 = c1291466p;
        this.A05 = str;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C1291466p c1291466p = (C1291466p) obj;
        InterfaceC164947n1 interfaceC164947n1 = this.A01;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(this.A00, c1291466p != null ? "full_metadata_query_end" : "full_metadata_query_fail");
        }
        String strA00 = AbstractC93724aA.A00(61);
        if (c1291466p != null) {
            this.A02.CEK(c1291466p);
            return;
        }
        InterfaceC55862RrG interfaceC55862RrG = this.A02;
        C1291466p c1291466p2 = this.A04;
        String str = this.A05;
        C18960nH.A0E(strA00, "load full metadata, no metadata found!");
        interfaceC55862RrG.C4W(c1291466p2, AbstractC10760Rg.A0Z("load full metadata, no metadata found!/", str));
    }
}
