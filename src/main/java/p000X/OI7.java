package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebookpay.logging.FBPayLoggerData;
import com.fbpay.hub.common.link.LinkParams;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OI7 implements Function1 {
    public final /* synthetic */ NND A00;
    public final /* synthetic */ C46754MOi A01;
    public final /* synthetic */ FBPayLoggerData A02;

    public OI7(NND nnd, C46754MOi c46754MOi, FBPayLoggerData fBPayLoggerData) {
        this.A00 = nnd;
        this.A01 = c46754MOi;
        this.A02 = fBPayLoggerData;
    }

    public static void A00(Context context, N0B n0b, int i) {
        n0b.A03 = context.getString(i);
    }

    public static void A01(Context context, N0s n0s) {
        n0s.A06 = context.getString(2132022638);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [X.MVe] */
    /* JADX WARN: Type inference failed for: r11v5, types: [X.MVN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v7, types: [X.MTW] */
    /* JADX WARN: Type inference failed for: r11v9, types: [X.MVd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [X.MVN, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        N0s n0s;
        LHL lhl;
        int i;
        int i2;
        N0B n0b;
        LHL lhl2;
        String string;
        LHL lhl3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        M7B m7b;
        String string2;
        List listA07;
        int i8;
        int i9;
        int i10;
        List listUnmodifiableList;
        int i11;
        C46895MVd c46895MVd;
        int iA08;
        int iA06;
        int i12;
        C46895MVd c46895MVd2;
        C82663sU c82663sU;
        Object obj2;
        Object obj3;
        InterfaceC50814Oei interfaceC50814OeiA00;
        String strA00;
        String str2;
        NPO npo = (NPO) obj;
        C46754MOi c46754MOi = this.A01;
        String string3 = !"NONE".equals(AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_TERTIARY_FLOW_TYPE", "NONE")) ? c46754MOi.A00.getString("BUNDLE_KEY_TERTIARY_FLOW_TYPE", "NONE") : c46754MOi.A00.getString("BUNDLE_KEY_SECONDARY_FLOW_TYPE", "NONE");
        C24750yX.A0C(string3);
        boolean zEquals = "NONE".equals(AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_TERTIARY_FLOW_TYPE", "NONE"));
        Bundle bundle = c46754MOi.A00;
        if (zEquals) {
            boolean zEquals2 = "NONE".equals(AbstractC44810L6p.A0i(bundle, "BUNDLE_KEY_SECONDARY_FLOW_TYPE", "NONE"));
            bundle = c46754MOi.A00;
            str = !zEquals2 ? "BUNDLE_KEY_SECONDARY_FLOW_STEP_TYPE" : "BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE";
        } else {
            str = "BUNDLE_KEY_TERTIARY_FLOW_STEP_TYPE";
        }
        String strA0i = AbstractC44810L6p.A0i(bundle, str, "NONE");
        Object obj4 = npo.A01;
        if (obj4 != null && (obj2 = (c82663sU = (C82663sU) obj4).A00) != null && (obj3 = c82663sU.A01) != null) {
            InterfaceC50790OeK interfaceC50790OeK = (InterfaceC50790OeK) obj2;
            InterfaceC50818Oem interfaceC50818Oem = (InterfaceC50818Oem) obj3;
            if ("NONE".equals(AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_SECONDARY_FLOW_TYPE", "NONE"))) {
                interfaceC50814OeiA00 = NND.A01(interfaceC50790OeK, AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", "NONE"));
            } else {
                boolean zEquals3 = "NONE".equals(AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_TERTIARY_FLOW_TYPE", "NONE"));
                InterfaceC50814Oei interfaceC50814OeiA01 = NND.A01(interfaceC50790OeK, AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", "NONE"));
                String strA0i2 = AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_SECONDARY_FLOW_TYPE", "NONE");
                String strA0i3 = AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_SECONDARY_FLOW_STEP_TYPE", "NONE");
                if (!zEquals3) {
                    interfaceC50814OeiA01 = NND.A00(interfaceC50818Oem, interfaceC50814OeiA01, strA0i2, strA0i3);
                    strA0i2 = AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_TERTIARY_FLOW_TYPE", "NONE");
                    strA0i3 = AbstractC44810L6p.A0i(c46754MOi.A00, "BUNDLE_KEY_TERTIARY_FLOW_STEP_TYPE", "NONE");
                }
                interfaceC50814OeiA00 = NND.A00(interfaceC50818Oem, interfaceC50814OeiA01, strA0i2, strA0i3);
            }
            if (interfaceC50814OeiA00 != null && interfaceC50814OeiA00.BCB() != null && interfaceC50814OeiA00.AgN() != null) {
                int iOrdinal = interfaceC50814OeiA00.BCB().ordinal();
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        C4GG it = interfaceC50818Oem.B94().iterator();
                        while (it.hasNext()) {
                            InterfaceC50821Oep interfaceC50821OepAAD = ((InterfaceC50707Ocz) it.next()).AAD();
                            if (interfaceC50814OeiA00.AgN() == interfaceC50821OepAAD.AgN()) {
                                String strBIU = interfaceC50821OepAAD.BJw() != null ? interfaceC50821OepAAD.BJw().BIU() : null;
                                String strBIU2 = interfaceC50821OepAAD.BGk() != null ? interfaceC50821OepAAD.BGk().BIU() : null;
                                String strBIU3 = interfaceC50821OepAAD.Aja() != null ? interfaceC50821OepAAD.Aja().BIU() : null;
                                String strBIU4 = interfaceC50821OepAAD.AXH() != null ? interfaceC50821OepAAD.AXH().BIU() : null;
                                String strA03 = NND.A03(interfaceC50814OeiA00);
                                strBIU = interfaceC50821OepAAD.Al0() != null ? interfaceC50821OepAAD.Al0().BIU() : null;
                                String strBIU5 = interfaceC50821OepAAD.Ame() != null ? interfaceC50821OepAAD.Ame().BIU() : null;
                                if (strBIU == null || strBIU.length() == 0 || strBIU2 == null || strBIU2.length() == 0 || strBIU3 == null || strBIU3.length() == 0) {
                                    throw AnonymousClass001.A0L("The title, subtitle and description of PIN recovery screen should NOT be empty.");
                                }
                                ?? mvn = new MVN();
                                mvn.A06 = strBIU;
                                mvn.A05 = strBIU2;
                                mvn.A01 = strBIU3;
                                mvn.A00 = strBIU4;
                                mvn.A04 = strA03;
                                mvn.A02 = strBIU;
                                mvn.A03 = strBIU5;
                                str2 = mvn;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                strA00 = str2;
                            }
                        }
                    } else if (iOrdinal == 1) {
                        C4GG it2 = interfaceC50818Oem.Ajx().iterator();
                        while (it2.hasNext()) {
                            InterfaceC50817Oel interfaceC50817OelA9a = ((InterfaceC50705Ocx) it2.next()).A9a();
                            if (interfaceC50814OeiA00.AgN() == interfaceC50817OelA9a.AgN()) {
                                N0B n0b2 = new N0B();
                                n0b2.A03 = interfaceC50817OelA9a.BJv() != null ? interfaceC50817OelA9a.BJv().BIU() : null;
                                n0b2.A02 = interfaceC50817OelA9a.BGj() != null ? interfaceC50817OelA9a.BGj().BIU() : null;
                                n0b2.A00 = interfaceC50817OelA9a.B3S() != null ? interfaceC50817OelA9a.B3S().BIU() : null;
                                n0b2.A01 = interfaceC50817OelA9a.B3T() != null ? interfaceC50817OelA9a.B3T().BIU() : null;
                                strA00 = n0b2.A00();
                            }
                        }
                    } else if (iOrdinal == 4) {
                        C4GG it3 = interfaceC50818Oem.BMy().iterator();
                        while (it3.hasNext()) {
                            InterfaceC50828Oew interfaceC50828OewAAI = ((InterfaceC50708Od0) it3.next()).AAI();
                            if (interfaceC50814OeiA00.AgN() == interfaceC50828OewAAI.AgN()) {
                                MX3 mx3A02 = null;
                                String strBIU6 = interfaceC50828OewAAI.BJy() != null ? interfaceC50828OewAAI.BJy().BIU() : null;
                                String strBIU7 = interfaceC50828OewAAI.BGm() != null ? interfaceC50828OewAAI.BGm().BIU() : null;
                                String strBIU8 = interfaceC50828OewAAI.Ajc() != null ? interfaceC50828OewAAI.Ajc().BIU() : null;
                                String strBIU9 = interfaceC50828OewAAI.Acq() != null ? interfaceC50828OewAAI.Acq().BIU() : null;
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                C4GG it4 = interfaceC50828OewAAI.Amh().iterator();
                                while (it4.hasNext()) {
                                    InterfaceC50727OdJ interfaceC50727OdJ = (InterfaceC50727OdJ) it4.next();
                                    if (interfaceC50727OdJ.BIU() == null) {
                                        throw AnonymousClass001.A0L("The error message of PIN screen is null.");
                                    }
                                    arrayListA0t.add(interfaceC50727OdJ.BIU());
                                }
                                List listUnmodifiableList2 = Collections.unmodifiableList(Collections.unmodifiableList(arrayListA0t));
                                String strBIU10 = interfaceC50828OewAAI.Al2() != null ? interfaceC50828OewAAI.Al2().BIU() : null;
                                strBIU = interfaceC50828OewAAI.BIM() != null ? interfaceC50828OewAAI.BIM().A9u().BIU() : null;
                                if (interfaceC50828OewAAI.BIM() != null && !TextUtils.isEmpty(interfaceC50828OewAAI.BIM().A9u().BIU())) {
                                    mx3A02 = NND.A02(interfaceC50828OewAAI.BIM().A9u());
                                }
                                if (strBIU6 == null || strBIU6.length() == 0 || strBIU7 == null || strBIU7.length() == 0 || strBIU8 == null || strBIU8.length() == 0) {
                                    throw AnonymousClass001.A0L("The title, subtitle and description of verification screen should NOT be empty.");
                                }
                                ?? c46895MVd3 = new C46895MVd();
                                c46895MVd3.A06 = strBIU6;
                                c46895MVd3.A04 = strBIU7;
                                c46895MVd3.A02 = strBIU8;
                                c46895MVd3.A01 = strBIU9;
                                c46895MVd3.A07 = listUnmodifiableList2;
                                c46895MVd3.A03 = strBIU10;
                                c46895MVd3.A05 = strBIU;
                                c46895MVd3.A00 = mx3A02;
                                str2 = c46895MVd3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                strA00 = str2;
                            }
                        }
                    }
                    strBIU = strA00;
                } else {
                    C4GG it5 = interfaceC50818Oem.B5g().iterator();
                    while (it5.hasNext()) {
                        InterfaceC50822Oeq interfaceC50822OeqAAE = ((InterfaceC50706Ocy) it5.next()).AAE();
                        C06D.A02(interfaceC50822OeqAAE.AgN());
                        if (interfaceC50814OeiA00.AgN() == interfaceC50822OeqAAE.AgN()) {
                            N0s n0s2 = new N0s();
                            MX3 mx3A022 = null;
                            n0s2.A06 = interfaceC50822OeqAAE.BJx() != null ? interfaceC50822OeqAAE.BJx().BIU() : null;
                            n0s2.A05 = interfaceC50822OeqAAE.BGl() != null ? interfaceC50822OeqAAE.BGl().BIU() : null;
                            n0s2.A03 = interfaceC50822OeqAAE.Ajb() != null ? interfaceC50822OeqAAE.Ajb().A9u().BIU() : null;
                            n0s2.A00 = (interfaceC50822OeqAAE.Ajb() == null || TextUtils.isEmpty(interfaceC50822OeqAAE.Ajb().A9u().BIU())) ? null : NND.A02(interfaceC50822OeqAAE.Ajb().A9u());
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            C4GG it6 = interfaceC50822OeqAAE.Amh().iterator();
                            while (it6.hasNext()) {
                                InterfaceC50720OdC interfaceC50720OdC = (InterfaceC50720OdC) it6.next();
                                if (interfaceC50720OdC.BIU() == null) {
                                    throw AnonymousClass001.A0L("The error message of PIN screen is null.");
                                }
                                arrayListA0t2.add(interfaceC50720OdC.BIU());
                            }
                            n0s2.A07 = Collections.unmodifiableList(Collections.unmodifiableList(arrayListA0t2));
                            n0s2.A02 = NND.A03(interfaceC50814OeiA00);
                            n0s2.A04 = interfaceC50822OeqAAE.Al1() != null ? interfaceC50822OeqAAE.Al1().BIU() : null;
                            if (interfaceC50822OeqAAE.BIL() != null) {
                                interfaceC50822OeqAAE.BIL().A9u().BIU();
                            }
                            if (interfaceC50822OeqAAE.BIL() != null && !TextUtils.isEmpty(interfaceC50822OeqAAE.BIL().A9u().BIU())) {
                                mx3A022 = NND.A02(interfaceC50822OeqAAE.BIL().A9u());
                            }
                            n0s2.A01 = mx3A022;
                            strA00 = n0s2.A00();
                            strBIU = strA00;
                        }
                    }
                }
            }
        }
        NND nnd = this.A00;
        String str3 = strBIU != null ? "auth_flows_dynamic_content_display" : "auth_flows_local_content_display";
        String string4 = c46754MOi.A00.getString("BUNDLE_KEY_PAYMENT_TYPE");
        Throwable th = npo.A02;
        FBPayLoggerData fBPayLoggerData = this.A02;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("logger_data", fBPayLoggerData);
        if (th != null) {
            mapA0w.put("throwable", th);
        }
        mapA0w.put("product", string4);
        nnd.A02.Beu(str3, mapA0w);
        if (strBIU != null) {
            return strBIU;
        }
        C46756MOk c46756MOk = nnd.A01;
        String string5 = c46754MOi.A00.getString("BUNDLE_KEY_PRIMARY_FLOW_TYPE");
        C24750yX.A0G(string5, 0);
        switch (strA0i.hashCode()) {
            case -1796307114:
                if (strA0i.equals("CONFIRM_PIN")) {
                    lhl = c46756MOk.A00;
                    listA07 = C24750yX.A07(lhl.getString(2132022597));
                    if ("PIN_LOCKED".equals(string3) || "FORGOT_PIN".equals(string3) || "CHANGE_PIN_USING_OLD_PIN".equals(string5)) {
                        n0s = new N0s();
                        A01(lhl, n0s);
                        n0s.A05 = lhl.getString(2132022598);
                        i8 = 2132022610;
                        n0s.A03 = lhl.getString(i8);
                        listUnmodifiableList = Collections.unmodifiableList(listA07);
                        n0s.A07 = listUnmodifiableList;
                        n0s.A04 = lhl.getString(2132018814);
                        return n0s.A00();
                    }
                    n0s = new N0s();
                    A01(lhl, n0s);
                    i9 = 2132022599;
                    n0s.A05 = lhl.getString(i9);
                    i8 = 2132022608;
                    n0s.A03 = lhl.getString(i8);
                    listUnmodifiableList = Collections.unmodifiableList(listA07);
                    n0s.A07 = listUnmodifiableList;
                    n0s.A04 = lhl.getString(2132018814);
                    return n0s.A00();
                }
                throw AbstractC10760Rg.A04("Unsupported authentication step type:", strA0i);
            case -1523000326:
                if (strA0i.equals("RECOVER_PIN")) {
                    boolean zEquals4 = "FORGOT_PIN".equals(string3);
                    LHL lhl4 = c46756MOk.A00;
                    String string6 = lhl4.getString(2132022638);
                    String string7 = lhl4.getString(zEquals4 ? 2132022620 : 2132022639);
                    String string8 = lhl4.getString(2132022642);
                    String string9 = lhl4.getString(2132022640);
                    String string10 = lhl4.getString(2132022641);
                    String string11 = lhl4.getString(2132022643);
                    String string12 = lhl4.getString(2132022644);
                    if (string6 == null || string6.length() == 0 || string7 == null || string7.length() == 0 || string8 == null || string8.length() == 0) {
                        throw AnonymousClass001.A0L("The title, subtitle and description of PIN recovery screen should NOT be empty.");
                    }
                    ?? mvn2 = new MVN();
                    mvn2.A06 = string6;
                    mvn2.A05 = string7;
                    mvn2.A01 = string8;
                    mvn2.A00 = string9;
                    mvn2.A04 = string10;
                    mvn2.A02 = string11;
                    mvn2.A03 = string12;
                    c46895MVd2 = mvn2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c46895MVd2;
                }
                throw AbstractC10760Rg.A04("Unsupported authentication step type:", strA0i);
            case -546650078:
                if (strA0i.equals("VERIFY_BIO")) {
                    if ("VERIFY_BIO_TO_DISABLE_BIO_HUB".equals(string5)) {
                        n0b = new N0B();
                        lhl2 = c46756MOk.A00;
                        A00(lhl2, n0b, 2132022616);
                        i12 = 2132022615;
                    } else {
                        boolean zEquals5 = "VERIFY_BIO_TO_PAY".equals(string5);
                        n0b = new N0B();
                        lhl2 = c46756MOk.A00;
                        if (!zEquals5) {
                            A00(lhl2, n0b, 2132022663);
                            string = lhl2.getString(2132022662);
                            n0b.A02 = string;
                            i6 = 2132022648;
                            n0b.A00 = lhl2.getString(i6);
                            return n0b.A00();
                        }
                        A00(lhl2, n0b, 2132022665);
                        i12 = 2132022664;
                    }
                    n0b.A02 = lhl2.getString(i12);
                    i6 = 2132022649;
                    n0b.A00 = lhl2.getString(i6);
                    return n0b.A00();
                }
                throw AbstractC10760Rg.A04("Unsupported authentication step type:", strA0i);
            case -546648707:
                if (strA0i.equals("VERIFY_CVV")) {
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    LinkParams linkParams = new LinkParams();
                    linkParams.A00 = 0;
                    linkParams.A01 = 2132021901;
                    linkParams.A02 = 0;
                    linkParams.A03 = "[[payment_terms_token]]";
                    linkParams.A04 = "https://www.facebook.com/help/pay?ref=learn_more";
                    linkParams.A05 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t3.add(linkParams);
                    LHL lhl5 = c46756MOk.A00;
                    String strA0t = C18N.A0t(lhl5, 2132022612);
                    ImmutableList immutableListA0d = C18N.A0d(arrayListA0t3);
                    int size = immutableListA0d.size();
                    int iA09 = 0;
                    for (int i13 = 0; i13 < size; i13++) {
                        if (((LinkParams) immutableListA0d.get(i13)).A01 != 0) {
                            String str4 = ((LinkParams) immutableListA0d.get(i13)).A03;
                            C24750yX.A0C(str4);
                            strA0t = AbstractC18140lj.A0Y(strA0t, str4, C18N.A0t(lhl5, ((LinkParams) immutableListA0d.get(i13)).A01));
                        }
                    }
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                    int size2 = immutableListA0d.size();
                    while (iA09 < size2) {
                        int i14 = ((LinkParams) immutableListA0d.get(iA09)).A01;
                        LinkParams linkParams2 = (LinkParams) immutableListA0d.get(iA09);
                        if (i14 != 0) {
                            String string13 = lhl5.getString(linkParams2.A01);
                            iA08 = AbstractC18130li.A08(strA0t, string13, 0, false);
                            iA06 = AbstractC22358AkJ.A06(string13);
                        } else {
                            iA08 = linkParams2.A02;
                            iA06 = ((LinkParams) immutableListA0d.get(iA09)).A00;
                        }
                        immutableListA0d.get(iA09);
                        String str5 = ((LinkParams) immutableListA0d.get(iA09)).A04;
                        MT8 mt8 = new MT8();
                        mt8.A00 = iA06;
                        mt8.A01 = iA08;
                        mt8.A02 = str5;
                        iA09 = ECK.A09(mt8, arrayListA0t4, iA09);
                    }
                    List listUnmodifiableList3 = Collections.unmodifiableList(arrayListA0t4);
                    C24750yX.A0C(listUnmodifiableList3);
                    List listUnmodifiableList4 = Collections.unmodifiableList(arrayListA0t5);
                    C24750yX.A0C(listUnmodifiableList4);
                    m7b = new M7B();
                    ((MX3) m7b).A00 = strA0t;
                    m7b.A01 = listUnmodifiableList3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    m7b.A00 = listUnmodifiableList4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    string2 = null;
                    String string14 = lhl5.getString(2132022638);
                    String string15 = lhl5.getString(2132022669);
                    String string16 = lhl5.getString(2132022611);
                    String string17 = lhl5.getString(2132022667);
                    String string18 = lhl5.getString(2132022666);
                    List listUnmodifiableList5 = Collections.unmodifiableList(C24750yX.A07(lhl5.getString(2132022668)));
                    if (string14 == null || string14.length() == 0 || string15 == null || string15.length() == 0 || string16 == null || string16.length() == 0) {
                        throw AnonymousClass001.A0L("The title, subtitle and description of verification screen should NOT be empty.");
                    }
                    C46895MVd c46895MVd4 = new C46895MVd();
                    c46895MVd4.A06 = string14;
                    c46895MVd4.A04 = string15;
                    c46895MVd4.A02 = string16;
                    c46895MVd4.A01 = string18;
                    c46895MVd4.A07 = listUnmodifiableList5;
                    c46895MVd4.A03 = string17;
                    c46895MVd = c46895MVd4;
                    c46895MVd.A05 = string2;
                    c46895MVd.A00 = m7b;
                    c46895MVd2 = c46895MVd;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c46895MVd2;
                }
                throw AbstractC10760Rg.A04("Unsupported authentication step type:", strA0i);
            case -546636625:
                if (strA0i.equals("VERIFY_PIN")) {
                    if (!"CHANGE_PIN_USING_OLD_PIN".equals(string5) && !"VERIFY_PIN_TO_PAY".equals(string5)) {
                        if ("CONNECT_FROM_HUB_PIN_VERIFICATION".equals(string5) || "CONNECT_FROM_CHECKOUT_PIN_VERIFICATION".equals(string5)) {
                            n0s = new N0s();
                            lhl = c46756MOk.A00;
                            A01(lhl, n0s);
                            n0s.A05 = lhl.getString(2132022674);
                            n0s.A03 = lhl.getString(2132022600);
                            i11 = 2132022673;
                        } else {
                            n0s = new N0s();
                            lhl = c46756MOk.A00;
                            A01(lhl, n0s);
                            n0s.A05 = lhl.getString(2132022678);
                            n0s.A03 = lhl.getString(2132022676);
                            n0s.A02 = lhl.getString(2132022675);
                            i11 = 2132022677;
                        }
                        listA07 = C24750yX.A07(lhl.getString(i11));
                        listUnmodifiableList = Collections.unmodifiableList(listA07);
                        n0s.A07 = listUnmodifiableList;
                        n0s.A04 = lhl.getString(2132018814);
                        return n0s.A00();
                    }
                    ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                    lhl = c46756MOk.A00;
                    AbstractC165627oS.A1A(lhl, arrayListA0t6, 2132022682);
                    AbstractC165627oS.A1A(lhl, arrayListA0t6, 2132022683);
                    AbstractC165627oS.A1A(lhl, arrayListA0t6, 2132022686);
                    AbstractC165627oS.A1A(lhl, arrayListA0t6, 2132022684);
                    AbstractC165627oS.A1A(lhl, arrayListA0t6, 2132022681);
                    AbstractC165627oS.A1A(lhl, arrayListA0t6, 2132022685);
                    n0s = new N0s();
                    A01(lhl, n0s);
                    n0s.A05 = lhl.getString(2132022678);
                    boolean zEquals6 = "VERIFY_PIN_TO_PAY".equals(string5);
                    boolean zA02 = NOo.A02();
                    if (zEquals6) {
                        i10 = 2132022680;
                        if (zA02) {
                            i10 = 2132026872;
                        }
                    } else {
                        i10 = 2132022679;
                        if (zA02) {
                            i10 = 2132026871;
                        }
                    }
                    n0s.A03 = lhl.getString(i10);
                    n0s.A02 = lhl.getString(2132022675);
                    listUnmodifiableList = Collections.unmodifiableList(Collections.unmodifiableList(arrayListA0t6));
                    n0s.A07 = listUnmodifiableList;
                    n0s.A04 = lhl.getString(2132018814);
                    return n0s.A00();
                }
                throw AbstractC10760Rg.A04("Unsupported authentication step type:", strA0i);
            case 1374462462:
                if (strA0i.equals("PIN_CREATED")) {
                    lhl = c46756MOk.A00;
                    listA07 = C24750yX.A07(lhl.getString(2132022597));
                    if ("PIN_LOCKED".equals(string3) || "FORGOT_PIN".equals(string3) || "CHANGE_PIN_USING_OLD_PIN".equals(string5)) {
                        n0s = new N0s();
                        A01(lhl, n0s);
                        n0s.A05 = lhl.getString(2132022598);
                        i8 = 2132022635;
                        n0s.A03 = lhl.getString(i8);
                        listUnmodifiableList = Collections.unmodifiableList(listA07);
                        n0s.A07 = listUnmodifiableList;
                        n0s.A04 = lhl.getString(2132018814);
                        return n0s.A00();
                    }
                    n0s = new N0s();
                    A01(lhl, n0s);
                    i9 = 2132022636;
                    n0s.A05 = lhl.getString(i9);
                    i8 = 2132022608;
                    n0s.A03 = lhl.getString(i8);
                    listUnmodifiableList = Collections.unmodifiableList(listA07);
                    n0s.A07 = listUnmodifiableList;
                    n0s.A04 = lhl.getString(2132018814);
                    return n0s.A00();
                }
                throw AbstractC10760Rg.A04("Unsupported authentication step type:", strA0i);
            case 1657309561:
                if (strA0i.equals("VERIFY_PAYPAL")) {
                    m7b = null;
                    LHL lhl6 = c46756MOk.A00;
                    String string19 = lhl6.getString(2132022638);
                    String string20 = lhl6.getString(2132022672);
                    String string21 = lhl6.getString(2132022671);
                    string2 = lhl6.getString(2132022634);
                    String string22 = lhl6.getString(2132022670);
                    if (string19 == null || string19.length() == 0 || string20 == null || string20.length() == 0 || string21 == null || string21.length() == 0) {
                        throw AnonymousClass001.A0L("The title, subtitle and description of verification screen should NOT be empty.");
                    }
                    C46895MVd c46895MVd5 = new C46895MVd();
                    c46895MVd5.A06 = string19;
                    c46895MVd5.A04 = string20;
                    c46895MVd5.A02 = string21;
                    c46895MVd5.A01 = string22;
                    c46895MVd5.A07 = null;
                    c46895MVd5.A03 = null;
                    c46895MVd = c46895MVd5;
                    c46895MVd.A05 = string2;
                    c46895MVd.A00 = m7b;
                    c46895MVd2 = c46895MVd;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c46895MVd2;
                }
                throw AbstractC10760Rg.A04("Unsupported authentication step type:", strA0i);
            case 1840465042:
                if (strA0i.equals("CONFIRMATION_DIALOG")) {
                    if ("CANCEL_OUT_OF_FLOW".equals(string3)) {
                        if ("CONNECT_FROM_HUB_PIN_VERIFICATION".equals(string5) || "CONNECT_FROM_CHECKOUT_PIN_VERIFICATION".equals(string5)) {
                            n0b = new N0B();
                            lhl3 = c46756MOk.A00;
                            A00(lhl3, n0b, 2132022629);
                            n0b.A02 = lhl3.getString(2132022628);
                            i7 = 2132022627;
                        } else if ("CONNECT_FROM_HUB_CVV_VERIFICATION".equals(string5) || "CONNECT_FROM_CHECKOUT_CVV_VERIFICATION".equals(string5)) {
                            n0b = new N0B();
                            lhl3 = c46756MOk.A00;
                            A00(lhl3, n0b, 2132022625);
                            n0b.A02 = lhl3.getString(2132022624);
                            i7 = 2132022623;
                        } else if ("CONNECT_FROM_HUB_PAYPAL_VERIFICATION".equals(string5) || "CONNECT_FROM_CHECKOUT_PAYPAL_VERIFICATION".equals(string5)) {
                            n0b = new N0B();
                            lhl3 = c46756MOk.A00;
                            A00(lhl3, n0b, 2132022632);
                            n0b.A02 = lhl3.getString(2132022631);
                            i3 = 2132022630;
                            n0b.A00 = lhl3.getString(i3);
                            i4 = 2132022614;
                            n0b.A01 = lhl3.getString(i4);
                        } else {
                            n0b = new N0B();
                            lhl3 = c46756MOk.A00;
                            A00(lhl3, n0b, 2132022622);
                            n0b.A02 = lhl3.getString(2132022621);
                            n0b.A00 = lhl3.getString(2132022639);
                            i4 = 2132022647;
                            n0b.A01 = lhl3.getString(i4);
                        }
                        n0b.A00 = lhl3.getString(i7);
                        i4 = 2132022626;
                        n0b.A01 = lhl3.getString(i4);
                    } else {
                        if ("VERIFY_PIN_TO_DISABLE_PIN_HUB".equals(string5)) {
                            LHL lhl7 = c46756MOk.A00;
                            C24750yX.A0G(lhl7, 0);
                            N0B n0b3 = new N0B();
                            A00(lhl7, n0b3, 2132022618);
                            n0b3.A02 = lhl7.getString(2132022617);
                            n0b3.A00 = lhl7.getString(2132022646);
                            n0b3.A01 = lhl7.getString(2132022645);
                            return n0b3.A00();
                        }
                        if ("UNABLE_TO_CONNECT_FROM_CHECKOUT".equals(string5)) {
                            n0b = new N0B();
                            lhl2 = c46756MOk.A00;
                            A00(lhl2, n0b, 2132022659);
                            i5 = 2132022660;
                        } else if ("UNABLE_TO_CONNECT_FROM_HUB".equals(string5)) {
                            n0b = new N0B();
                            lhl2 = c46756MOk.A00;
                            A00(lhl2, n0b, 2132022659);
                            i5 = 2132022661;
                        } else {
                            if ("CONNECT_WITH_CVV_AFTER_PIN_FAILURE_FROM_CHECKOUT_DIALOG".equals(string5) || "CONNECT_WITH_CVV_AFTER_PIN_FAILURE_FROM_HUB_DIALOG".equals(string5)) {
                                n0b = new N0B();
                                lhl3 = c46756MOk.A00;
                                A00(lhl3, n0b, 2132022602);
                                n0b.A02 = lhl3.getString(2132022601);
                                i3 = 2132022603;
                            } else if ("CONNECT_WITH_PAYPAL_AFTER_PIN_FAILURE_FROM_CHECKOUT_DIALOG".equals(string5) || "CONNECT_WITH_PAYPAL_AFTER_PIN_FAILURE_FROM_HUB_DIALOG".equals(string5)) {
                                n0b = new N0B();
                                lhl3 = c46756MOk.A00;
                                A00(lhl3, n0b, 2132022606);
                                n0b.A02 = lhl3.getString(2132022605);
                                i3 = 2132022604;
                            } else {
                                n0b = new N0B();
                                lhl3 = c46756MOk.A00;
                                A00(lhl3, n0b, 2132022658);
                                n0b.A02 = lhl3.getString(2132022657);
                                n0b.A00 = lhl3.getString(2132022607);
                                i4 = 2132022645;
                                n0b.A01 = lhl3.getString(i4);
                            }
                            n0b.A00 = lhl3.getString(i3);
                            i4 = 2132022614;
                            n0b.A01 = lhl3.getString(i4);
                        }
                        n0b.A02 = lhl2.getString(i5);
                        i6 = 2132018809;
                        n0b.A00 = lhl2.getString(i6);
                    }
                    return n0b.A00();
                }
                throw AbstractC10760Rg.A04("Unsupported authentication step type:", strA0i);
            case 1855579941:
                if (strA0i.equals("CREATE_BIO")) {
                    n0b = new N0B();
                    lhl2 = c46756MOk.A00;
                    A00(lhl2, n0b, 2132022663);
                    string = lhl2.getString(2132022662);
                    n0b.A02 = string;
                    i6 = 2132022648;
                    n0b.A00 = lhl2.getString(i6);
                    return n0b.A00();
                }
                throw AbstractC10760Rg.A04("Unsupported authentication step type:", strA0i);
            case 1855593394:
                if (strA0i.equals("CREATE_PIN")) {
                    if ("PIN_LOCKED".equals(string3) || "FORGOT_PIN".equals(string3)) {
                        n0s = new N0s();
                        lhl = c46756MOk.A00;
                        A01(lhl, n0s);
                        i = 2132022639;
                    } else {
                        boolean zEquals7 = "CHANGE_PIN_USING_OLD_PIN".equals(string5);
                        n0s = new N0s();
                        lhl = c46756MOk.A00;
                        A01(lhl, n0s);
                        if (!zEquals7) {
                            n0s.A05 = lhl.getString(2132022607);
                            i2 = 2132022608;
                            n0s.A03 = lhl.getString(i2);
                            n0s.A04 = lhl.getString(2132018814);
                            return n0s.A00();
                        }
                        i = 2132022609;
                    }
                    n0s.A05 = lhl.getString(i);
                    i2 = 2132022610;
                    n0s.A03 = lhl.getString(i2);
                    n0s.A04 = lhl.getString(2132018814);
                    return n0s.A00();
                }
                throw AbstractC10760Rg.A04("Unsupported authentication step type:", strA0i);
            default:
                throw AbstractC10760Rg.A04("Unsupported authentication step type:", strA0i);
        }
    }
}
