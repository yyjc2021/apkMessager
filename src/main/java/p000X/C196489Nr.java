package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196489Nr extends C1H4 {
    public int A00;
    public int A01;
    public C4ZN A02;
    public C29X A03;
    public C168127ti A04;
    public Integer A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public List A0A;
    public boolean A0B;

    public C196489Nr(C4ZN c4zn, C29X c29x, C168127ti c168127ti, Integer num, String str, String str2, String str3, String str4, List list, int i, boolean z) {
        C18P.A1I(str, str2);
        this.A07 = str;
        this.A08 = str2;
        this.A09 = str3;
        this.A03 = c29x;
        this.A06 = str4;
        this.A05 = num;
        this.A02 = c4zn;
        this.A0B = z;
        this.A01 = i;
        this.A00 = 255;
        this.A0A = list;
        this.A04 = c168127ti;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C187728sQ.A00(c479229a, this, new Object[]{this.A07, this.A0A, this.A04}, 34);
        String str = this.A08;
        String str2 = this.A09;
        C29X c29x = this.A03;
        String str3 = this.A06;
        Integer num = this.A05;
        C4ZN c4zn = this.A02;
        boolean z = this.A0B;
        int i = this.A01;
        int i2 = this.A00;
        boolean zA1S = AnonymousClass001.A1S(objA00);
        CallerContext callerContext = C85I.A0I;
        return new C85I(c4zn, c29x, null, null, new AnonymousClass853(), num, str, str2, str3, null, null, null, null, null, i, i2, z, zA1S);
    }
}
