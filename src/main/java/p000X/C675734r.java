package p000X;

/* renamed from: X.34r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C675734r extends C3JY {
    public C65592y4 A00;
    public C65592y4 A01;

    public String toString() {
        C65592y4 c65592y4 = this.A01;
        C65592y4 c65592y42 = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{src_pkg=");
        sbA0k.append(this.A03);
        sbA0k.append(", status=");
        sbA0k.append(A00());
        sbA0k.append(", duration=");
        long j = super.A00;
        if (j == -1) {
            throw AnonymousClass001.A0L("End timestamp not initialized yet.");
        }
        sbA0k.append((int) (j - this.A02));
        sbA0k.append(", creation_time=");
        sbA0k.append(c65592y4 == null ? null : Long.valueOf(c65592y4.A00));
        sbA0k.append(", generator_pkg=");
        sbA0k.append(c65592y4 == null ? null : c65592y4.A02);
        sbA0k.append(", generator_action=");
        sbA0k.append(c65592y4 == null ? null : c65592y4.A01);
        sbA0k.append(", prev_generator_pkg=");
        sbA0k.append(c65592y42 == null ? null : c65592y42.A02);
        sbA0k.append(", prev_generator_action=");
        sbA0k.append(c65592y42 != null ? c65592y42.A01 : null);
        return C18O.A0n(sbA0k);
    }
}
