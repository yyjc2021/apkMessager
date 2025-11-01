package p000X;

import java.io.Serializable;

/* renamed from: X.H3x, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35833H3x implements InterfaceC36431HSl, Serializable, Cloneable {
    public String messageId;
    public C35827H3r threadKey;
    public H4Y translation;
    public static final C58942lE A01 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A0k();
    public static final C58942lE A02 = ECK.A0w("translation", (byte) 12);

    public static void A00(C35833H3x c35833H3x) {
        if (c35833H3x.threadKey == null) {
            throw FEj.A00(c35833H3x);
        }
        if (c35833H3x.messageId == null) {
            throw FEj.A02(c35833H3x, "Required field 'messageId' was not present! Struct: ");
        }
        if (c35833H3x.translation == null) {
            throw FEj.A02(c35833H3x, "Required field 'translation' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A01);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.translation != null) {
            abstractC30253EFc.A0y(A02);
            this.translation.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35833H3x) {
                    C35833H3x c35833H3x = (C35833H3x) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35833H3x.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35833H3x.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            H4Y h4y = this.translation;
                            boolean zA1S3 = AnonymousClass001.A1S(h4y);
                            H4Y h4y2 = c35833H3x.translation;
                            if (!GTE.A05(h4y, h4y2, zA1S3, AnonymousClass001.A1S(h4y2))) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A06(this.threadKey, this.messageId, this.translation);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
