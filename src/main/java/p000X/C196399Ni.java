package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Ni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196399Ni extends C1H4 {
    public float A00;
    public C29X A01;
    public C6I3 A02;
    public PlayerOrigin A03;
    public C6J9 A04;
    public List A05;
    public boolean A06 = false;
    public boolean A07 = true;
    public boolean A08 = false;

    public C196399Ni(C29X c29x, C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9, List list, float f) {
        this.A03 = playerOrigin;
        this.A00 = f;
        this.A04 = c6j9;
        this.A05 = list;
        this.A02 = c6i3;
        this.A01 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C6I3 c6i3 = this.A02;
        AbstractC188128tk c9v3 = this.A07 ? new C9V3() : new AbstractC188128tk() { // from class: X.9V5
        };
        if (c6i3 == null) {
            c6i3 = C6I3.A0F;
        }
        C88Z c88zA05 = C88Y.A05(c479229a.A06);
        C6J9 c6j9 = this.A04;
        c88zA05.A2Q(c6j9.A01);
        c88zA05.A2T(c9v3);
        c88zA05.A2S(this.A03);
        c88zA05.A2R(c6i3);
        c88zA05.A01.A0M = this.A05;
        c88zA05.A2W(false);
        c88zA05.A2U(c6j9);
        c88zA05.A2V(this.A06);
        c88zA05.A2P(this.A00);
        C29Y c29y = C29X.A02;
        boolean z = this.A08;
        C22477AmH c22477AmH = new C22477AmH(40, this, c479229a);
        Integer num = C0RG.A1G;
        if (!z) {
            c22477AmH = null;
        }
        AbstractC49322Fi.A00(c88zA05, AbstractC165637oT.A0T(null, num, c22477AmH).A00(this.A01));
        return new C2YA(c88zA05.A2N(), null, AbstractC93754aD.A1b(C2Y9.A00(C53582a8.class), new C53582a8(900907473652242L)));
    }
}
