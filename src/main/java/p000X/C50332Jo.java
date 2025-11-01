package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.2Jo */
/* loaded from: classes2.dex */
public final class C50332Jo {
    public List A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final FbUserSession A09;

    public C50332Jo(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A09 = fbUserSession;
        this.A08 = C273318u.A00(67523);
        this.A03 = C273518x.A00(67424);
        this.A07 = C273518x.A00(68201);
        this.A02 = C273518x.A00(67219);
        this.A05 = C273518x.A00(67803);
        this.A01 = C273518x.A00(67762);
        this.A04 = C273318u.A00(67996);
        this.A06 = C273318u.A00(68418);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList A00() {
        ArrayList arrayList = new ArrayList(A01());
        C31451Su c31451Su = (C31451Su) this.A05.A00.get();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C24620yF c24620yF = BackgroundStartupDetector.Companion;
        if (c24620yF.A07()) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            if (!mobileConfigUnsafeContext.Ac4(36313287063444435L) || (mobileConfigUnsafeContext.Ac4(36313287063641045L) && (c31451Su.A01 == 0 || C273418w.A01(c31451Su.A02) - c31451Su.A01 >= 20000))) {
                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321056658572521L);
                int i = 1;
                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323569214509388L) && BackgroundStartupDetector.isBackgroundedNotYetResumed) {
                    arrayList.remove(Integer.valueOf(i));
                    if (!zAc4) {
                    }
                    arrayList.remove((Object) 95);
                } else if (!c24620yF.A07()) {
                    arrayList.remove((Object) 1);
                    i = EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1;
                    arrayList.remove(Integer.valueOf(i));
                    if (!zAc4) {
                        arrayList.remove((Object) 2);
                    }
                    arrayList.remove((Object) 95);
                }
            } else if (mobileConfigUnsafeContext.Ac4(36313287063575508L)) {
                String str = C08600Gd.A00.A09;
                if (str != null) {
                    String[] strArr = c31451Su.A04;
                    int i2 = 0;
                    while (!AbstractC18130li.A0V(str, strArr[i2], false)) {
                        i2++;
                        if (i2 >= 2) {
                            boolean zAc42 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321056658572521L);
                            int i3 = 1;
                            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323569214509388L)) {
                                if (!c24620yF.A07()) {
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x034d A[Catch: all -> 0x0401, TryCatch #0 {, blocks: (B:56:0x0001, B:58:0x0005, B:60:0x025b, B:61:0x0264, B:63:0x02c0, B:64:0x02c8, B:66:0x02d9, B:67:0x02e1, B:69:0x02f1, B:71:0x0305, B:72:0x030e, B:74:0x031f, B:75:0x0328, B:77:0x0335, B:80:0x0347, B:82:0x034d, B:83:0x0356, B:85:0x0388, B:86:0x0391, B:88:0x03a1, B:89:0x03aa, B:91:0x03c2, B:92:0x03cb, B:94:0x03d8, B:95:0x03e1, B:97:0x03f4, B:98:0x03fd, B:79:0x033e), top: B:104:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0388 A[Catch: all -> 0x0401, TryCatch #0 {, blocks: (B:56:0x0001, B:58:0x0005, B:60:0x025b, B:61:0x0264, B:63:0x02c0, B:64:0x02c8, B:66:0x02d9, B:67:0x02e1, B:69:0x02f1, B:71:0x0305, B:72:0x030e, B:74:0x031f, B:75:0x0328, B:77:0x0335, B:80:0x0347, B:82:0x034d, B:83:0x0356, B:85:0x0388, B:86:0x0391, B:88:0x03a1, B:89:0x03aa, B:91:0x03c2, B:92:0x03cb, B:94:0x03d8, B:95:0x03e1, B:97:0x03f4, B:98:0x03fd, B:79:0x033e), top: B:104:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03a1 A[Catch: all -> 0x0401, TryCatch #0 {, blocks: (B:56:0x0001, B:58:0x0005, B:60:0x025b, B:61:0x0264, B:63:0x02c0, B:64:0x02c8, B:66:0x02d9, B:67:0x02e1, B:69:0x02f1, B:71:0x0305, B:72:0x030e, B:74:0x031f, B:75:0x0328, B:77:0x0335, B:80:0x0347, B:82:0x034d, B:83:0x0356, B:85:0x0388, B:86:0x0391, B:88:0x03a1, B:89:0x03aa, B:91:0x03c2, B:92:0x03cb, B:94:0x03d8, B:95:0x03e1, B:97:0x03f4, B:98:0x03fd, B:79:0x033e), top: B:104:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03c2 A[Catch: all -> 0x0401, TryCatch #0 {, blocks: (B:56:0x0001, B:58:0x0005, B:60:0x025b, B:61:0x0264, B:63:0x02c0, B:64:0x02c8, B:66:0x02d9, B:67:0x02e1, B:69:0x02f1, B:71:0x0305, B:72:0x030e, B:74:0x031f, B:75:0x0328, B:77:0x0335, B:80:0x0347, B:82:0x034d, B:83:0x0356, B:85:0x0388, B:86:0x0391, B:88:0x03a1, B:89:0x03aa, B:91:0x03c2, B:92:0x03cb, B:94:0x03d8, B:95:0x03e1, B:97:0x03f4, B:98:0x03fd, B:79:0x033e), top: B:104:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03d8 A[Catch: all -> 0x0401, TryCatch #0 {, blocks: (B:56:0x0001, B:58:0x0005, B:60:0x025b, B:61:0x0264, B:63:0x02c0, B:64:0x02c8, B:66:0x02d9, B:67:0x02e1, B:69:0x02f1, B:71:0x0305, B:72:0x030e, B:74:0x031f, B:75:0x0328, B:77:0x0335, B:80:0x0347, B:82:0x034d, B:83:0x0356, B:85:0x0388, B:86:0x0391, B:88:0x03a1, B:89:0x03aa, B:91:0x03c2, B:92:0x03cb, B:94:0x03d8, B:95:0x03e1, B:97:0x03f4, B:98:0x03fd, B:79:0x033e), top: B:104:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03f4 A[Catch: all -> 0x0401, TryCatch #0 {, blocks: (B:56:0x0001, B:58:0x0005, B:60:0x025b, B:61:0x0264, B:63:0x02c0, B:64:0x02c8, B:66:0x02d9, B:67:0x02e1, B:69:0x02f1, B:71:0x0305, B:72:0x030e, B:74:0x031f, B:75:0x0328, B:77:0x0335, B:80:0x0347, B:82:0x034d, B:83:0x0356, B:85:0x0388, B:86:0x0391, B:88:0x03a1, B:89:0x03aa, B:91:0x03c2, B:92:0x03cb, B:94:0x03d8, B:95:0x03e1, B:97:0x03f4, B:98:0x03fd, B:79:0x033e), top: B:104:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized List A01() {
        List list;
        InterfaceC90164Io interfaceC90164IoA06;
        C1DO c1do;
        List list2 = this.A00;
        list = list2;
        if (list2 == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(2);
            arrayList.add(7);
            arrayList.add(10);
            arrayList.add(16);
            arrayList.add(30);
            arrayList.add(44);
            arrayList.add(106);
            arrayList.add(118);
            arrayList.add(131);
            arrayList.add(132);
            arrayList.add(133);
            arrayList.add(140);
            arrayList.add(141);
            arrayList.add(142);
            arrayList.add(143);
            arrayList.add(148);
            arrayList.add(149);
            arrayList.add(Integer.valueOf(MapboxConstants.ANIMATION_DURATION_SHORT));
            arrayList.add(151);
            arrayList.add(152);
            arrayList.add(153);
            arrayList.add(154);
            arrayList.add(155);
            arrayList.add(156);
            arrayList.add(157);
            arrayList.add(158);
            arrayList.add(159);
            arrayList.add(160);
            arrayList.add(161);
            arrayList.add(162);
            arrayList.add(163);
            arrayList.add(164);
            arrayList.add(165);
            arrayList.add(166);
            arrayList.add(167);
            arrayList.add(168);
            arrayList.add(169);
            arrayList.add(170);
            arrayList.add(171);
            arrayList.add(172);
            arrayList.add(173);
            arrayList.add(174);
            arrayList.add(175);
            arrayList.add(176);
            arrayList.add(177);
            arrayList.add(178);
            arrayList.add(179);
            arrayList.add(180);
            arrayList.add(181);
            arrayList.add(182);
            arrayList.add(183);
            arrayList.add(184);
            arrayList.add(185);
            arrayList.add(186);
            arrayList.add(187);
            arrayList.add(188);
            arrayList.add(189);
            arrayList.add(190);
            arrayList.add(191);
            arrayList.add(66);
            arrayList.add(196);
            arrayList.add(197);
            arrayList.add(202);
            arrayList.add(35);
            FbUserSession fbUserSession = this.A09;
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320189075177531L)) {
                arrayList.add(145);
            }
            arrayList.add(12);
            arrayList.add(27);
            C0M4 c0m4 = this.A03.A00;
            c0m4.get();
            arrayList.add(1);
            arrayList.add(Integer.valueOf(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
            c0m4.get();
            arrayList.add(47);
            c0m4.get();
            arrayList.add(28);
            arrayList.add(95);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313892653178784L)) {
                arrayList.add(6);
            }
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315838273300799L)) {
                arrayList.add(5);
            }
            C0M4 c0m42 = this.A08.A00;
            if (((C30341Nf) c0m42.get()).A0F(fbUserSession)) {
                c0m42.get();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310856116471393L)) {
                    arrayList.add(73);
                }
            }
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342159096595360282L)) {
                arrayList.add(25);
            }
            C0M4 c0m43 = this.A07.A00;
            c0m43.get();
            if (!C31351Sk.A03(fbUserSession)) {
                c0m43.get();
                if (C31351Sk.A00()) {
                }
                if (AbstractC50342Jp.A01(fbUserSession)) {
                    arrayList.add(122);
                }
                arrayList.add(9);
                arrayList.add(89);
                interfaceC90164IoA06 = ((AnonymousClass223) this.A02.A00.get()).A06();
                c1do = C1DO.A07;
                C24750yX.A0D(c1do);
                if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 2342158735823153154L)) {
                    arrayList.add(198);
                }
                if (((C34781ei) this.A01.A00.get()).A0w()) {
                    arrayList.add(208);
                }
                this.A04.A00.get();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322525537389606L)) {
                    arrayList.add(218);
                }
                this.A06.A00.get();
                if (C35791gc.A04(fbUserSession)) {
                    arrayList.add(224);
                }
                if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36323122537910164L)) {
                    arrayList.add(51);
                }
                this.A00 = arrayList;
                list = arrayList;
            }
            arrayList.add(107);
            if (AbstractC50342Jp.A01(fbUserSession)) {
            }
            arrayList.add(9);
            arrayList.add(89);
            interfaceC90164IoA06 = ((AnonymousClass223) this.A02.A00.get()).A06();
            c1do = C1DO.A07;
            C24750yX.A0D(c1do);
            if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 2342158735823153154L)) {
            }
            if (((C34781ei) this.A01.A00.get()).A0w()) {
            }
            this.A04.A00.get();
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322525537389606L)) {
            }
            this.A06.A00.get();
            if (C35791gc.A04(fbUserSession)) {
            }
            if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36323122537910164L)) {
            }
            this.A00 = arrayList;
            list = arrayList;
        }
        return list;
    }
}
