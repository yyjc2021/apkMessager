package p000X;

/* renamed from: X.2x4 */
/* loaded from: classes2.dex */
public abstract class AbstractC65052x4 extends AbstractC65042x3 {
    public static final long serialVersionUID = 1;
    public final C57T[] _paramAnnotations;

    public AbstractC65052x4(C57T c57t, C4BL c4bl, C57T[] c57tArr) {
        super(c57t, c4bl);
        this._paramAnnotations = c57tArr;
    }

    public abstract int A0F();

    public abstract AbstractC38111ku A0G(int i);

    public final C1085257t A0H(int i) {
        AbstractC38111ku abstractC38111kuA0G = A0G(i);
        C4BL c4bl = this.A01;
        C57T[] c57tArr = this._paramAnnotations;
        return new C1085257t(abstractC38111kuA0G, this, (c57tArr == null || i < 0 || i >= c57tArr.length) ? null : c57tArr[i], c4bl, i);
    }

    public abstract Class A0I(int i);

    public abstract Object A0J();

    public abstract Object A0K(Object obj);

    public abstract Object A0L(Object[] objArr);
}
