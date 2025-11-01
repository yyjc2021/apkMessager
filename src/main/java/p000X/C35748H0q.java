package p000X;

import java.io.Serializable;

/* renamed from: X.H0q, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35748H0q implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("query", (byte) 11, 1);
    public static final C58942lE A01 = ECK.A0v("target_user_id", (byte) 11);
    public String query;
    public String target_user_id;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.query != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.query);
        }
        if (this.target_user_id != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.target_user_id);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35748H0q) {
                    C35748H0q c35748H0q = (C35748H0q) obj;
                    String str = this.query;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35748H0q.query;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.target_user_id;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = c35748H0q.target_user_id;
                        if (!GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.query, this.target_user_id);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
