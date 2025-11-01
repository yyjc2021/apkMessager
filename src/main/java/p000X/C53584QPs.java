package p000X;

import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.QPs */
/* loaded from: classes10.dex */
public final class C53584QPs {
    public InterfaceC55992Rtt A00;
    public final QH2 A01;
    public final QjH A02;
    public final QKQ A03;
    public final HashMap A04 = AnonymousClass001.A0w();

    public C53584QPs(QH2 qh2, QjH qjH) {
        this.A02 = qjH;
        this.A01 = qh2;
        this.A03 = AnonymousClass001.A1U(AbstractC50864Ofz.A0t(this.A01, QH2.A0F, C18N.A0g())) ? A00() : null;
    }

    public QKQ A00() {
        QH2 qh2 = this.A01;
        QKQ qkq = new QKQ();
        qkq.A05 = new float[16];
        qkq.A04 = new float[16];
        qkq.A02 = AnonymousClass001.A0w();
        qkq.A03 = false;
        C8DB c8dbA0S = AbstractC50865Og0.A0S();
        c8dbA0S.A00(new C8DA(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}), "aPosition");
        qkq.A00 = AbstractC50865Og0.A0T(c8dbA0S, new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        qkq.A01 = qh2;
        qh2.A00.get(QH2.A08);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qkq.A03 = AnonymousClass001.A1U(AbstractC50864Ofz.A0t(qh2, QH2.A0A, false));
        return qkq;
    }

    public boolean A01() {
        return AnonymousClass001.A1U(AbstractC50864Ofz.A0t(this.A01, QH2.A0E, C18N.A0g())) && AnonymousClass001.A1U(AbstractC50864Ofz.A0t(this.A01, QH2.A0G, false));
    }
}
