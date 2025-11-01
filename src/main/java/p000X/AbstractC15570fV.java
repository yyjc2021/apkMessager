package p000X;

/* renamed from: X.0fV */
/* loaded from: classes.dex */
public abstract class AbstractC15570fV implements InterfaceC15560fU {
    public C17820l4 A00 = null;
    public boolean A01;
    public boolean A02;
    public final boolean A03;

    public abstract void A03(int i, Object obj, Object obj2);

    @Override // p000X.InterfaceC15560fU
    public final void CHY(int i, Object obj, Object obj2) {
        try {
            this.A01 = false;
            this.A02 = this.A03;
            A03(i, obj, obj2);
        } catch (ClassCastException e) {
            throw new RuntimeException("Failed to init ObjPoolItem cls because of likely improver type", e);
        }
    }

    public final void A02(boolean z) {
        if (this.A01) {
            throw AnonymousClass001.A0P(String.format("We have already called clean for this item %s.", this));
        }
        if (!z || this.A02) {
            this.A01 = true;
            this.A02 = this.A03;
            C17820l4 c17820l4 = this.A00;
            if (c17820l4 != null) {
                c17820l4.A05(this);
            }
        }
    }

    public AbstractC15570fV(boolean z) {
        this.A03 = z;
        this.A02 = z;
    }

    public void finalize() {
        int iA03 = C0DX.A03(-587105510);
        try {
            if (!this.A01) {
                this.A01 = true;
                this.A02 = this.A03;
                C17820l4 c17820l4 = this.A00;
                if (c17820l4 != null) {
                    c17820l4.A05(this);
                }
            }
        } finally {
            try {
                C0DX.A09(1000873374, iA03);
            } catch (Throwable th) {
            }
        }
        C0DX.A09(1000873374, iA03);
    }
}
