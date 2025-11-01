package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H4T implements InterfaceC36431HSl, Serializable, Cloneable {
    public String aggregatedTitle;
    public String bannerType;
    public Long banner_visible_end_time;
    public C35860H4y singleViewData;
    public C35827H3r threadKey;
    public static final C58942lE A04 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A01 = ECF.A0z("bannerType", (byte) 11, 2);
    public static final C58942lE A03 = ECK.A0w("singleViewData", (byte) 12);
    public static final C58942lE A02 = ECF.A0z("banner_visible_end_time", (byte) 10, 4);
    public static final C58942lE A00 = ECH.A0Y("aggregatedTitle", (byte) 11);

    public static void A00(H4T h4t) {
        if (h4t.threadKey == null) {
            throw FEj.A00(h4t);
        }
        if (h4t.bannerType == null) {
            throw FEj.A02(h4t, "Required field 'bannerType' was not present! Struct: ");
        }
        if (h4t.singleViewData == null) {
            throw FEj.A02(h4t, "Required field 'singleViewData' was not present! Struct: ");
        }
        if (h4t.banner_visible_end_time == null) {
            throw FEj.A02(h4t, "Required field 'banner_visible_end_time' was not present! Struct: ");
        }
        if (h4t.aggregatedTitle == null) {
            throw FEj.A02(h4t, "Required field 'aggregatedTitle' was not present! Struct: ");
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
        if (this.bannerType != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.bannerType);
        }
        if (this.singleViewData != null) {
            abstractC30253EFc.A0y(A03);
            this.singleViewData.DM3(abstractC30253EFc);
        }
        if (this.banner_visible_end_time != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.banner_visible_end_time);
        }
        if (this.aggregatedTitle != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.aggregatedTitle);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H4T) {
                    H4T h4t = (H4T) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h4t.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.bannerType;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h4t.bannerType;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            C35860H4y c35860H4y = this.singleViewData;
                            boolean zA1S3 = AnonymousClass001.A1S(c35860H4y);
                            C35860H4y c35860H4y2 = h4t.singleViewData;
                            if (GTE.A05(c35860H4y, c35860H4y2, zA1S3, AnonymousClass001.A1S(c35860H4y2))) {
                                Long l = this.banner_visible_end_time;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = h4t.banner_visible_end_time;
                                if (GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
                                    String str3 = this.aggregatedTitle;
                                    boolean zA1S5 = AnonymousClass001.A1S(str3);
                                    String str4 = h4t.aggregatedTitle;
                                    if (!GTE.A0D(str3, str4, zA1S5, AnonymousClass001.A1S(str4))) {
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
        return ECK.A08(this.threadKey, this.bannerType, this.singleViewData, this.banner_visible_end_time, this.aggregatedTitle);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
