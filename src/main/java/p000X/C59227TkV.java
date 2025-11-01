package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.TkV, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59227TkV implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("feature_access_mode", (byte) 8, 1);
    public SYE feature_access_mode;

    public static C59227TkV A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        SYE sye = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C59227TkV c59227TkV = new C59227TkV();
                c59227TkV.feature_access_mode = sye;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c59227TkV;
            }
            if (c58942lEA0h.A03 == 1 && b == 8) {
                int iA0f = abstractC30253EFc.A0f();
                sye = iA0f != 0 ? iA0f != 1 ? iA0f != 2 ? iA0f != 3 ? null : SYE.NOBODY : SYE.EVERYONE_IN_CALL : SYE.MODERATORS_ONLY : SYE.UNKNOWN;
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.feature_access_mode != null) {
            abstractC30253EFc.A0y(A00);
            SYE sye = this.feature_access_mode;
            abstractC30253EFc.A0w(sye == null ? 0 : sye.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59227TkV) {
                    SYE sye = this.feature_access_mode;
                    boolean zA1S = AnonymousClass001.A1S(sye);
                    SYE sye2 = ((C59227TkV) obj).feature_access_mode;
                    if (!GTE.A06(sye, sye2, zA1S, AnonymousClass001.A1S(sye2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.feature_access_mode);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
