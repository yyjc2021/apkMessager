package p000X;

import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.9NS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NS extends C1H4 {
    public int A00;
    public AnonymousClass277 A01;
    public AnonymousClass277 A02;
    public CharSequence A03;
    public Integer A04;
    public boolean A05;

    public C9NS(AnonymousClass277 anonymousClass277, CharSequence charSequence, Integer num, int i, boolean z) {
        C24750yX.A0G(charSequence, 1);
        this.A03 = charSequence;
        this.A00 = i;
        this.A04 = num;
        this.A02 = anonymousClass277;
        this.A01 = null;
        this.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2IM c2imA05 = C2IK.A05(c479229a.A06, 0);
        c2imA05.A34(this.A03);
        int i = this.A00;
        c2imA05.A2o(i);
        c2imA05.A01.A0F = i;
        Integer num = this.A04;
        c2imA05.A2t(num != null ? num.intValue() : C01882._name_removed__res_0x7f190031);
        AnonymousClass277 anonymousClass277 = this.A02;
        if (anonymousClass277 == null) {
            anonymousClass277 = AnonymousClass277.VERTICAL;
        }
        c2imA05.A21(anonymousClass277, 2132344837);
        c2imA05.A0G();
        if (!this.A05) {
            AnonymousClass277 anonymousClass2772 = this.A01;
            if (anonymousClass2772 == null) {
                anonymousClass2772 = AnonymousClass277.HORIZONTAL;
            }
            c2imA05.A1r(anonymousClass2772);
        }
        return c2imA05.A2N();
    }
}
