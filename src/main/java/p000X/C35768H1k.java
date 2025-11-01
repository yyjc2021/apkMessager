package p000X;

import java.io.Serializable;

/* renamed from: X.H1k, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35768H1k implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("reported_timestamp_ms", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("token", (byte) 11, 2);
    public Long reported_timestamp_ms;
    public String token;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.reported_timestamp_ms != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.reported_timestamp_ms);
        }
        if (this.token != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.token);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35768H1k) {
                    C35768H1k c35768H1k = (C35768H1k) obj;
                    Long l = this.reported_timestamp_ms;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35768H1k.reported_timestamp_ms;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.token;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35768H1k.token;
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
        return ECK.A05(this.reported_timestamp_ms, this.token);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
