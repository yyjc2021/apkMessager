package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.TkK, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59216TkK implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long irisSeqId;
    public List irisTags;
    public List protectedProfileIdsAdded;
    public List protectedProfileIdsRemoved;
    public List unprotectedProfileIdsAdded;
    public List unprotectedProfileIdsRemoved;
    public static final C58942lE A02 = ECF.A0z("protectedProfileIdsAdded", (byte) 15, 1);
    public static final C58942lE A03 = ECK.A0v("protectedProfileIdsRemoved", (byte) 15);
    public static final C58942lE A04 = ECK.A0w("unprotectedProfileIdsAdded", (byte) 15);
    public static final C58942lE A05 = ECH.A0X("unprotectedProfileIdsRemoved", (byte) 15);
    public static final C58942lE A00 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A01 = ECF.A0z("irisTags", (byte) 15, 1015);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.protectedProfileIdsAdded != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.protectedProfileIdsAdded, (byte) 10);
            Iterator it = this.protectedProfileIdsAdded.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it);
            }
        }
        if (this.protectedProfileIdsRemoved != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.protectedProfileIdsRemoved, (byte) 10);
            Iterator it2 = this.protectedProfileIdsRemoved.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it2);
            }
        }
        if (this.unprotectedProfileIdsAdded != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.unprotectedProfileIdsAdded, (byte) 10);
            Iterator it3 = this.unprotectedProfileIdsAdded.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it3);
            }
        }
        if (this.unprotectedProfileIdsRemoved != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.unprotectedProfileIdsRemoved, (byte) 10);
            Iterator it4 = this.unprotectedProfileIdsRemoved.iterator();
            while (it4.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it4);
            }
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.irisTags);
            Iterator it5 = this.irisTags.iterator();
            while (it5.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it5);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59216TkK) {
                    C59216TkK c59216TkK = (C59216TkK) obj;
                    List list = this.protectedProfileIdsAdded;
                    boolean zA1S = AnonymousClass001.A1S(list);
                    List list2 = c59216TkK.protectedProfileIdsAdded;
                    if (GTE.A0E(list, list2, zA1S, AnonymousClass001.A1S(list2))) {
                        List list3 = this.protectedProfileIdsRemoved;
                        boolean zA1S2 = AnonymousClass001.A1S(list3);
                        List list4 = c59216TkK.protectedProfileIdsRemoved;
                        if (GTE.A0E(list3, list4, zA1S2, AnonymousClass001.A1S(list4))) {
                            List list5 = this.unprotectedProfileIdsAdded;
                            boolean zA1S3 = AnonymousClass001.A1S(list5);
                            List list6 = c59216TkK.unprotectedProfileIdsAdded;
                            if (GTE.A0E(list5, list6, zA1S3, AnonymousClass001.A1S(list6))) {
                                List list7 = this.unprotectedProfileIdsRemoved;
                                boolean zA1S4 = AnonymousClass001.A1S(list7);
                                List list8 = c59216TkK.unprotectedProfileIdsRemoved;
                                if (GTE.A0E(list7, list8, zA1S4, AnonymousClass001.A1S(list8))) {
                                    Long l = this.irisSeqId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l);
                                    Long l2 = c59216TkK.irisSeqId;
                                    if (GTE.A0B(l, l2, zA1S5, AnonymousClass001.A1S(l2))) {
                                        List list9 = this.irisTags;
                                        boolean zA1S6 = AnonymousClass001.A1S(list9);
                                        List list10 = c59216TkK.irisTags;
                                        if (!GTE.A0E(list9, list10, zA1S6, AnonymousClass001.A1S(list10))) {
                                        }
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
        return Arrays.deepHashCode(new Object[]{this.protectedProfileIdsAdded, this.protectedProfileIdsRemoved, this.unprotectedProfileIdsAdded, this.unprotectedProfileIdsRemoved, this.irisSeqId, this.irisTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
