package p000X;

/* renamed from: X.8YU */
/* loaded from: classes5.dex */
public final class C8YU {
    public static final C8YU A02 = new C8YV().A00();
    public final int A00;
    public final C33901cz A01;

    public C8YU(C33901cz c33901cz, int i) {
        this.A01 = c33901cz;
        this.A00 = i;
    }

    public final InterfaceC21954AdD A00(Class cls) {
        return (InterfaceC21954AdD) this.A01.A02(null, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String A01(String str, String str2) {
        Object objA02 = this.A01.A02(str, null);
        if (objA02 != 0) {
            str2 = objA02;
        }
        return str2;
    }

    public final boolean A02(String str) {
        Object objA02 = this.A01.A02(str, null);
        return ((Boolean) (objA02 != null ? objA02 : false)).booleanValue();
    }

    public boolean equals(Object obj) {
        return obj != null && this.A00 == ((C8YU) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }
}
