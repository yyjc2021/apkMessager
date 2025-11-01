package p000X;

import android.content.Context;
import android.os.Handler;

/* renamed from: X.P2a */
/* loaded from: classes10.dex */
public final class C51769P2a extends P38 implements InterfaceC56143Rwi {
    public final P30 A00;

    public C51769P2a(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        QSt qSt = InterfaceC56060Rv8.A02;
        InterfaceC56103Rvt interfaceC56103Rvt2 = ((P38) this).A00;
        P30 p30 = (P30) interfaceC56103Rvt2.Afr(qSt);
        if (p30 == null) {
            Handler handlerA00 = AbstractC52943Pw5.A00(interfaceC56103Rvt);
            Context context = interfaceC56103Rvt2.getContext();
            InterfaceC56157Rww interfaceC56157Rww = (InterfaceC56157Rww) interfaceC56103Rvt2.AfK(InterfaceC56157Rww.A00);
            InterfaceC56158Rwx interfaceC56158RwxA02 = InterfaceC56103Rvt.A02(interfaceC56103Rvt2, InterfaceC56158Rwx.A00);
            AbstractC93764aE.A0j(1, context, interfaceC56157Rww, interfaceC56158RwxA02);
            boolean zA1U = AnonymousClass001.A1U(InterfaceC56103Rvt.A03(InterfaceC56143Rwi.A00, interfaceC56103Rvt2, false));
            QYK qyk = new QYK();
            Handler handlerAqv = interfaceC56157Rww.Aqv("Lite-CPU-Frames-Thread");
            C24750yX.A0C(handlerAqv);
            p30 = new P30(context, handlerA00, handlerAqv, C54371R2v.A00, qyk, interfaceC56158RwxA02, true, true, false, zA1U);
        } else {
            InterfaceC56158Rwx interfaceC56158RwxA022 = InterfaceC56103Rvt.A02(interfaceC56103Rvt2, InterfaceC56158Rwx.A00);
            C24750yX.A0G(interfaceC56158RwxA022, 0);
            p30.A0B = interfaceC56158RwxA022;
        }
        this.A00 = p30;
        float fA00 = C18N.A00(InterfaceC56103Rvt.A03(InterfaceC56060Rv8.A03, interfaceC56103Rvt2, Float.valueOf(1.0f)));
        if (fA00 == 0.0f) {
            throw AnonymousClass001.A0P("scaleFactor cannot be 0");
        }
        this.A00.A06(fA00);
    }

    public static P3F A00(R5U r5u, InterfaceC56160Rwz interfaceC56160Rwz, P3F p3f) {
        r5u.A01(interfaceC56160Rwz, p3f);
        r5u.A01(new C51769P2a(r5u), InterfaceC56143Rwi.A01);
        P3F p3f2 = InterfaceC56148Rwn.A01;
        r5u.A01(new P2N(r5u), p3f2);
        return p3f2;
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        return InterfaceC56143Rwi.A01;
    }

    @Override // p000X.InterfaceC56143Rwi
    public /* bridge */ /* synthetic */ InterfaceC56156Rwv AyS() {
        return this.A00;
    }
}
