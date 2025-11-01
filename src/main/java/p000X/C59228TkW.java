package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.TkW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59228TkW implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = ECF.A0z("reportingArguments", (byte) 12, 1);
    public C59230TkY reportingArguments;

    public C59228TkW(C59230TkY c59230TkY) {
        this.reportingArguments = c59230TkY;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.reportingArguments != null) {
            abstractC30253EFc.A0y(A00);
            this.reportingArguments.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59228TkW) {
                    C59230TkY c59230TkY = this.reportingArguments;
                    boolean zA1S = AnonymousClass001.A1S(c59230TkY);
                    C59230TkY c59230TkY2 = ((C59228TkW) obj).reportingArguments;
                    if (!GTE.A05(c59230TkY, c59230TkY2, zA1S, AnonymousClass001.A1S(c59230TkY2))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A04(this.reportingArguments);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
