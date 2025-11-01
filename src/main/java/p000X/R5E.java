package p000X;

import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes10.dex */
public final class R5E implements InterfaceC55862RrG {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C1290166a A02;
    public final /* synthetic */ InterfaceC164947n1 A03;
    public final /* synthetic */ InterfaceC55862RrG A04;
    public final /* synthetic */ C1290566f A05;
    public final /* synthetic */ C4KV A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ ScheduledExecutorService A09;

    public R5E(C1290166a c1290166a, InterfaceC164947n1 interfaceC164947n1, InterfaceC55862RrG interfaceC55862RrG, C1290566f c1290566f, C4KV c4kv, String str, String str2, ScheduledExecutorService scheduledExecutorService, int i, long j) {
        this.A03 = interfaceC164947n1;
        this.A00 = i;
        this.A04 = interfaceC55862RrG;
        this.A08 = str;
        this.A05 = c1290566f;
        this.A06 = c4kv;
        this.A01 = j;
        this.A02 = c1290166a;
        this.A07 = str2;
        this.A09 = scheduledExecutorService;
    }

    @Override // p000X.InterfaceC55862RrG
    public void C4W(C1291466p c1291466p, String str) {
        C24750yX.A0G(str, 1);
        InterfaceC164947n1 interfaceC164947n1 = this.A03;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(this.A00, "primary_content_token_query_fail");
        }
        String str2 = this.A08;
        if (str2 == null) {
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint(this.A00, "full_metadata_query_start");
            }
            this.A05.A01(this.A02, this.A06, this.A01).A04(new C54379R3e(interfaceC164947n1, this.A04, this, c1291466p, str, this.A00));
            return;
        }
        if (str2.equals(this.A07)) {
            this.A04.C4W(c1291466p, AbstractC10760Rg.A0Z("primaryContentToken and secondaryContentToken are the same/", str));
            return;
        }
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(this.A00, "secondary_content_token_query_start");
        }
        C1290566f.A00(interfaceC164947n1, new R5D(interfaceC164947n1, this.A04, this.A00), this.A06, str2, this.A09, this.A01);
    }

    @Override // p000X.InterfaceC55862RrG
    public void CEK(C1291466p c1291466p) {
        InterfaceC164947n1 interfaceC164947n1 = this.A03;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(this.A00, "primary_content_token_query_end");
        }
        this.A04.CEK(c1291466p);
    }

    @Override // p000X.InterfaceC55862RrG
    public void CIf(String str) {
        C24750yX.A0G(str, 0);
        InterfaceC164947n1 interfaceC164947n1 = this.A03;
        if (interfaceC164947n1 != null) {
            interfaceC164947n1.markerPoint(this.A00, "primary_content_optimistic_path");
        }
        this.A04.CIf(str);
    }
}
