package p000X;

/* renamed from: X.TdJ */
/* loaded from: classes11.dex */
public final class C58825TdJ implements C48Y {

    /* renamed from: $t */
    public final int f3360$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    public C58825TdJ(C22I c22i, TVh tVh, String str, int i, boolean z) {
        this.f3360$t = i;
        this.A01 = tVh;
        this.A03 = z;
        this.A02 = str;
        this.A00 = c22i;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    @Override // p000X.C48Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        Exception exc;
        int iIntValue;
        TVh tVh;
        String str;
        C22I c22i;
        Object c0up;
        if (this.f3360$t != 0) {
            Number number = (Number) obj;
            exc = null;
            if (number != null) {
                iIntValue = number.intValue();
                if (iIntValue == 1) {
                    tVh = (TVh) this.A01;
                    TVh.A05(new BT0(this.A03, (String) null, 3), tVh);
                    ((D9I) C273418w.A0D(tVh.A03)).A08("lock_box_flag_result", this.A02);
                    ((D9I) C273418w.A0D(tVh.A03)).A03();
                    c22i = (C22I) this.A00;
                    c0up = C11260To.A00;
                }
                if (iIntValue != 5) {
                    str = "SAVE_ME_FLAG_NOT_INIT_ERROR";
                } else if (iIntValue == 7) {
                    str = "SAVE_ME_FLAG_JSON_ERROR";
                }
                ((D9I) C273418w.A0D(((TVh) this.A01).A03)).A06(str);
                c22i = (C22I) this.A00;
                c0up = new C0UP(exc);
            }
            str = "SAVE_ME_FLAG_LOCK_BOX_ERROR";
            ((D9I) C273418w.A0D(((TVh) this.A01).A03)).A06(str);
            c22i = (C22I) this.A00;
            c0up = new C0UP(exc);
        } else {
            Number number2 = (Number) obj;
            exc = null;
            if (number2 != null) {
                iIntValue = number2.intValue();
                if (iIntValue == 1) {
                    tVh = (TVh) this.A01;
                    TVh.A04(new BT0(this.A03, (String) null, 2), tVh);
                    ((D9I) C273418w.A0D(tVh.A03)).A08("lock_box_flag_result", this.A02);
                    ((D9I) C273418w.A0D(tVh.A03)).A03();
                    c22i = (C22I) this.A00;
                    c0up = C11260To.A00;
                }
                if (iIntValue != 5) {
                }
                ((D9I) C273418w.A0D(((TVh) this.A01).A03)).A06(str);
                c22i = (C22I) this.A00;
                c0up = new C0UP(exc);
            }
            str = "SAVE_ME_FLAG_LOCK_BOX_ERROR";
            ((D9I) C273418w.A0D(((TVh) this.A01).A03)).A06(str);
            c22i = (C22I) this.A00;
            c0up = new C0UP(exc);
        }
        c22i.A05(c0up);
    }
}
