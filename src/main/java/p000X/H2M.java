package p000X;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class H2M implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long begin_after;
    public Long end_before;
    public Integer max_slots_count;
    public Integer slot_length;
    public static final C58942lE A00 = ECF.A0z("begin_after", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A0v("end_before", (byte) 10);
    public static final C58942lE A03 = ECF.A0z("slot_length", (byte) 8, 3);
    public static final C58942lE A02 = ECH.A0X("max_slots_count", (byte) 8);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.begin_after != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.begin_after);
        }
        if (this.end_before != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.end_before);
        }
        if (this.slot_length != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.slot_length);
        }
        if (this.max_slots_count != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.max_slots_count);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H2M) {
                    H2M h2m = (H2M) obj;
                    Long l = this.begin_after;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = h2m.begin_after;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.end_before;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = h2m.end_before;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            Integer num = this.slot_length;
                            boolean zA1S3 = AnonymousClass001.A1S(num);
                            Integer num2 = h2m.slot_length;
                            if (GTE.A0A(num, num2, zA1S3, AnonymousClass001.A1S(num2))) {
                                Integer num3 = this.max_slots_count;
                                boolean zA1S4 = AnonymousClass001.A1S(num3);
                                Integer num4 = h2m.max_slots_count;
                                if (!GTE.A0A(num3, num4, zA1S4, AnonymousClass001.A1S(num4))) {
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
        return ECK.A07(this.begin_after, this.end_before, this.slot_length, this.max_slots_count);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
