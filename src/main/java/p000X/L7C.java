package p000X;

/* loaded from: classes9.dex */
public abstract class L7C implements Runnable, InterfaceC08400Fb {
    public static final String __redex_internal_original_name = "NamedRunnable";
    public final String A00;
    public final String A01;

    public L7C(String str, String str2) {
        C24750yX.A0G(str2, 2);
        this.A00 = str;
        this.A01 = str2;
    }

    @Override // p000X.C0M5
    public Object getInnerRunnable() {
        return this;
    }

    @Override // p000X.InterfaceC08400Fb
    public String getRunnableName() {
        return AbstractC10760Rg.A0b(this.A00, this.A01, '/');
    }

    public String toString() {
        return getRunnableName();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public L7C(Class cls, String str) {
        String simpleName = cls.getSimpleName();
        C24750yX.A0C(simpleName);
        this(simpleName, str);
    }
}
