package com.facebook.messaging.modularsync.networkfetcher;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC62092re;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C1TG;
import p000X.C22494AmY;
import p000X.C24750yX;
import p000X.C29007Dkx;
import p000X.C29008Dky;
import p000X.C29012Dl3;
import p000X.C2C4;
import p000X.C30265EFs;
import p000X.C45843Ll8;
import p000X.C46070LpX;
import p000X.C46071LpY;
import p000X.C4GJ;
import p000X.C57137Sgj;
import p000X.C5U2;
import p000X.C77013hp;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import p000X.L8H;
import p000X.MSS;
import p000X.Ns8;
import p000X.QTL;
import p000X.SXV;
import p000X.U6v;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MessengerMsysDbNetworkFetcher {
    public int A00;
    public FbUserSession A01;
    public MsysSnapshotWaiter A02;
    public C57137Sgj A03;
    public MessengerPerUserMsysMailbox A04;
    public C4GJ A05;
    public AccountSession A06;
    public C1TG A07;
    public U6v A08;

    public static final C46071LpY A00(C45843Ll8 c45843Ll8) throws NumberFormatException {
        C24750yX.A0G(c45843Ll8, 0);
        byte[] bArrA09 = QTL.A00(c45843Ll8).A09();
        String strA0m = c45843Ll8.A0m();
        if (strA0m == null) {
            strA0m = "";
        }
        String strA0t = c45843Ll8.A0t(-719065162);
        if (strA0t == null) {
            strA0t = "";
        }
        long j = Long.parseLong(strA0t);
        Enum enumA0h = c45843Ll8.A0h(SXV.A02, -1268966290);
        C24750yX.A0C(enumA0h);
        String strA04 = C24750yX.A04(((SXV) enumA0h).name());
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 5);
        C46071LpY c46071LpY = new C46071LpY();
        c46071LpY.A03 = strA0m;
        c46071LpY.A00 = j;
        c46071LpY.A01 = strA04;
        c46071LpY.A05 = bArrA09;
        c46071LpY.A04 = c17700kr;
        c46071LpY.A02 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46071LpY;
    }

    public static final Object A01(MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C2C4 c2c4 = new C2C4();
        C1TG c1tg = messengerMsysDbNetworkFetcher.A07;
        List listA07 = C24750yX.A07(str);
        List listA072 = C24750yX.A07(new Integer(0));
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1tg, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C30265EFs(mailboxFutureImplA04, c1tg, listA07, listA072, 12), false);
        L8H.A00(mailboxFutureImplA04, c2c4, 12);
        return c2c4.AAi(interfaceC09350Kg);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A02(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        Object c2c4;
        Object c29012Dl3;
        MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher;
        C45843Ll8 c45843Ll8;
        C45843Ll8 c45843Ll82;
        String str2 = str;
        if (C29008Dky.A02(14, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 14);
            }
        }
        Object objA01 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            c2c4 = new C2C4();
            c29012Dl3 = new C29012Dl3(this, c2c4, str2, null, 1);
            this.A03.A01.add(c29012Dl3);
            c29008Dky.A01 = this;
            C29008Dky.A00(str, c2c4, c29012Dl3, c29008Dky, 1);
            objA01 = A01(this, str, c29008Dky);
            if (objA01 != c0ay) {
                messengerMsysDbNetworkFetcher = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            c45843Ll82 = (C45843Ll8) c29008Dky.A04;
            c29012Dl3 = c29008Dky.A03;
            str2 = (String) c29008Dky.A02;
            messengerMsysDbNetworkFetcher = (MessengerMsysDbNetworkFetcher) c29008Dky.A01;
            try {
                C0AX.A01(objA01);
                c45843Ll8 = (C45843Ll8) objA01;
            } catch (C77013hp unused) {
                String strA0R = AbstractC10760Rg.A0R("MessengerMsysDbNetworkFetcher[syncGroupId=", ']', messengerMsysDbNetworkFetcher.A00);
                C24750yX.A0G(strA0R, 0);
                C18960nH.A0F(strA0R, "Failed thread fetch: waiting for msys TPQ timed out");
                c45843Ll8 = c45843Ll82;
                C57137Sgj c57137Sgj = messengerMsysDbNetworkFetcher.A03;
                C24750yX.A0G(c29012Dl3, 0);
                c57137Sgj.A01.remove(c29012Dl3);
                if (c45843Ll8 == null) {
                }
            }
            C57137Sgj c57137Sgj2 = messengerMsysDbNetworkFetcher.A03;
            C24750yX.A0G(c29012Dl3, 0);
            c57137Sgj2.A01.remove(c29012Dl3);
            if (c45843Ll8 == null) {
                return A00(c45843Ll8);
            }
            String strA0R2 = AbstractC10760Rg.A0R("MessengerMsysDbNetworkFetcher[syncGroupId=", ']', messengerMsysDbNetworkFetcher.A00);
            String strA0Z = AbstractC10760Rg.A0Z("Failed snapshot fetch: did not find authoritative thread with id=", str2);
            C24750yX.A0G(strA0R2, 0);
            C24750yX.A0G(strA0Z, 1);
            C18960nH.A0F(strA0R2, strA0Z);
            return null;
        }
        c29012Dl3 = c29008Dky.A04;
        c2c4 = c29008Dky.A03;
        str2 = (String) c29008Dky.A02;
        messengerMsysDbNetworkFetcher = (MessengerMsysDbNetworkFetcher) c29008Dky.A01;
        C0AX.A01(objA01);
        c45843Ll8 = (C45843Ll8) objA01;
        if (c45843Ll8 == null) {
            try {
                C22494AmY c22494AmY = new C22494AmY(c2c4, null, 38);
                c29008Dky.A01 = messengerMsysDbNetworkFetcher;
                C29008Dky.A00(str2, c29012Dl3, c45843Ll8, c29008Dky, 2);
                Object objA00 = C5U2.A00(c29008Dky, c22494AmY, 10000L);
                if (objA00 != c0ay) {
                    c45843Ll82 = c45843Ll8;
                    objA01 = objA00;
                    c45843Ll8 = (C45843Ll8) objA01;
                }
                return c0ay;
            } catch (C77013hp unused2) {
                c45843Ll82 = c45843Ll8;
                String strA0R3 = AbstractC10760Rg.A0R("MessengerMsysDbNetworkFetcher[syncGroupId=", ']', messengerMsysDbNetworkFetcher.A00);
                C24750yX.A0G(strA0R3, 0);
                C18960nH.A0F(strA0R3, "Failed thread fetch: waiting for msys TPQ timed out");
                c45843Ll8 = c45843Ll82;
                C57137Sgj c57137Sgj22 = messengerMsysDbNetworkFetcher.A03;
                C24750yX.A0G(c29012Dl3, 0);
                c57137Sgj22.A01.remove(c29012Dl3);
                if (c45843Ll8 == null) {
                }
            }
        }
        C57137Sgj c57137Sgj222 = messengerMsysDbNetworkFetcher.A03;
        C24750yX.A0G(c29012Dl3, 0);
        c57137Sgj222.A01.remove(c29012Dl3);
        if (c45843Ll8 == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00e4, code lost:
    
        if (r8 != r4) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher;
        Integer num;
        String str2 = str;
        if (C29007Dkx.A03(22, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 22);
            }
        }
        Object objAAi = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objAAi);
            try {
                C22494AmY c22494AmY = new C22494AmY(this, null, 37);
                c29007Dkx.A01 = this;
                c29007Dkx.A02 = str2;
                c29007Dkx.A00 = 1;
                if (C5U2.A00(c29007Dkx, c22494AmY, 10000L) != c0ay) {
                    messengerMsysDbNetworkFetcher = this;
                    C2C4 c2c4 = new C2C4();
                    C1TG c1tg = messengerMsysDbNetworkFetcher.A07;
                    Integer num2 = new Integer(messengerMsysDbNetworkFetcher.A00);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1tg, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new Ns8(c1tg, mailboxFutureImplA04, num2, str2, 8), false);
                    L8H.A00(mailboxFutureImplA04, c2c4, 13);
                    c29007Dkx.A01 = messengerMsysDbNetworkFetcher;
                    c29007Dkx.A02 = null;
                    c29007Dkx.A00 = 2;
                    objAAi = c2c4.AAi(c29007Dkx);
                }
                return c0ay;
            } catch (C77013hp unused) {
                messengerMsysDbNetworkFetcher = this;
                String strA0R = AbstractC10760Rg.A0R("MessengerMsysDbNetworkFetcher[syncGroupId=", ']', messengerMsysDbNetworkFetcher.A00);
                C24750yX.A0I(strA0R, "Failed snapshot fetch: waiting for msys snapshot timed out");
                C18960nH.A0E(strA0R, "Failed snapshot fetch: waiting for msys snapshot timed out");
                return null;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            messengerMsysDbNetworkFetcher = (MessengerMsysDbNetworkFetcher) c29007Dkx.A01;
            C0AX.A01(objAAi);
            MSS mss = (MSS) objAAi;
            List list = mss.A02;
            if (list != null && (num = mss.A00) != null) {
                int iIntValue = num.intValue();
                Long l = mss.A01;
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (iIntValue == 2 && jLongValue >= 0) {
                        String strA0R2 = AbstractC10760Rg.A0R("MessengerMsysDbNetworkFetcher[syncGroupId=", ']', messengerMsysDbNetworkFetcher.A00);
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Successful snapshot fetch: msys snapshot had status=");
                        sbA0k.append(iIntValue);
                        sbA0k.append(" seqId=");
                        sbA0k.append(jLongValue);
                        C24750yX.A0I(strA0R2, sbA0k.toString());
                        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayListA1R.add(A00((C45843Ll8) it.next()));
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Boolean boolA0g = C18N.A0g();
                        C46070LpX c46070LpX = new C46070LpX();
                        c46070LpX.A01 = jLongValue;
                        c46070LpX.A00 = jCurrentTimeMillis;
                        c46070LpX.A02 = boolA0g;
                        c46070LpX.A03 = arrayListA1R;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c46070LpX;
                    }
                    String strA0R3 = AbstractC10760Rg.A0R("MessengerMsysDbNetworkFetcher[syncGroupId=", ']', messengerMsysDbNetworkFetcher.A00);
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Failed snapshot fetch: msys snapshot had status=");
                    sbA0k2.append(iIntValue);
                    sbA0k2.append(" seqId=");
                    sbA0k2.append(jLongValue);
                    String string = sbA0k2.toString();
                    AbstractC93754aD.A1N(strA0R3, string, 1);
                    C18960nH.A0F(strA0R3, string);
                }
            }
            return null;
        }
        str2 = (String) c29007Dkx.A02;
        messengerMsysDbNetworkFetcher = (MessengerMsysDbNetworkFetcher) c29007Dkx.A01;
        try {
            C0AX.A01(objAAi);
            C2C4 c2c42 = new C2C4();
            C1TG c1tg2 = messengerMsysDbNetworkFetcher.A07;
            Integer num22 = new Integer(messengerMsysDbNetworkFetcher.A00);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c1tg2, 0);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
            C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, new Ns8(c1tg2, mailboxFutureImplA042, num22, str2, 8), false);
            L8H.A00(mailboxFutureImplA042, c2c42, 13);
            c29007Dkx.A01 = messengerMsysDbNetworkFetcher;
            c29007Dkx.A02 = null;
            c29007Dkx.A00 = 2;
            objAAi = c2c42.AAi(c29007Dkx);
        } catch (C77013hp unused2) {
            String strA0R4 = AbstractC10760Rg.A0R("MessengerMsysDbNetworkFetcher[syncGroupId=", ']', messengerMsysDbNetworkFetcher.A00);
            C24750yX.A0I(strA0R4, "Failed snapshot fetch: waiting for msys snapshot timed out");
            C18960nH.A0E(strA0R4, "Failed snapshot fetch: waiting for msys snapshot timed out");
            return null;
        }
    }
}
