package p000X;

import android.net.Uri;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: X.2Km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50532Km implements InterfaceC88784By {
    public final InterfaceC90384Js A00;
    public final C2D0 A01;
    public final EnumC48592Cb A02;
    public final InterfaceC75693dT A03;
    public final Runnable A04;
    public final Set A05;
    public final Executor A06;
    public final boolean A07;
    public final InterfaceC878947p A08;
    public final C2DU A09;
    public final InterfaceC88784By A0A;
    public final boolean A0B;

    public C50532Km(InterfaceC90384Js interfaceC90384Js, C2D0 c2d0, EnumC48592Cb enumC48592Cb, InterfaceC75693dT interfaceC75693dT, InterfaceC878947p interfaceC878947p, C2DU c2du, InterfaceC88784By interfaceC88784By, Runnable runnable, Set set, Executor executor, boolean z, boolean z2) {
        C24750yX.A0G(executor, 2);
        C24750yX.A0G(interfaceC90384Js, 12);
        this.A09 = c2du;
        this.A06 = executor;
        this.A03 = interfaceC75693dT;
        this.A08 = interfaceC878947p;
        this.A02 = enumC48592Cb;
        this.A07 = z;
        this.A0B = z2;
        this.A0A = interfaceC88784By;
        this.A01 = c2d0;
        this.A04 = runnable;
        this.A00 = interfaceC90384Js;
        this.A05 = set;
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(final InterfaceC877346o interfaceC877346o, final C4Hb c4Hb) {
        C46E c46e;
        C46E c46e2;
        C24750yX.A0G(interfaceC877346o, 0);
        C24750yX.A0G(c4Hb, 1);
        if (!C2B6.A00().Bc3()) {
            Uri uri = ((C46J) c4Hb).A07.A05;
            if (C0CP.A04(uri) || C2F8.A03(uri)) {
                final C2LK c2lk = new C2LK(this.A09);
                final InterfaceC878947p interfaceC878947p = this.A08;
                final boolean z = this.A0B;
                c46e2 = new C46E(interfaceC878947p, c2lk, interfaceC877346o, this, c4Hb, z) { // from class: X.2LL
                    public final InterfaceC878947p A00;
                    public final C2LK A01;
                    public final /* synthetic */ C50532Km A02;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(interfaceC877346o, this, c4Hb, z);
                        this.A02 = this;
                        this.A01 = c2lk;
                        this.A00 = interfaceC878947p;
                        ((C46E) this).A00 = 0;
                    }

                    @Override // p000X.C46E
                    public int A07(C2CF c2cf) {
                        return this.A01.A00;
                    }

                    @Override // p000X.C46E
                    public C54572by A08() {
                        return this.A00.B8K(this.A01.A01);
                    }

                    @Override // p000X.C46E
                    public synchronized boolean A09(C2CF c2cf, int i) {
                        int i2;
                        int i3;
                        if (c2cf != null) {
                            boolean zA04 = this.A03.A04(c2cf, i);
                            if (((i & 1) != 1 || (i & 8) == 8) && (i & 4) != 4 && c2cf.A09()) {
                                C2CF.A03(c2cf);
                                if (c2cf.A07 == C2E0.A07) {
                                    C2LK c2lk2 = this.A01;
                                    if (c2lk2.A01(c2cf) && (i2 = c2lk2.A01) > (i3 = ((C46E) this).A00) && (i2 >= this.A00.B22(i3) || c2lk2.A06)) {
                                        ((C46E) this).A00 = i2;
                                    }
                                }
                            }
                            return zA04;
                        }
                        return false;
                    }
                };
            } else {
                final boolean z2 = this.A0B;
                c46e2 = new C46E(interfaceC877346o, this, c4Hb, z2) { // from class: X.54n
                    public final /* synthetic */ C50532Km A00;

                    {
                        this.A00 = this;
                    }

                    @Override // p000X.C46E
                    public int A07(C2CF c2cf) {
                        return c2cf.A05();
                    }

                    @Override // p000X.C46E
                    public C54572by A08() {
                        C54572by c54572by = new C54572by();
                        c54572by.A00 = 0;
                        c54572by.A02 = false;
                        c54572by.A01 = false;
                        return c54572by;
                    }

                    @Override // p000X.C46E
                    public synchronized boolean A09(C2CF c2cf, int i) {
                        return (i & 1) == 1 ? super.A09(c2cf, i) : false;
                    }
                };
            }
            this.A0A.CjS(c46e2, c4Hb);
            return;
        }
        C2B6.A03("DecodeProducer#produceResults");
        try {
            Uri uri2 = ((C46J) c4Hb).A07.A05;
            if (C0CP.A04(uri2) || C2F8.A03(uri2)) {
                final C2LK c2lk2 = new C2LK(this.A09);
                final InterfaceC878947p interfaceC878947p2 = this.A08;
                final boolean z3 = this.A0B;
                c46e = new C46E(interfaceC878947p2, c2lk2, interfaceC877346o, this, c4Hb, z3) { // from class: X.2LL
                    public final InterfaceC878947p A00;
                    public final C2LK A01;
                    public final /* synthetic */ C50532Km A02;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(interfaceC877346o, this, c4Hb, z3);
                        this.A02 = this;
                        this.A01 = c2lk2;
                        this.A00 = interfaceC878947p2;
                        ((C46E) this).A00 = 0;
                    }

                    @Override // p000X.C46E
                    public int A07(C2CF c2cf) {
                        return this.A01.A00;
                    }

                    @Override // p000X.C46E
                    public C54572by A08() {
                        return this.A00.B8K(this.A01.A01);
                    }

                    @Override // p000X.C46E
                    public synchronized boolean A09(C2CF c2cf, int i) {
                        int i2;
                        int i3;
                        if (c2cf != null) {
                            boolean zA04 = this.A03.A04(c2cf, i);
                            if (((i & 1) != 1 || (i & 8) == 8) && (i & 4) != 4 && c2cf.A09()) {
                                C2CF.A03(c2cf);
                                if (c2cf.A07 == C2E0.A07) {
                                    C2LK c2lk22 = this.A01;
                                    if (c2lk22.A01(c2cf) && (i2 = c2lk22.A01) > (i3 = ((C46E) this).A00) && (i2 >= this.A00.B22(i3) || c2lk22.A06)) {
                                        ((C46E) this).A00 = i2;
                                    }
                                }
                            }
                            return zA04;
                        }
                        return false;
                    }
                };
            } else {
                final boolean z4 = this.A0B;
                c46e = new C46E(interfaceC877346o, this, c4Hb, z4) { // from class: X.54n
                    public final /* synthetic */ C50532Km A00;

                    {
                        this.A00 = this;
                    }

                    @Override // p000X.C46E
                    public int A07(C2CF c2cf) {
                        return c2cf.A05();
                    }

                    @Override // p000X.C46E
                    public C54572by A08() {
                        C54572by c54572by = new C54572by();
                        c54572by.A00 = 0;
                        c54572by.A02 = false;
                        c54572by.A01 = false;
                        return c54572by;
                    }

                    @Override // p000X.C46E
                    public synchronized boolean A09(C2CF c2cf, int i) {
                        return (i & 1) == 1 ? super.A09(c2cf, i) : false;
                    }
                };
            }
            this.A0A.CjS(c46e, c4Hb);
        } finally {
            C2B6.A02();
        }
    }
}
