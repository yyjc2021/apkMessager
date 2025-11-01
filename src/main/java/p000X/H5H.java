package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H5H implements InterfaceC36431HSl, Serializable, Cloneable {
    public final Long fbid;
    public final String name;
    public final String phoneNumber;
    public static final C58942lE A00 = ECK.A0j();
    public static final C58942lE A02 = ECF.A0z("phoneNumber", (byte) 11, 2);
    public static final C58942lE A01 = ECK.A0w("name", (byte) 11);

    public H5H(Long l, String str, String str2) {
        this.fbid = l;
        this.phoneNumber = str;
        this.name = str2;
    }

    public static H5H A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        Long lA0C = null;
        String strA0l = null;
        String strA0l2 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                return new H5H(lA0C, strA0l, strA0l2);
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s == 3 && b == 11) {
                        strA0l2 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 11) {
                    strA0l = abstractC30253EFc.A0l();
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 10) {
                lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.fbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.fbid);
        }
        if (this.phoneNumber != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.phoneNumber);
        }
        if (this.name != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.name);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H5H) {
                    H5H h5h = (H5H) obj;
                    Long l = this.fbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h5h.fbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.phoneNumber;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h5h.phoneNumber;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.name;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = h5h.name;
                            if (!GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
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
        return ECK.A06(this.fbid, this.phoneNumber, this.name);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
