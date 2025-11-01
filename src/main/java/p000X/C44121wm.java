package p000X;

import java.util.List;

/* renamed from: X.1wm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44121wm {
    public C41681s6 A00;
    public AbstractC52182Sx A01;
    public InterfaceC78153k7 A02;
    public AnonymousClass476 A03;
    public C44281x2 A04;
    public C44241wy A05;
    public InterfaceC874245b A06 = C44131wn.A00;
    public List A07;

    public final C44291x3 A00(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        if (this.A05 == null) {
            this.A05 = new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, false);
        }
        this.A00 = C41681s6.A02(c41681s6);
        if (this.A02 == null) {
            this.A02 = c41681s6.A04;
        }
        if (this.A03 == null) {
            this.A03 = new C44141wo(c41681s6.A0C, 1, false, false);
        }
        if (this.A04 == null) {
            this.A04 = new C44281x2(this);
        }
        return new C44291x3(this);
    }
}
