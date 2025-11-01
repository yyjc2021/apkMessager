package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.86j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1731086j implements InterfaceC22152Agc {
    public final AnonymousClass709 A00 = AnonymousClass709.A0B;
    public final InterfaceC22183AhC A01;
    public final Integer A02;

    public C1731086j(InterfaceC22183AhC interfaceC22183AhC, Integer num) {
        this.A01 = interfaceC22183AhC;
        this.A02 = num;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(interfaceC21908AcS, 2);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C190898ym c190898ym = new C190898ym(c44101wk, new C190888yl());
        Integer num = this.A02;
        C190888yl c190888yl = c190898ym.A01;
        c190888yl.A01 = num;
        BitSet bitSet = c190898ym.A02;
        bitSet.set(0);
        InterfaceC22183AhC interfaceC22183AhC = this.A01;
        c190898ym.A15(interfaceC22183AhC.Azb(context, interfaceC164647mX));
        c190898ym.A21(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f19009a);
        c190888yl.A00 = interfaceC22183AhC.Aze(context, fbUserSessionA06, interfaceC164647mX);
        bitSet.set(1);
        AbstractC88894Cm.A05(bitSet, c190898ym.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c190898ym.A0D();
        }
        return c190888yl;
    }
}
