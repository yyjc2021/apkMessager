package p000X;

/* loaded from: classes10.dex */
public final class R5D implements InterfaceC55862RrG {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC164947n1 A01;
    public final /* synthetic */ InterfaceC55862RrG A02;

    public R5D(InterfaceC164947n1 interfaceC164947n1, InterfaceC55862RrG interfaceC55862RrG, int i) {
        this.A01 = interfaceC164947n1;
        this.A00 = i;
        this.A02 = interfaceC55862RrG;
    }

    @Override // p000X.InterfaceC55862RrG
    public void C4W(C1291466p c1291466p, String str) {
        C24750yX.A0G(str, 1);
        C18960nH.A0E(AbstractC93724aA.A00(61), "load metadata from secondary content token, no metadata found!");
        InterfaceC164947n1 interfaceC164947n1 = this.A01;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(this.A00, "secondary_content_token_query_fail");
        }
        this.A02.C4W(c1291466p, AbstractC10760Rg.A0Z("load metadata from secondary content token, no metadata found!/", str));
    }

    @Override // p000X.InterfaceC55862RrG
    public void CEK(C1291466p c1291466p) {
        InterfaceC164947n1 interfaceC164947n1 = this.A01;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(this.A00, "secondary_content_token_query_end");
        }
        this.A02.CEK(c1291466p);
    }

    @Override // p000X.InterfaceC55862RrG
    public void CIf(String str) {
        C24750yX.A0G(str, 0);
        InterfaceC164947n1 interfaceC164947n1 = this.A01;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(this.A00, "secondary_content_optimistic_path");
        }
        this.A02.CIf(str);
    }
}
