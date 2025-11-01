package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.UserKey;
import java.util.Stack;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24845BmM extends C1H4 {
    public float A00;
    public int A01;
    public long A02;
    public FbUserSession A03;
    public CRT A04;
    public MsgrQuicksnapViewerFragment A05;
    public C23934BRl A06;
    public C27844D9j A07;
    public C26989Cmr A08;
    public C26990Cms A09;
    public MigColorScheme A0A;
    public Function0 A0B;
    public Function2 A0C;
    public Function2 A0D;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.1GB, X.Biu] */
    /* JADX WARN: Type inference failed for: r13v2, types: [X.1GB] */
    /* JADX WARN: Type inference failed for: r13v4, types: [X.1GB, X.BmS] */
    /* JADX WARN: Type inference failed for: r22v0, types: [X.2H4] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws NumberFormatException {
        ?? c24631Biu;
        C24750yX.A0G(c479229a, 0);
        float f = this.A00;
        int i = 0;
        float[] fArr = {-f, f};
        C78543ks c78543ks = (C78543ks) C272118f.A01(82004);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29439Dse.A00);
        Object objA00 = C2J4.A00(c479229a, C29672DwR.A00(c2jgA00, 31), new Object[0]);
        C2JI.A00(c479229a, new C22490AmU(48, this, objA00), new Object[]{objA00});
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, false, 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2J4.A00(c479229a, C29437Dsc.A00, new Object[0]);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29438Dsd.A00);
        C23934BRl c23934BRl = this.A06;
        String str = c23934BRl.A04;
        AbstractC22352AkD.A1P(c2jgA002.A00());
        Stack stack = new Stack();
        for (BSi bSi : c23934BRl.A06) {
            if (i == C18N.A08(AbstractC93734aB.A0o(this.A03, 0), 72624465297016453L)) {
                break;
            }
            MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = this.A05;
            String str2 = bSi.A03;
            C24750yX.A0G(str2, 0);
            if (!((C23083Awo) msgrQuicksnapViewerFragment.A0P.getValue()).A0A.contains(str2)) {
                i++;
                stack.push(C18N.A17(Float.valueOf(bSi.A02 == CJ2.A02 ? fArr[0] : fArr[1]), bSi));
            }
        }
        if (stack.size() < 2) {
            stack.push(C18N.A17(Float.valueOf(c23934BRl.A02 == CJ2.A02 ? fArr[0] : fArr[1]), null));
        } else {
            c2h4A0V.A00(new C24936Bnp(C61692qy.A01(AbstractC22361AkM.A0L(null, 1), C0RG.A00, c28u, 1), EnumC45781zm.A04, this.A0A, Float.valueOf(80.0f)));
        }
        long j = this.A02;
        C29X c29xA0N = AbstractC165637oT.A0N(AbstractC22361AkM.A0Q(num, 0, j), AbstractC165607oQ.A0s(C0RG.A00, 0, j), num, false, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        ?? A0V = AbstractC165627oS.A0V(c41681s62);
        Object obj = null;
        while (!stack.isEmpty()) {
            C03R c03r = (C03R) stack.pop();
            obj = c03r.second;
            float fA00 = C18N.A00(c03r.first);
            if (obj != null) {
                BSi bSi2 = (BSi) obj;
                String strA0Z = AbstractC10760Rg.A0Z("msgr_quicksnap_card_", bSi2.A03);
                long j2 = Long.parseLong(str);
                boolean zIsEmpty = stack.isEmpty();
                CRT crt = this.A04;
                int i2 = this.A01;
                C26989Cmr c26989Cmr = this.A08;
                MigColorScheme migColorScheme = this.A0A;
                C27844D9j c27844D9j = this.A07;
                C29707Dx0 c29707Dx0 = new C29707Dx0(3, c2jgA002, this);
                C22690Apq c22690ApqA01 = C22690Apq.A01(this, 19);
                long jA04 = AbstractC165617oR.A04();
                C24750yX.A0G(str, 2);
                AbstractC165617oR.A1V(crt, 9, c26989Cmr);
                AbstractC22357AkI.A1Q(migColorScheme, 12, c27844D9j);
                c24631Biu = new C24851BmS();
                c24631Biu.A05 = j2;
                c24631Biu.A0B = str;
                c24631Biu.A06 = bSi2;
                c24631Biu.A00 = fA00;
                c24631Biu.A02 = j;
                c24631Biu.A04 = jA04;
                c24631Biu.A03 = jA04;
                c24631Biu.A0E = zIsEmpty;
                c24631Biu.A07 = crt;
                c24631Biu.A01 = i2;
                c24631Biu.A09 = c26989Cmr;
                c24631Biu.A0A = migColorScheme;
                c24631Biu.A08 = c27844D9j;
                c24631Biu.A0C = c29707Dx0;
                c24631Biu.A0D = c22690ApqA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC138016dJ.A01(c24631Biu, strA0Z);
            } else {
                MigColorScheme migColorScheme2 = this.A0A;
                FbUserSession fbUserSession = this.A03;
                C29672DwR c29672DwRA00 = C29672DwR.A00(this, 30);
                C18O.A1L(fbUserSession, 1, migColorScheme2);
                c24631Biu = new C24631Biu();
                c24631Biu.A02 = fbUserSession;
                c24631Biu.A03 = c23934BRl;
                c24631Biu.A04 = migColorScheme2;
                c24631Biu.A01 = j;
                c24631Biu.A00 = fA00;
                c24631Biu.A05 = c29672DwRA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            A0V.A00(c24631Biu);
        }
        AbstractC22354AkF.A1J(c41681s62, A0V, c2h4A0V, c29xA0N);
        C29X c29xA0N2 = AbstractC22361AkM.A0N(AbstractC22362AkN.A0J(null, 8.0d, 0), c2h4A0V, num, C01882._name_removed__res_0x7f190002, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (obj == null || AbstractC165627oS.A1Y(c2jgA00)) {
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H5.A0H(c41681s63, null, AbstractC22361AkM.A0N(null, new C479229a(c41681s63), num, C01882._name_removed__res_0x7f190020, 0), null, null, null, null, null, false);
        } else {
            UserKey userKeyA0a = C18N.A0a(str);
            FbUserSession fbUserSession2 = this.A03;
            MigColorScheme migColorScheme3 = this.A0A;
            C53292Zf c53292Zf = AbstractC53282Ze.A04;
            C24750yX.A0D(c53292Zf);
            EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
            c2h4A0V2.A00(new C64792wc(fbUserSession2, null, c53292Zf, null, enumC53342Zk, enumC53342Zk, EnumC53392Zp.A04, migColorScheme3, userKeyA0a, null, 0));
            String str3 = c23934BRl.A03;
            C29T c29t = C29T.A03;
            C29V c29v = C29V.A09;
            long jA0F = AbstractC165627oS.A0F();
            Integer num2 = C0RG.A09;
            C29X c29xA00 = C61682qx.A00(null, num2, 0, jA0F);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
            EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
            c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, num2, 0, jA0F), null, enumC49722Gy, c29v, null, C29T.A02, migColorScheme3, null, AbstractC165617oR.A0u(AbstractC22352AkD.A0M(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, null, enumC49722Gy, c29v, null, c29t, migColorScheme3, null, str3, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c2h4A0V2), c78543ks.A0U(C0RG.A0a, ((BSi) obj).A00), 2132031337), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        }
        AbstractC22355AkG.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA0N2);
        return C2H5.A07(c41681s6, c2h4A0V, c29xA0d);
    }
}
