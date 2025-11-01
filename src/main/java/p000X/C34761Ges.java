package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.commerceinforows.MessengerThreadSettingsCommerceInfoRows;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ges, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34761Ges implements HQT {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C4H2 A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public C1YE A07;
    public HRZ A08;
    public InterfaceC30126E9m A09;
    public HPU A0A;
    public InterfaceC30127E9n A0B;
    public MigColorScheme A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public C31759Es8 A0G;
    public ImmutableList A0H;
    public MessengerThreadSettingsCommerceInfoRows A0I;
    public Object A0J;
    public String[] A0K;

    public static final C35532Gtv A00(EnumC34131dQ enumC34131dQ, InterfaceC162297iV interfaceC162297iV, UBW ubw, MigColorScheme migColorScheme, Integer num, String str) {
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        InterfaceC162287iU interfaceC162287iUA00 = num == null ? AbstractC113435Tt.A00(str) : AbstractC1083856y.A01(str, num.intValue());
        DAl dAl = new DAl();
        dAl.A00 = MessengerThreadSettingsCommerceInfoRows.A06 + AbstractC165607oQ.A06(enumC34131dQ);
        int iA04 = c45761zkA0O.A04(enumC34131dQ);
        int iBHB = migColorScheme.BHB();
        int iB7P = migColorScheme.B7P();
        C5DC c5dc = new C5DC();
        c5dc.A02 = iA04;
        c5dc.A01 = iB7P;
        c5dc.A00 = iBHB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        dAl.A03 = c5dc;
        dAl.A07 = migColorScheme;
        dAl.A04 = ubw;
        if (interfaceC162287iUA00 != null) {
            dAl.A01 = interfaceC162287iUA00;
        }
        if (interfaceC162297iV != null) {
            dAl.A02 = interfaceC162297iV;
        }
        InterfaceC163557ke interfaceC163557keA05 = dAl.A05();
        C24750yX.A0C(interfaceC163557keA05);
        return new C35532Gtv(interfaceC163557keA05, FND.A1z);
    }

    public static final C35532Gtv A01(EnumC34131dQ enumC34131dQ, MigColorScheme migColorScheme, String str) {
        return A00(enumC34131dQ, null, null, migColorScheme, null, str);
    }

    public static void A02(EnumC34131dQ enumC34131dQ, MessengerThreadSettingsCommerceInfoRows messengerThreadSettingsCommerceInfoRows, Object obj, String str, Map map) {
        map.put(obj, A01(enumC34131dQ, messengerThreadSettingsCommerceInfoRows.A04, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007e A[Catch: Exception -> 0x0083, all -> 0x0089, TryCatch #1 {Exception -> 0x0083, blocks: (B:5:0x0015, B:7:0x0019, B:9:0x001f, B:17:0x0039, B:19:0x0049, B:21:0x0051, B:23:0x0080, B:22:0x007e, B:10:0x0024, B:12:0x002a, B:14:0x002e, B:15:0x0033), top: B:35:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A07;
            String strA00 = AbstractC93724aA.A00(2);
            c1ye.A02("messaging.business.bmcconsiderationgrowth.sellerprofile.commerceinforows.MessengerThreadSettingsCommerceInfoRows");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182878j6.A00 != i || (bool = AbstractC182878j6.A01) == null) ? AbstractC182878j6.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C33901cz c33901cz = this.A0F;
                        C24750yX.A0G(c33901cz, 0);
                        if (((C32825Fcs) c33901cz.A01(C32825Fcs.class)) == null || !AbstractC34385GLa.A00(EnumC32496FMo.INFO, c33901cz)) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = this.A01;
                            ThreadKey threadKey = this.A05;
                            MigColorScheme migColorScheme = this.A0C;
                            FbUserSession fbUserSession = this.A03;
                            AbstractC93764aE.A0k(2, context, threadKey, migColorScheme);
                            C24750yX.A0G(fbUserSession, 5);
                            MessengerThreadSettingsCommerceInfoRows messengerThreadSettingsCommerceInfoRows = new MessengerThreadSettingsCommerceInfoRows();
                            messengerThreadSettingsCommerceInfoRows.A05 = c33901cz;
                            messengerThreadSettingsCommerceInfoRows.A00 = context;
                            messengerThreadSettingsCommerceInfoRows.A03 = threadKey;
                            messengerThreadSettingsCommerceInfoRows.A04 = migColorScheme;
                            messengerThreadSettingsCommerceInfoRows.A01 = fbUserSession;
                            messengerThreadSettingsCommerceInfoRows.A02 = AbstractC165607oQ.A0Q();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0I = messengerThreadSettingsCommerceInfoRows;
                            obj = C1Y5.A02;
                        }
                        this.A0J = obj;
                    }
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.HQT
    public String[] B1f() {
        String[] strArr = this.A0K;
        if (strArr == null) {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A03() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            strArr = new String[i2];
            if (A03()) {
                strArr[0] = "commerce_info";
            }
            this.A0K = strArr;
        }
        return strArr;
    }

    @Override // p000X.HQT
    public HO0 BBK(String str) {
        C18N.A19();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRow");
        c1ye.A00();
        return null;
    }

    @Override // p000X.HQT
    public ImmutableList BBQ(String str) {
        String str2;
        String str3;
        String str4;
        Uri uri;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        C32697FYd c32697FYd;
        String str11;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A07;
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRows");
        try {
            if (!str.equals("commerce_info") || !A03()) {
                return null;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.business.bmcconsiderationgrowth.sellerprofile.commerceinforows.MessengerThreadSettingsCommerceInfoRows", "getRows");
            try {
                try {
                    MessengerThreadSettingsCommerceInfoRows messengerThreadSettingsCommerceInfoRows = this.A0I;
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    C33901cz c33901cz = messengerThreadSettingsCommerceInfoRows.A05;
                    C32825Fcs c32825Fcs = (C32825Fcs) c33901cz.A02(null, C32825Fcs.class);
                    if (c32825Fcs != null) {
                        ImmutableList immutableList = c32825Fcs.A02;
                        Set setA0x = AbstractC12100Xa.A0x(immutableList);
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        EnumC32501FMt enumC32501FMt = EnumC32501FMt.DESCRIPTION;
                        if (setA0x.contains(enumC32501FMt) && (c32697FYd = (C32697FYd) c33901cz.A02(null, C32697FYd.class)) != null && (str11 = c32697FYd.A01) != null && str11.length() != 0) {
                            A02(EnumC34131dQ.A4U, messengerThreadSettingsCommerceInfoRows, enumC32501FMt, str11, linkedHashMapA10);
                        }
                        EnumC32501FMt enumC32501FMt2 = EnumC32501FMt.TENURE;
                        if (setA0x.contains(enumC32501FMt2) && (str10 = c32825Fcs.A0D) != null && str10.length() != 0) {
                            A02(EnumC34131dQ.A4v, messengerThreadSettingsCommerceInfoRows, enumC32501FMt2, str10, linkedHashMapA10);
                        }
                        EnumC32501FMt enumC32501FMt3 = EnumC32501FMt.ADDRESS;
                        if (setA0x.contains(enumC32501FMt3) && (str9 = c32825Fcs.A08) != null && str9.length() != 0) {
                            A02(EnumC34131dQ.A5l, messengerThreadSettingsCommerceInfoRows, enumC32501FMt3, str9, linkedHashMapA10);
                        }
                        EnumC32501FMt enumC32501FMt4 = EnumC32501FMt.HOURS;
                        if (setA0x.contains(enumC32501FMt4) && (str8 = c32825Fcs.A09) != null && str8.length() != 0) {
                            A02(EnumC34131dQ.A22, messengerThreadSettingsCommerceInfoRows, enumC32501FMt4, str8, linkedHashMapA10);
                        }
                        EnumC32501FMt enumC32501FMt5 = EnumC32501FMt.LIKES;
                        if (setA0x.contains(enumC32501FMt5) && (str7 = c32825Fcs.A0A) != null && str7.length() != 0) {
                            A02(EnumC34131dQ.A4h, messengerThreadSettingsCommerceInfoRows, enumC32501FMt5, str7, linkedHashMapA10);
                        }
                        EnumC32501FMt enumC32501FMt6 = EnumC32501FMt.FRIENDED_FANS;
                        if (setA0x.contains(enumC32501FMt6) && (str6 = c32825Fcs.A07) != null && str6.length() != 0) {
                            MigColorScheme migColorScheme = messengerThreadSettingsCommerceInfoRows.A04;
                            String strA15 = AbstractC93734aB.A15(messengerThreadSettingsCommerceInfoRows.A03);
                            C24750yX.A0G(migColorScheme, 1);
                            C110055Dw c110055Dw = new C110055Dw();
                            c110055Dw.A01 = migColorScheme;
                            c110055Dw.A02 = strA15;
                            c110055Dw.A00 = c32825Fcs;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            linkedHashMapA10.put(enumC32501FMt6, A00(EnumC34131dQ.A3d, c110055Dw, null, migColorScheme, null, str6));
                        }
                        EnumC32501FMt enumC32501FMt7 = EnumC32501FMt.RATING;
                        if (setA0x.contains(enumC32501FMt7) && (str5 = c32825Fcs.A0C) != null && str5.length() != 0) {
                            A02(EnumC34131dQ.A73, messengerThreadSettingsCommerceInfoRows, enumC32501FMt7, str5, linkedHashMapA10);
                        }
                        EnumC32501FMt enumC32501FMt8 = EnumC32501FMt.WEBSITE;
                        if (setA0x.contains(enumC32501FMt8) && (uri = c32825Fcs.A00) != null) {
                            String strA03 = C24750yX.A03(uri);
                            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A44;
                            MigColorScheme migColorScheme2 = messengerThreadSettingsCommerceInfoRows.A04;
                            linkedHashMapA10.put(enumC32501FMt8, A00(enumC34131dQ, null, new Gv2(uri, messengerThreadSettingsCommerceInfoRows, 6), migColorScheme2, Integer.valueOf(migColorScheme2.Ac0()), strA03));
                        }
                        EnumC32501FMt enumC32501FMt9 = EnumC32501FMt.PRICE_RANGE;
                        if (setA0x.contains(enumC32501FMt9) && (str4 = c32825Fcs.A0B) != null && str4.length() != 0) {
                            A02(EnumC34131dQ.A2T, messengerThreadSettingsCommerceInfoRows, enumC32501FMt9, str4, linkedHashMapA10);
                        }
                        EnumC32501FMt enumC32501FMt10 = EnumC32501FMt.CMS_ADDRESS;
                        if (setA0x.contains(enumC32501FMt10) && (str3 = c32825Fcs.A05) != null && str3.length() != 0) {
                            A02(EnumC34131dQ.A5l, messengerThreadSettingsCommerceInfoRows, enumC32501FMt10, str3, linkedHashMapA10);
                        }
                        EnumC32501FMt enumC32501FMt11 = EnumC32501FMt.CMS_EMAIL;
                        if (setA0x.contains(enumC32501FMt11) && (str2 = c32825Fcs.A06) != null && str2.length() != 0) {
                            A02(EnumC34131dQ.A2t, messengerThreadSettingsCommerceInfoRows, enumC32501FMt11, str2, linkedHashMapA10);
                        }
                        C4GG c4ggA0e = C18N.A0e(immutableList);
                        while (c4ggA0e.hasNext()) {
                            Object next = c4ggA0e.next();
                            if (linkedHashMapA10.containsKey(next)) {
                                builderA0x.add(linkedHashMapA10.get(next));
                            }
                        }
                    }
                    return C1C4.A01(builderA0x);
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.HQT
    public C31788EtO BPD(String str) {
        C18N.A19();
        return ECI.A0g(this.A07);
    }
}
