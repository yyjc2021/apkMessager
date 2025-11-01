package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bpp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25060Bpp extends C1H4 {
    public static final long A07 = AbstractC165627oS.A0G();
    public long A00;
    public long A01;
    public FbUserSession A02;
    public C23741BJy A03;
    public MigColorScheme A04;
    public Function1 A05;
    public Function1 A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C23741BJy c23741BJy = this.A03;
        String strA0t = c23741BJy.A0t(1315628960);
        if (strA0t == null) {
            strA0t = "";
        }
        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(strA0t, null);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29450Dsp.A00);
        long j = this.A01;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, j);
        long j2 = this.A00;
        Integer num2 = C0RG.A0C;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165627oS.A0Y(C61682qx.A00(c29xA00, num2, 0, j2), num, C22690Apq.A01(this, 33)), C22690Apq.A01(this, 34), 2);
        C41681s6 c41681s6 = c479229a.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C53E c53eA06 = C53C.A06(c41681s6);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(null, num3, c2gd, 1);
        long jA04 = AbstractC165617oR.A04();
        AbstractC49322Fi.A00(c53eA06, C61682qx.A00(C61682qx.A00(C61682qx.A00(C61682qx.A00(c29xA01, num2, 1, jA04), C0RG.A0N, 1, jA04), num, 0, j), num2, 0, j2));
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        c53eA06.A1J(C2H6.A00(c41731sB, j));
        c53eA06.A2Q(new C42425K7b(c2jgA0T, 1));
        c53eA06.A19(C2H6.A00(c41731sB, j2));
        c53eA06.A2S(interfaceC162197iLA02);
        C53F c53f = C53F.A0P;
        C53G c53gA00 = C53T.A00(c53f);
        c53gA00.A03(this.A04.AeB());
        c53gA00.A0M = true;
        long j3 = A07;
        AbstractC22358AkJ.A19(c53eA06, c53gA00, C53U.A00(C2H6.A00(c41731sB, j3)));
        c53eA06.A2T("ready_made_content");
        arrayListA0t.add(AbstractC165617oR.A0E(c53eA06));
        long jA02 = C2H6.A02(j2, 2);
        C29X c29xA012 = C61692qy.A01(null, num3, c2gd, 1);
        Integer num4 = C0RG.A0j;
        C29X c29xA0R = AbstractC165637oT.A0R(C61682qx.A00(C61682qx.A00(C61682qx.A00(c29xA012, num4, 1, jA04), num, 0, this.A01), num2, 0, jA02), num2, 2, true);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        C53E c53eA062 = C53C.A06(c41681s6);
        C29X c29xA002 = C61682qx.A00(C61692qy.A01(null, num3, c2gd, 1), num4, 1, jA04);
        long j4 = this.A01;
        AbstractC49322Fi.A00(c53eA062, C61682qx.A00(c29xA002, num, 0, j4));
        c53eA062.A1J(C2H6.A00(c41731sB, j4));
        c53eA062.A19(C2H6.A00(c41731sB, this.A00));
        c53eA062.A2S(interfaceC162197iLA02);
        C53G c53gA002 = C53T.A00(c53f);
        BPA bpa = new BPA();
        bpa.A03 = 20;
        bpa.A00 = 4.0f;
        bpa.A01 = 0.3f;
        bpa.A02 = 2;
        bpa.A04 = 1593835520;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((HTF) c53gA002).A0A = bpa;
        c53gA002.A0M = true;
        AbstractC22358AkJ.A19(c53eA062, c53gA002, C53U.A01(0.0f, 0.0f, C2H6.A00(c41731sB, j3), C2H6.A00(c41731sB, j3)));
        c53eA062.A2T("ready_made_content");
        arrayListA0t2.add(AbstractC165617oR.A0E(c53eA062));
        String strA0t2 = c23741BJy.A0t(1615269514);
        if (strA0t2 == null) {
            strA0t2 = "";
        }
        if (!AbstractC165627oS.A1Y(c2jgA0T)) {
            C29T c29t = C29T.A0B;
            arrayListA0t2.add(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61692qy.A01(AbstractC22362AkN.A0P(C61682qx.A00(C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num3, c2gd, 1), num2, 1, jA04), num4, 1, jA04), num, 0, this.A01), 8.0d, 0), num, C28u.SPACE_BETWEEN, 1), null, EnumC49722Gy.A04, C29V.A0G, null, c29t, this.A04, null, strA0t2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        }
        C26T c26t = new C26T(null, null, null, null, null, arrayListA0t2, false);
        c29xA0R.A01(c26t.A0J(), c41681s6);
        arrayListA0t.add(c26t);
        if (AbstractC165627oS.A1Y(c2jgA0T)) {
            arrayListA0t.add(new C38508IOb(EnumC39955Ixc.A02, C43463Kfs.A00));
        }
        C26T c26t2 = new C26T(null, null, null, null, null, arrayListA0t, false);
        c29xA0W.A01(c26t2.A0J(), c41681s6);
        return c26t2;
    }
}
