package p000X;

import java.io.Serializable;

/* renamed from: X.H3y, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35834H3y implements InterfaceC36431HSl, Serializable, Cloneable {
    public String messageId;
    public C35827H3r threadKey;
    public H5G transcription;
    public static final C58942lE A01 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A0k();
    public static final C58942lE A02 = ECK.A0w("transcription", (byte) 12);

    public static void A00(C35834H3y c35834H3y) {
        if (c35834H3y.threadKey == null) {
            throw FEj.A00(c35834H3y);
        }
        if (c35834H3y.messageId == null) {
            throw FEj.A02(c35834H3y, "Required field 'messageId' was not present! Struct: ");
        }
        if (c35834H3y.transcription == null) {
            throw FEj.A02(c35834H3y, "Required field 'transcription' was not present! Struct: ");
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
        if (this.transcription != null) {
            abstractC30253EFc.A0y(A02);
            this.transcription.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35834H3y) {
                    C35834H3y c35834H3y = (C35834H3y) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35834H3y.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35834H3y.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            H5G h5g = this.transcription;
                            boolean zA1S3 = AnonymousClass001.A1S(h5g);
                            H5G h5g2 = c35834H3y.transcription;
                            if (!GTE.A05(h5g, h5g2, zA1S3, AnonymousClass001.A1S(h5g2))) {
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
        return ECK.A06(this.threadKey, this.messageId, this.transcription);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
