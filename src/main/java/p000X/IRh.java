package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRh extends C4DG {
    public C29X A00;
    public CQB A01;
    public C0WF A02;
    public boolean A03;

    public IRh(CQB cqb) {
        boolean zA1W = AbstractC93744aC.A1W(cqb);
        this.A01 = cqb;
        this.A02 = null;
        this.A03 = zA1W;
        this.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        C0WF c0wf = this.A02;
        Object objA00 = c0wf != null ? AbstractC51082Nu.A00(c49352Fl, c0wf) : null;
        C28341DVj c28341DVj = C28341DVj.A00;
        C49402Fq c49402FqA0o = AbstractC22358AkJ.A0o(c49352Fl, AbstractC22353AkE.A0o(new C42650KFt(c49352Fl), 3, true), C43987Koe.A00(objA00, this, 43));
        C29Y c29y = C29X.A02;
        return new C2G1(AbstractC165637oT.A0T(AbstractC22361AkM.A0O(C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1), C0RG.A0Y, 1), C0RG.A0D, C18M.A00(884)).A00(this.A00), c28341DVj, c49402FqA0o);
    }
}
