package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H2b, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35785H2b implements InterfaceC36431HSl, Serializable, Cloneable {
    public Map extra;
    public List participantsToAdd;
    public Boolean supportPartialSuccess;
    public Long threadId;
    public static final C58942lE A03 = ECF.A0z("threadId", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("participantsToAdd", (byte) 15, 2);
    public static final C58942lE A02 = ECK.A0w("supportPartialSuccess", (byte) 2);
    public static final C58942lE A00 = ECF.A0z("extra", DalvikInternals.IOPRIO_CLASS_SHIFT, 99);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.threadId);
        }
        if (this.participantsToAdd != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.participantsToAdd);
            Iterator it = this.participantsToAdd.iterator();
            while (it.hasNext()) {
                ((H5H) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.supportPartialSuccess != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.supportPartialSuccess);
        }
        if (this.extra != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0Z(abstractC30253EFc, this.extra);
            Iterator itA12 = AnonymousClass001.A12(this.extra);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA12);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35785H2b) {
                    C35785H2b c35785H2b = (C35785H2b) obj;
                    Long l = this.threadId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35785H2b.threadId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        List list = this.participantsToAdd;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35785H2b.participantsToAdd;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            Boolean bool = this.supportPartialSuccess;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = c35785H2b.supportPartialSuccess;
                            if (GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
                                Map map = this.extra;
                                boolean zA1S4 = AnonymousClass001.A1S(map);
                                Map map2 = c35785H2b.extra;
                                if (!GTE.A0F(map, map2, zA1S4, AnonymousClass001.A1S(map2))) {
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
        return ECK.A07(this.threadId, this.participantsToAdd, this.supportPartialSuccess, this.extra);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
