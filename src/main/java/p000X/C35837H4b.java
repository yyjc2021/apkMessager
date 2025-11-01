package p000X;

import java.io.Serializable;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.H4b */
/* loaded from: classes7.dex */
public final class C35837H4b implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer errorCode;
    public String errorMessage;
    public Boolean isRetryableError;
    public byte[] payload;
    public Long requestId;
    public static final C58942lE A04 = ECF.A0z("requestId", (byte) 10, 1);
    public static final C58942lE A03 = new C58942lE("payload", HIL.A00(54), (byte) 11, 2);
    public static final C58942lE A00 = ECF.A0z("errorCode", (byte) 8, 3);
    public static final C58942lE A02 = ECH.A0X("isRetryableError", (byte) 2);
    public static final C58942lE A01 = ECH.A0Y("errorMessage", (byte) 11);

    public static C35837H4b A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        String strA0l = null;
        Long lA0C = null;
        byte[] bArrA17 = null;
        Integer numA0B = null;
        Boolean boolA09 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                break;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            if (s == 5 && b == 11) {
                                strA0l = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 2) {
                            boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    } else if (b == 8) {
                        numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 11) {
                    bArrA17 = abstractC30253EFc.A17();
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 10) {
                lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
        abstractC30253EFc.A0p();
        C35837H4b c35837H4b = new C35837H4b();
        c35837H4b.requestId = lA0C;
        c35837H4b.payload = bArrA17;
        c35837H4b.errorCode = numA0B;
        c35837H4b.isRetryableError = boolA09;
        c35837H4b.errorMessage = strA0l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (lA0C != null) {
            return c35837H4b;
        }
        throw FEj.A01(c35837H4b, "Required field 'requestId' was not present! Struct: ");
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.requestId == null) {
            throw FEj.A01(this, "Required field 'requestId' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.requestId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.requestId);
        }
        if (this.payload != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A15(this.payload);
        }
        if (this.errorCode != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.errorCode);
        }
        if (this.isRetryableError != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isRetryableError);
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
                if (obj instanceof C35837H4b) {
                    C35837H4b c35837H4b = (C35837H4b) obj;
                    Long l = this.requestId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35837H4b.requestId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        byte[] bArr = this.payload;
                        boolean zA1S2 = AnonymousClass001.A1S(bArr);
                        byte[] bArr2 = c35837H4b.payload;
                        if (!(AnonymousClass001.A1S(bArr2) ^ zA1S2) && (!zA1S2 || Arrays.equals(bArr, bArr2))) {
                            Integer num = this.errorCode;
                            boolean zA1S3 = AnonymousClass001.A1S(num);
                            Integer num2 = c35837H4b.errorCode;
                            if (GTE.A0A(num, num2, zA1S3, AnonymousClass001.A1S(num2))) {
                                Boolean bool = this.isRetryableError;
                                boolean zA1S4 = AnonymousClass001.A1S(bool);
                                Boolean bool2 = c35837H4b.isRetryableError;
                                if (GTE.A07(bool, bool2, zA1S4, AnonymousClass001.A1S(bool2))) {
                                    String str = this.errorMessage;
                                    boolean zA1S5 = AnonymousClass001.A1S(str);
                                    String str2 = c35837H4b.errorMessage;
                                    if (!GTE.A0D(str, str2, zA1S5, AnonymousClass001.A1S(str2))) {
                                        return false;
                                    }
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
        return ECK.A08(this.requestId, this.payload, this.errorCode, this.isRetryableError, this.errorMessage);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
