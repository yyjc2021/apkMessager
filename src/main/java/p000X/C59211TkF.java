package p000X;

import java.io.Serializable;

/* renamed from: X.TkF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59211TkF implements InterfaceC36431HSl, Serializable, Cloneable {
    public C59188Tjq auxiliary_action;
    public String image_url;
    public String subtitle;
    public String title;
    public static final C58942lE A03 = ECF.A0z("title", (byte) 11, 1);
    public static final C58942lE A02 = ECK.A0v("subtitle", (byte) 11);
    public static final C58942lE A01 = ECK.A0w("image_url", (byte) 11);
    public static final C58942lE A00 = ECF.A0z("auxiliary_action", (byte) 12, 4);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.title != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.title);
        }
        if (this.subtitle != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.subtitle);
        }
        if (this.image_url != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.image_url);
        }
        if (this.auxiliary_action != null) {
            abstractC30253EFc.A0y(A00);
            this.auxiliary_action.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59211TkF) {
                    C59211TkF c59211TkF = (C59211TkF) obj;
                    String str = this.title;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c59211TkF.title;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.subtitle;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = c59211TkF.subtitle;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            String str5 = this.image_url;
                            boolean zA1S3 = AnonymousClass001.A1S(str5);
                            String str6 = c59211TkF.image_url;
                            if (GTE.A0D(str5, str6, zA1S3, AnonymousClass001.A1S(str6))) {
                                C59188Tjq c59188Tjq = this.auxiliary_action;
                                boolean zA1S4 = AnonymousClass001.A1S(c59188Tjq);
                                C59188Tjq c59188Tjq2 = c59211TkF.auxiliary_action;
                                if (!GTE.A05(c59188Tjq, c59188Tjq2, zA1S4, AnonymousClass001.A1S(c59188Tjq2))) {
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
        return ECK.A07(this.title, this.subtitle, this.image_url, this.auxiliary_action);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
