package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H4F implements InterfaceC36431HSl, Serializable, Cloneable {
    public H5C message;
    public H5C repliedToMessage;
    public EnumC32548FOy replyType;
    public FPR status;
    public static final C58942lE A01 = ECF.A0z("repliedToMessage", (byte) 12, 1);
    public static final C58942lE A00 = ECK.A0v("message", (byte) 12);
    public static final C58942lE A03 = ECF.A0z("status", (byte) 8, 4);
    public static final C58942lE A02 = ECH.A0Y("replyType", (byte) 8);

    public static H4F A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        H5C h5cA00 = null;
        H5C h5cA002 = null;
        FPR fpr = null;
        EnumC32548FOy enumC32548FOy = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                break;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s != 4) {
                        if (s == 5 && b == 8) {
                            int iA0f = abstractC30253EFc.A0f();
                            enumC32548FOy = iA0f != 0 ? iA0f != 1 ? null : EnumC32548FOy.BUMP : EnumC32548FOy.REGULAR;
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    } else if (b == 8) {
                        int iA0f2 = abstractC30253EFc.A0f();
                        fpr = iA0f2 != 0 ? iA0f2 != 1 ? iA0f2 != 2 ? null : FPR.TEMPORARILY_UNAVAILABLE : FPR.DELETED : FPR.VALID;
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 12) {
                    h5cA002 = H5C.A00(abstractC30253EFc);
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 12) {
                h5cA00 = H5C.A00(abstractC30253EFc);
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
        abstractC30253EFc.A0p();
        H4F h4f = new H4F();
        h4f.repliedToMessage = h5cA00;
        h4f.message = h5cA002;
        h4f.status = fpr;
        h4f.replyType = enumC32548FOy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (h5cA002 != null) {
            return h4f;
        }
        throw FEj.A01(h4f, "Required field 'message' was not present! Struct: ");
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.message == null) {
            throw FEj.A01(this, "Required field 'message' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.repliedToMessage != null) {
            abstractC30253EFc.A0y(A01);
            this.repliedToMessage.DM3(abstractC30253EFc);
        }
        if (this.message != null) {
            abstractC30253EFc.A0y(A00);
            this.message.DM3(abstractC30253EFc);
        }
        if (this.status != null) {
            abstractC30253EFc.A0y(A03);
            FPR fpr = this.status;
            abstractC30253EFc.A0w(fpr == null ? 0 : fpr.value);
        }
        if (this.replyType != null) {
            abstractC30253EFc.A0y(A02);
            EnumC32548FOy enumC32548FOy = this.replyType;
            abstractC30253EFc.A0w(enumC32548FOy != null ? enumC32548FOy.value : 0);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4F) {
                    H4F h4f = (H4F) obj;
                    H5C h5c = this.repliedToMessage;
                    boolean zA1S = AnonymousClass001.A1S(h5c);
                    H5C h5c2 = h4f.repliedToMessage;
                    if (GTE.A05(h5c, h5c2, zA1S, AnonymousClass001.A1S(h5c2))) {
                        H5C h5c3 = this.message;
                        boolean zA1S2 = AnonymousClass001.A1S(h5c3);
                        H5C h5c4 = h4f.message;
                        if (GTE.A05(h5c3, h5c4, zA1S2, AnonymousClass001.A1S(h5c4))) {
                            FPR fpr = this.status;
                            boolean zA1S3 = AnonymousClass001.A1S(fpr);
                            FPR fpr2 = h4f.status;
                            if (GTE.A06(fpr, fpr2, zA1S3, AnonymousClass001.A1S(fpr2))) {
                                EnumC32548FOy enumC32548FOy = this.replyType;
                                boolean zA1S4 = AnonymousClass001.A1S(enumC32548FOy);
                                EnumC32548FOy enumC32548FOy2 = h4f.replyType;
                                if (!GTE.A06(enumC32548FOy, enumC32548FOy2, zA1S4, AnonymousClass001.A1S(enumC32548FOy2))) {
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
        return ECK.A07(this.repliedToMessage, this.message, this.status, this.replyType);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
