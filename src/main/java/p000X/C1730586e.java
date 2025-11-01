package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.BitSet;
import java.util.List;
import java.util.Map;

/* renamed from: X.86e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1730586e implements InterfaceC22152Agc {
    public final InterfaceC147926v3 A00;
    public final InterfaceC21904AcO A03;
    public final InterfaceC22181AhA A04;
    public final boolean A05;
    public final InterfaceC21903AcN A02 = AnonymousClass709.A0c;
    public final C145766rE A01 = new C145766rE(EnumC145746rC.A02);

    public C1730586e(InterfaceC21904AcO interfaceC21904AcO, InterfaceC22181AhA interfaceC22181AhA, InterfaceC147926v3 interfaceC147926v3, boolean z) {
        this.A00 = interfaceC147926v3;
        this.A04 = interfaceC22181AhA;
        this.A05 = z;
        this.A03 = interfaceC21904AcO;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C24750yX.A0G(list, 4);
        C6EL c6el = (C6EL) ((C131016Ek) interfaceC21908AcS).A00;
        int i2 = i + 2;
        if (i2 < list.size()) {
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) ((InterfaceC21908AcS) list.get(i))).A00;
            InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) ((InterfaceC21908AcS) list.get(i2))).A00;
            if ((interfaceC164647mX instanceof C6EL) && (interfaceC164647mX2 instanceof C6EL)) {
                C6EL c6el2 = (C6EL) interfaceC164647mX;
                if (!c6el2.A0A) {
                    C6EL c6el3 = (C6EL) interfaceC164647mX2;
                    if (!c6el3.A0A && C24750yX.areEqual(((AbstractC187088rA) c6el2).A05.A06, ((AbstractC187088rA) c6el3).A05.A06) && C24750yX.areEqual(c6el2.A08, c6el3.A08)) {
                        long j = C6ES.A00;
                        C24750yX.A0G(interfaceC164647mX, 0);
                        C24750yX.A0G(interfaceC164647mX2, 1);
                        if (Math.abs(((AbstractC187088rA) interfaceC164647mX).A02 - ((AbstractC187088rA) interfaceC164647mX2).A02) <= C6ES.A01) {
                            return new C479929i();
                        }
                    }
                }
            }
        }
        Photo photo = c6el.A01;
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C145766rE c145766rE = this.A01;
        String str = ((AbstractC187088rA) c6el).A0A;
        Map map = (Map) c145766rE.A00(AbstractC10760Rg.A0Z("media_logging_key_", (str == null || str.length() == 0) ? ((AbstractC187088rA) c6el).A08 : str), new C186768qa(5, c6el, this, photo, fbUserSessionA06), new Object[]{photo, c6el});
        C189308vv c189308vv = new C189308vv(c44101wk, new C189318vw());
        C189318vw c189318vw = c189308vv.A01;
        c189318vw.A00 = fbUserSessionA06;
        BitSet bitSet = c189308vv.A02;
        bitSet.set(1);
        c189318vw.A04 = photo;
        bitSet.set(5);
        c189318vw.A06 = ((AbstractC187088rA) c6el).A08;
        bitSet.set(3);
        c189318vw.A07 = str;
        bitSet.set(4);
        c189318vw.A01 = c6ba;
        bitSet.set(7);
        c189318vw.A03 = this.A04;
        c189318vw.A05 = interfaceC21908AcS;
        bitSet.set(6);
        c189318vw.A09 = this.A05;
        c189318vw.A08 = map;
        bitSet.set(2);
        c189318vw.A02 = this.A03;
        bitSet.set(0);
        AbstractC88894Cm.A05(bitSet, c189308vv.A03, 8);
        if (!AnonymousClass050.isZeroAlphaLoggingEnabled) {
            return c189318vw;
        }
        c189308vv.A0D();
        return c189318vw;
    }
}
