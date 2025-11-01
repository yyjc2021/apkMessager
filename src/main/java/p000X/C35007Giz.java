package p000X;

/* renamed from: X.Giz */
/* loaded from: classes7.dex */
public final class C35007Giz implements InterfaceC36277HMd {
    public final /* synthetic */ F4L A00;

    public C35007Giz(F4L f4l) {
        this.A00 = f4l;
    }

    @Override // p000X.InterfaceC36277HMd
    public void C5Q(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        F4L f4l = this.A00;
        if (f4l.A08) {
            return;
        }
        if (f4l.A04 == z && f4l.A07 == z2 && f4l.A03 == z3 && f4l.A05 == z4 && f4l.A06 == z5 && (str == null || str.equals(f4l.A02))) {
            return;
        }
        F4L.A03(f4l, str, z, z2, z3, z4, z5);
        f4l.A1d();
    }
}
