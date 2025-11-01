package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.model.FormFieldProperty;
import com.facebook.payments.receipt.model.ReceiptComponentControllerParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Currency;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.NKq */
/* loaded from: classes9.dex */
public final class C48689NKq {
    public static final Pattern A04 = Pattern.compile("\"[^,]*\"");
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public C183928l4 A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    public static ImmutableList A00(ReceiptComponentControllerParams receiptComponentControllerParams, ImmutableList immutableList, String str) {
        NxW nxW;
        String strA0r;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            I8B i8b = (I8B) it.next();
            ImmutableList.Builder builder2 = ImmutableList.builder();
            C4GG c4ggA0T = AbstractC36440HSv.A0T(i8b, C58462jc.class, 1836377792, 826217600);
            while (c4ggA0T.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0T);
                String strA0t = ht4A0V.A0t(-1618432855);
                ImmutableList immutableListBuild = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FormFieldAttributes formFieldAttributes = new FormFieldAttributes(ML6.SERVER_SENT, ML7.A00(ht4A0V.A0t(1386692239)), ht4A0V.getBooleanValue(-79017120) ? FormFieldProperty.OPTIONAL : FormFieldProperty.REQUIRED, null, ht4A0V.A0t(-1550784391), null, null, null, ht4A0V.getIntValue(-1106363674));
                if ("type-ahead".equals(ht4A0V.A0t(50511102))) {
                    C4GG c4ggA0T2 = AbstractC36440HSv.A0T(ht4A0V, C58462jc.class, -118282810, -1453440637);
                    while (true) {
                        if (c4ggA0T2.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0T2);
                            if ("values".equals(ht4A0V2.A0t(106079)) && (strA0r = ht4A0V2.A0r()) != null) {
                                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                Matcher matcher = A04.matcher(strA0r);
                                while (matcher.find()) {
                                    builderA0x.add((Object) strA0r.substring(matcher.start() + 1, matcher.end() - 1));
                                }
                                immutableListBuild = builderA0x.build();
                            }
                        }
                    }
                }
                C46846MSq c46846MSq = new C46846MSq();
                c46846MSq.A02 = strA0t;
                c46846MSq.A00 = formFieldAttributes;
                c46846MSq.A01 = immutableListBuild;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder2.add((Object) c46846MSq);
            }
            if (i8b.A0t(-1422950858) != null) {
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nxW = new NxV();
            } else {
                nxW = null;
            }
            HT4 ht4A0J = C18N.A0J(i8b, C58462jc.class, 1960198957, 469638970);
            if (ht4A0J != null) {
                String strA0m = ht4A0J.A0m();
                SY0 sy0 = receiptComponentControllerParams.A03;
                ImmutableList immutableListBuild2 = builder2.build();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nxW = new NxW();
                nxW.A02 = strA0m;
                nxW.A00 = sy0;
                nxW.A01 = immutableListBuild2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            String strAXD = i8b.AXD();
            String strA0q = i8b.A0q();
            String strA0v = i8b.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(22), 109780401);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            MVC mvc = new MVC();
            mvc.A03 = str;
            mvc.A02 = strAXD;
            mvc.A05 = strA0q;
            mvc.A04 = strA0v;
            mvc.A01 = nxW;
            mvc.A00 = i8b;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) mvc);
        }
        return builder.build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:212:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C48689NKq c48689NKq, ReceiptComponentControllerParams receiptComponentControllerParams, ImmutableList.Builder builder, ImmutableList immutableList, String str) {
        MSo mSo;
        Resources resources;
        int i;
        MSo mSo2;
        MRA mra;
        String strA0t;
        String strA0l;
        String strA0t2;
        HT4 ht4A0J;
        AbstractC48278MyV lyR;
        LyZ lyZ;
        for (int i2 = 0; i2 < immutableList.size(); i2++) {
            if (i2 != 0) {
                builder.add(new Nxb(MJV.SINGLE_DIVIDER));
            }
            C58462jc c58462jc = (C58462jc) immutableList.get(i2);
            AbstractC48278MyV abstractC48278MyV = null;
            currencyAmountA00 = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            CurrencyAmount currencyAmountA00 = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            String strA0m = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            abstractC48278MyV = null;
            String strA0q = c58462jc.A0q();
            String strA0t3 = c58462jc.A0t(-2060497896);
            if (C18N.A0K(c58462jc, -612557761, 1675946283) != null) {
                boolean zA04 = NOr.A04(c48689NKq.A01);
                C58462jc c58462jcA0K = C18N.A0K(c58462jc, -612557761, 1675946283);
                String strA0t4 = c58462jcA0K.A0t(54983482);
                if (zA04) {
                    if (strA0t4 != null) {
                        switch (strA0t4.hashCode()) {
                            case -1449292234:
                                if (strA0t4.equals("PaymentActivityFacepileViewExtension")) {
                                    ImmutableList immutableListA1E = c58462jcA0K.A1E();
                                    ImmutableList.Builder builder2 = ImmutableList.builder();
                                    C4GG c4ggA0T = AbstractC36440HSv.A0T(c58462jcA0K, C58462jc.class, -8339209, -2094063946);
                                    while (c4ggA0T.hasNext()) {
                                        HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0T);
                                        HT4 ht4 = (HT4) ht4A0V.A0V(C58462jc.class, -1159664027);
                                        if (ht4 != null) {
                                            String strA0m2 = ht4.A0m();
                                            String strA0k = ht4A0V.A0k();
                                            String strA0v = ht4A0V.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentActivityImageEffect", -1306084975);
                                            MSn mSn = new MSn();
                                            mSn.A02 = strA0m2;
                                            mSn.A01 = strA0k;
                                            mSn.A00 = strA0v;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            builder2.add((Object) mSn);
                                        }
                                    }
                                    ImmutableList immutableListBuild = builder2.build();
                                    LyS lyS = new LyS(A00(receiptComponentControllerParams, immutableListA1E, str));
                                    lyS.A00 = immutableListBuild;
                                    lyZ = lyS;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lyR = lyZ;
                                    abstractC48278MyV = lyR;
                                    break;
                                } else {
                                    break;
                                }
                            case -897479048:
                                if (strA0t4.equals("PaymentImageBlockLayoutViewExtension")) {
                                    ImmutableList immutableListA1E2 = c58462jcA0K.A1E();
                                    HT4 ht42 = (HT4) c58462jcA0K.A0R(C58462jc.class, -1920697292);
                                    String strA0n = ht42 != null ? ht42.A0n() : null;
                                    HT4 ht43 = (HT4) c58462jcA0K.A0Q(C58462jc.class, 1015182716);
                                    String strA0k2 = ht43 != null ? ht43.A0k() : null;
                                    HT4 ht4A0J2 = C18N.A0J(c58462jcA0K, C58462jc.class, -2060497896, 350187777);
                                    String strA0k3 = ht4A0J2 != null ? ht4A0J2.A0k() : null;
                                    LyY lyY = new LyY(A00(receiptComponentControllerParams, immutableListA1E2, str));
                                    lyY.A02 = strA0k2;
                                    lyY.A01 = strA0k3;
                                    lyY.A00 = strA0n;
                                    lyZ = lyY;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lyR = lyZ;
                                    abstractC48278MyV = lyR;
                                    break;
                                } else {
                                    break;
                                }
                            case -749846980:
                                if (strA0t4.equals("PaymentOrderSummaryViewExtension")) {
                                    ImmutableList immutableListA1E3 = c58462jcA0K.A1E();
                                    ImmutableList.Builder builder3 = ImmutableList.builder();
                                    C4GG c4ggA0T2 = AbstractC36440HSv.A0T(c58462jcA0K, C58462jc.class, 100526016, -1237368649);
                                    while (c4ggA0T2.hasNext()) {
                                        HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0T2);
                                        HT4 ht4A0J3 = C18N.A0J(ht4A0V2, C58462jc.class, 106934601, -1837679926);
                                        Preconditions.checkNotNull(ht4A0J3, "Price cannot be null in order summary");
                                        Parcelable.Creator creator = CurrencyAmount.CREATOR;
                                        CurrencyAmount currencyAmountA0j = AbstractC44812L6r.A0j(ht4A0J3.A0t(-1413853096), AbstractC44810L6p.A0l(ht4A0J3));
                                        String strA0l2 = ht4A0V2.A0l();
                                        String strA00 = c48689NKq.A03.A00(currencyAmountA0j);
                                        ImmutableList immutableListA0Z = ht4A0V2.A0Z(-1249574770);
                                        C46845MSp c46845MSp = new C46845MSp();
                                        c46845MSp.A02 = strA0l2;
                                        c46845MSp.A01 = strA00;
                                        c46845MSp.A00 = immutableListA0Z;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        builder3.add((Object) c46845MSp);
                                    }
                                    ImmutableList immutableListBuild2 = builder3.build();
                                    LyU lyU = new LyU(A00(receiptComponentControllerParams, immutableListA1E3, str));
                                    lyU.A00 = immutableListBuild2;
                                    lyZ = lyU;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lyR = lyZ;
                                    abstractC48278MyV = lyR;
                                    break;
                                } else {
                                    break;
                                }
                            case -527991830:
                                if (strA0t4.equals("PaymentActivityFooterViewExtension")) {
                                    ImmutableList immutableListA1E4 = c58462jcA0K.A1E();
                                    Lf3 lf3 = (Lf3) c58462jcA0K.A0L(432371099, Lf3.class, 1342072150);
                                    ImmutableList immutableListA0c = c58462jcA0K.A0c(-311916523, Lf3.class, 1342072150);
                                    LyW lyW = new LyW(A00(receiptComponentControllerParams, immutableListA1E4, str));
                                    lyW.A00 = lf3;
                                    lyW.A01 = immutableListA0c;
                                    lyR = lyW;
                                    abstractC48278MyV = lyR;
                                    break;
                                } else {
                                    break;
                                }
                            case -500149080:
                                if (strA0t4.equals("PaymentRedeemableVoucherViewExtension")) {
                                    ImmutableList immutableListA1E5 = c58462jcA0K.A1E();
                                    HT4 ht4A0J4 = C18N.A0J(c58462jcA0K, C58462jc.class, 978012320, 830851609);
                                    if (ht4A0J4 != null) {
                                        try {
                                            C183928l4 c183928l4 = c48689NKq.A03;
                                            String strA0l3 = AbstractC44810L6p.A0l(ht4A0J4);
                                            String strA0t5 = ht4A0J4.A0t(-1413853096);
                                            CurrencyAmount.A01(strA0l3);
                                            currencyAmountA00 = CurrencyAmount.A00(strA0t5, Currency.getInstance(strA0l3), c183928l4.A00.A04());
                                        } catch (ParseException unused) {
                                        }
                                    }
                                    String strA0t6 = c58462jcA0K.A0t(-246098722);
                                    Lf3 lf32 = (Lf3) c58462jcA0K.A0L(1854793275, Lf3.class, 1342072150);
                                    String strA0t7 = c58462jcA0K.A0t(-245830500);
                                    String strA002 = currencyAmountA00 != null ? c48689NKq.A03.A00(currencyAmountA00) : null;
                                    Lf3 lf33 = (Lf3) c58462jcA0K.A0L(301526158, Lf3.class, 1342072150);
                                    Lf3 lf34 = (Lf3) c58462jcA0K.A0L(-1854767153, Lf3.class, 1342072150);
                                    ImmutableList immutableListA00 = A00(receiptComponentControllerParams, immutableListA1E5, str);
                                    boolean booleanValue = c58462jcA0K.getBooleanValue(-512916169);
                                    Lya lya = new Lya(immutableListA00);
                                    lya.A03 = strA0t6;
                                    lya.A02 = lf32;
                                    lya.A04 = strA0t7;
                                    lya.A05 = strA002;
                                    lya.A00 = lf33;
                                    lya.A01 = lf34;
                                    lya.A06 = booleanValue;
                                    lyZ = lya;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lyR = lyZ;
                                    abstractC48278MyV = lyR;
                                    break;
                                } else {
                                    break;
                                }
                            case -378361255:
                                if (strA0t4.equals("PaymentPriceListViewExtension")) {
                                    ImmutableList immutableListA1E6 = c58462jcA0K.A1E();
                                    ImmutableList immutableListA1K = c58462jcA0K.A1K(-1463411244, 1878525552);
                                    if (immutableListA1K.isEmpty()) {
                                        break;
                                    } else {
                                        ImmutableList.Builder builder4 = ImmutableList.builder();
                                        HT4 ht4A0J5 = C18N.A0J((HT4) C18N.A0p(immutableListA1K), C58462jc.class, 277108806, 1179810722);
                                        if (ht4A0J5 != null) {
                                            CurrencyAmount currencyAmount = new CurrencyAmount(AbstractC44810L6p.A0l(ht4A0J5), BigDecimal.ZERO);
                                            C4GG it = immutableListA1K.iterator();
                                            while (it.hasNext()) {
                                                HT4 ht4A0V3 = AbstractC93734aB.A0V(it);
                                                HT4 ht4A0J6 = C18N.A0J(ht4A0V3, C58462jc.class, 277108806, 1179810722);
                                                if (ht4A0J6 != null) {
                                                    CurrencyAmount currencyAmountA0j2 = AbstractC44812L6r.A0j(ht4A0J6.A0t(-1413853096), AbstractC44810L6p.A0l(ht4A0J6));
                                                    Preconditions.checkNotNull(currencyAmountA0j2);
                                                    String str2 = currencyAmount.A00;
                                                    String str3 = currencyAmountA0j2.A00;
                                                    Preconditions.checkArgument(str2.equals(str3), "%s != $s", str2, str3);
                                                    currencyAmount = new CurrencyAmount(str2, currencyAmount.A01.add(currencyAmountA0j2.A01));
                                                    Lf3 lf35 = (Lf3) ht4A0V3.A0Q(Lf3.class, 1342072150);
                                                    String strA003 = c48689NKq.A03.A00(currencyAmountA0j2);
                                                    boolean zEquals = "PRIMARY".equals(ht4A0V3.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentActivityPriceType", -1463157648));
                                                    C46873MTx c46873MTx = new C46873MTx();
                                                    c46873MTx.A01 = null;
                                                    c46873MTx.A00 = lf35;
                                                    c46873MTx.A02 = strA003;
                                                    c46873MTx.A03 = zEquals;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    builder4.add((Object) c46873MTx);
                                                }
                                            }
                                            ImmutableList immutableListBuild3 = builder4.build();
                                            LyV lyV = new LyV(A00(receiptComponentControllerParams, immutableListA1E6, str));
                                            lyV.A00 = immutableListBuild3;
                                            lyZ = lyV;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            lyR = lyZ;
                                            abstractC48278MyV = lyR;
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    break;
                                }
                            case 856552449:
                                if (strA0t4.equals("PaymentAmountExtension")) {
                                    ImmutableList immutableListA1E7 = c58462jcA0K.A1E();
                                    HT4 ht4A0J7 = C18N.A0J(c58462jcA0K, C58462jc.class, -1413853096, 950677246);
                                    if (ht4A0J7 != null && (strA0t = ht4A0J7.A0t(1776758148)) != null && (strA0l = AbstractC44810L6p.A0l(ht4A0J7)) != null) {
                                        HT4 ht4A0J8 = C18N.A0J(c58462jcA0K, C58462jc.class, -42770752, 1829154142);
                                        String strA0m3 = null;
                                        String strA0n2 = ht4A0J8 != null ? ht4A0J8.A0n() : null;
                                        HT4 ht4A0J9 = C18N.A0J(c58462jcA0K, C58462jc.class, 1095692943, -745043227);
                                        if (ht4A0J9 == null || (ht4A0J = C18N.A0J(ht4A0J9, C58462jc.class, 693933948, 705614375)) == null) {
                                            strA0t2 = null;
                                        } else {
                                            strA0m3 = ht4A0J9.A0m();
                                            strA0m = ht4A0J.A0m();
                                            strA0t2 = ht4A0J9.A0t(-1088468436);
                                        }
                                        Parcelable.Creator creator2 = CurrencyAmount.CREATOR;
                                        CurrencyAmount currencyAmount2 = new CurrencyAmount(strA0l, Long.parseLong(strA0t));
                                        ImmutableList immutableListA002 = A00(receiptComponentControllerParams, immutableListA1E7, str);
                                        ImmutableList.m410of();
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        String strA0t8 = c58462jcA0K.A0t(1708924178);
                                        c58462jcA0K.A0t(-891202214);
                                        boolean booleanValue2 = c58462jcA0K.getBooleanValue(-1893450352);
                                        ImmutableList immutableListA0c2 = c58462jcA0K.A0c(-891252218, C38021I4o.class, 59585574);
                                        String strA0t9 = c58462jcA0K.A0t(1985161049);
                                        Lyb lyb = new Lyb(immutableListA002);
                                        lyb.A00 = currencyAmount2;
                                        lyb.A05 = strA0m3;
                                        lyb.A06 = strA0m;
                                        lyb.A02 = strA0t2;
                                        lyb.A04 = strA0t8;
                                        lyb.A07 = strA0n2;
                                        lyb.A01 = immutableListA0c2;
                                        lyb.A08 = booleanValue2;
                                        lyb.A03 = strA0t9;
                                        lyZ = lyb;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        lyR = lyZ;
                                        abstractC48278MyV = lyR;
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                                break;
                            case 1512828226:
                                if (strA0t4.equals("PaymentButtonViewExtension")) {
                                    lyR = new LyR(A00(receiptComponentControllerParams, c58462jcA0K.A1E(), str));
                                    abstractC48278MyV = lyR;
                                    break;
                                } else {
                                    break;
                                }
                            case 1658526631:
                                if (strA0t4.equals("PaymentProgressViewExtension")) {
                                    ImmutableList immutableListA1E8 = c58462jcA0K.A1E();
                                    ImmutableList.Builder builder5 = ImmutableList.builder();
                                    C4GG c4ggA0T3 = AbstractC36440HSv.A0T(c58462jcA0K, C58462jc.class, 752731697, -10561783);
                                    while (c4ggA0T3.hasNext()) {
                                        HT4 ht4A0V4 = AbstractC93734aB.A0V(c4ggA0T3);
                                        String strA0l4 = ht4A0V4.A0l();
                                        String strA0t10 = ht4A0V4.A0t(3076014);
                                        MRA mra2 = new MRA();
                                        mra2.A01 = strA0l4;
                                        mra2.A00 = strA0t10;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        builder5.add((Object) mra2);
                                    }
                                    HT4 ht4A0J10 = C18N.A0J(c58462jcA0K, C58462jc.class, 1468892626, -947055250);
                                    if (ht4A0J10 == null) {
                                        mra = null;
                                    } else {
                                        String strA0l5 = ht4A0J10.A0l();
                                        String strA0t11 = ht4A0J10.A0t(3076014);
                                        mra = new MRA();
                                        mra.A01 = strA0l5;
                                        mra.A00 = strA0t11;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                    ImmutableList immutableListBuild4 = builder5.build();
                                    LyX lyX = new LyX(A00(receiptComponentControllerParams, immutableListA1E8, str));
                                    lyX.A00 = mra;
                                    lyX.A01 = immutableListBuild4;
                                    lyZ = lyX;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lyR = lyZ;
                                    abstractC48278MyV = lyR;
                                    break;
                                } else {
                                    break;
                                }
                            case 1855969652:
                                if (strA0t4.equals("PaymentActivityImageViewExtension")) {
                                    ImmutableList immutableListA1E9 = c58462jcA0K.A1E();
                                    ImmutableList immutableListA1K2 = c58462jcA0K.A1K(-1185250696, 345414822);
                                    if (!immutableListA1K2.isEmpty()) {
                                        HT4 ht44 = (HT4) ((HT4) C18N.A0p(immutableListA1K2)).A0R(C58462jc.class, 1408491643);
                                        if (ht44 == null) {
                                            break;
                                        } else {
                                            int intValue = ht44.getIntValue(-1221029593);
                                            int intValue2 = ht44.getIntValue(113126854);
                                            String strA0n3 = ht44.A0n();
                                            mSo2 = new MSo();
                                            mSo2.A00 = intValue;
                                            mSo2.A01 = intValue2;
                                            mSo2.A02 = strA0n3;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        }
                                    } else {
                                        mSo2 = null;
                                    }
                                    LyT lyT = new LyT(A00(receiptComponentControllerParams, immutableListA1E9, str));
                                    lyT.A00 = mSo2;
                                    lyZ = lyT;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lyR = lyZ;
                                    abstractC48278MyV = lyR;
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                } else if (strA0t4 != null) {
                    switch (strA0t4.hashCode()) {
                        case -1449292234:
                            break;
                        case -897479048:
                            if (strA0t4.equals("PaymentImageBlockLayoutViewExtension")) {
                                ImmutableList immutableListA1E10 = c58462jcA0K.A1E();
                                HT4 ht45 = (HT4) c58462jcA0K.A0R(C58462jc.class, -1920697292);
                                if (ht45 != null) {
                                    String strA0v2 = c58462jcA0K.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentImageBlockLayoutViewImageSize", -1442803611);
                                    if (strA0v2 != null) {
                                        switch (strA0v2.hashCode()) {
                                            case -1740077403:
                                                if (strA0v2.equals("LARGE_SIZE")) {
                                                    resources = c48689NKq.A00.getResources();
                                                    i = 2132344937;
                                                    break;
                                                } else {
                                                    resources = c48689NKq.A00.getResources();
                                                    i = C01882._name_removed__res_0x7f190092;
                                                    break;
                                                }
                                            case 1744628825:
                                                if (strA0v2.equals("SMALL_SIZE")) {
                                                    resources = c48689NKq.A00.getResources();
                                                    i = C01882._name_removed__res_0x7f190015;
                                                    break;
                                                }
                                                break;
                                        }
                                        int dimension = (int) resources.getDimension(i);
                                        String strA0n4 = ht45.A0n();
                                        mSo = new MSo();
                                        mSo.A00 = dimension;
                                        mSo.A01 = dimension;
                                        mSo.A02 = strA0n4;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                } else {
                                    mSo = null;
                                }
                                HT4 ht46 = (HT4) c58462jcA0K.A0Q(C58462jc.class, 1015182716);
                                String strA0k4 = ht46 != null ? ht46.A0k() : null;
                                HT4 ht4A0J11 = C18N.A0J(c58462jcA0K, C58462jc.class, -2060497896, 350187777);
                                String strA0k5 = ht4A0J11 != null ? ht4A0J11.A0k() : null;
                                LyZ lyZ2 = new LyZ(A00(receiptComponentControllerParams, immutableListA1E10, str));
                                lyZ2.A02 = strA0k4;
                                lyZ2.A01 = strA0k5;
                                lyZ2.A00 = mSo;
                                lyZ = lyZ2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lyR = lyZ;
                                abstractC48278MyV = lyR;
                                break;
                            } else {
                                break;
                            }
                        case -749846980:
                            break;
                        case -527991830:
                            break;
                        case -500149080:
                            break;
                        case -378361255:
                            break;
                        case 856552449:
                            break;
                        case 1512828226:
                            break;
                        case 1658526631:
                            break;
                        case 1855969652:
                            break;
                    }
                }
            }
            Nxa nxa = new Nxa();
            nxa.A00 = abstractC48278MyV;
            nxa.A02 = strA0q;
            nxa.A01 = strA0t3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) nxa);
        }
    }
}
