package p000X;

/* renamed from: X.1Ce */
/* loaded from: classes2.dex */
public final class C28061Ce extends C28051Cd {
    public static final C28081Cg A01 = new C28081Cg();
    public final boolean A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28061Ce(String str, boolean z) {
        super(str);
        C24750yX.A0G(str, 1);
        this.A00 = z;
    }

    public static final C28051Cd A00(C28061Ce c28061Ce, C28061Ce c28061Ce2) {
        C28061Ce c28061Ce3 = (C28061Ce) ((C28051Cd) c28061Ce2.A02);
        if (c28061Ce3 == null) {
            return AbstractC28041Cc.A04;
        }
        C28051Cd c28051CdA00 = A00(c28061Ce, c28061Ce3);
        String str = c28061Ce2.A03;
        C24750yX.A0B(str);
        return C18O.A0K(c28051CdA00, str);
    }

    @Override // p000X.C28051Cd, p000X.C4JC
    public /* bridge */ /* synthetic */ C4JC A05(C4JC c4jc, String str) {
        return new C28061Ce(c4jc, str, C24750yX.A0U(c4jc, str));
    }

    @Override // p000X.C28051Cd
    /* renamed from: A07 */
    public /* bridge */ /* synthetic */ C28051Cd A05(C4JC c4jc, String str) {
        return new C28061Ce(c4jc, str, C24750yX.A0U(c4jc, str));
    }

    @Override // p000X.C4JC
    /* renamed from: A08 */
    public C28061Ce A06(String str) {
        C24750yX.A0G(str, 0);
        return new C28061Ce(this, str, this.A00);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28061Ce(C4JC c4jc, String str, boolean z) {
        super(c4jc, str);
        C24750yX.A0G(str, 2);
        this.A00 = z;
    }
}
