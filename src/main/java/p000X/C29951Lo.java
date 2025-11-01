package p000X;

/* renamed from: X.1Lo */
/* loaded from: classes2.dex */
public final class C29951Lo {
    public static final C29971Lq A02 = new C29971Lq();
    public static volatile C29951Lo A03;
    public Integer A00;
    public final C29881Lf A01;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0026, code lost:
    
        r1 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C29951Lo(C29881Lf c29881Lf) {
        Integer num;
        this.A01 = c29881Lf;
        InterfaceC056402f interfaceC056402f = c29881Lf.A00;
        Integer num2 = C0RG.A00;
        int i = interfaceC056402f.getInt("pretos_state", AbstractC29981Lr.A00(num2));
        Integer[] numArrA00 = C0RG.A00(3);
        int length = numArrA00.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            num = numArrA00[i2];
            if (AbstractC29981Lr.A00(num) != i) {
                i2++;
            } else if (num == null) {
                break;
            }
        }
        this.A00 = num;
    }
}
