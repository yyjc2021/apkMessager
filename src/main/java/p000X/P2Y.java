package p000X;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import java.util.Map;

/* loaded from: classes10.dex */
public final class P2Y extends P38 implements InterfaceC56133RwY {
    public boolean A00;
    public final InterfaceC55933Rsk A01;
    public final C54043Qmt A02;
    public final InterfaceC56017RuN A03;
    public final InterfaceC55954RtA A04;

    public P2Y(InterfaceC56103Rvt interfaceC56103Rvt) {
        Context context = interfaceC56103Rvt.getContext();
        R8T r8t = new R8T();
        r8t.A02 = context;
        this(interfaceC56103Rvt, r8t);
    }

    public static C54488R7v A00(InterfaceC55913RsF interfaceC55913RsF) {
        InterfaceC55913RsF c54490R7x = interfaceC55913RsF;
        Map map = C54488R7v.A01;
        PfD pfD = PfD.HIGH;
        if (interfaceC55913RsF == null) {
            c54490R7x = new C54490R7x();
        }
        C54488R7v c54488R7v = new C54488R7v(pfD, pfD, new C54486R7t(), c54490R7x, false, false, false);
        c54488R7v.A00(InterfaceC56101Rvr.A06, AnonymousClass001.A0K());
        return c54488R7v;
    }

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        P3F p3f = InterfaceC56151Rwq.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = ((P38) this).A00;
        if (interfaceC56103Rvt.BVx(p3f)) {
            ((InterfaceC56151Rwq) A0D(p3f)).A7M(this.A01);
        } else {
            View view = (View) interfaceC56103Rvt.Afr(QDK.A03);
            if (view == null) {
                view = (View) A0E(QDK.A02);
            }
            this.A03.D6b(view);
        }
        this.A02.A02 = new C53995QlD(InterfaceC56103Rvt.A02(interfaceC56103Rvt, InterfaceC56158Rwx.A00), new HandlerC51362Ori(Looper.getMainLooper()));
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        return InterfaceC56133RwY.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P2Y(InterfaceC56103Rvt interfaceC56103Rvt, InterfaceC56017RuN interfaceC56017RuN) {
        super(interfaceC56103Rvt);
        InterfaceC56017RuN r8u = interfaceC56017RuN;
        this.A04 = new R8W(this, 0);
        this.A01 = new C54453R6m(this, 6);
        if (interfaceC56017RuN == null) {
            if (((P38) this).A00.Afr(QDK.A03) != null) {
                r8u = new R8V();
            } else {
                r8u = new R8U();
            }
        }
        this.A03 = r8u;
        Context context = interfaceC56103Rvt.getContext();
        Q6O q6o = new Q6O();
        String str = (String) A0E(QWL.A02);
        EnumC52151Pdb enumC52151Pdb = (EnumC52151Pdb) ((P38) this).A00.Afr(QDK.A00);
        PfD pfD = PfD.HIGH;
        this.A02 = new C54043Qmt(context, enumC52151Pdb, pfD, pfD, r8u, q6o, new QWR(), str, 0, false, false);
    }
}
