package p000X;

import java.io.Serializable;

/* renamed from: X.H0o, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35746H0o implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("timestamp", (byte) 8, 1);
    public static final C58942lE A01 = ECF.A0z("url", (byte) 11, 2);
    public Integer timestamp;
    public String url;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.timestamp);
        }
        if (this.url != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.url);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35746H0o) {
                    C35746H0o c35746H0o = (C35746H0o) obj;
                    Integer num = this.timestamp;
                    boolean zA1S = AnonymousClass001.A1S(num);
                    Integer num2 = c35746H0o.timestamp;
                    if (GTE.A0A(num, num2, zA1S, AnonymousClass001.A1S(num2))) {
                        String str = this.url;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35746H0o.url;
                        if (!GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.timestamp, this.url);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
