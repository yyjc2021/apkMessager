package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4B implements InterfaceC36431HSl, Serializable, Cloneable {
    public Byte days;
    public Short durationMinutes;
    public Short startMinutes;
    public static final C58942lE A00 = ECF.A0z("days", (byte) 3, 1);
    public static final C58942lE A02 = ECF.A0z("startMinutes", (byte) 6, 2);
    public static final C58942lE A01 = ECF.A0z("durationMinutes", (byte) 6, 3);

    public static void A00(H4B h4b) {
        if (h4b.days == null) {
            throw FEj.A02(h4b, "Required field 'days' was not present! Struct: ");
        }
        if (h4b.startMinutes == null) {
            throw FEj.A02(h4b, "Required field 'startMinutes' was not present! Struct: ");
        }
        if (h4b.durationMinutes == null) {
            throw FEj.A02(h4b, "Required field 'durationMinutes' was not present! Struct: ");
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
        if (this.days != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A0t(this.days.byteValue());
        }
        if (this.startMinutes != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A13(this.startMinutes.shortValue());
        }
        if (this.durationMinutes != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A13(this.durationMinutes.shortValue());
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4B) {
                    H4B h4b = (H4B) obj;
                    Byte b = this.days;
                    boolean zA1S = AnonymousClass001.A1S(b);
                    Byte b2 = h4b.days;
                    if (!(AnonymousClass001.A1S(b2) ^ zA1S) && (!zA1S || (b != null ? b.equals(b2) : b2 == null))) {
                        Short sh = this.startMinutes;
                        boolean zA1S2 = AnonymousClass001.A1S(sh);
                        Short sh2 = h4b.startMinutes;
                        if (!(AnonymousClass001.A1S(sh2) ^ zA1S2)) {
                            if (zA1S2) {
                                if (sh == null) {
                                    if (sh2 == null) {
                                    }
                                } else if (!sh.equals(sh2)) {
                                    return false;
                                }
                            }
                            Short sh3 = this.durationMinutes;
                            boolean zA1S3 = AnonymousClass001.A1S(sh3);
                            Short sh4 = h4b.durationMinutes;
                            if (!(AnonymousClass001.A1S(sh4) ^ zA1S3)) {
                                if (zA1S3) {
                                    if (sh3 == null) {
                                        if (sh4 == null) {
                                        }
                                    } else if (!sh3.equals(sh4)) {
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
        return ECK.A06(this.days, this.startMinutes, this.durationMinutes);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
