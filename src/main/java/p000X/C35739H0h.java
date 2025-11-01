package p000X;

import java.io.Serializable;

/* renamed from: X.H0h, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35739H0h implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("query_string", (byte) 11, 1);
    public static final C58942lE A01 = ECK.A0v("title", (byte) 11);
    public String query_string;
    public String title;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.query_string != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.query_string);
        }
        if (this.title != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.title);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35739H0h) {
                    C35739H0h c35739H0h = (C35739H0h) obj;
                    String str = this.query_string;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35739H0h.query_string;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.title;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = c35739H0h.title;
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
        return ECK.A05(this.query_string, this.title);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
