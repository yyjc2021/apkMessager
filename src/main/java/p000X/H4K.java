package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4K implements InterfaceC36431HSl, Serializable, Cloneable {
    public EnumC32546FOw answer;
    public String messageId;
    public Long participantId;
    public C35827H3r threadKey;
    public static final C58942lE A03 = ECK.A0l();
    public static final C58942lE A01 = ECK.A0k();
    public static final C58942lE A02 = ECF.A0z("participantId", (byte) 10, 3);
    public static final C58942lE A00 = ECF.A0z("answer", (byte) 8, 4);

    public static void A00(H4K h4k) {
        if (h4k.threadKey == null) {
            throw FEj.A00(h4k);
        }
        if (h4k.messageId == null) {
            throw FEj.A02(h4k, "Required field 'messageId' was not present! Struct: ");
        }
        if (h4k.participantId == null) {
            throw FEj.A02(h4k, "Required field 'participantId' was not present! Struct: ");
        }
        if (h4k.answer == null) {
            throw FEj.A02(h4k, "Required field 'answer' was not present! Struct: ");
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
            abstractC30253EFc.A0y(A03);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.participantId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.participantId);
        }
        if (this.answer != null) {
            abstractC30253EFc.A0y(A00);
            EnumC32546FOw enumC32546FOw = this.answer;
            abstractC30253EFc.A0w(enumC32546FOw == null ? 0 : enumC32546FOw.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4K) {
                    H4K h4k = (H4K) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h4k.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h4k.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.participantId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h4k.participantId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                EnumC32546FOw enumC32546FOw = this.answer;
                                boolean zA1S4 = AnonymousClass001.A1S(enumC32546FOw);
                                EnumC32546FOw enumC32546FOw2 = h4k.answer;
                                if (!GTE.A06(enumC32546FOw, enumC32546FOw2, zA1S4, AnonymousClass001.A1S(enumC32546FOw2))) {
                                }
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
        return ECK.A07(this.threadKey, this.messageId, this.participantId, this.answer);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
