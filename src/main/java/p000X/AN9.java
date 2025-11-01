package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AN9 implements InterfaceC22152Agc {
    public final AnonymousClass709 A00;
    public final int A01;
    public final int A02;
    public final FbUserSession A03;
    public final InterfaceC22044Aeg A04;
    public final InterfaceC21904AcO A05;
    public final InterfaceC90084Ig A06;
    public final EnumC189228vn A07;
    public final InterfaceC22189AhI A08;
    public final Function1 A09;
    public final Function2 A0A;
    public final C08Q A0B;
    public final boolean A0C;

    public AN9(FbUserSession fbUserSession, InterfaceC22044Aeg interfaceC22044Aeg, InterfaceC21904AcO interfaceC21904AcO, InterfaceC90084Ig interfaceC90084Ig, EnumC189228vn enumC189228vn, InterfaceC22189AhI interfaceC22189AhI, Function1 function1, Function2 function2, C08Q c08q, int i, int i2, boolean z) {
        C18P.A1I(fbUserSession, enumC189228vn);
        C24750yX.A0G(function1, 6);
        AbstractC93744aC.A1L(interfaceC21904AcO, 8, interfaceC22044Aeg);
        this.A03 = fbUserSession;
        this.A07 = enumC189228vn;
        this.A02 = i;
        this.A01 = i2;
        this.A0C = z;
        this.A09 = function1;
        this.A05 = interfaceC21904AcO;
        this.A06 = interfaceC90084Ig;
        this.A04 = interfaceC22044Aeg;
        this.A08 = interfaceC22189AhI;
        this.A0A = function2;
        this.A0B = c08q;
        this.A00 = AnonymousClass709.A0T;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A1P(c6ba, interfaceC21908AcS, list);
        C5WZ c5wz = (C5WZ) ((C131016Ek) interfaceC21908AcS).A00;
        FbUserSession fbUserSession = this.A03;
        String str = c5wz.A08;
        String str2 = c5wz.A0A;
        Photo photoA08 = c5wz.A08();
        EnumC189228vn enumC189228vn = this.A07;
        int i2 = this.A02;
        int i3 = this.A01;
        boolean z = this.A0C;
        Function1 function1 = this.A09;
        InterfaceC21904AcO interfaceC21904AcO = this.A05;
        InterfaceC90084Ig interfaceC90084Ig = this.A06;
        InterfaceC22044Aeg interfaceC22044Aeg = this.A04;
        InterfaceC22189AhI interfaceC22189AhI = this.A08;
        Function2 function2 = this.A0A;
        C08Q c08q = this.A0B;
        C18P.A1I(fbUserSession, str);
        C18O.A1Q(enumC189228vn, 5, function1);
        C24750yX.A0G(interfaceC21904AcO, 11);
        C24750yX.A0G(interfaceC22044Aeg, 13);
        C189418w7 c189418w7 = new C189418w7();
        c189418w7.A03 = fbUserSession;
        c189418w7.A0F = str;
        c189418w7.A0G = str2;
        c189418w7.A07 = photoA08;
        c189418w7.A09 = enumC189228vn;
        c189418w7.A02 = i2;
        c189418w7.A01 = i3;
        c189418w7.A0M = z;
        c189418w7.A0H = function1;
        c189418w7.A06 = interfaceC21904AcO;
        c189418w7.A08 = interfaceC90084Ig;
        c189418w7.A04 = interfaceC22044Aeg;
        c189418w7.A0A = interfaceC22189AhI;
        c189418w7.A0I = function2;
        c189418w7.A0K = c08q;
        c189418w7.A00 = i;
        c189418w7.A05 = null;
        c189418w7.A0D = null;
        c189418w7.A0J = null;
        c189418w7.A0B = null;
        c189418w7.A0C = null;
        c189418w7.A0L = false;
        c189418w7.A0E = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c189418w7;
    }
}
