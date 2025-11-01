package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2S implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer errorCode;
    public String errorMessage;
    public Boolean isRetryable;
    public Long offlineThreadingId;
    public static final C58942lE A03 = ECF.A0z("offlineThreadingId", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("errorMessage", (byte) 11, 2);
    public static final C58942lE A02 = ECK.A0w("isRetryable", (byte) 2);
    public static final C58942lE A00 = ECF.A0z("errorCode", (byte) 8, 4);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.offlineThreadingId);
        }
        if (this.errorMessage != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.errorMessage);
        }
        if (this.isRetryable != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isRetryable);
        }
        if (this.errorCode != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.errorCode);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2S) {
                    H2S h2s = (H2S) obj;
                    Long l = this.offlineThreadingId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h2s.offlineThreadingId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.errorMessage;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h2s.errorMessage;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Boolean bool = this.isRetryable;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = h2s.isRetryable;
                            if (GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
                                Integer num = this.errorCode;
                                boolean zA1S4 = AnonymousClass001.A1S(num);
                                Integer num2 = h2s.errorCode;
                                if (!GTE.A0A(num, num2, zA1S4, AnonymousClass001.A1S(num2))) {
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
        return ECK.A07(this.offlineThreadingId, this.errorMessage, this.isRetryable, this.errorCode);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
