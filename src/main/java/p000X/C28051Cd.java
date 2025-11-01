package p000X;

/* renamed from: X.1Cd */
/* loaded from: classes2.dex */
public class C28051Cd extends C4JC {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28051Cd(String str) {
        super(str);
        C24750yX.A0G(str, 1);
    }

    @Override // p000X.C4JC
    /* renamed from: A07 */
    public C28051Cd A05(C4JC c4jc, String str) {
        C24750yX.A0G(c4jc, 0);
        C24750yX.A0G(str, 1);
        return new C28051Cd(c4jc, str);
    }

    @Override // p000X.C4JC
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C28051Cd) {
            return A04((C4JC) obj);
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28051Cd(C4JC c4jc, String str) {
        super(c4jc, str);
        C24750yX.A0G(c4jc, 1);
        C24750yX.A0G(str, 2);
    }
}
