package p000X;

import java.io.Serializable;

/* renamed from: X.Tjp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59187Tjp implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("newPollingMode", (byte) 8, 1);
    public SYG newPollingMode;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.newPollingMode != null) {
            abstractC30253EFc.A0y(A00);
            SYG syg = this.newPollingMode;
            abstractC30253EFc.A0w(syg == null ? 0 : syg.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59187Tjp) {
                    SYG syg = this.newPollingMode;
                    boolean zA1S = AnonymousClass001.A1S(syg);
                    SYG syg2 = ((C59187Tjp) obj).newPollingMode;
                    if (!GTE.A06(syg, syg2, zA1S, AnonymousClass001.A1S(syg2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.newPollingMode);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
