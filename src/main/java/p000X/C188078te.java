package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.8te, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188078te implements InterfaceC22152Agc {
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final AnonymousClass709 A02;
    public final InterfaceC22044Aeg A03;
    public final InterfaceC22180Ah9 A04;
    public final C46F A05;
    public final InterfaceC22045Aeh A06;
    public final InterfaceC21904AcO A07;
    public final C7t9 A08;
    public final InterfaceC22290AjA A09;
    public final InterfaceC90084Ig A0A;
    public final InterfaceC22189AhI A0B;
    public final InterfaceC147926v3 A0C;
    public final C1727985d A0D;
    public final InterfaceC22192AhL A0E;
    public final C08Q A0F;
    public final boolean A0G;

    public /* synthetic */ C188078te(FbUserSession fbUserSession, MigColorScheme migColorScheme, InterfaceC22044Aeg interfaceC22044Aeg, InterfaceC22180Ah9 interfaceC22180Ah9, C46F c46f, InterfaceC22045Aeh interfaceC22045Aeh, C7t9 c7t9, InterfaceC22290AjA interfaceC22290AjA, InterfaceC90084Ig interfaceC90084Ig, InterfaceC22189AhI interfaceC22189AhI, InterfaceC147926v3 interfaceC147926v3, C1727985d c1727985d, InterfaceC22192AhL interfaceC22192AhL, C08Q c08q, boolean z) {
        C148026vD c148026vD = new C148026vD();
        AbstractC165637oT.A1P(fbUserSession, interfaceC22290AjA, c7t9);
        AbstractC165617oR.A1W(interfaceC147926v3, 5, interfaceC22044Aeg);
        this.A00 = fbUserSession;
        this.A09 = interfaceC22290AjA;
        this.A01 = migColorScheme;
        this.A08 = c7t9;
        this.A0C = interfaceC147926v3;
        this.A0G = z;
        this.A05 = c46f;
        this.A07 = c148026vD;
        this.A0A = interfaceC90084Ig;
        this.A0B = interfaceC22189AhI;
        this.A0D = c1727985d;
        this.A03 = interfaceC22044Aeg;
        this.A0F = c08q;
        this.A04 = interfaceC22180Ah9;
        this.A06 = interfaceC22045Aeh;
        this.A0E = interfaceC22192AhL;
        this.A02 = AnonymousClass709.A0K;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A1P(c6ba, interfaceC21908AcS, list);
        FbUserSession fbUserSession = this.A00;
        if (!new C167957tR(fbUserSession).BZY(interfaceC21908AcS, i)) {
            return null;
        }
        InterfaceC22290AjA interfaceC22290AjA = this.A09;
        Context contextA00 = C41681s6.A00(c44101wk);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        int iBMQ = interfaceC22290AjA.BMQ(contextA00, interfaceC164647mX);
        int iB5R = interfaceC22290AjA.B5R(contextA00);
        C5WZ c5wz = (C5WZ) interfaceC164647mX;
        boolean z = c5wz.A0F;
        C187128rE c187128rEA00 = C187128rE.A00(this, c5wz, 26);
        String str = c5wz.A08;
        String str2 = c5wz.A0A;
        ImmutableList immutableList = c5wz.A01;
        EnumC189228vn enumC189228vn = z ? EnumC189228vn.A03 : EnumC189228vn.A02;
        MigColorScheme migColorScheme = this.A01;
        InterfaceC90084Ig interfaceC90084Ig = this.A0A;
        InterfaceC22044Aeg interfaceC22044Aeg = this.A03;
        boolean z2 = this.A0G;
        C46F c46f = this.A05;
        InterfaceC21904AcO interfaceC21904AcO = this.A07;
        InterfaceC22189AhI interfaceC22189AhI = this.A0B;
        C08Q c08q = this.A0F;
        return new C188308uH(fbUserSession, migColorScheme, interfaceC22044Aeg, this.A04, c46f, this.A06, interfaceC21904AcO, interfaceC90084Ig, enumC189228vn, interfaceC22189AhI, this.A0D, this.A0E, Long.valueOf(((AbstractC187088rA) c5wz).A02), str, str2, immutableList, c187128rEA00, new C36627Hac(10, interfaceC21908AcS, this), c08q, iBMQ, iB5R, z2, z);
    }
}
