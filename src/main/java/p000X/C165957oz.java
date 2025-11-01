package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.7oz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165957oz implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final MigColorScheme A01;
    public final C7p1 A02;
    public final InterfaceC22050Aem A03;
    public final InterfaceC22280Aj0 A04;
    public final List A05;

    public C165957oz(MigColorScheme migColorScheme, InterfaceC44631Kzp interfaceC44631Kzp, InterfaceC22133AgJ interfaceC22133AgJ, InterfaceC22050Aem interfaceC22050Aem, InterfaceC22280Aj0 interfaceC22280Aj0, List list, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(list, 3);
        C24750yX.A0G(interfaceC22050Aem, 4);
        this.A01 = migColorScheme;
        this.A04 = interfaceC22280Aj0;
        this.A05 = list;
        this.A03 = interfaceC22050Aem;
        this.A00 = EnumC149266xR.A0y;
        this.A02 = new C7p1(new C7p0(interfaceC22133AgJ, z, z2, z3), interfaceC44631Kzp);
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list, 5);
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (!this.A02.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        C170087x1 c170087x1 = new C170087x1(c44101wk, new C170077x0());
        C170077x0 c170077x0 = c170087x1.A01;
        c170077x0.A01 = fbUserSessionA06;
        BitSet bitSet = c170087x1.A02;
        bitSet.set(2);
        c170077x0.A04 = this.A01;
        bitSet.set(1);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        c170077x0.A08 = interfaceC164647mX;
        bitSet.set(3);
        c170077x0.A09 = new C170097x2(((AbstractC187088rA) interfaceC164647mX).A05);
        bitSet.set(4);
        C131006Ej c131006Ej = c131016Ek.A01;
        c170077x0.A07 = c131006Ej.A02;
        bitSet.set(5);
        c170077x0.A06 = c131006Ej.A00;
        bitSet.set(0);
        InterfaceC22050Aem interfaceC22050Aem = this.A03;
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        c170077x0.A00 = interfaceC22050Aem.CsF(resources, fbUserSessionA06, interfaceC164647mX, interfaceC21908AcS, list, i);
        bitSet.set(6);
        c170077x0.A02 = c1gb.makeShallowCopy();
        bitSet.set(7);
        c170077x0.A05 = this.A04.Ab0(interfaceC164647mX);
        bitSet.set(8);
        c170077x0.A0A = this.A05;
        bitSet.set(9);
        c170077x0.A03 = c6ba;
        bitSet.set(10);
        AbstractC88894Cm.A05(bitSet, c170087x1.A03, 11);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c170087x1.A0D();
        }
        return c170077x0;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
