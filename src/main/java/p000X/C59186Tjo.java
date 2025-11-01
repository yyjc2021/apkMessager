package p000X;

import java.io.Serializable;

/* renamed from: X.Tjo, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59186Tjo implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("contextualPresenceReportingPayload", (byte) 12, 1);
    public C59183Tjl contextualPresenceReportingPayload;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.contextualPresenceReportingPayload != null) {
            abstractC30253EFc.A0y(A00);
            this.contextualPresenceReportingPayload.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59186Tjo) {
                    C59183Tjl c59183Tjl = this.contextualPresenceReportingPayload;
                    boolean zA1S = AnonymousClass001.A1S(c59183Tjl);
                    C59183Tjl c59183Tjl2 = ((C59186Tjo) obj).contextualPresenceReportingPayload;
                    if (!GTE.A05(c59183Tjl, c59183Tjl2, zA1S, AnonymousClass001.A1S(c59183Tjl2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.contextualPresenceReportingPayload);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
