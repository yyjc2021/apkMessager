package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.enforcementfairness.model.takedown.thread.groupthread.leave.confirmation.GroupThreadLimitWarningLeaveConfirmationModel;
import com.facebook.messaging.wellbeing.enforcementfairness.model.takedown.thread.groupthread.leave.confirmation.ListItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Evs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31926Evs extends C1H4 {
    public FbUserSession A00;
    public GroupThreadLimitWarningLeaveConfirmationModel A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H0 c2h0 = AbstractC49292Ff.A00(C41681s6.A00(c41681s6A0N)) ? C2H0.RTL : C2H0.LTR;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61672qw(num, 100.0f, 0));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(6.0d);
        long jA05 = C18O.A05(EnumC45451zD.A06);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA00 = C61682qx.A00(c29xA0d, C0RG.A06, 0, C18O.A05(enumC45451zD));
        Integer num2 = C0RG.A1O;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits);
        Integer num3 = C0RG.A03;
        C29X c29xA003 = C61682qx.A00(c29xA002, num3, 0, jA05);
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        MigColorScheme migColorScheme = this.A02;
        c2h4A00.A00(new C9NO(new C49332Fj(new ECa(this, 7)), C61692qy.A01(null, num, C28u.FLEX_END, 1), C9YR.A03, migColorScheme, "", true));
        GroupThreadLimitWarningLeaveConfirmationModel groupThreadLimitWarningLeaveConfirmationModel = this.A01;
        ImmutableList immutableList = groupThreadLimitWarningLeaveConfirmationModel.A01;
        if (!AbstractC165607oQ.A1a(immutableList)) {
            FbUserSession fbUserSession = this.A00;
            C29X c29xA0c = AbstractC22362AkN.A0c(C61692qy.A01(null, num, C28u.CENTER, 1), enumC45451zD, num2, 0);
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C53292Zf c53292Zf = AbstractC53282Ze.A0A;
            EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
            EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
            c2h4A00.A00(new C33Q(fbUserSession, null, c29xA0c, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk, migColorScheme, immutableList, immutableListM410of, 0, false, false));
        }
        C41681s6 c41681s6 = c2h4A00.A00;
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A1O(enumC45451zD.sizeRes);
        c2heA05.A2Q();
        c2heA05.A2q(groupThreadLimitWarningLeaveConfirmationModel.A03);
        c2heA05.A2Y();
        C29V c29v = C29V.A09;
        c2heA05.A2n(c29v);
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        c2heA05.A01.A0E = interfaceC90634Ku;
        AbstractC22358AkJ.A1H(c2h4A00, migColorScheme, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        c2heA052.A1O(enumC45451zD.sizeRes);
        c2heA052.A2q(groupThreadLimitWarningLeaveConfirmationModel.A02);
        c2heA052.A2d();
        C29V c29v2 = C29V.A0B;
        c2heA052.A2n(c29v2);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        c2heA052.A21(anonymousClass277, enumC45451zD2.sizeRes);
        c2heA052.A01.A0E = interfaceC90634Ku;
        AbstractC22358AkJ.A1H(c2h4A00, migColorScheme, c2heA052);
        ImmutableList immutableList2 = groupThreadLimitWarningLeaveConfirmationModel.A00;
        C24750yX.A0C(immutableList2);
        Iterator<E> it = immutableList2.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            ListItem listItem = (ListItem) next;
            C24750yX.A0F(listItem);
            boolean zA1P = AnonymousClass001.A1P(immutableList2.size() - 1, i);
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C29X c29xA01 = C61692qy.A01(C61672qw.A00(AbstractC22362AkN.A0c(null, enumC45451zD2, num3, 0), num, 100.0f, 0), C0RG.A0C, c2h0, 1);
            ED7 ed7 = new ED7(37, listItem, this);
            Integer num4 = C0RG.A1G;
            C29X c29xA0T = AbstractC165637oT.A0T(c29xA01, num4, ed7);
            C2H4 c2h4A002 = C1GB.A00(c41681s6);
            C41681s6 c41681s62 = c2h4A002.A00;
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
            c49312FhA05.A2S(c45761zkA0O.A0A(listItem.A00, migColorScheme.CsG(c29v)));
            c49312FhA05.A0G();
            c2h4A002.A00(c49312FhA05.A2N());
            C29X c29xA0c2 = AbstractC22362AkN.A0c(C61672qw.A00(null, num, 100.0f, 0), enumC45451zD2, num4, 0);
            C2H4 c2h4A003 = C1GB.A00(c41681s62);
            String str = listItem.A03;
            C29T c29t = C29T.A09;
            C24750yX.A0D(interfaceC90634Ku);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
            c2h4A003.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
            c2h4A003.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v2, null, C29T.A02, migColorScheme, null, listItem.A02, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, true, true, false, false, false, false));
            if (!zA1P) {
                c2h4A003.A00(new C22721AqR(AbstractC22363AkO.A0K(C61672qw.A00(null, num, 100.0f, 0), EnumC45451zD.A05, 0), migColorScheme, 0));
            }
            AbstractC165627oS.A1H(C2H5.A0F(c41681s62, c2h4A003, c29xA0c2), c41681s6, c2h4A002, c2h4A00, c29xA0T);
            i = i2;
        }
        return C2H5.A0F(c41681s6A0N, c2h4A00, c29xA003);
    }
}
