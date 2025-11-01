package p000X;

import java.io.IOException;

/* renamed from: X.Rid, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC55483Rid implements InterfaceC56200Ry1 {
    public boolean A00;
    public final C55495Rip A01;
    public final /* synthetic */ C55117RaY A02;

    public AbstractC55483Rid(C55117RaY c55117RaY) {
        this.A02 = c55117RaY;
        C5MT c5mt = C5MT.A03;
        C5MT c5mtDEx = c55117RaY.A06.DEx();
        C55495Rip c55495Rip = new C55495Rip();
        if (c5mtDEx == null) {
            throw AnonymousClass001.A0L("delegate == null");
        }
        c55495Rip.A00 = c5mtDEx;
        this.A01 = c55495Rip;
    }

    public final void A00() {
        C55117RaY c55117RaY = this.A02;
        int i = c55117RaY.A00;
        if (i != 6) {
            if (i != 5) {
                throw C18O.A0V("state: ", i);
            }
            C55495Rip c55495Rip = this.A01;
            C5MT c5mt = c55495Rip.A00;
            c55495Rip.A00 = C5MT.A03;
            c5mt.A01();
            c5mt.A02();
            c55117RaY.A00 = 6;
        }
    }

    @Override // p000X.InterfaceC56200Ry1
    public long Ckm(C5MX c5mx, long j) {
        try {
            return this.A02.A06.Ckm(c5mx, j);
        } catch (IOException e) {
            this.A02.A04.A01();
            A00();
            throw e;
        }
    }

    @Override // p000X.InterfaceC56200Ry1
    public C5MT DEx() {
        return this.A01;
    }
}
