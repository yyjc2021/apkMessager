package p000X;

import java.io.Serializable;

/* renamed from: X.H0a, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35732H0a implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("messageId", (byte) 11, 1);
    public String messageId;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.messageId == null) {
            throw FEj.A01(this, "Required field 'messageId' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.messageId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35732H0a) {
                    String str = this.messageId;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = ((C35732H0a) obj).messageId;
                    if (!GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.messageId);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
