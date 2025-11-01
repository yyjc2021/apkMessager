package p000X;

/* loaded from: classes8.dex */
public final class HT3 extends C24080wt {

    /* renamed from: $t */
    public final int f2100$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public HT3(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        String str2;
        this.f2100$t = i;
        if (i != 0) {
            cls = AbstractC69183Er.class;
            str = "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;";
            i2 = 1;
            str2 = "classSimpleName";
        } else {
            cls = AbstractC89014Dc.class;
            str = "getDescription()Ljava/lang/String;";
            i2 = 0;
            str2 = "description";
        }
        super(cls, obj, str2, str, i2);
    }

    @Override // p000X.C24080wt, p000X.InterfaceC09150Je
    public Object get() {
        return this.f2100$t != 0 ? AnonymousClass001.A0X(this.receiver) : ((AbstractC89014Dc) this.receiver).A09();
    }
}
