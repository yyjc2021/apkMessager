package p000X;

import java.io.Serializable;

/* renamed from: X.Tjm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59184Tjm implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("latestAlohaProxyUserId", (byte) 10, 1);
    public Long latestAlohaProxyUserId;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.latestAlohaProxyUserId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.latestAlohaProxyUserId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59184Tjm) {
                    Long l = this.latestAlohaProxyUserId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = ((C59184Tjm) obj).latestAlohaProxyUserId;
                    if (!GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.latestAlohaProxyUserId);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
