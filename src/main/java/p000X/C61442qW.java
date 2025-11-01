package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.2qW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61442qW {
    public final Context A00;
    public final C273418w A01 = C273318u.A00(148565);
    public final C273418w A02;
    public final C273418w A03;

    public C61442qW() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A02 = C273518x.A00(65727);
        this.A03 = C273518x.A00(131142);
    }

    public static final int A00() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592146407227954L);
    }

    public static final Integer A01(Integer num, String str) {
        C24750yX.A0G(num, 1);
        if (str.length() == 0) {
            return num;
        }
        String upperCaseLocaleSafe = StringLocaleUtil.toUpperCaseLocaleSafe(str);
        C24750yX.A0F(upperCaseLocaleSafe);
        try {
            if (upperCaseLocaleSafe.equals(AbstractC44809L6o.A00(89))) {
                return C0RG.A00;
            }
            if (upperCaseLocaleSafe.equals("MEDIUM_POWER")) {
                return C0RG.A01;
            }
            if (upperCaseLocaleSafe.equals("HIGH_POWER")) {
                return C0RG.A0C;
            }
            if (upperCaseLocaleSafe.equals("NEVER")) {
                return C0RG.A0N;
            }
            throw AnonymousClass001.A0L(upperCaseLocaleSafe);
        } catch (IllegalArgumentException unused) {
            return num;
        }
    }

    public final boolean A02() {
        C1BN.A09();
        return !C273418w.A0K(this.A03) && C18N.A1X(C1CO.A08(), 36310671428420735L);
    }
}
