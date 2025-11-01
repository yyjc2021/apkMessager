package p000X;

/* renamed from: X.0l1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17790l1 extends AbstractC15580fX {
    public static final C17820l4 A02 = C17820l4.A03(C17790l1.class, new Class[]{String.class, Object[].class}, 10);
    public String A00;
    public Object[] A01;

    @Override // p000X.AbstractC15580fX
    public String A04() {
        String str = this.A00;
        Object[] objArr = this.A01;
        return (str == null || objArr == null) ? "" : String.format(str, objArr);
    }

    public C17790l1(boolean z, String str, Object... objArr) {
        this();
        A01(z, str, objArr);
    }

    private void A01(boolean z, String str, Object... objArr) {
        AnonymousClass066.A00(str);
        this.A00 = str;
        AnonymousClass066.A00(objArr);
        this.A01 = objArr;
        ((AbstractC15580fX) this).A00 = true;
        ((AbstractC15570fV) this).A02 = z;
    }

    @Override // p000X.AbstractC15580fX, p000X.AbstractC15570fV
    public void A03(int i, Object obj, Object obj2) {
        AnonymousClass066.A00(obj);
        A01(i != 0, (String) obj, obj2 != null ? (Object[]) obj2 : new Object[0]);
    }

    public C17790l1() {
        super(true, false);
    }
}
