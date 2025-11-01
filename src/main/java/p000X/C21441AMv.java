package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMv, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21441AMv implements InterfaceC22152Agc {
    public final C9sP A00;
    public final MigColorScheme A01;
    public final InterfaceC21903AcN A02;
    public final InterfaceC22290AjA A03;
    public final Function1 A04;

    @NeverInline
    public C21441AMv(MigColorScheme migColorScheme, InterfaceC22290AjA interfaceC22290AjA, Function1 function1) {
        C18P.A1I(interfaceC22290AjA, migColorScheme);
        this.A03 = interfaceC22290AjA;
        this.A01 = migColorScheme;
        this.A04 = function1;
        this.A02 = AnonymousClass709.A09;
        this.A00 = (C9sP) AbstractC272018e.A05(69197);
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C207209sT c207209sT = new C207209sT(this);
        MigColorScheme migColorScheme = this.A01;
        InterfaceC22290AjA interfaceC22290AjA = this.A03;
        Context contextA00 = C41681s6.A00(c44101wk);
        int iAb8 = interfaceC22290AjA.Ab8(contextA00);
        int iBHJ = interfaceC22290AjA.BHJ(contextA00);
        int iBHJ2 = interfaceC22290AjA.BHJ(contextA00);
        Function1 function1 = this.A04;
        C24750yX.A0G(function1, 5);
        C9M4 c9m4 = new C9M4();
        c9m4.A04 = migColorScheme;
        c9m4.A01 = iAb8;
        c9m4.A02 = iBHJ;
        c9m4.A00 = iBHJ2;
        c9m4.A06 = function1;
        c9m4.A05 = c207209sT;
        c9m4.A03 = AbstractC93754aD.A0O();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9m4;
    }
}
