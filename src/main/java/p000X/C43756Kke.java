package p000X;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.stickers.model.Sticker;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kke */
/* loaded from: classes8.dex */
public final class C43756Kke extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2572$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43756Kke(C479229a c479229a, JZ0 jz0, IRL irl, int i, int i2) {
        super(0);
        this.f2572$t = i2;
        this.A03 = irl;
        switch (i2) {
            case 4:
            case 5:
            case 6:
                this.A02 = c479229a;
                this.A00 = i;
                this.A01 = jz0;
                break;
            default:
                this.A01 = c479229a;
                this.A00 = i;
                this.A02 = jz0;
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
        int dimensionPixelSize;
        int iA07;
        int dimensionPixelSize2;
        String str;
        C479229a c479229a;
        int i;
        Object obj;
        switch (this.f2572$t) {
            case 0:
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = (MessagingConnectionBlackoutLogger) this.A03;
                QuickPerformanceLogger quickPerformanceLoggerA02 = MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger);
                int i2 = this.A00;
                C56902gk.A01((C1GO) C273418w.A0D(messagingConnectionBlackoutLogger.A05), MessagingConnectionBlackoutLogger.A00(messagingConnectionBlackoutLogger), quickPerformanceLoggerA02, 729356106, i2);
                QuickPerformanceLogger quickPerformanceLoggerA022 = MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger);
                C1W0 c1w0 = (C1W0) this.A02;
                quickPerformanceLoggerA022.markerAnnotate(729356106, i2, "message_send_attempt_count", c1w0.A02);
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).markerAnnotate(729356106, i2, "open_push_notification_count", c1w0.A04);
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).markerAnnotate(729356106, i2, "secure_push_notification_count", c1w0.A05);
                if (messagingConnectionBlackoutLogger.A0M) {
                    MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).markerAnnotate(729356106, i2, "network_prop_at_marker_end", MessagingConnectionBlackoutLogger.A04(messagingConnectionBlackoutLogger.A04.A04));
                }
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).markerEnd(729356106, i2, (short) 2);
                break;
            case 1:
                ((C34820Gfu) this.A02).DDQ();
                GKG.A01((C31737Erc) this.A01, (GKG) this.A03, this.A00);
                break;
            case 2:
                C27859DAp c27859DAp = (C27859DAp) this.A03;
                C1E6.A0E(new C28523DcD(this.A00, 0, c27859DAp, this.A02, this.A01), c27859DAp.A07().A00(c27859DAp.A0G.A01), C27859DAp.A01(c27859DAp));
                break;
            case 3:
                C41681s6 c41681s6 = ((C479229a) this.A02).A06;
                C24856BmX c24856BmX = (C24856BmX) this.A03;
                int i3 = c24856BmX.A00;
                List list = (List) this.A01;
                COR cor = c24856BmX.A07;
                int i4 = this.A00;
                if (list != null && !list.isEmpty()) {
                    C272118f.A01(98495);
                    int iA00 = C85V.A00(null, ((Sticker) list.get(0)).A0D);
                    iA07 = AbstractC36435HSq.A07(list.size() / i3);
                    dimensionPixelSize = AbstractC36437HSs.A09(c41681s6.A0C, iA00);
                } else {
                    if (cor != null && cor.ordinal() == 4) {
                        dimensionPixelSize2 = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19009c);
                        return Integer.valueOf(dimensionPixelSize2);
                    }
                    dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19009c);
                    iA07 = AbstractC36435HSq.A07(i4 / i3);
                }
                dimensionPixelSize2 = dimensionPixelSize * iA07;
                return Integer.valueOf(dimensionPixelSize2);
            case 4:
            case 6:
            default:
                c479229a = (C479229a) this.A02;
                i = this.A00;
                obj = this.A01;
                JZ0 jz0 = (JZ0) obj;
                int i5 = jz0.A00;
                int i6 = jz0.A02;
                int i7 = jz0.A01;
                int iA05 = AbstractC165637oT.A05(c479229a, i6);
                GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
                gradientDrawableA0c.setColor(i);
                gradientDrawableA0c.setStroke(iA05, i5);
                gradientDrawableA0c.setCornerRadius(AbstractC165637oT.A05(c479229a, i7));
                return gradientDrawableA0c;
            case 5:
                return AnonymousClass016.A01(new C43756Kke((C479229a) this.A02, (JZ0) this.A01, (IRL) this.A03, this.A00, 4));
            case 7:
                c479229a = (C479229a) this.A01;
                i = this.A00;
                obj = this.A02;
                JZ0 jz02 = (JZ0) obj;
                int i52 = jz02.A00;
                int i62 = jz02.A02;
                int i72 = jz02.A01;
                int iA052 = AbstractC165637oT.A05(c479229a, i62);
                GradientDrawable gradientDrawableA0c2 = AbstractC36435HSq.A0c();
                gradientDrawableA0c2.setColor(i);
                gradientDrawableA0c2.setStroke(iA052, i52);
                gradientDrawableA0c2.setCornerRadius(AbstractC165637oT.A05(c479229a, i72));
                return gradientDrawableA0c2;
            case 8:
                C141626jv c141626jvA00 = AbstractC41826JoJ.A00(C0RG.A1G);
                C38533IPa c38533IPa = (C38533IPa) this.A03;
                c141626jvA00.A05(c38533IPa.A00);
                AbstractC41144Jct.A00((C2H4) this.A02, c141626jvA00);
                AbstractC41143Jcs.A00(c141626jvA00, this.A00);
                String str2 = ((JZK) this.A01).A03;
                c141626jvA00.A06("url", str2);
                c141626jvA00.A03();
                c38533IPa.A03.invoke(str2);
                break;
            case 9:
                C2H4 c2h4 = (C2H4) this.A02;
                C29Y c29y = C29X.A02;
                int i8 = this.A00;
                long jDoubleToRawLongBits = Double.doubleToRawLongBits((i8 == 0 || ((C38533IPa) this.A03).A01.A00) ? 16.0d : 8.0d);
                C38533IPa c38533IPa2 = (C38533IPa) this.A03;
                List list2 = c38533IPa2.A02;
                C24750yX.A0G(list2, 0);
                C29X c29xA0K = AbstractC165637oT.A0K(C61682qx.A00(null, C0RG.A06, 0, AbstractC42038JuL.A06(c2h4, EnumC40030Iyu.A1Q)), AbstractC22353AkE.A0l(0, jDoubleToRawLongBits), 0, Double.doubleToRawLongBits((i8 == AnonymousClass001.A05(list2) || c38533IPa2.A01.A00) ? 16.0d : 8.0d));
                long jA0B = AbstractC165627oS.A0B();
                Integer num = C0RG.A04;
                C29X c29xA00 = C61682qx.A00(c29xA0K, num, 1, jA0B);
                JZK jzk = (JZK) this.A01;
                C41681s6 c41681s62 = c2h4.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                C29X c29xA0O = AbstractC165637oT.A0O(null, num, 4.0d, 1);
                Integer num2 = C0RG.A01;
                C29X c29xA002 = C61672qw.A00(c29xA0O, num2, 1.0f, 1);
                Integer num3 = C0RG.A0C;
                C29X c29xA003 = C61672qw.A00(c29xA002, num3, 1.0f, 1);
                C41681s6 c41681s63 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                C41766JnB c41766JnB = c38533IPa2.A01;
                String strA0t = c41766JnB.A02 ? AbstractC22356AkH.A0t(c2h4A0V2, Integer.valueOf(i8 + 1), jzk.A02, 2132026717) : jzk.A02;
                boolean z = c41766JnB.A00;
                EnumC40028Iys enumC40028Iys = z ? EnumC40028Iys.A0r : EnumC40028Iys.A0W;
                EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
                EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
                C39687ItF c39687ItF = C39687ItF.A00;
                c2h4A0V2.A00(new IQY(null, null, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, strA0t, null, null, null, 1, 0, false));
                C28u c28u = C28u.CENTER;
                C29X c29xA0O2 = AbstractC165637oT.A0O(null, num, AbstractC42038JuL.A02(c2h4A0V2, EnumC40030Iyu.A1R), 1);
                C41681s6 c41681s64 = c2h4A0V2.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
                if (c41766JnB.A04 && (str = jzk.A00) != null && str.length() != 0) {
                    C29X c29xA004 = c29y.A00(AbstractC36439HSu.A0U(null, C0RG.A05, new HU7(11)));
                    C41681s6 c41681s65 = c2h4A0V3.A00;
                    C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
                    InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(str, null);
                    long jA06 = AbstractC165617oR.A06();
                    AbstractC165627oS.A1H(new C38594IRl(null, null, null, ImageView.ScaleType.CENTER_CROP, new C42431K7h(i8, 1, c2h4A0V3, c38533IPa2), null, interfaceC162197iLA02, null, C61682qx.A00(C61682qx.A00(null, C0RG.A00, 0, jA06), num3, 0, jA06), "subtitleIcon", 0, false, true), c41681s65, c2h4A0V4, c2h4A0V3, c29xA004);
                }
                String str3 = jzk.A03;
                String host = Uri.parse(str3).getHost();
                if (host == null) {
                    host = str3;
                }
                AbstractC165627oS.A1I(AbstractC165607oQ.A0c(new IQY(null, null, enumC65342xb, null, EnumC40033Iyx.A2w, z ? EnumC40028Iys.A0q : EnumC40028Iys.A0g, c39687ItF, host, null, null, null, 1, 0, false), c41681s64, c2h4A0V3, c29xA0O2), c41681s63, c2h4A0V2, c2h4A0V, c29xA003);
                if (c41766JnB.A01) {
                    EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0m;
                    String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026715);
                    Integer numA0B = AbstractC42038JuL.A0B(c2h4A0V, EnumC40033Iyx.A2O, null);
                    C29X c29xA0Q = AbstractC165647oU.A0Q(null, num2, num3, 0.0f, 1);
                    long jA062 = AbstractC165617oR.A06();
                    Integer num4 = C0RG.A00;
                    c2h4A0V.A00(new IQN(AbstractC22362AkN.A0b(AbstractC165637oT.A0N(C61682qx.A00(c29xA0Q, num4, 0, jA062), AbstractC165607oQ.A0s(num3, 0, jA062), num4, c28u, 1), EnumC49692Gu.A04, C0RG.A0j, 0), enumC40032Iyw, null, null, numA0B, strA08, null, 12, true));
                }
                return C2H5.A0Y(c41681s62, c2h4A0V, c29xA00);
            case 10:
                return AbstractC10760Rg.A0x("Expected ", ((C43263Kbs) this.A03).A00, " but got ", AbstractC22356AkH.A0u((CharSequence) this.A02, this.A00, ((C0CN) this.A01).element));
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43756Kke(int i, int i2, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f2572$t = i2;
        this.A01 = obj;
        this.A03 = obj2;
        this.A00 = i;
        this.A02 = obj3;
    }
}
