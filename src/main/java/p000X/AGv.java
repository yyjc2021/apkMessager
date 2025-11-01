package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes5.dex */
public final class AGv implements InterfaceC36431HSl, Serializable, Cloneable {
    public String action_context;
    public String action_issued_by;
    public Long action_issued_time;
    public EnumC198569Zn action_type;
    public String action_uuid;
    public static final C58942lE A04 = new C58942lE("action_uuid", (byte) 11, 1);
    public static final C58942lE A03 = new C58942lE("action_type", (byte) 8, 2);
    public static final C58942lE A01 = new C58942lE("action_issued_by", (byte) 11, 3);
    public static final C58942lE A00 = new C58942lE("action_context", (byte) 11, 4);
    public static final C58942lE A02 = new C58942lE("action_issued_time", (byte) 10, 5);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.action_uuid != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.action_uuid);
        }
        if (this.action_type != null) {
            abstractC30253EFc.A0y(A03);
            EnumC198569Zn enumC198569Zn = this.action_type;
            abstractC30253EFc.A0w(enumC198569Zn == null ? 0 : enumC198569Zn.value);
        }
        if (this.action_issued_by != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.action_issued_by);
        }
        if (this.action_context != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.action_context);
        }
        if (this.action_issued_time != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.action_issued_time);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof AGv) {
                    AGv aGv = (AGv) obj;
                    String str = this.action_uuid;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = aGv.action_uuid;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        EnumC198569Zn enumC198569Zn = this.action_type;
                        boolean zA1S2 = AnonymousClass001.A1S(enumC198569Zn);
                        EnumC198569Zn enumC198569Zn2 = aGv.action_type;
                        if (GTE.A06(enumC198569Zn, enumC198569Zn2, zA1S2, AnonymousClass001.A1S(enumC198569Zn2))) {
                            String str3 = this.action_issued_by;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = aGv.action_issued_by;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.action_context;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = aGv.action_context;
                                if (GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
                                    Long l = this.action_issued_time;
                                    boolean zA1S5 = AnonymousClass001.A1S(l);
                                    Long l2 = aGv.action_issued_time;
                                    if (!GTE.A0B(l, l2, zA1S5, AnonymousClass001.A1S(l2))) {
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
        return Arrays.deepHashCode(new Object[]{this.action_uuid, this.action_type, this.action_issued_by, this.action_context, this.action_issued_time});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
