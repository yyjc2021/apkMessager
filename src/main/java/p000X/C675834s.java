package p000X;

/* renamed from: X.34s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C675834s extends C3JY {
    public C1G8 A00;
    public C1G8 A01;
    public String A02;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{src_pkg=");
        sbA0k.append(this.A03);
        sbA0k.append(", phone_id=");
        C1G8 c1g8 = this.A00;
        sbA0k.append(c1g8 == null ? null : c1g8.toString());
        sbA0k.append(", status=");
        sbA0k.append(A00());
        sbA0k.append(", duration=");
        long j = super.A00;
        if (j == -1) {
            throw AnonymousClass001.A0L("End timestamp not initialized yet.");
        }
        sbA0k.append((int) (j - super.A02));
        sbA0k.append(", prev_phone_id=");
        C1G8 c1g82 = this.A01;
        sbA0k.append(c1g82 != null ? c1g82.toString() : null);
        sbA0k.append(", sync_medium=");
        sbA0k.append(this.A02);
        return C18O.A0n(sbA0k);
    }
}
