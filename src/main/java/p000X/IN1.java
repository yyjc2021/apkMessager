package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IN1 extends C1H4 {
    public C29X A00;
    public C42762KKj A01;
    public InterfaceC44801L6f A02;
    public CharSequence A03;
    public CharSequence A04;
    public Function0 A05;

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Integer num;
        C24750yX.A0G(c479229a, 0);
        CharSequence charSequence = this.A03;
        CharSequence charSequence2 = this.A04;
        boolean z = this.A05 != null;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (charSequence != null) {
            sbA0k.append(charSequence.toString());
        }
        if (charSequence2 != null) {
            sbA0k.append(charSequence2.toString());
        }
        String strA03 = C24750yX.A03(sbA0k);
        InterfaceC44801L6f interfaceC44801L6f = this.A02;
        if (interfaceC44801L6f == null || !(interfaceC44801L6f instanceof C42762KKj)) {
            num = null;
        } else {
            CharSequence charSequence3 = this.A03;
            if (charSequence3 != null) {
                boolean z2 = this.A04 == null;
                if (this.A04 != null) {
                    boolean z3 = charSequence3 == null;
                    if (z2 || z3) {
                        num = C0RG.A01;
                    }
                }
            }
        }
        KKQ kkq = new KKQ();
        kkq.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Function0 function0 = z ? this.A05 : null;
        C42762KKj c42762KKj = this.A01;
        C29X c29x = this.A00;
        if (c29x == null) {
            c29x = C29X.A02;
        }
        IQ5 iq5 = new IQ5();
        iq5.A04 = charSequence;
        iq5.A05 = charSequence2;
        iq5.A01 = kkq;
        iq5.A07 = function0;
        iq5.A03 = interfaceC44801L6f;
        iq5.A02 = c42762KKj;
        iq5.A06 = strA03;
        iq5.A00 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iq5;
    }
}
