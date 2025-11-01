package p000X;

import java.io.Serializable;

/* renamed from: X.H0x, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35755H0x implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECK.A0j();
    public static final C58942lE A01 = ECK.A0u("settingDisabled");
    public Long fbid;
    public Boolean settingDisabled;

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.fbid == null) {
            throw FEj.A02(this, "Required field 'fbid' was not present! Struct: ");
        }
        if (this.settingDisabled == null) {
            throw FEj.A02(this, "Required field 'settingDisabled' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.fbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.fbid);
        }
        if (this.settingDisabled != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.settingDisabled);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35755H0x) {
                    C35755H0x c35755H0x = (C35755H0x) obj;
                    Long l = this.fbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35755H0x.fbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Boolean bool = this.settingDisabled;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = c35755H0x.settingDisabled;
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
        return ECK.A05(this.fbid, this.settingDisabled);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
