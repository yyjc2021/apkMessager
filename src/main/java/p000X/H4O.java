package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4O implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long eventId;
    public Long eventInfoBarId;
    public String eventInfoBarStyle;
    public H5I stickerBounds;
    public static final C58942lE A01 = ECF.A0z("eventInfoBarId", (byte) 10, 1);
    public static final C58942lE A00 = ECK.A0v("eventId", (byte) 10);
    public static final C58942lE A02 = ECF.A0z("eventInfoBarStyle", (byte) 11, 3);
    public static final C58942lE A03 = ECF.A0z("stickerBounds", (byte) 12, 4);

    public static void A00(H4O h4o) {
        if (h4o.eventInfoBarId == null) {
            throw FEj.A02(h4o, "Required field 'eventInfoBarId' was not present! Struct: ");
        }
        if (h4o.eventId == null) {
            throw FEj.A02(h4o, "Required field 'eventId' was not present! Struct: ");
        }
        if (h4o.eventInfoBarStyle == null) {
            throw FEj.A02(h4o, "Required field 'eventInfoBarStyle' was not present! Struct: ");
        }
        if (h4o.stickerBounds == null) {
            throw FEj.A02(h4o, "Required field 'stickerBounds' was not present! Struct: ");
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
        if (this.eventInfoBarId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.eventInfoBarId);
        }
        if (this.eventId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.eventId);
        }
        if (this.eventInfoBarStyle != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.eventInfoBarStyle);
        }
        if (this.stickerBounds != null) {
            abstractC30253EFc.A0y(A03);
            this.stickerBounds.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4O) {
                    H4O h4o = (H4O) obj;
                    Long l = this.eventInfoBarId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h4o.eventInfoBarId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.eventId;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = h4o.eventId;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            String str = this.eventInfoBarStyle;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = h4o.eventInfoBarStyle;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                H5I h5i = this.stickerBounds;
                                boolean zA1S4 = AnonymousClass001.A1S(h5i);
                                H5I h5i2 = h4o.stickerBounds;
                                if (!GTE.A05(h5i, h5i2, zA1S4, AnonymousClass001.A1S(h5i2))) {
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
        return ECK.A07(this.eventInfoBarId, this.eventId, this.eventInfoBarStyle, this.stickerBounds);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
