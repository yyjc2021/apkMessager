package p000X;

import android.content.Context;

/* renamed from: X.AsC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22818AsC implements EC1 {
    public final C2JG A00;
    public final C2JG A01;
    public final C2JG A02;
    public final C2JG A03;
    public final C2JG A04;
    public final C2JG A05;
    public final C2JG A06;
    public final Context A07;

    public C22818AsC(Context context, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, C2JG c2jg5, C2JG c2jg6, C2JG c2jg7) {
        AbstractC22363AkO.A1V(c2jg, c2jg2, c2jg3, c2jg4, c2jg5);
        AbstractC22360AkL.A1Q(c2jg6, c2jg7);
        this.A07 = context;
        this.A05 = c2jg;
        this.A03 = c2jg2;
        this.A00 = c2jg3;
        this.A06 = c2jg4;
        this.A01 = c2jg5;
        this.A02 = c2jg6;
        this.A04 = c2jg7;
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C22817AsB c22817AsB = (C22817AsB) interfaceC21880Abz;
        C24750yX.A0G(c22817AsB, 0);
        this.A05.A01();
        AbstractC22355AkG.A1P(this.A03, c22817AsB.A03);
        AbstractC22353AkE.A1N(this.A00, c22817AsB.A00);
        AbstractC22355AkG.A1P(this.A06, c22817AsB.A05);
        AbstractC22355AkG.A1P(this.A01, c22817AsB.A01);
        AbstractC22355AkG.A1P(this.A02, c22817AsB.A02);
        this.A04.A05(new C22819AsD(c22817AsB, 17));
    }

    @Override // p000X.EC1
    public Context getContext() {
        return this.A07;
    }
}
