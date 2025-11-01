package p000X;

import java.io.Serializable;

/* renamed from: X.H2a, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35784H2a implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long batchId;
    public String errorMessage;
    public Boolean isRetryable;
    public Boolean isSuccess;
    public static final C58942lE A00 = ECF.A0z("batchId", (byte) 10, 1);
    public static final C58942lE A03 = new C58942lE("isSuccess", (byte) 2, 2);
    public static final C58942lE A02 = ECK.A0w("isRetryable", (byte) 2);
    public static final C58942lE A01 = ECF.A0z("errorMessage", (byte) 11, 4);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.batchId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.batchId);
        }
        if (this.isSuccess != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isSuccess);
        }
        if (this.isRetryable != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isRetryable);
        }
        if (this.errorMessage != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.errorMessage);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35784H2a) {
                    C35784H2a c35784H2a = (C35784H2a) obj;
                    Long l = this.batchId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35784H2a.batchId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Boolean bool = this.isSuccess;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = c35784H2a.isSuccess;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            Boolean bool3 = this.isRetryable;
                            boolean zA1S3 = AnonymousClass001.A1S(bool3);
                            Boolean bool4 = c35784H2a.isRetryable;
                            if (GTE.A07(bool3, bool4, zA1S3, AnonymousClass001.A1S(bool4))) {
                                String str = this.errorMessage;
                                boolean zA1S4 = AnonymousClass001.A1S(str);
                                String str2 = c35784H2a.errorMessage;
                                if (!GTE.A0D(str, str2, zA1S4, AnonymousClass001.A1S(str2))) {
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
        return ECK.A07(this.batchId, this.isSuccess, this.isRetryable, this.errorMessage);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
