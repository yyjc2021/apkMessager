package p000X;

import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class J7c {
    public CallerContext A00;
    public C41673JlX A01;
    public EnumC39791Iuy A02;
    public C41601rw A03;
    public C41922Jrn A04;
    public C41681s6 A05;
    public String A06;

    public final C40334JAd A00() {
        String str = this.A06;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        C40334JAd c40334JAd = new C40334JAd();
        c40334JAd.A05 = this.A05;
        c40334JAd.A00 = this.A00;
        c40334JAd.A06 = str;
        c40334JAd.A02 = this.A02;
        c40334JAd.A03 = this.A03;
        c40334JAd.A01 = this.A01;
        c40334JAd.A04 = this.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40334JAd;
    }
}
