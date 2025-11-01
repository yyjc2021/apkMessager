package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H5G implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean edited;

    /* renamed from: id */
    public String f2012id;
    public String transcribedText;
    public static final C58942lE A01 = ECF.A0z("id", (byte) 11, 1);
    public static final C58942lE A02 = ECF.A0z("transcribedText", (byte) 11, 2);
    public static final C58942lE A00 = ECK.A0w("edited", (byte) 2);

    public static H5G A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        String strA0l = null;
        String strA0l2 = null;
        Boolean boolA09 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H5G h5g = new H5G();
                h5g.f2012id = strA0l;
                h5g.transcribedText = strA0l2;
                h5g.edited = boolA09;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                h5g.A01();
                return h5g;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s == 3 && b == 2) {
                        boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 11) {
                    strA0l2 = abstractC30253EFc.A0l();
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 11) {
                strA0l = abstractC30253EFc.A0l();
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
    }

    private void A01() {
        if (this.f2012id == null) {
            throw FEj.A02(this, "Required field 'id' was not present! Struct: ");
        }
        if (this.transcribedText == null) {
            throw FEj.A02(this, "Required field 'transcribedText' was not present! Struct: ");
        }
        if (this.edited == null) {
            throw FEj.A02(this, "Required field 'edited' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A01();
        abstractC30253EFc.A0r();
        if (this.f2012id != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.f2012id);
        }
        if (this.transcribedText != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.transcribedText);
        }
        if (this.edited != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.edited);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H5G) {
                    H5G h5g = (H5G) obj;
                    String str = this.f2012id;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h5g.f2012id;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.transcribedText;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = h5g.transcribedText;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            Boolean bool = this.edited;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = h5g.edited;
                            if (!GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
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
        return ECK.A06(this.f2012id, this.transcribedText, this.edited);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
