package p000X;

import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.JAd */
/* loaded from: classes8.dex */
public final class C40334JAd {
    public CallerContext A00;
    public C41673JlX A01;
    public EnumC39791Iuy A02;
    public C41601rw A03;
    public C41922Jrn A04;
    public C41681s6 A05;
    public String A06;

    public final int A00(EnumC41571rt enumC41571rt) {
        C24750yX.A0G(enumC41571rt, 0);
        C41601rw c41601rw = this.A03;
        return c41601rw != null ? c41601rw.A00(enumC41571rt) : JCW.A00(enumC41571rt, this.A05);
    }

    public final int A01(C41673JlX c41673JlX) {
        C24750yX.A0G(c41673JlX, 0);
        EnumC41571rt enumC41571rt = c41673JlX.A02;
        return enumC41571rt != null ? A00(enumC41571rt) : JCU.A00(C41681s6.A00(this.A05), C41611rx.A00) ? c41673JlX.A00 : c41673JlX.A01;
    }

    public final J7c A02() {
        C41681s6 c41681s6 = this.A05;
        C41922Jrn c41922Jrn = this.A04;
        C18P.A1I(c41681s6, c41922Jrn);
        J7c j7c = new J7c();
        j7c.A05 = c41681s6;
        j7c.A04 = c41922Jrn;
        j7c.A01 = new C41673JlX(EnumC41571rt.A29);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        j7c.A03 = this.A03;
        j7c.A00 = this.A00;
        j7c.A02 = this.A02;
        j7c.A06 = this.A06;
        C41673JlX c41673JlX = this.A01;
        if (c41673JlX != null) {
            j7c.A01 = c41673JlX;
        }
        return j7c;
    }
}
