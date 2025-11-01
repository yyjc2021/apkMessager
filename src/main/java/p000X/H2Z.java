package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2Z implements InterfaceC36431HSl, Serializable, Cloneable {
    public String expirationTimestampMs;
    public Long participantID;
    public String payloadKey;
    public String value;
    public static final C58942lE A02 = ECF.A0z("payloadKey", (byte) 11, 1);
    public static final C58942lE A03 = ECK.A0v("value", (byte) 11);
    public static final C58942lE A00 = ECK.A0w("expirationTimestampMs", (byte) 11);
    public static final C58942lE A01 = ECF.A0z("participantID", (byte) 10, 4);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.payloadKey != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.payloadKey);
        }
        if (this.value != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.value);
        }
        if (this.expirationTimestampMs != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.expirationTimestampMs);
        }
        if (this.participantID != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.participantID);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2Z) {
                    H2Z h2z = (H2Z) obj;
                    String str = this.payloadKey;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h2z.payloadKey;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.value;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = h2z.value;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            String str5 = this.expirationTimestampMs;
                            boolean zA1S3 = AnonymousClass001.A1S(str5);
                            String str6 = h2z.expirationTimestampMs;
                            if (GTE.A0D(str5, str6, zA1S3, AnonymousClass001.A1S(str6))) {
                                Long l = this.participantID;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = h2z.participantID;
                                if (!GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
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
        return ECK.A07(this.payloadKey, this.value, this.expirationTimestampMs, this.participantID);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
