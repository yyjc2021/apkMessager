package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import java.util.BitSet;
import java.util.TimeZone;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQM extends C1H4 {
    public static final CallerContext A09 = CallerContext.A0B("AppointmentDetailBodyComponentSpec");
    public long A00;
    public long A01;
    public FbUserSession A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public TimeZone A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A06, zA1b ? 1 : 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19001b));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long j = this.A01;
        if (j > 0) {
            long j2 = this.A00;
            if (j2 > 0) {
                C41681s6 c41681s62 = c2h4A0V.A00;
                IS5 is5 = new IS5();
                IIF iif = new IIF(is5, c41681s62, zA1b ? 1 : 0, zA1b ? 1 : 0);
                String[] strArr = {"endTimestampSec", "fbUserSession", "pageTimeZone", "startTimestampSec"};
                iif.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                iif.A02 = bitSetA1D;
                iif.A01 = is5;
                iif.A00 = c41681s62;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                is5.A02 = this.A02;
                bitSetA1D.set(1);
                is5.A01 = j;
                bitSetA1D.set(3);
                is5.A00 = j2;
                bitSetA1D.set(zA1b ? 1 : 0);
                is5.A03 = this.A07;
                AbstractC93744aC.A1G(iif, bitSetA1D, strArr, 2, 4);
                c2h4A0V.A00(iif.A01);
            }
        }
        String str = this.A06;
        if (str != null && str.length() != 0) {
            c2h4A0V.A00(AbstractC165607oQ.A0h(c2h4A0V.A00, str, C01942._name_removed__res_0x7f1f0468).A2N());
        }
        if (this.A08) {
            C41681s6 c41681s63 = c2h4A0V.A00;
            C37912I0f c37912I0f = new C37912I0f(c41681s63);
            c37912I0f.A0i(AnonymousClass277.VERTICAL, C01882._name_removed__res_0x7f19001b);
            AbstractC42040JuP.A0C(A09, c37912I0f, c2h4A0V);
            ISQ isq = new ISQ();
            IID iid = new IID(isq, c41681s63, zA1b ? 1 : 0, zA1b ? 1 : 0);
            String[] strArr2 = {"address", "contactName", "fbUserSession", "isInstagramAppointment", "onContactClickListener", "onMessengerClickListener", "onPhoneNumberClickListener", "phoneNumber", AbstractC22351AkC.A00(690), "shouldShowTitle"};
            iid.A03 = strArr2;
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(10);
            iid.A02 = bitSetA1D2;
            iid.A01 = isq;
            iid.A00 = c41681s63;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            isq.A00 = this.A02;
            bitSetA1D2.set(2);
            bitSetA1D2.set(9);
            isq.A02 = this.A04;
            bitSetA1D2.set(1);
            isq.A03 = this.A05;
            bitSetA1D2.set(7);
            isq.A01 = this.A03;
            bitSetA1D2.set(zA1b ? 1 : 0);
            bitSetA1D2.set(8);
            bitSetA1D2.set(6);
            bitSetA1D2.set(5);
            bitSetA1D2.set(4);
            AbstractC93744aC.A1G(iid, bitSetA1D2, strArr2, 3, 10);
            c2h4A0V.A00(iid.A01);
        }
        C37912I0f c37912I0f2 = new C37912I0f(c2h4A0V.A00);
        c37912I0f2.A0i(AnonymousClass277.VERTICAL, C01882._name_removed__res_0x7f19001b);
        AbstractC42040JuP.A0C(A09, c37912I0f2, c2h4A0V);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Q);
    }
}
