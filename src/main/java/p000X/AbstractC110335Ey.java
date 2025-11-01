package p000X;

import android.net.NetworkInfo;
import com.facebook.common.network.FbNetworkManager;
import java.util.Locale;

/* renamed from: X.5Ey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC110335Ey {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C49182Eu[] A00(C78283kM c78283kM, InterfaceC162097iB interfaceC162097iB) {
        String typeName;
        String lowerCase;
        String str;
        int i = c78283kM.A00;
        C110295Eu[] c110295EuArr = c78283kM.A02;
        C49182Eu[] c49182EuArr = new C49182Eu[i];
        for (int i2 = 0; i2 < i; i2++) {
            C110295Eu c110295Eu = c110295EuArr[i2];
            C49182Eu c49182Eu = c110295Eu.A00;
            if (c49182Eu == null && (interfaceC162097iB == null || (c49182Eu = interfaceC162097iB.AgY(c110295Eu.A02)) == null)) {
                C2Ee c2Ee = c110295Eu.A01;
                String str2 = c110295Eu.A02;
                switch (str2.hashCode()) {
                    case -827144796:
                        if (str2.equals("current_bandwidth_class")) {
                            c49182Eu = ((C64852wi) c2Ee.A00.get()).A02;
                            break;
                        } else {
                            c49182Eu = new C49182Eu(null);
                            break;
                        }
                    case -331275529:
                        if (str2.equals("latency_class")) {
                            c49182Eu = ((C64852wi) c2Ee.A00.get()).A04;
                            break;
                        }
                        break;
                    case 53855338:
                        if (str2.equals("bandwidth_class")) {
                            C64852wi c64852wi = (C64852wi) c2Ee.A00.get();
                            EnumC57652i8 enumC57652i8A06 = c64852wi.A07.A06();
                            C24750yX.A0C(enumC57652i8A06);
                            if (enumC57652i8A06 != c64852wi.A00) {
                                c64852wi.A00 = enumC57652i8A06;
                                c64852wi.A03 = new C49182Eu(C24750yX.A04(enumC57652i8A06.name()));
                            }
                            c49182Eu = c64852wi.A03;
                            break;
                        }
                        break;
                    case 731866107:
                        if (str2.equals("connection_type")) {
                            C64852wi c64852wi2 = (C64852wi) c2Ee.A00.get();
                            String subtypeName = null;
                            NetworkInfo networkInfoA0B = ((FbNetworkManager) c64852wi2.A08.A00.get()).A0B(null, false);
                            if (networkInfoA0B == null || !networkInfoA0B.isConnected()) {
                                typeName = null;
                            } else {
                                typeName = networkInfoA0B.getTypeName();
                                subtypeName = networkInfoA0B.getSubtypeName();
                            }
                            String str3 = c64852wi2.A06;
                            if (str3 == null || !str3.equals(typeName) || (str = c64852wi2.A05) == null || !str.equals(subtypeName)) {
                                c64852wi2.A06 = typeName;
                                c64852wi2.A05 = subtypeName;
                                if (typeName == null || typeName.length() == 0) {
                                    lowerCase = "disconnected";
                                } else if (subtypeName == null || subtypeName.length() == 0) {
                                    lowerCase = typeName.toLowerCase(Locale.ROOT);
                                    C24750yX.A0C(lowerCase);
                                } else {
                                    Locale locale = Locale.ROOT;
                                    String lowerCase2 = typeName.toLowerCase(locale);
                                    C24750yX.A0C(lowerCase2);
                                    String str4 = c64852wi2.A05;
                                    if (str4 == null) {
                                        C24750yX.A0F(str4);
                                    }
                                    String lowerCase3 = str4.toLowerCase(locale);
                                    C24750yX.A0C(lowerCase3);
                                    lowerCase = AbstractC10760Rg.A0b(lowerCase2, lowerCase3, '_');
                                }
                                c64852wi2.A01 = new C49182Eu(lowerCase);
                            }
                            c49182Eu = c64852wi2.A01;
                            break;
                        }
                        break;
                }
            }
            c49182EuArr[i2] = c49182Eu;
        }
        return c49182EuArr;
    }
}
