package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4X implements InterfaceC36431HSl, Serializable, Cloneable {
    public H5C message;
    public String messageId;
    public EnumC32558FPi takedownSource;
    public FP5 takedownState;
    public C35827H3r threadKey;
    public static final C58942lE A04 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A01 = ECK.A0k();
    public static final C58942lE A03 = ECF.A0z("takedownState", (byte) 8, 3);
    public static final C58942lE A02 = ECH.A0X("takedownSource", (byte) 8);
    public static final C58942lE A00 = ECH.A0Y("message", (byte) 12);

    public static void A00(H4X h4x) {
        if (h4x.threadKey == null) {
            throw FEj.A00(h4x);
        }
        if (h4x.messageId == null) {
            throw FEj.A02(h4x, "Required field 'messageId' was not present! Struct: ");
        }
        if (h4x.takedownState == null) {
            throw FEj.A02(h4x, "Required field 'takedownState' was not present! Struct: ");
        }
        if (h4x.takedownSource == null) {
            throw FEj.A02(h4x, "Required field 'takedownSource' was not present! Struct: ");
        }
        if (h4x.message == null) {
            throw FEj.A02(h4x, "Required field 'message' was not present! Struct: ");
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
            abstractC30253EFc.A0y(A04);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.takedownState != null) {
            abstractC30253EFc.A0y(A03);
            FP5 fp5 = this.takedownState;
            abstractC30253EFc.A0w(fp5 == null ? 0 : fp5.value);
        }
        if (this.takedownSource != null) {
            abstractC30253EFc.A0y(A02);
            EnumC32558FPi enumC32558FPi = this.takedownSource;
            abstractC30253EFc.A0w(enumC32558FPi != null ? enumC32558FPi.value : 0);
        }
        if (this.message != null) {
            abstractC30253EFc.A0y(A00);
            this.message.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4X) {
                    H4X h4x = (H4X) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h4x.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h4x.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            FP5 fp5 = this.takedownState;
                            boolean zA1S3 = AnonymousClass001.A1S(fp5);
                            FP5 fp52 = h4x.takedownState;
                            if (GTE.A06(fp5, fp52, zA1S3, AnonymousClass001.A1S(fp52))) {
                                EnumC32558FPi enumC32558FPi = this.takedownSource;
                                boolean zA1S4 = AnonymousClass001.A1S(enumC32558FPi);
                                EnumC32558FPi enumC32558FPi2 = h4x.takedownSource;
                                if (GTE.A06(enumC32558FPi, enumC32558FPi2, zA1S4, AnonymousClass001.A1S(enumC32558FPi2))) {
                                    H5C h5c = this.message;
                                    boolean zA1S5 = AnonymousClass001.A1S(h5c);
                                    H5C h5c2 = h4x.message;
                                    if (!GTE.A05(h5c, h5c2, zA1S5, AnonymousClass001.A1S(h5c2))) {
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
        return ECK.A08(this.threadKey, this.messageId, this.takedownState, this.takedownSource, this.message);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
