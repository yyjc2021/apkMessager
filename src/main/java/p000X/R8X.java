package p000X;

/* loaded from: classes10.dex */
public final class R8X implements InterfaceC55954RtA {

    /* renamed from: $t */
    public final int f3178$t;
    public final Object A00;
    public final Object A01;

    public R8X(Object obj, Object obj2, int i) {
        this.f3178$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC55954RtA
    public /* synthetic */ void BxD(C53689QWx c53689QWx) {
    }

    @Override // p000X.InterfaceC55954RtA
    public void BxS(C53689QWx c53689QWx) {
        if (this.f3178$t != 0) {
            AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Main camera connected successfully");
            C53974QkB c53974QkB = (C53974QkB) this.A00;
            C54043Qmt.A03(c53974QkB.A09, this);
            C06D.A02(c53974QkB.A08);
            C54043Qmt c54043Qmt = c53974QkB.A08;
            R8X r8x = new R8X(c53689QWx, this, 0);
            r8x.hashCode();
            c54043Qmt.A0N.A01(r8x);
            AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Calling onResume for the auxiliary camera");
            c53974QkB.A08.A0C(false);
            return;
        }
        AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Auxiliary camera connected successfully");
        R8X r8x2 = (R8X) this.A00;
        C54043Qmt c54043Qmt2 = ((C53974QkB) r8x2.A00).A08;
        C06D.A02(c54043Qmt2);
        C54043Qmt.A03(c54043Qmt2, this);
        C53689QWx c53689QWx2 = (C53689QWx) this.A01;
        c53689QWx2.getClass();
        ((QQJ) r8x2.A01).A04(new C53689QWx(c53689QWx2.A02, c53689QWx, c53689QWx2.A03, c53689QWx2.A01, c53689QWx2.A04));
    }

    @Override // p000X.InterfaceC55954RtA
    public void BxZ(Exception exc) {
        R8X r8x;
        String str;
        String strA1C;
        if (this.f3178$t != 0) {
            r8x = this;
            C54043Qmt.A03(((C53974QkB) this.A00).A09, this);
            str = "ConcurrentFrontBackController";
            strA1C = "Failed to connect first camera for concurrent front-back mode";
        } else {
            r8x = (R8X) this.A00;
            C54043Qmt c54043Qmt = ((C53974QkB) r8x.A00).A08;
            C06D.A02(c54043Qmt);
            C54043Qmt.A03(c54043Qmt, this);
            str = "ConcurrentFrontBackController";
            strA1C = AbstractC10760Rg.A1C("Failed to connect second camera for concurrent front-back mode: ", exc);
        }
        AbstractC54007Qlg.A02(str, strA1C);
        ((QQJ) r8x.A01).A03(exc);
    }

    @Override // p000X.InterfaceC55954RtA
    public /* synthetic */ void Bxc(String str, String str2) {
    }

    @Override // p000X.InterfaceC55954RtA
    public /* synthetic */ void C0s() {
    }

    @Override // p000X.InterfaceC55954RtA
    public /* synthetic */ void C0u(Exception exc) {
    }
}
