package p000X;

import android.os.Handler;
import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.P2j, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51778P2j extends P38 implements InterfaceC56141Rwg {
    public InterfaceC22331Ajs A00;
    public InterfaceC55935Rsm A01;
    public C54464R6x A02;

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        C8E8 c8e8A00;
        C53937QjI c53937QjI;
        Q6E q6e = InterfaceC56157Rww.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = ((P38) this).A00;
        Handler handlerA00 = InterfaceC56103Rvt.A00(interfaceC56103Rvt, q6e);
        C24750yX.A0C(handlerA00);
        InterfaceC56158Rwx interfaceC56158RwxA02 = InterfaceC56103Rvt.A02(interfaceC56103Rvt, InterfaceC56158Rwx.A00);
        InterfaceC56160Rwz interfaceC56160RwzA0D = A0D(InterfaceC56148Rwn.A01);
        C24750yX.A0C(interfaceC56160RwzA0D);
        InterfaceC56148Rwn interfaceC56148Rwn = (InterfaceC56148Rwn) interfaceC56160RwzA0D;
        InterfaceC56160Rwz interfaceC56160RwzA0D2 = A0D(InterfaceC56152Rwr.A00);
        C24750yX.A0C(interfaceC56160RwzA0D2);
        InterfaceC56152Rwr interfaceC56152Rwr = (InterfaceC56152Rwr) interfaceC56160RwzA0D2;
        Handler handler = ((P35) ((InterfaceC56157Rww) interfaceC56103Rvt.AfK(q6e))).A00;
        C24750yX.A0C(handler);
        InterfaceC22331Ajs interfaceC22331Ajs = this.A00;
        C18Q.A0W(interfaceC56148Rwn, interfaceC56152Rwr, interfaceC56158RwxA02);
        C24750yX.A0G(interfaceC22331Ajs, 5);
        C54464R6x c54464R6x = new C54464R6x();
        c54464R6x.A04 = interfaceC56148Rwn;
        c54464R6x.A06 = interfaceC56152Rwr;
        c54464R6x.A05 = interfaceC56158RwxA02;
        c54464R6x.A03 = handler;
        c54464R6x.A07 = interfaceC22331Ajs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC56152Rwr.A7j(c54464R6x);
        QRD qrd = ((P2N) interfaceC56148Rwn).A04;
        if (qrd == null) {
            C24750yX.A0O("arEngineHelper");
            throw C0RU.createAndThrow();
        }
        InterfaceC55641Rm4 interfaceC55641Rm4 = qrd.A03;
        C24750yX.A0C(interfaceC55641Rm4);
        P3F p3f = InterfaceC56131RwW.A00;
        if (!interfaceC56103Rvt.BVx(p3f) || (c53937QjI = ((C174808Dy) ((InterfaceC56131RwW) A0D(p3f))).A02) == null) {
            R74 r74 = new R74();
            r74.A00 = interfaceC56158RwxA02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c8e8A00 = AbstractC201929i7.A00(handlerA00, c54464R6x, interfaceC55641Rm4, interfaceC22331Ajs, r74);
        } else {
            R74 r742 = new R74();
            r742.A00 = interfaceC56158RwxA02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c8e8A00 = AbstractC201939i8.A00(handlerA00, c53937QjI.A02(interfaceC55641Rm4), c54464R6x, interfaceC22331Ajs, r742);
        }
        this.A01 = c8e8A00;
        this.A02 = c54464R6x;
    }

    @Override // p000X.InterfaceC56141Rwg
    public C52667PrK ALA(InterfaceC55800Rpu interfaceC55800Rpu, C52751Psm c52751Psm, File file, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(this.A00.BXU(140));
        Long l = c52751Psm != null ? c52751Psm.A01 : null;
        Integer num = C0RG.A0C;
        C52667PrK c52667PrK = new C52667PrK();
        c52667PrK.A02 = file;
        c52667PrK.A05 = AbstractC22358AkJ.A1a(boolValueOf);
        c52667PrK.A00 = l != null ? l.longValue() : Long.MAX_VALUE;
        c52667PrK.A01 = interfaceC55800Rpu;
        c52667PrK.A03 = num;
        c52667PrK.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52667PrK;
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        P3F p3f = InterfaceC56141Rwg.A00;
        C24750yX.A0D(p3f);
        return p3f;
    }
}
