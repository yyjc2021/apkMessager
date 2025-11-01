package p000X;

import java.io.Serializable;

/* renamed from: X.H0z, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35757H0z implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECK.A0j();
    public static final C58942lE A01 = ECK.A0u("settingEnabled");
    public Long fbid;
    public Boolean settingEnabled;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.fbid == null) {
            throw FEj.A02(this, "Required field 'fbid' was not present! Struct: ");
        }
        if (this.settingEnabled == null) {
            throw FEj.A02(this, "Required field 'settingEnabled' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.fbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.fbid);
        }
        if (this.settingEnabled != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.settingEnabled);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35757H0z) {
                    C35757H0z c35757H0z = (C35757H0z) obj;
                    Long l = this.fbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35757H0z.fbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Boolean bool = this.settingEnabled;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = c35757H0z.settingEnabled;
                        if (!GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.fbid, this.settingEnabled);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
