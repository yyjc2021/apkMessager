package p000X;

/* renamed from: X.2Sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52102Sp implements C4If {
    public C4If A00;
    public EnumC52112Sq A01;
    public final C41681s6 A02;
    public final C873844v A03;
    public final boolean A04;

    public C52102Sp(C41681s6 c41681s6, C873844v c873844v, boolean z) {
        this.A01 = EnumC52112Sq.LOADING;
        this.A02 = c41681s6;
        this.A03 = c873844v;
        this.A04 = z;
    }

    private synchronized void A00(EnumC52112Sq enumC52112Sq) {
        if (!this.A04 && this.A01 != enumC52112Sq) {
            this.A01 = enumC52112Sq;
            C41681s6 c41681s6 = this.A02;
            if (c41681s6.A02 != null) {
                c41681s6.A0S(new C52122Sr(new Object[]{enumC52112Sq}, 0), "updateState:RecyclerCollectionComponent.updateLoadingState");
            }
        }
    }

    @Override // p000X.C4If
    public void C9F() {
        C4If c4If = this.A00;
        if (c4If != null) {
            c4If.C9F();
        }
    }

    @Override // p000X.C4If
    public void CCO(boolean z) {
        A00(z ? EnumC52112Sq.ERROR : EnumC52112Sq.LOADED);
        this.A03.A03();
        C4If c4If = this.A00;
        if (c4If != null) {
            c4If.CCO(z);
        }
    }

    @Override // p000X.C4If
    public void CCd(boolean z) {
        A00(z ? EnumC52112Sq.LOADING : EnumC52112Sq.LOADED);
        C4If c4If = this.A00;
        if (c4If != null) {
            c4If.CCd(z);
        }
    }

    @Override // p000X.C4If
    public void CCm(boolean z) {
        A00(z ? EnumC52112Sq.EMPTY : EnumC52112Sq.LOADED);
        C873844v c873844v = this.A03;
        C45251ym c45251ym = c873844v.A01;
        if (c45251ym != null && c45251ym.A0E) {
            c873844v.A03();
        }
        C4If c4If = this.A00;
        if (c4If != null) {
            c4If.CCm(z);
        }
    }

    public C52102Sp() {
    }
}
