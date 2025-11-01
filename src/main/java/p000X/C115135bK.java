package p000X;

import com.facebook.common.dextricks.Constants;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5bK */
/* loaded from: classes4.dex */
public final class C115135bK {
    public int A00;
    public final int A01;
    public final C273418w A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C115135bK() {
        int i;
        int i2;
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A02 = c273418wA00;
        boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c273418wA00.A00.get())).Ac4(2342153912569628370L);
        this.A03 = zAc4;
        boolean zAc42 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A02.A00.get())).Ac4(2342153912569693907L);
        this.A04 = zAc42;
        if (!zAc4) {
            i = zAc42 ? 65536 : Constants.LOAD_RESULT_PGO;
        }
        this.A01 = i;
        if (!zAc4) {
            i2 = zAc42 ? Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED : 131072;
        }
        this.A00 = i2;
    }
}
