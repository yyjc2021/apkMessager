package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ISR extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JOC A00;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public ISR() {
        super("PaymentInvoiceBannerListComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A07(c45111yW);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws NumberFormatException {
        IIT iit;
        String str;
        C40349JAs c40349JAs;
        C1GB c1gb;
        HashSet hashSetA0x;
        String strA0r;
        String strA0r2;
        String strA0r3;
        String strA0r4;
        String strA0r5;
        String strA0r6;
        ImmutableList immutableListA1K;
        String strA0r7;
        String str2;
        J82 j82;
        ImmutableList immutableListA1K2;
        ImmutableList immutableList = this.A01;
        JOC joc = this.A00;
        boolean z = this.A02;
        boolean z2 = this.A03;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C58462jc c58462jcA0S = ECF.A0S(it);
            String strA0v = c58462jcA0S.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentInvoiceBannerStyle", 1017376478);
            if ("BMS_BANNER".equals(strA0v)) {
                IUI iui = new IUI();
                IIT iit2 = new IIT(iui, c41681s6, 0, 0);
                iit2.A03 = new String[]{"paymentInvoiceBanner", "paymentInvoiceBannerListener"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(2);
                iit2.A02 = bitSetA1D;
                iit2.A01 = iui;
                iit2.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                iui.A00 = c58462jcA0S;
                bitSetA1D.set(0);
                iui.A01 = joc;
                bitSetA1D.set(1);
                iit = iit2;
            } else {
                if ("WITH_PROGRESS_BAR".equals(strA0v)) {
                    float f = 0.0f;
                    String strAVe = null;
                    try {
                        hashSetA0x = AnonymousClass001.A0x();
                        strA0r = "";
                        strA0r2 = "";
                        strA0r3 = "";
                        strA0r4 = "";
                        strA0r5 = "";
                        strA0r6 = "";
                        immutableListA1K = c58462jcA0S.A1K(747380345, 781360072);
                    } catch (NullPointerException e) {
                        e = e;
                        str = "Parse payment invoice banner extra data failed NPE";
                        C18960nH.A0I("PaymentInvoiceBanner", str, e);
                        c40349JAs = null;
                        IUN iun = new IUN();
                        IIS iis = new IIS(iun, c41681s6, 0, 0);
                        String[] strArr = {"fbUserSession", "paymentInvoiceBanner", "paymentInvoiceBannerListener", "progressBarExtraDataPayload", "withBorderSeparator", "withCloseButton"};
                        iis.A03 = strArr;
                        BitSet bitSetA1D2 = AbstractC93734aB.A1D(6);
                        iis.A02 = bitSetA1D2;
                        iis.A01 = iun;
                        iis.A00 = c41681s6;
                        bitSetA1D2.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bitSetA1D2.set(0);
                        iun.A00 = c58462jcA0S;
                        bitSetA1D2.set(1);
                        iun.A02 = c40349JAs;
                        bitSetA1D2.set(3);
                        iun.A01 = joc;
                        bitSetA1D2.set(2);
                        iun.A03 = z;
                        bitSetA1D2.set(4);
                        iun.A04 = z2;
                        AbstractC93744aC.A1G(iis, bitSetA1D2, strArr, 5, 6);
                        c1gb = iis.A01;
                        c26uA01.A2P(c1gb);
                    } catch (NumberFormatException e2) {
                        e = e2;
                        str = "Parse payment invoice banner extra data failed";
                        C18960nH.A0I("PaymentInvoiceBanner", str, e);
                        c40349JAs = null;
                        IUN iun2 = new IUN();
                        IIS iis2 = new IIS(iun2, c41681s6, 0, 0);
                        String[] strArr2 = {"fbUserSession", "paymentInvoiceBanner", "paymentInvoiceBannerListener", "progressBarExtraDataPayload", "withBorderSeparator", "withCloseButton"};
                        iis2.A03 = strArr2;
                        BitSet bitSetA1D22 = AbstractC93734aB.A1D(6);
                        iis2.A02 = bitSetA1D22;
                        iis2.A01 = iun2;
                        iis2.A00 = c41681s6;
                        bitSetA1D22.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bitSetA1D22.set(0);
                        iun2.A00 = c58462jcA0S;
                        bitSetA1D22.set(1);
                        iun2.A02 = c40349JAs;
                        bitSetA1D22.set(3);
                        iun2.A01 = joc;
                        bitSetA1D22.set(2);
                        iun2.A03 = z;
                        bitSetA1D22.set(4);
                        iun2.A04 = z2;
                        AbstractC93744aC.A1G(iis2, bitSetA1D22, strArr2, 5, 6);
                        c1gb = iis2.A01;
                        c26uA01.A2P(c1gb);
                    }
                    if (immutableListA1K.isEmpty()) {
                        c40349JAs = null;
                    } else {
                        C4GG it2 = immutableListA1K.iterator();
                        while (it2.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                            String strA0t = ht4A0V.A0t(106079);
                            Preconditions.checkNotNull(strA0t);
                            switch (strA0t.hashCode()) {
                                case -2099172241:
                                    if (!strA0t.equals("progress_lowerbound")) {
                                        break;
                                    } else {
                                        strA0r2 = ht4A0V.A0r();
                                        C2N6.A07(strA0r2, "progressLowerBound");
                                        break;
                                    }
                                case -1838429974:
                                    if (!strA0t.equals("progress_description")) {
                                        break;
                                    } else {
                                        strA0r = ht4A0V.A0r();
                                        C2N6.A07(strA0r, "progressDescription");
                                        break;
                                    }
                                case -1794258272:
                                    if (!strA0t.equals("progress_thumb_image")) {
                                        break;
                                    } else {
                                        strA0r5 = ht4A0V.A0r();
                                        C2N6.A07(strA0r5, "progressThumbImage");
                                        break;
                                    }
                                case -1569243439:
                                    if (strA0t.equals("progress_color") && (strA0r7 = ht4A0V.A0r()) != null) {
                                        strAVe = GraphQLStringDefUtil.A00().AVe("GraphQLP2PBubbleTextColor", strA0r7);
                                        C2N6.A07(strAVe, "progressColor");
                                        hashSetA0x = AbstractC22362AkN.A13("progressColor", hashSetA0x);
                                        break;
                                    } else {
                                        break;
                                    }
                                    break;
                                case -1001078227:
                                    if (!strA0t.equals("progress")) {
                                        break;
                                    } else {
                                        f = Float.parseFloat(ht4A0V.A0r());
                                        break;
                                    }
                                case -695051410:
                                    if (!strA0t.equals("progress_upperbound")) {
                                        break;
                                    } else {
                                        strA0r6 = ht4A0V.A0r();
                                        C2N6.A07(strA0r6, "progressUpperBound");
                                        break;
                                    }
                                case -270945081:
                                    if (!strA0t.equals("progress_right_description")) {
                                        break;
                                    } else {
                                        strA0r3 = ht4A0V.A0r();
                                        C2N6.A07(strA0r3, "progressRightDescription");
                                        break;
                                    }
                                case 370788878:
                                    if (!strA0t.equals("progress_subdescription")) {
                                        break;
                                    } else {
                                        strA0r4 = ht4A0V.A0r();
                                        C2N6.A07(strA0r4, "progressSubdescription");
                                        break;
                                    }
                            }
                        }
                        c40349JAs = new C40349JAs();
                        c40349JAs.A00 = f;
                        c40349JAs.A01 = strAVe;
                        C2N6.A07(strA0r, "progressDescription");
                        c40349JAs.A02 = strA0r;
                        C2N6.A07(strA0r2, "progressLowerBound");
                        c40349JAs.A03 = strA0r2;
                        C2N6.A07(strA0r3, "progressRightDescription");
                        c40349JAs.A04 = strA0r3;
                        C2N6.A07(strA0r4, "progressSubdescription");
                        c40349JAs.A05 = strA0r4;
                        C2N6.A07(strA0r5, "progressThumbImage");
                        c40349JAs.A06 = strA0r5;
                        C2N6.A07(strA0r6, "progressUpperBound");
                        c40349JAs.A07 = strA0r6;
                        c40349JAs.A08 = Collections.unmodifiableSet(hashSetA0x);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    IUN iun22 = new IUN();
                    IIS iis22 = new IIS(iun22, c41681s6, 0, 0);
                    String[] strArr22 = {"fbUserSession", "paymentInvoiceBanner", "paymentInvoiceBannerListener", "progressBarExtraDataPayload", "withBorderSeparator", "withCloseButton"};
                    iis22.A03 = strArr22;
                    BitSet bitSetA1D222 = AbstractC93734aB.A1D(6);
                    iis22.A02 = bitSetA1D222;
                    iis22.A01 = iun22;
                    iis22.A00 = c41681s6;
                    bitSetA1D222.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    bitSetA1D222.set(0);
                    iun22.A00 = c58462jcA0S;
                    bitSetA1D222.set(1);
                    iun22.A02 = c40349JAs;
                    bitSetA1D222.set(3);
                    iun22.A01 = joc;
                    bitSetA1D222.set(2);
                    iun22.A03 = z;
                    bitSetA1D222.set(4);
                    iun22.A04 = z2;
                    AbstractC93744aC.A1G(iis22, bitSetA1D222, strArr22, 5, 6);
                    c1gb = iis22.A01;
                } else if ("WITH_COUNTDOWN".equals(strA0v)) {
                    int i = 0;
                    try {
                        immutableListA1K2 = c58462jcA0S.A1K(747380345, 781360072);
                    } catch (NullPointerException e3) {
                        e = e3;
                        str2 = "Parse payment invoice banner extra data failed NPE";
                        C18960nH.A0I("PaymentInvoiceBanner", str2, e);
                        j82 = null;
                        IVY ivy = new IVY();
                        IIR iir = new IIR(ivy, c41681s6, 0, 0);
                        String[] strArr3 = {"countdownExtraDataPayload", "fbUserSession", "paymentInvoiceBanner", "paymentInvoiceBannerListener", "withBorderSeparator", "withCloseButton"};
                        iir.A03 = strArr3;
                        BitSet bitSetA1D3 = AbstractC93734aB.A1D(6);
                        iir.A02 = bitSetA1D3;
                        iir.A01 = ivy;
                        iir.A00 = c41681s6;
                        bitSetA1D3.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bitSetA1D3.set(1);
                        ivy.A00 = c58462jcA0S;
                        bitSetA1D3.set(2);
                        ivy.A02 = j82;
                        bitSetA1D3.set(0);
                        ivy.A01 = joc;
                        bitSetA1D3.set(3);
                        ivy.A03 = z;
                        bitSetA1D3.set(4);
                        ivy.A04 = z2;
                        AbstractC93744aC.A1G(iir, bitSetA1D3, strArr3, 5, 6);
                        c1gb = iir.A01;
                        c26uA01.A2P(c1gb);
                    } catch (NumberFormatException e4) {
                        e = e4;
                        str2 = "Parse payment invoice banner extra data failed NFE";
                        C18960nH.A0I("PaymentInvoiceBanner", str2, e);
                        j82 = null;
                        IVY ivy2 = new IVY();
                        IIR iir2 = new IIR(ivy2, c41681s6, 0, 0);
                        String[] strArr32 = {"countdownExtraDataPayload", "fbUserSession", "paymentInvoiceBanner", "paymentInvoiceBannerListener", "withBorderSeparator", "withCloseButton"};
                        iir2.A03 = strArr32;
                        BitSet bitSetA1D32 = AbstractC93734aB.A1D(6);
                        iir2.A02 = bitSetA1D32;
                        iir2.A01 = ivy2;
                        iir2.A00 = c41681s6;
                        bitSetA1D32.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bitSetA1D32.set(1);
                        ivy2.A00 = c58462jcA0S;
                        bitSetA1D32.set(2);
                        ivy2.A02 = j82;
                        bitSetA1D32.set(0);
                        ivy2.A01 = joc;
                        bitSetA1D32.set(3);
                        ivy2.A03 = z;
                        bitSetA1D32.set(4);
                        ivy2.A04 = z2;
                        AbstractC93744aC.A1G(iir2, bitSetA1D32, strArr32, 5, 6);
                        c1gb = iir2.A01;
                        c26uA01.A2P(c1gb);
                    }
                    if (immutableListA1K2.isEmpty()) {
                        j82 = null;
                    } else {
                        C4GG it3 = immutableListA1K2.iterator();
                        while (it3.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it3);
                            String strA0t2 = ht4A0V2.A0t(106079);
                            Preconditions.checkNotNull(strA0t2);
                            if (strA0t2.hashCode() == 284973195 && strA0t2.equals("countdown_to_unixtime")) {
                                i = Integer.parseInt(ht4A0V2.A0r());
                            }
                        }
                        j82 = new J82();
                        j82.A00 = i;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    IVY ivy22 = new IVY();
                    IIR iir22 = new IIR(ivy22, c41681s6, 0, 0);
                    String[] strArr322 = {"countdownExtraDataPayload", "fbUserSession", "paymentInvoiceBanner", "paymentInvoiceBannerListener", "withBorderSeparator", "withCloseButton"};
                    iir22.A03 = strArr322;
                    BitSet bitSetA1D322 = AbstractC93734aB.A1D(6);
                    iir22.A02 = bitSetA1D322;
                    iir22.A01 = ivy22;
                    iir22.A00 = c41681s6;
                    bitSetA1D322.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    bitSetA1D322.set(1);
                    ivy22.A00 = c58462jcA0S;
                    bitSetA1D322.set(2);
                    ivy22.A02 = j82;
                    bitSetA1D322.set(0);
                    ivy22.A01 = joc;
                    bitSetA1D322.set(3);
                    ivy22.A03 = z;
                    bitSetA1D322.set(4);
                    ivy22.A04 = z2;
                    AbstractC93744aC.A1G(iir22, bitSetA1D322, strArr322, 5, 6);
                    c1gb = iir22.A01;
                } else {
                    IIP iipA05 = IVN.A05(c41681s6);
                    BitSet bitSet = iipA05.A02;
                    bitSet.set(0);
                    IVN ivn = iipA05.A01;
                    AbstractC36441HSw.A0c(c58462jcA0S, joc, ivn, bitSet, z);
                    ivn.A04 = z2;
                    bitSet.set(5);
                    ivn.A03 = true;
                    bitSet.set(4);
                    iit = iipA05;
                }
                c26uA01.A2P(c1gb);
            }
            c26uA01.A2O(iit);
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A01, this.A00, Boolean.valueOf(this.A02), Boolean.valueOf(this.A03)};
    }
}
