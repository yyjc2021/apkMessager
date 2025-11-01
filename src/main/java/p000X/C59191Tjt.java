package p000X;

import java.io.Serializable;

/* renamed from: X.Tjt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59191Tjt implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer qualityOfService;
    public String topicName;
    public static final C58942lE A01 = ECF.A0z("topicName", (byte) 11, 1);
    public static final C58942lE A00 = ECF.A0z("qualityOfService", (byte) 8, 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.topicName != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.topicName);
        }
        if (this.qualityOfService != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.qualityOfService);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59191Tjt) {
                    C59191Tjt c59191Tjt = (C59191Tjt) obj;
                    String str = this.topicName;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c59191Tjt.topicName;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        Integer num = this.qualityOfService;
                        boolean zA1S2 = AnonymousClass001.A1S(num);
                        Integer num2 = c59191Tjt.qualityOfService;
                        if (!GTE.A0A(num, num2, zA1S2, AnonymousClass001.A1S(num2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.topicName, this.qualityOfService);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
