package p000X;

import android.os.Looper;

/* renamed from: X.2Kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50562Kp implements InterfaceC88784By {
    public final InterfaceC88784By A00;
    public final InterfaceC90594Kq A01;

    public C50562Kp(InterfaceC88784By interfaceC88784By, InterfaceC90594Kq interfaceC90594Kq) {
        C24750yX.A0G(interfaceC88784By, 1);
        this.A00 = interfaceC88784By;
        this.A01 = interfaceC90594Kq;
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(final InterfaceC877346o interfaceC877346o, final C4Hb c4Hb) {
        C24750yX.A0G(interfaceC877346o, 0);
        C24750yX.A0G(c4Hb, 1);
        if (!C2B6.A00().Bc3()) {
            C46J c46j = (C46J) c4Hb;
            final InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
            if (!c46j.A04.AnL().A0A || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                C46w c46w = new C46w(c4Hb, interfaceC90394Jt, this) { // from class: X.2LB
                    public static final String __redex_internal_original_name = "ThreadHandoffProducer$produceResults$1$statefulRunnable$1";
                    public final /* synthetic */ C4Hb A01;
                    public final /* synthetic */ InterfaceC90394Jt A02;
                    public final /* synthetic */ C50562Kp A03;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this.A00, c4Hb, interfaceC90394Jt, "BackgroundThreadHandoffProducer");
                        this.A02 = interfaceC90394Jt;
                        this.A01 = c4Hb;
                        this.A03 = this;
                    }

                    @Override // p000X.C46w, p000X.C44O
                    public void A04(Object obj) {
                        InterfaceC90394Jt interfaceC90394Jt2 = this.A02;
                        C4Hb c4Hb2 = this.A01;
                        interfaceC90394Jt2.CMg(c4Hb2, "BackgroundThreadHandoffProducer", null);
                        this.A03.A00.CjS(this.A00, c4Hb2);
                    }

                    @Override // p000X.C44O
                    public Object A05() {
                        return null;
                    }

                    @Override // p000X.C44O
                    public void A06(Object obj) {
                    }
                };
                c4Hb.A5V(new C63722uY(c46w, this, 1));
                this.A01.A7n(AbstractC29731Ko.A02(c46w, (AbstractC29731Ko.A00 == null || C0w1.A00() != C0w0.FINE) ? null : AbstractC10760Rg.A0Z("ThreadHandoffProducer_produceResults_", c46j.A09)));
                return;
            } else {
                interfaceC90394Jt.CMi(c4Hb, "BackgroundThreadHandoffProducer");
                interfaceC90394Jt.CMg(c4Hb, "BackgroundThreadHandoffProducer", null);
                this.A00.CjS(interfaceC877346o, c4Hb);
                return;
            }
        }
        C2B6.A03("ThreadHandoffProducer#produceResults");
        try {
            C46J c46j2 = (C46J) c4Hb;
            final InterfaceC90394Jt interfaceC90394Jt2 = c46j2.A05;
            if (!c46j2.A04.AnL().A0A || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                C46w c46w2 = new C46w(c4Hb, interfaceC90394Jt2, this) { // from class: X.2LB
                    public static final String __redex_internal_original_name = "ThreadHandoffProducer$produceResults$1$statefulRunnable$1";
                    public final /* synthetic */ C4Hb A01;
                    public final /* synthetic */ InterfaceC90394Jt A02;
                    public final /* synthetic */ C50562Kp A03;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this.A00, c4Hb, interfaceC90394Jt2, "BackgroundThreadHandoffProducer");
                        this.A02 = interfaceC90394Jt2;
                        this.A01 = c4Hb;
                        this.A03 = this;
                    }

                    @Override // p000X.C46w, p000X.C44O
                    public void A04(Object obj) {
                        InterfaceC90394Jt interfaceC90394Jt22 = this.A02;
                        C4Hb c4Hb2 = this.A01;
                        interfaceC90394Jt22.CMg(c4Hb2, "BackgroundThreadHandoffProducer", null);
                        this.A03.A00.CjS(this.A00, c4Hb2);
                    }

                    @Override // p000X.C44O
                    public Object A05() {
                        return null;
                    }

                    @Override // p000X.C44O
                    public void A06(Object obj) {
                    }
                };
                c4Hb.A5V(new C63722uY(c46w2, this, 1));
                this.A01.A7n(AbstractC29731Ko.A02(c46w2, (AbstractC29731Ko.A00 == null || C0w1.A00() != C0w0.FINE) ? null : AbstractC10760Rg.A0Z("ThreadHandoffProducer_produceResults_", c46j2.A09)));
            } else {
                interfaceC90394Jt2.CMi(c4Hb, "BackgroundThreadHandoffProducer");
                interfaceC90394Jt2.CMg(c4Hb, "BackgroundThreadHandoffProducer", null);
                this.A00.CjS(interfaceC877346o, c4Hb);
            }
        } finally {
            C2B6.A02();
        }
    }
}
