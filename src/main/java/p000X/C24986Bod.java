package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.memory.model.MemoryData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Bod, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24986Bod extends C1H4 {
    public final MemoryData A00;
    public final Function2 A01;
    public final FbUserSession A02;
    public final BSU A03;
    public final MigColorScheme A04;

    public C24986Bod(FbUserSession fbUserSession, BSU bsu, MemoryData memoryData, MigColorScheme migColorScheme, Function2 function2) {
        AbstractC165637oT.A1P(fbUserSession, migColorScheme, bsu);
        C24750yX.A0G(function2, 5);
        this.A02 = fbUserSession;
        this.A04 = migColorScheme;
        this.A00 = memoryData;
        this.A03 = bsu;
        this.A01 = function2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        MigColorScheme migColorScheme = this.A04;
        c1083656wA0c.A05(migColorScheme);
        MemoryData memoryData = this.A00;
        c1083656wA0c.A08(memoryData.A01);
        BSU bsu = this.A03;
        if (bsu.A06) {
            AbstractC22355AkG.A1S(c1083656wA0c, AbstractC26529CfD.A00(new DSJ(this), migColorScheme, "", 0, bsu.A05.contains(memoryData)));
        }
        C58H c58hA05 = C58G.A05(c479229a.A06);
        AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c);
        return c58hA05.A2N();
    }
}
