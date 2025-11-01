package p000X;

import java.io.Serializable;

/* renamed from: X.TkE, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59210TkE implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long copresenceObjectID;
    public SYF copresenceRichAvailability;
    public SYI richAvailability;
    public static final C58942lE A00 = ECF.A0z("copresenceObjectID", (byte) 10, 1);
    public static final C58942lE A02 = ECF.A0z("richAvailability", (byte) 8, 2);
    public static final C58942lE A01 = ECK.A0w("copresenceRichAvailability", (byte) 8);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.copresenceObjectID != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.copresenceObjectID);
        }
        if (this.richAvailability != null) {
            abstractC30253EFc.A0y(A02);
            SYI syi = this.richAvailability;
            abstractC30253EFc.A0w(syi == null ? 0 : syi.value);
        }
        if (this.copresenceRichAvailability != null) {
            abstractC30253EFc.A0y(A01);
            SYF syf = this.copresenceRichAvailability;
            abstractC30253EFc.A0w(syf != null ? syf.value : 0);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59210TkE) {
                    C59210TkE c59210TkE = (C59210TkE) obj;
                    Long l = this.copresenceObjectID;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59210TkE.copresenceObjectID;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        SYI syi = this.richAvailability;
                        boolean zA1S2 = AnonymousClass001.A1S(syi);
                        SYI syi2 = c59210TkE.richAvailability;
                        if (GTE.A06(syi, syi2, zA1S2, AnonymousClass001.A1S(syi2))) {
                            SYF syf = this.copresenceRichAvailability;
                            boolean zA1S3 = AnonymousClass001.A1S(syf);
                            SYF syf2 = c59210TkE.copresenceRichAvailability;
                            if (!GTE.A06(syf, syf2, zA1S3, AnonymousClass001.A1S(syf2))) {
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
        return ECK.A06(this.copresenceObjectID, this.richAvailability, this.copresenceRichAvailability);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
