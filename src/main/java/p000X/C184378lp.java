package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.8lp */
/* loaded from: classes5.dex */
public final class C184378lp {
    public final C0NH A00;
    public final C47P A01;

    public C184378lp() {
        C47P c47p = (C47P) C272118f.A01(98421);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        this.A01 = c47p;
        this.A00 = c0nh;
    }

    private C201489hH A00(String str) {
        String strA00 = ECE.A00(55);
        try {
            AbstractC38141kx abstractC38141kxA0F = this.A01.A0F(str);
            String strA0q = abstractC38141kxA0F.A0d("in_app_url") ? AbstractC93744aC.A0q(abstractC38141kxA0F, "in_app_url", null) : null;
            String strA0q2 = abstractC38141kxA0F.A0d(TraceFieldType.ContentType) ? AbstractC93744aC.A0q(abstractC38141kxA0F, TraceFieldType.ContentType, null) : null;
            String strA0q3 = abstractC38141kxA0F.A0d("target_id") ? AbstractC93744aC.A0q(abstractC38141kxA0F, "target_id", null) : null;
            float fA01 = abstractC38141kxA0F.A0d(strA00) ? C0FA.A01(abstractC38141kxA0F.A0G(strA00), 0.0f) : 0.0f;
            C201489hH c201489hH = new C201489hH();
            c201489hH.A00 = fA01;
            c201489hH.A01 = strA0q2;
            c201489hH.A02 = strA0q;
            c201489hH.A03 = strA0q3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c201489hH;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:263:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0516  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C201709hf A01(Context context, I8V i8v) {
        HT4 ht4A0J;
        C201369gx c201369gx;
        ImmutableList immutableListBuild;
        C209459xb c209459xb;
        C201489hH c201489hHA00;
        ImmutableList immutableListBuild2;
        C201489hH c201489hHA002;
        String strA0k;
        Integer numValueOf;
        C201369gx c201369gx2;
        String strA0v;
        String strA0v2;
        String strA0v3;
        String strA0v4;
        C0NH c0nh;
        String str;
        String strA0Z;
        if (i8v == null) {
            c0nh = this.A00;
            str = "PaymentsBubbleXMAModelCreator";
            strA0Z = "story attachment target is null";
        } else {
            EnumC56786SVu enumC56786SVu = (EnumC56786SVu) i8v.A0h(EnumC56786SVu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1621114148);
            if (enumC56786SVu == null) {
                c0nh = this.A00;
                str = "PaymentsBubbleXMAModelCreator";
                strA0Z = "Null PaymentModulesClient provided";
            } else {
                SY0 sy0A00 = SY0.A00(enumC56786SVu.name());
                Preconditions.checkNotNull(sy0A00);
                if (sy0A00 != SY0.A0P) {
                    ImmutableList immutableListA0c = i8v.A0c(-2141396406, C58462jc.class, -740308979);
                    if (immutableListA0c != null && (ht4A0J = C18N.A0J(i8v, C58462jc.class, 1774670795, -33451792)) != null) {
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        ImmutableList.m410of();
                        ImmutableList.m410of();
                        ImmutableList.m410of();
                        ImmutableList.m410of();
                        ImmutableList.m410of();
                        String strA00 = AbstractC44809L6o.A00(510);
                        C2N6.A07(sy0A00, strA00);
                        boolean booleanValue = i8v.getBooleanValue(1158123511);
                        boolean booleanValue2 = i8v.getBooleanValue(2081460567);
                        String strA0t = i8v.A0t(-425218655);
                        String strA0t2 = i8v.A0t(522029532);
                        ImmutableList immutableListA0Z = i8v.A0Z(1426478296);
                        C2N6.A07(immutableListA0Z, "paymentSubStatuses");
                        HT4 ht4A0J2 = C18N.A0J(i8v, C58462jc.class, -616823827, -702133037);
                        if (ht4A0J2 == null || (strA0v3 = ht4A0J2.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentPlatformAttachmentPaymentStatus", -892481550)) == null || (strA0v4 = ht4A0J2.A0v(GraphQLStringDefUtil.A00(), "GraphQLXFBPaymentPlatformAttachmentIconName", -1390617967)) == null) {
                            c201369gx = null;
                        } else {
                            c201369gx = new C201369gx();
                            c201369gx.A00 = strA0v4;
                            c201369gx.A01 = strA0v3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        ImmutableList immutableListA0c2 = i8v.A0c(-447446250, C58462jc.class, -1705391591);
                        if (immutableListA0c2 == null) {
                            immutableListBuild = null;
                        } else {
                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                            C4GG it = immutableListA0c2.iterator();
                            while (it.hasNext()) {
                                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                                Integer numValueOf2 = null;
                                String strA0n = null;
                                HT4 ht4 = (HT4) ht4A0V.A0Q(C58462jc.class, -656274821);
                                String strA0k2 = ht4 != null ? ht4.A0k() : null;
                                HT4 ht4A0J3 = C18N.A0J(ht4A0V, C58462jc.class, -2060497896, -113236211);
                                String strA0k3 = ht4A0J3 != null ? ht4A0J3.A0k() : null;
                                String strA0v5 = ht4A0V.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(712), 94842723);
                                if (strA0v5 != null && context != null && !"UNSET_OR_UNRECOGNIZED_ENUM_VALUE".equals(strA0v5)) {
                                    numValueOf2 = Integer.valueOf(AbstractC33465Fq4.A00(context, strA0v5));
                                }
                                HT4 ht42 = (HT4) ht4A0V.A0R(C58462jc.class, -289608302);
                                if (ht42 != null) {
                                    strA0n = ht42.A0n();
                                }
                                C201499hI c201499hI = new C201499hI();
                                c201499hI.A00 = numValueOf2;
                                c201499hI.A01 = strA0n;
                                c201499hI.A02 = strA0k3;
                                c201499hI.A03 = strA0k2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builderA0x.add((Object) c201499hI);
                            }
                            immutableListBuild = builderA0x.build();
                        }
                        String strA002 = C18M.A00(380);
                        C2N6.A07(immutableListBuild, strA002);
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        C4GG it2 = immutableListA0c.iterator();
                        while (it2.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                            CurrencyAmount currencyAmount = null;
                            ImmutableList.m410of();
                            ImmutableList immutableListA0Z2 = ht4A0V2.A0Z(-1442735800);
                            C2N6.A07(immutableListA0Z2, "imageUrls");
                            String strA0j = ht4A0V2.A0j();
                            int intValue = ht4A0V2.getIntValue(-1285004149);
                            String strA0t3 = ht4A0V2.A0t(2116204999);
                            String str2 = strA0t3 != null ? strA0t3 : "";
                            String strA0l = ht4A0V2.A0l();
                            String str3 = strA0l != null ? strA0l : "";
                            HT4 ht4A0J4 = C18N.A0J(ht4A0V2, C58462jc.class, -2060497896, 422533473);
                            String strA0k4 = ht4A0J4 != null ? ht4A0J4.A0k() : null;
                            HT4 ht4A0J5 = C18N.A0J(ht4A0V2, C58462jc.class, -1759331634, 800813305);
                            if (ht4A0J5 != null) {
                                Parcelable.Creator creator = CurrencyAmount.CREATOR;
                                String strA0t4 = ht4A0J5.A0t(575402001);
                                Preconditions.checkNotNull(strA0t4);
                                currencyAmount = new CurrencyAmount(strA0t4, new BigDecimal(ht4A0J5.A0t(-1413853096)));
                            }
                            C201599hS c201599hS = new C201599hS();
                            c201599hS.A03 = strA0j;
                            c201599hS.A04 = str2;
                            C2N6.A07(immutableListA0Z2, "imageUrls");
                            c201599hS.A02 = immutableListA0Z2;
                            c201599hS.A05 = str3;
                            c201599hS.A00 = intValue;
                            c201599hS.A06 = strA0k4;
                            c201599hS.A01 = currencyAmount;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builderA0x2.add((Object) c201599hS);
                        }
                        ImmutableList immutableListBuild3 = builderA0x2.build();
                        C2N6.A07(immutableListBuild3, "products");
                        Parcelable.Creator creator2 = CurrencyAmount.CREATOR;
                        String strA0t5 = ht4A0J.A0t(575402001);
                        Preconditions.checkNotNull(strA0t5);
                        CurrencyAmount currencyAmount2 = new CurrencyAmount(strA0t5, new BigDecimal(ht4A0J.A0t(-1413853096)));
                        HashSet hashSetA0e = AbstractC93764aE.A0e("totalPrice", hashSetA0x, hashSetA0x);
                        HT4 ht4A0J6 = C18N.A0J(i8v, C58462jc.class, 176286925, -758117643);
                        if (ht4A0J6 == null) {
                            this.A00.DBI("PaymentsBubbleXMAModelCreator", "No default click action provided");
                            c209459xb = null;
                        } else {
                            C201489hH c201489hH = null;
                            EnumC198499Zg enumC198499Zg = null;
                            HashSet hashSetA0x2 = AnonymousClass001.A0x();
                            Integer num = ht4A0J6.getBooleanValue(109757585) ? C0RG.A01 : C0RG.A00;
                            C2N6.A07(num, "state");
                            HashSet hashSetA0e2 = AbstractC93764aE.A0e("state", hashSetA0x2, hashSetA0x2);
                            String strA0v6 = ht4A0J6.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentPlatformAttachmentCallToActionType", 1583758243);
                            if (strA0v6 != null) {
                                InterfaceC50449OTe interfaceC50449OTeA00 = AbstractC47124Mck.A00(AbstractC76803hP.A0I(strA0v6), (InterfaceC50449OTe[]) EnumC198499Zg.A00.toArray(new EnumC198499Zg[0]));
                                EnumC198499Zg enumC198499Zg2 = EnumC198499Zg.A05;
                                if (interfaceC50449OTeA00 == null) {
                                    interfaceC50449OTeA00 = enumC198499Zg2;
                                }
                                EnumC198499Zg enumC198499Zg3 = (EnumC198499Zg) interfaceC50449OTeA00;
                                if (enumC198499Zg3 != enumC198499Zg2) {
                                    enumC198499Zg = enumC198499Zg3;
                                } else {
                                    this.A00.DBI("PaymentsBubbleXMAModelCreator", AbstractC10760Rg.A0Z("Unknown default ctaType found: ", strA0v6));
                                }
                                String strA0t6 = ht4A0J6.A0t(1096830586);
                                if (strA0t6 != null && (c201489hHA00 = A00(strA0t6)) != null) {
                                    c201489hH = c201489hHA00;
                                }
                                c209459xb = new C209459xb();
                                c209459xb.A00 = c201489hH;
                                c209459xb.A03 = null;
                                c209459xb.A05 = false;
                                c209459xb.A06 = false;
                                c209459xb.A02 = num;
                                c209459xb.A01 = enumC198499Zg;
                                c209459xb.A04 = Collections.unmodifiableSet(hashSetA0e2);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                        }
                        ImmutableList immutableListA0c3 = i8v.A0c(-1781374079, C58462jc.class, 876089370);
                        if (immutableListA0c3 == null) {
                            this.A00.DBI("PaymentsBubbleXMAModelCreator", "No click actions provided");
                            immutableListBuild2 = null;
                        } else {
                            ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
                            C4GG it3 = immutableListA0c3.iterator();
                            while (it3.hasNext()) {
                                HT4 ht4A0V3 = AbstractC93734aB.A0V(it3);
                                C201489hH c201489hH2 = null;
                                String strA0k5 = null;
                                EnumC198499Zg enumC198499Zg4 = null;
                                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                                boolean booleanValue3 = ht4A0V3.getBooleanValue(-1067287012);
                                boolean booleanValue4 = ht4A0V3.getBooleanValue(399321045);
                                Integer num2 = ht4A0V3.getBooleanValue(109757585) ? C0RG.A01 : C0RG.A00;
                                C2N6.A07(num2, "state");
                                HashSet hashSetA0e3 = AbstractC93764aE.A0e("state", hashSetA0x3, hashSetA0x3);
                                String strA0v7 = ht4A0V3.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentPlatformAttachmentCallToActionType", 1583758243);
                                if (strA0v7 != null) {
                                    InterfaceC50449OTe interfaceC50449OTeA002 = AbstractC47124Mck.A00(AbstractC76803hP.A0I(strA0v7), (InterfaceC50449OTe[]) EnumC198499Zg.A00.toArray(new EnumC198499Zg[0]));
                                    EnumC198499Zg enumC198499Zg5 = EnumC198499Zg.A05;
                                    if (interfaceC50449OTeA002 == null) {
                                        interfaceC50449OTeA002 = enumC198499Zg5;
                                    }
                                    EnumC198499Zg enumC198499Zg6 = (EnumC198499Zg) interfaceC50449OTeA002;
                                    if (enumC198499Zg6 != enumC198499Zg5) {
                                        enumC198499Zg4 = enumC198499Zg6;
                                    } else {
                                        this.A00.DBI("PaymentsBubbleXMAModelCreator", AbstractC10760Rg.A0Z("Unknown callToAction ctaType found: ", strA0v7));
                                    }
                                }
                                String strA0t7 = ht4A0V3.A0t(1096830586);
                                if (strA0t7 != null && (c201489hHA002 = A00(strA0t7)) != null) {
                                    c201489hH2 = c201489hHA002;
                                }
                                HT4 ht4A0J7 = C18N.A0J(ht4A0V3, C58462jc.class, 102727412, -531775235);
                                if (ht4A0J7 != null) {
                                    strA0k5 = ht4A0J7.A0k();
                                }
                                C209459xb c209459xb2 = new C209459xb();
                                c209459xb2.A00 = c201489hH2;
                                c209459xb2.A03 = strA0k5;
                                c209459xb2.A05 = booleanValue4;
                                c209459xb2.A06 = booleanValue3;
                                c209459xb2.A02 = num2;
                                c209459xb2.A01 = enumC198499Zg4;
                                c209459xb2.A04 = Collections.unmodifiableSet(hashSetA0e3);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builderA0x3.add((Object) c209459xb2);
                            }
                            immutableListBuild2 = builderA0x3.build();
                        }
                        C2N6.A07(immutableListBuild2, "bubbleCTAs");
                        HT4 ht4A0J8 = C18N.A0J(i8v, C58462jc.class, -569220124, 1132073994);
                        if (ht4A0J8 == null) {
                            this.A00.DBI("PaymentsBubbleXMAModelCreator", "Null payment snippet found");
                            strA0k = null;
                        } else {
                            strA0k = ht4A0J8.A0k();
                        }
                        C2N6.A07(strA0k, "snippet");
                        String strA0t8 = i8v.A0t(127814039);
                        if (TextUtils.isEmpty(strA0t8)) {
                            strA0t8 = context.getString(2132024488);
                        }
                        C2N6.A07(strA0t8, "buyerName");
                        String strA0m = i8v.A0m();
                        if (strA0m == null || strA0m.trim().isEmpty()) {
                            this.A00.DBI("PaymentsBubbleXMAModelCreator", "Invalid fbid can't be transformed to hash code");
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(strA0m.hashCode());
                        }
                        String strA0t9 = i8v.A0t(696777252);
                        ImmutableList immutableListA0Z3 = i8v.A0Z(1244515285);
                        C2N6.A07(immutableListA0Z3, "paymentMethodIcons");
                        String strA0t10 = i8v.A0t(-652261102);
                        String strA0t11 = i8v.A0t(-304522572);
                        String strA0t12 = i8v.A0t(-1945990618);
                        String strA0t13 = i8v.A0t(1309555394);
                        String strA0t14 = i8v.A0t(-1595455143);
                        HT4 ht4A0J9 = C18N.A0J(i8v, C58462jc.class, 1183818475, 869694020);
                        if (ht4A0J9 == null || (strA0v = ht4A0J9.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentPlatformAttachmentPaymentStatus", -892481550)) == null || (strA0v2 = ht4A0J9.A0v(GraphQLStringDefUtil.A00(), "GraphQLXFBPaymentPlatformAttachmentIconName", -1390617967)) == null) {
                            c201369gx2 = null;
                        } else {
                            c201369gx2 = new C201369gx();
                            c201369gx2.A00 = strA0v2;
                            c201369gx2.A01 = strA0v;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        boolean booleanValue5 = i8v.getBooleanValue(543605389);
                        C201709hf c201709hf = new C201709hf();
                        C2N6.A07(immutableListBuild2, "bubbleCTAs");
                        c201709hf.A05 = immutableListBuild2;
                        C2N6.A07(strA0t8, "buyerName");
                        c201709hf.A0B = strA0t8;
                        ImmutableList immutableList = immutableListBuild;
                        C2N6.A07(immutableList, strA002);
                        c201709hf.A06 = immutableList;
                        c201709hf.A00 = c209459xb;
                        c201709hf.A0C = strA0t11;
                        c201709hf.A01 = c201369gx2;
                        c201709hf.A0D = strA0t14;
                        c201709hf.A0E = strA0t13;
                        c201709hf.A0F = strA0t12;
                        c201709hf.A02 = c201369gx;
                        c201709hf.A0A = numValueOf;
                        c201709hf.A0M = booleanValue2;
                        c201709hf.A0N = booleanValue;
                        C2N6.A07(immutableListA0Z3, "paymentMethodIcons");
                        c201709hf.A07 = immutableListA0Z3;
                        c201709hf.A0G = strA0t10;
                        C2N6.A07(sy0A00, strA00);
                        c201709hf.A04 = sy0A00;
                        c201709hf.A0H = strA0t2;
                        C2N6.A07(immutableListA0Z, "paymentSubStatuses");
                        c201709hf.A08 = immutableListA0Z;
                        c201709hf.A0I = strA0t9;
                        c201709hf.A0J = strA0t;
                        C2N6.A07(immutableListBuild3, "products");
                        c201709hf.A09 = immutableListBuild3;
                        c201709hf.A0O = booleanValue5;
                        C2N6.A07(strA0k, "snippet");
                        c201709hf.A0K = strA0k;
                        c201709hf.A03 = currencyAmount2;
                        c201709hf.A0L = Collections.unmodifiableSet(hashSetA0e);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c201709hf;
                    }
                    return null;
                }
                c0nh = this.A00;
                str = "PaymentsBubbleXMAModelCreator";
                strA0Z = AnonymousClass001.A0Z(enumC56786SVu, "Unsupported PaymentModulesClient found: ", AnonymousClass001.A0k());
            }
        }
        c0nh.DBI(str, strA0Z);
        return null;
    }
}
