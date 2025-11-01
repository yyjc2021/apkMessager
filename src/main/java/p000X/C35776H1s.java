package p000X;

import java.io.Serializable;

/* renamed from: X.H1s, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35776H1s implements InterfaceC36431HSl, Serializable, Cloneable {
    public String answer;
    public Long product_item_id;
    public String question;
    public static final C58942lE A01 = ECF.A0z("product_item_id", (byte) 10, 1);
    public static final C58942lE A02 = ECF.A0z("question", (byte) 11, 2);
    public static final C58942lE A00 = ECK.A0w("answer", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.product_item_id != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.product_item_id);
        }
        if (this.question != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.question);
        }
        if (this.answer != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.answer);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35776H1s) {
                    C35776H1s c35776H1s = (C35776H1s) obj;
                    Long l = this.product_item_id;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35776H1s.product_item_id;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.question;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35776H1s.question;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.answer;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35776H1s.answer;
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
        return ECK.A06(this.product_item_id, this.question, this.answer);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
