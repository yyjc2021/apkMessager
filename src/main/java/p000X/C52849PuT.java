package p000X;

/* renamed from: X.PuT */
/* loaded from: classes10.dex */
public final class C52849PuT {
    public C53786QbC A00;
    public boolean A01;

    public final void A00(String str) {
        A01(AbstractC10760Rg.A0Z("Can only check if prepared on the Optic thread. ", str));
        if (!this.A01) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0x("Not prepared: ", str, " Current thread: ", Thread.currentThread().getName()));
        }
    }

    public final void A01(String str) {
        if (!this.A00.A09()) {
            throw AbstractC50864Ofz.A12(str, " Current thread: ", Thread.currentThread().getName());
        }
    }

    public final void A02(boolean z, String str) {
        A01(AbstractC10760Rg.A0Z("Can only set the prepared state on the Optic thread. ", str));
        this.A01 = z;
    }
}
