package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H2h */
/* loaded from: classes7.dex */
public final class C35791H2h implements InterfaceC36431HSl, Serializable, Cloneable {
    public List addedParticipants;
    public Integer errorCode;
    public String errorMessage;
    public Map extra;
    public Boolean success;
    public static final C58942lE A04 = ECF.A0z("success", (byte) 2, 1);
    public static final C58942lE A00 = ECF.A0z("addedParticipants", (byte) 15, 2);
    public static final C58942lE A01 = ECF.A0z("errorCode", (byte) 8, 3);
    public static final C58942lE A02 = ECF.A0z("errorMessage", (byte) 11, 4);
    public static final C58942lE A03 = ECF.A0z("extra", DalvikInternals.IOPRIO_CLASS_SHIFT, 99);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.success != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.success);
        }
        if (this.addedParticipants != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.addedParticipants);
            Iterator it = this.addedParticipants.iterator();
            while (it.hasNext()) {
                ((H5H) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.errorCode != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.errorCode);
        }
        if (this.errorMessage != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.errorMessage);
        }
        if (this.extra != null) {
            abstractC30253EFc.A0y(A03);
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
                if (obj instanceof C35791H2h) {
                    C35791H2h c35791H2h = (C35791H2h) obj;
                    Boolean bool = this.success;
                    boolean zA1S = AnonymousClass001.A1S(bool);
                    Boolean bool2 = c35791H2h.success;
                    if (GTE.A07(bool, bool2, zA1S, AnonymousClass001.A1S(bool2))) {
                        List list = this.addedParticipants;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35791H2h.addedParticipants;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            Integer num = this.errorCode;
                            boolean zA1S3 = AnonymousClass001.A1S(num);
                            Integer num2 = c35791H2h.errorCode;
                            if (GTE.A0A(num, num2, zA1S3, AnonymousClass001.A1S(num2))) {
                                String str = this.errorMessage;
                                boolean zA1S4 = AnonymousClass001.A1S(str);
                                String str2 = c35791H2h.errorMessage;
                                if (GTE.A0D(str, str2, zA1S4, AnonymousClass001.A1S(str2))) {
                                    Map map = this.extra;
                                    boolean zA1S5 = AnonymousClass001.A1S(map);
                                    Map map2 = c35791H2h.extra;
                                    if (!GTE.A0F(map, map2, zA1S5, AnonymousClass001.A1S(map2))) {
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
        return ECK.A08(this.success, this.addedParticipants, this.errorCode, this.errorMessage, this.extra);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
