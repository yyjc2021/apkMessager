package p000X;

/* renamed from: X.0rp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21540rp {
    public int A00;
    public C21800sH A01;
    public final int A02;
    public final /* synthetic */ C21200rG A03;

    public C21540rp(C21200rG c21200rG, int i) {
        this.A03 = c21200rG;
        this.A02 = i;
    }

    public final C21800sH A00() {
        if (this.A00 <= 0) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        C21800sH c21800sH = this.A01;
        if (c21800sH != null) {
            return c21800sH;
        }
        throw AnonymousClass001.A0L("Required value was null.");
    }
}
