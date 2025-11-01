package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;

/* renamed from: X.D4l, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27792D4l {
    public CO3 A00;
    public EnumC26023CNx A01;
    public Long A02;
    public String A03;
    public String A04;
    public Throwable A05;
    public final CO6 A06;
    public final FbUserSession A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C22539AnJ A0B;
    public final /* synthetic */ C22539AnJ A0C;

    public C27792D4l(CO6 co6, FbUserSession fbUserSession, C0M4 c0m4, C0M4 c0m42, C0M4 c0m43, C22539AnJ c22539AnJ, C22539AnJ c22539AnJ2) {
        this.A0C = c22539AnJ;
        this.A0B = c22539AnJ2;
        this.A06 = co6;
        this.A08 = c0m4;
        this.A09 = c0m42;
        this.A0A = c0m43;
        this.A07 = fbUserSession;
    }

    public static void A00(HT4 ht4, C27792D4l c27792D4l) {
        c27792D4l.A03 = ht4.A0m();
        c27792D4l.A01();
    }

    public final void A01() {
        String str;
        C194669Gg c194669GgA0w;
        C194739Gn c194739Gn = ((CRV) this.A08.get()).A00;
        if (this.A03 == null) {
            if (c194739Gn != null && (c194669GgA0w = c194739Gn.A0w()) != null && c194669GgA0w.A0w() != null) {
                C194669Gg c194669GgA0w2 = c194739Gn.A0w();
                C24750yX.A0F(c194669GgA0w2);
                this.A03 = c194669GgA0w2.A0w().A0m();
            }
            if (this.A04 == null && c194739Gn != null) {
                this.A04 = c194739Gn.A0m();
            }
        }
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) this.A09.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        C22539AnJ c22539AnJ = this.A0B;
        CO6 co6 = this.A06;
        if (callModel == null || (str = callModel.sharedCallId) == null) {
            str = "";
        }
        long j = ((C40531pn) ((C49W) this.A0A.get())).A03;
        String str2 = this.A03;
        String str3 = this.A04;
        EnumC26023CNx enumC26023CNx = this.A01;
        C22539AnJ.A01(co6, this.A00, enumC26023CNx, this.A07, c22539AnJ, this.A02, str, str2, str3, this.A05, j);
    }
}
