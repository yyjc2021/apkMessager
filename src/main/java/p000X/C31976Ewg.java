package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.List;

/* renamed from: X.Ewg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31976Ewg extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public C45761zk A02;
    public InterfaceC163557ke A03;
    public C30461EOj A04;
    public C34211GCr A05;
    public C27543Cx4 A06;
    public C27289Cs3 A07;
    public MigColorScheme A08;
    public EnumC681038m A09;
    public Integer A0A;
    public Integer A0B;

    public static final void A05(C31976Ewg c31976Ewg) {
        String strA0i = C18P.A0i();
        C34211GCr c34211GCr = c31976Ewg.A05;
        c34211GCr.A01(strA0i);
        c31976Ewg.A04.A00(c34211GCr, c31976Ewg.A09, strA0i, c31976Ewg.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        ?? c25234Bsl;
        Integer num;
        int i;
        String strA08;
        int i2 = 0;
        C24750yX.A0G(c479229a, 0);
        C30461EOj c30461EOj = this.A04;
        long j = this.A00;
        Long l = c30461EOj.A02;
        LiveData liveDataAsLiveData = (l == null || j != l.longValue()) ? null : FlowLiveDataConversions.asLiveData(new C22479AmJ(c30461EOj.A05, 18), C0AR.A00, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        C1GB c1gb = null;
        boolean z = false;
        boolean z2 = false;
        if (liveDataAsLiveData == null) {
            return null;
        }
        AbstractC32576FQa abstractC32576FQa = (AbstractC32576FQa) AbstractC41083Jbs.A00(liveDataAsLiveData, c479229a);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        AbstractC22359AkK.A1L(c2h4A00, this.A03, C58G.A05(c41681s62));
        if (!(abstractC32576FQa instanceof F3X)) {
            if (abstractC32576FQa instanceof F3W) {
                C31757Es4 c31757Es4 = ((F3W) abstractC32576FQa).A00;
                C27543Cx4 c27543Cx4 = this.A06;
                C27289Cs3 c27289Cs3 = this.A07;
                EnumC32497FMp enumC32497FMp = c31757Es4.A00;
                String str = c31757Es4.A04;
                String str2 = c31757Es4.A08;
                List list = c31757Es4.A0F;
                String str3 = c31757Es4.A07;
                String str4 = c31757Es4.A06;
                boolean z3 = c31757Es4.A0G;
                String str5 = c31757Es4.A0A;
                String str6 = c31757Es4.A0B;
                String str7 = c31757Es4.A09;
                List list2 = c31757Es4.A0E;
                List list3 = c31757Es4.A0D;
                String str8 = c31757Es4.A05;
                EnumC681038m enumC681038m = c31757Es4.A03;
                String str9 = c31757Es4.A0C;
                boolean z4 = c31757Es4.A0H;
                C24750yX.A0G(enumC32497FMp, 0);
                AbstractC22363AkO.A1U(str, str2, list, str3);
                C24750yX.A0G(str4, 5);
                C31757Es4 c31757Es42 = new C31757Es4(enumC32497FMp, c27543Cx4, c27289Cs3, enumC681038m, str, str2, str3, str4, str5, str6, str7, str8, str9, list, list2, list3, z3, z4);
                if (c31757Es4.A00 == EnumC32497FMp.SNIPPET_ERROR) {
                    String strA082 = AbstractC480029j.A08(c2h4A00, 2132018322);
                    EnumC32497FMp enumC32497FMp2 = c31757Es42.A00;
                    String str10 = c31757Es42.A04;
                    List list4 = c31757Es42.A0F;
                    String str11 = c31757Es42.A07;
                    String str12 = c31757Es42.A06;
                    C27543Cx4 c27543Cx42 = c31757Es42.A01;
                    C27289Cs3 c27289Cs32 = c31757Es42.A02;
                    boolean z5 = c31757Es42.A0G;
                    String str13 = c31757Es42.A0A;
                    String str14 = c31757Es42.A0B;
                    String str15 = c31757Es42.A09;
                    List list5 = c31757Es42.A0E;
                    List list6 = c31757Es42.A0D;
                    String str16 = c31757Es42.A05;
                    EnumC681038m enumC681038m2 = c31757Es42.A03;
                    String str17 = c31757Es42.A0C;
                    boolean z6 = c31757Es42.A0H;
                    C24750yX.A0G(enumC32497FMp2, 0);
                    AbstractC93764aE.A0k(1, str10, list4, str11);
                    C24750yX.A0G(str12, 5);
                    c31757Es42 = new C31757Es4(enumC32497FMp2, c27543Cx42, c27289Cs32, enumC681038m2, str10, strA082, str11, str12, str13, str14, str15, str16, str17, list4, list5, list6, z5, z6);
                }
                c25234Bsl = new C25234Bsl(this.A01, this.A02, c31757Es42, this.A08, this.A0B);
            }
            return AbstractC165617oR.A0H(c1gb, c41681s6, c2h4A00);
        }
        c25234Bsl = null;
        if (!AnonymousClass001.A1S(this.A04.A03) && (num = this.A0A) != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(-4.0d);
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(10.0d);
                long jA0B = AbstractC165627oS.A0B();
                int iOrdinal = this.A09.ordinal();
                if (iOrdinal == 1) {
                    i = 2132018321;
                } else if (iOrdinal != 2) {
                    strA08 = "";
                    C29Y c29y = C29X.A02;
                    C29X c29xA0Y = AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(68.0d)), AbstractC165607oQ.A0s(C0RG.A0A, 0, jDoubleToRawLongBits), 0, jDoubleToRawLongBits2);
                    C190528y9 c190528y9 = new C190528y9(this, 44);
                    Integer num2 = C0RG.A00;
                    C29X c29xA0Y2 = AbstractC165627oS.A0Y(c29xA0Y, num2, c190528y9);
                    C190528y9 c190528y92 = new C190528y9(this, 45);
                    Integer num3 = C0RG.A1G;
                    C29X c29xA00 = C80U.A00(C61692qy.A01(C61672qw.A00(C61692qy.A01(c29xA0Y2, num3, c190528y92, 2), C0RG.A01, 1.0f, 1), num2, C28u.FLEX_START, 1), num3, jA0B);
                    C2H4 c2h4A002 = C1GB.A00(c41681s62);
                    C49312Fh c49312FhA05 = C49302Fg.A05(c2h4A002.A00, 0);
                    c49312FhA05.A2T(ImageView.ScaleType.FIT_XY);
                    c49312FhA05.A0a(16.0f);
                    c49312FhA05.A0t(2.0f);
                    c49312FhA05.A0p(16.0f);
                    EnumC34131dQ enumC34131dQ = EnumC34131dQ.A6d;
                    MigColorScheme migColorScheme = this.A08;
                    c49312FhA05.A2S(c45761zkA0O.A0A(enumC34131dQ, migColorScheme.AWt()));
                    c2h4A002.A00(c49312FhA05.A2N());
                    C29T c29t = C29T.A04;
                    c2h4A002.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0N(null, 0.0d, 0), null, EnumC49722Gy.A04, EnumC45781zm.A02, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                    c25234Bsl = C2H5.A0W(c41681s62, c2h4A002, c29xA00);
                } else {
                    i = 2132018323;
                }
                strA08 = AbstractC480029j.A08(c2h4A00, i);
                C29Y c29y2 = C29X.A02;
                C29X c29xA0Y3 = AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(68.0d)), AbstractC165607oQ.A0s(C0RG.A0A, 0, jDoubleToRawLongBits), 0, jDoubleToRawLongBits2);
                C190528y9 c190528y93 = new C190528y9(this, 44);
                Integer num22 = C0RG.A00;
                C29X c29xA0Y22 = AbstractC165627oS.A0Y(c29xA0Y3, num22, c190528y93);
                C190528y9 c190528y922 = new C190528y9(this, 45);
                Integer num32 = C0RG.A1G;
                C29X c29xA002 = C80U.A00(C61692qy.A01(C61672qw.A00(C61692qy.A01(c29xA0Y22, num32, c190528y922, 2), C0RG.A01, 1.0f, 1), num22, C28u.FLEX_START, 1), num32, jA0B);
                C2H4 c2h4A0022 = C1GB.A00(c41681s62);
                C49312Fh c49312FhA052 = C49302Fg.A05(c2h4A0022.A00, 0);
                c49312FhA052.A2T(ImageView.ScaleType.FIT_XY);
                c49312FhA052.A0a(16.0f);
                c49312FhA052.A0t(2.0f);
                c49312FhA052.A0p(16.0f);
                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A6d;
                MigColorScheme migColorScheme2 = this.A08;
                c49312FhA052.A2S(c45761zkA0O.A0A(enumC34131dQ2, migColorScheme2.AWt()));
                c2h4A0022.A00(c49312FhA052.A2N());
                C29T c29t2 = C29T.A04;
                c2h4A0022.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0N(null, 0.0d, 0), null, EnumC49722Gy.A04, EnumC45781zm.A02, null, c29t2, migColorScheme2, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                c25234Bsl = C2H5.A0W(c41681s62, c2h4A0022, c29xA002);
            } else if (iIntValue == 2) {
                C22795Arn c22795Arn = new C22795Arn(null, null, null, "", AbstractC480029j.A08(c2h4A00, 2132018324), "", null, null, C36241HKr.A00, E1L.A00, 0, 0);
                C29Y c29y3 = C29X.A02;
                C29X c29xA003 = C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(68.0d));
                C2H4 c2h4A003 = C1GB.A00(c41681s62);
                FbUserSession fbUserSession = this.A01;
                MigColorScheme migColorScheme3 = this.A08;
                c2h4A003.A00(new Bs7(fbUserSession, z2 ? 1 : 0, z ? 1 : 0, c22795Arn, AbstractC33312FnS.A00(C29T.A03, migColorScheme3.B7P(), true, true), migColorScheme3, new C190528y9(this, 42), new C190528y9(this, 43), migColorScheme3.BCk(), i2, migColorScheme3.BCk(), 28, 6784));
                c25234Bsl = C2H5.A0Y(c41681s62, c2h4A003, c29xA003);
            }
        }
        c1gb = c25234Bsl;
        return AbstractC165617oR.A0H(c1gb, c41681s6, c2h4A00);
    }
}
