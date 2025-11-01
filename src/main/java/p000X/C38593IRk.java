package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IRk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38593IRk extends C4DG {
    public final C41769JnE A00;
    public final Function0 A01;
    public final Function0 A02;
    public final Function0 A03;
    public final Function0 A04;
    public final Function1 A05;
    public final C29X A06;

    public C38593IRk(C29X c29x, C41769JnE c41769JnE, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function1 function1) {
        AbstractC22363AkO.A1V(c41769JnE, function1, function0, function02, function03);
        C24750yX.A0G(function04, 7);
        this.A06 = c29x;
        this.A00 = c41769JnE;
        this.A05 = function1;
        this.A04 = function0;
        this.A03 = function02;
        this.A02 = function03;
        this.A01 = function04;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        return new C2G1(this.A06, KGM.A00, AbstractC22358AkJ.A0o(c49352Fl, AbstractC22358AkJ.A0p(new C42653KFw(this), false), C43984Kob.A00(this, 38)));
    }
}
