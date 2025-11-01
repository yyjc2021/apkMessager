package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6f9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138996f9 {
    public static final C138996f9 A00 = new C138996f9();

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(FbUserSession fbUserSession, InterfaceC114275Yq interfaceC114275Yq, InterfaceC138806en interfaceC138806en, Integer num) {
        boolean z;
        long j;
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        Object objA0H;
        C139056fG c139056fGAgD2;
        C139066fH c139066fHA0E2;
        InterfaceC165277nf interfaceC165277nfA0H;
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C4A5 c4a5A03 = C1CO.A03();
        if (interfaceC114275Yq == null || (c139056fGAgD2 = interfaceC114275Yq.AgD()) == null || (c139066fHA0E2 = c139056fGAgD2.A0E()) == null || (interfaceC165277nfA0H = c139066fHA0E2.A0H()) == null || interfaceC165277nfA0H.AAJ() == null) {
            z = false;
        } else {
            z = true;
            if (!C18N.A1X(interfaceC90164IoA08, 36325351627446573L)) {
            }
        }
        if (!z) {
            if ((interfaceC114275Yq != null && (c139056fGAgD = interfaceC114275Yq.AgD()) != null && (c139066fHA0E = c139056fGAgD.A0E()) != null && (objA0H = c139066fHA0E.A0H()) != null && ((AbstractC187648sH) objA0H).A0B("__typename").hashCode() == 2003829983) || num == null) {
                return false;
            }
            int iIntValue = num.intValue();
            if (iIntValue != 2000 && iIntValue != 2004 && iIntValue != 3004 && iIntValue != 3005 && iIntValue != 3000 && iIntValue != 3023 && iIntValue != 3015) {
                if (iIntValue == 2009) {
                    c4a5A03 = C1CO.A03();
                    j = 72339915124837964L;
                } else if (iIntValue == 3010) {
                    j = 72339408317121811L;
                } else {
                    if (iIntValue == 3006) {
                        if (interfaceC138806en == null || interfaceC114275Yq == null) {
                            return false;
                        }
                        j = 36321082428835080L;
                        mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                        return mobileConfigUnsafeContext.Ac4(j);
                    }
                    if (iIntValue == 3007) {
                        c4a5A03 = C1CO.A03();
                        j = 72339915125034574L;
                    } else if (iIntValue == 2015) {
                        c4a5A03 = C1CO.A03();
                        j = 2378185015986364552L;
                    } else if (iIntValue != 3012) {
                        return false;
                    }
                }
                mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                return mobileConfigUnsafeContext.Ac4(j);
            }
        }
        return true;
    }
}
