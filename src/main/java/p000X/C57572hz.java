package p000X;

import androidx.lifecycle.AtomicReference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Collections;
import java.util.List;

/* renamed from: X.2hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57572hz {
    public static final C57572hz A00 = new C57572hz();

    public static final boolean A00(FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C272118f.A01(66949);
        boolean z = false;
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342595184436138L) && ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624070160942649L) == 1) {
            z = true;
        }
        return i <= (z ? 3 : 4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00aa, code lost:
    
        if (r4.equals("none") == false) goto L23;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List A01(FbUserSession fbUserSession, int i) {
        String strBGD;
        C24750yX.A0G(fbUserSession, 0);
        if (A00(fbUserSession, i)) {
            C272118f.A01(66949);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342595184436138L)) {
                strBGD = ((MobileConfigUnsafeContext) C1CO.A03()).BGD(72905545137914325L);
                C24750yX.A0C(strBGD);
            } else {
                strBGD = "";
            }
            boolean z = false;
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342595184436138L) && ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624070160942649L) == 0) {
                z = true;
            }
            if (!z || !strBGD.equals("stories+people")) {
                C57582i0 c57582i0 = (C57582i0) C1C7.A01(null, null, fbUserSession, 68095);
                EnumC57592i1 enumC57592i1 = EnumC57592i1.A03;
                c57582i0.A00 = new AtomicReference(enumC57592i1);
                C57582i0 c57582i02 = (C57582i0) C1C7.A01(null, null, fbUserSession, 68095);
                int iHashCode = strBGD.hashCode();
                switch (iHashCode) {
                    case -991808881:
                        if (!strBGD.equals("people")) {
                            enumC57592i1 = EnumC57592i1.A05;
                            break;
                        }
                        break;
                    case 3387192:
                        if (strBGD.equals("none")) {
                            enumC57592i1 = EnumC57592i1.A02;
                            break;
                        }
                        break;
                    case 817058503:
                        if (strBGD.equals("stories+people")) {
                            enumC57592i1 = EnumC57592i1.A04;
                            break;
                        }
                        break;
                }
                c57582i02.A00 = new AtomicReference(enumC57592i1);
                switch (iHashCode) {
                    case -991808881:
                        EnumC34711eb enumC34711eb = strBGD.equals("people") ? EnumC34711eb.A0F : EnumC34711eb.A0C;
                        List listSingletonList = Collections.singletonList(enumC34711eb);
                        C24750yX.A0C(listSingletonList);
                        return listSingletonList;
                    case 3387192:
                        break;
                    case 817058503:
                        if (strBGD.equals("stories+people")) {
                            return AbstractC16250gj.A1H(EnumC34711eb.A0F, EnumC34711eb.A0C);
                        }
                        List listSingletonList2 = Collections.singletonList(enumC34711eb);
                        C24750yX.A0C(listSingletonList2);
                        return listSingletonList2;
                }
            }
        }
        return C17700kr.A00;
    }
}
