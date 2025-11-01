package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H24 implements InterfaceC36431HSl, Serializable, Cloneable {
    public String gamification_product_description;
    public String thread_emoji;
    public Long thread_emoji_expiration_time;
    public static final C58942lE A00 = ECF.A0z("gamification_product_description", (byte) 11, 1);
    public static final C58942lE A02 = ECK.A0v("thread_emoji", (byte) 11);
    public static final C58942lE A01 = ECF.A0z("thread_emoji_expiration_time", (byte) 10, 3);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.gamification_product_description == null) {
            throw FEj.A02(this, "Required field 'gamification_product_description' was not present! Struct: ");
        }
        if (this.thread_emoji == null) {
            throw FEj.A02(this, "Required field 'thread_emoji' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.gamification_product_description != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.gamification_product_description);
        }
        if (this.thread_emoji != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.thread_emoji);
        }
        if (this.thread_emoji_expiration_time != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.thread_emoji_expiration_time);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H24) {
                    H24 h24 = (H24) obj;
                    String str = this.gamification_product_description;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = h24.gamification_product_description;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.thread_emoji;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = h24.thread_emoji;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            Long l = this.thread_emoji_expiration_time;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h24.thread_emoji_expiration_time;
                            if (!GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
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
        return ECK.A06(this.gamification_product_description, this.thread_emoji, this.thread_emoji_expiration_time);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
