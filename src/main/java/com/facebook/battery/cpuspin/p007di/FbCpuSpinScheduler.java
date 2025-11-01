package com.facebook.battery.cpuspin.p007di;

import com.facebook.battery.cpuspin.p007di.FbCpuSpinScheduler;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC272018e;
import p000X.AbstractC93764aE;
import p000X.C0M4;
import p000X.C105864yJ;
import p000X.C105894yM;
import p000X.C105914yO;
import p000X.C105924yP;
import p000X.C18N;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C271818c;
import p000X.C272118f;
import p000X.InterfaceC163467kV;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class FbCpuSpinScheduler {
    public static boolean A04;
    public static boolean A05;
    public final C105894yM A00;
    public final C105894yM A01;
    public final C105924yP A02;
    public final C0M4 A03 = C271818c.A00(65725);

    public FbCpuSpinScheduler() {
        C272118f.A01(49607);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) AbstractC272018e.A05(69575);
        C105864yJ c105864yJ = (C105864yJ) AbstractC272018e.A05(49608);
        C1BN.A0G(AbstractC272018e.A05(65552));
        long jA0B = C18N.A0B(C1CO.A08(), 36592090569966059L);
        long jA0B2 = C18N.A0B(C1CO.A08(), 36592090569900522L);
        long jA0B3 = C18N.A0B(C1CO.A08(), 36592090570293742L);
        long jA0B4 = C18N.A0B(C1CO.A08(), 36592090570097132L);
        C105894yM c105894yM = new C105894yM();
        c105894yM.A01 = jA0B3;
        c105894yM.A02 = jA0B4;
        c105894yM.A00 = jA0B;
        c105894yM.A03 = "foreground";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c105894yM;
        long jA0B5 = C18N.A0B(C1CO.A08(), 36592090570359279L);
        long jA0B6 = C18N.A0B(AbstractC93764aE.A0K(), 36592090570228205L);
        C105894yM c105894yM2 = new C105894yM();
        c105894yM2.A01 = jA0B5;
        c105894yM2.A02 = jA0B6;
        c105894yM2.A00 = jA0B2;
        c105894yM2.A03 = "background";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c105894yM2;
        InterfaceC163467kV c105914yO = C18N.A1X(AbstractC93764aE.A0K(), 2342153624807670703L) ? new InterfaceC163467kV() { // from class: X.4yN
            public String A00;
            public final InterfaceC163467kV A01 = new C105914yO();

            @Override // p000X.InterfaceC163467kV
            public C7TD AO8() {
                boolean zEquals = "background".equals(this.A00);
                boolean zA01 = C14310dO.A04.A01();
                if (!(zEquals ^ zA01)) {
                    return this.A01.AO8();
                }
                FbCpuSpinScheduler fbCpuSpinScheduler = this.A02;
                fbCpuSpinScheduler.A02.A00(zA01 ? fbCpuSpinScheduler.A00 : fbCpuSpinScheduler.A01);
                return null;
            }

            @Override // p000X.InterfaceC163467kV
            public void D5U(String str, double d, double d2) {
                this.A00 = str;
                this.A01.D5U(str, d, d2);
            }
        } : new C105914yO();
        C105924yP c105924yP = new C105924yP();
        c105924yP.A02 = scheduledExecutorService;
        c105924yP.A01 = c105864yJ;
        c105924yP.A00 = c105914yO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c105924yP;
    }
}
