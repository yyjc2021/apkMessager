package p000X;

/* renamed from: X.LFv */
/* loaded from: classes9.dex */
public final class C44981LFv implements InterfaceC33531cC {
    public static final C44981LFv A01 = new C44981LFv(null);
    public final String A00;

    public /* synthetic */ C44981LFv(String str) {
        this.A00 = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C44981LFv) {
            return AbstractC94814cG.A01(this.A00, ((C44981LFv) obj).A00);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC44811L6q.A01(this.A00);
    }
}
