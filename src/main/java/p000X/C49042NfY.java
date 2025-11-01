package p000X;

import java.lang.ref.WeakReference;

/* renamed from: X.NfY, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49042NfY implements OT9 {
    public C49068Nfy A00;
    public LVK A01;
    public WeakReference A02;

    @Override // p000X.OT9
    public void ASU() {
        WeakReference weakReference;
        LVK lvk = this.A01;
        if (lvk == null && ((weakReference = this.A02) == null || (lvk = (LVK) weakReference.get()) == null)) {
            return;
        }
        lvk.A0B.A00(null, this.A00, C0RG.A00, C0RG.A01);
    }
}
