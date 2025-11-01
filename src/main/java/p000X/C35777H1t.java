package p000X;

import java.io.Serializable;

/* renamed from: X.H1t, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35777H1t implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("about_user_id", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("info_type", (byte) 11, 2);
    public static final C58942lE A02 = ECK.A0w("value", (byte) 11);
    public Long about_user_id;
    public String info_type;
    public String value;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.about_user_id != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.about_user_id);
        }
        if (this.info_type != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.info_type);
        }
        if (this.value != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35777H1t) {
                    C35777H1t c35777H1t = (C35777H1t) obj;
                    Long l = this.about_user_id;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35777H1t.about_user_id;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.info_type;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35777H1t.info_type;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.value;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35777H1t.value;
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
        return ECK.A06(this.about_user_id, this.info_type, this.value);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
