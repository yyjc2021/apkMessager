package p000X;

/* renamed from: X.0KE */
/* loaded from: classes.dex */
public class C0KE implements InterfaceC09790Ms {
    public int A00;
    public final Object[] A01;

    @Override // p000X.InterfaceC09790Ms
    public boolean Cmm(Object obj) {
        C24750yX.A0G(obj, 0);
        int i = this.A00;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.A01[i2] == obj) {
                throw AnonymousClass001.A0P("Already in the pool!");
            }
        }
        Object[] objArr = this.A01;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = obj;
        this.A00 = i + 1;
        return true;
    }

    @Override // p000X.InterfaceC09790Ms
    public Object A3k() {
        int i = this.A00;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.A01;
        Object obj = objArr[i2];
        if (obj == null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
            throw C0RU.createAndThrow();
        }
        objArr[i2] = null;
        this.A00 = i2;
        return obj;
    }

    public C0KE(int i) {
        if (i <= 0) {
            throw AnonymousClass001.A0L("The max pool size must be > 0");
        }
        this.A01 = new Object[i];
    }
}
