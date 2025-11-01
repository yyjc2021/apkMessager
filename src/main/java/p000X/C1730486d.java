package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.86d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1730486d implements InterfaceC22152Agc {
    public static final long A02 = Double.doubleToRawLongBits(154.0d);
    public static final long A03 = Double.doubleToRawLongBits(97.0d);
    public final AnonymousClass709 A00;
    public final InterfaceC22181AhA A01;

    public C1730486d(InterfaceC22181AhA interfaceC22181AhA) {
        this.A01 = interfaceC22181AhA;
        this.A00 = AnonymousClass709.A05;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        boolean zA0Q = C24750yX.A0Q(0, c44101wk, c6ba);
        Photo photo = ((C198049Wx) AbstractC165617oR.A0f(interfaceC21908AcS, 2)).A01;
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c44101wk);
        C9JQ c9jqA05 = C9Q7.A05(c44101wk);
        C9Q7 c9q7 = c9jqA05.A01;
        c9q7.A04 = fbUserSessionA09;
        BitSet bitSet = c9jqA05.A02;
        bitSet.set(0);
        c9q7.A09 = photo;
        bitSet.set(zA0Q ? 1 : 0);
        c9q7.A05 = InterfaceC84623wX.A0B;
        c9q7.A0E = false;
        c9q7.A07 = c6ba;
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c9jqA05, C61692qy.A01(C61682qx.A00(C61682qx.A00(null, C0RG.A0C, 0, A02), C0RG.A00, 0, A03), C0RG.A1G, new C22394Aku(37, c44101wk, this, interfaceC21908AcS), 2));
        AbstractC88894Cm.A05(c9jqA05.A02, c9jqA05.A03, 2);
        c9jqA05.A0D();
        C9Q7 c9q72 = c9jqA05.A01;
        C24750yX.A0C(c9q72);
        return c9q72;
    }

    public C1730486d() {
        this(null);
    }
}
