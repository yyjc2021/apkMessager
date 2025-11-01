package p000X;

import java.io.Serializable;

/* renamed from: X.Tk3, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59201Tk3 implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("threadId", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("threadType", (byte) 8, 2);
    public Long threadId;
    public SYB threadType;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.threadId);
        }
        if (this.threadType != null) {
            abstractC30253EFc.A0y(A01);
            SYB syb = this.threadType;
            abstractC30253EFc.A0w(syb == null ? 0 : syb.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59201Tk3) {
                    C59201Tk3 c59201Tk3 = (C59201Tk3) obj;
                    Long l = this.threadId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59201Tk3.threadId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        SYB syb = this.threadType;
                        boolean zA1S2 = AnonymousClass001.A1S(syb);
                        SYB syb2 = c59201Tk3.threadType;
                        if (!GTE.A06(syb, syb2, zA1S2, AnonymousClass001.A1S(syb2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.threadId, this.threadType);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
