package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1uS */
/* loaded from: classes2.dex */
public final class C42871uS extends C42841uO {
    public final ThreadLocal A00;
    public volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public C42871uS(InterfaceC09350Kg interfaceC09350Kg, InterfaceC09530Lf interfaceC09530Lf) {
        C1uT c1uT = C1uT.A00;
        super(interfaceC09350Kg, interfaceC09530Lf.get(c1uT) == null ? interfaceC09530Lf.plus(c1uT) : interfaceC09530Lf);
        this.A00 = new ThreadLocal();
        if (interfaceC09350Kg.getContext().get(C17K.A00) instanceof AbstractC63382tr) {
            return;
        }
        Object objA00 = AbstractC42751uE.A00(null, interfaceC09530Lf);
        AbstractC42751uE.A02(objA00, interfaceC09530Lf);
        this.threadLocalIsSet = true;
        this.A00.set(C18N.A17(interfaceC09530Lf, objA00));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000d  */
    @NeverInline
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0b() {
        boolean z;
        if (this.threadLocalIsSet) {
            z = this.A00.get() == null;
        }
        this.A00.remove();
        return !z;
    }
}
