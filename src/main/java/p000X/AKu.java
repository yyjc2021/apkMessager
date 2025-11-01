package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public final class AKu implements InterfaceC22139AgP {

    /* renamed from: $t */
    public final int f817$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public AKu(Object obj, Object obj2, int i) {
        this.f817$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b A[ORIG_RETURN, RETURN] */
    @Override // p000X.InterfaceC22139AgP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BaO() {
        WeakReference weakReference;
        C56359S3c c56359S3c;
        WeakReference weakReference2;
        C56359S3c c56359S3c2;
        switch (this.f817$t) {
            case 0:
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                BTC btc = (BTC) c1075453g.A00;
                C6F9 c6f9 = (C6F9) btc.A02;
                return (c6f9 == null || c6f9.isRunning() || !btc.A00) ? false : true;
            case 1:
                C136286aA c136286aA = (C136286aA) this.A00;
                String str = ((C195919Lm) this.A01).A05;
                C24750yX.A0G(str, 0);
                C7TA c7ta = (C7TA) ((C140786iH) C273418w.A0D(c136286aA.A02)).A00.get(str);
                if (c7ta == null || (weakReference = c7ta.A03) == null || (c56359S3c = (C56359S3c) weakReference.get()) == null || !c56359S3c.A07() || (weakReference2 = c7ta.A04) == null || (c56359S3c2 = (C56359S3c) weakReference2.get()) == null || !c56359S3c2.A07()) {
                    return false;
                }
                break;
            default:
                if (this.A01 != EnumC39777Iuk.A04) {
                    return false;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC22139AgP
    public void run() {
        switch (this.f817$t) {
            case 0:
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                Object obj = ((BTC) c1075453g.A00).A02;
                if (obj != null) {
                    AbstractC42681u7.A02(null, null, new C36497HVq(obj, this.A01, (InterfaceC09350Kg) null, 3), AbstractC93754aD.A10(), 3);
                    break;
                }
                break;
            case 1:
                ((C136286aA) this.A00).A03(C0RG.A01, ((C195919Lm) this.A01).A05);
                break;
            default:
                AbstractC42681u7.A02(null, null, new C36563HYq(this.A00, null, 23), AbstractC93754aD.A10(), 3);
                break;
        }
    }
}
