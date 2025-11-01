package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.Set;

/* renamed from: X.7At */
/* loaded from: classes4.dex */
public final class C152367At {
    public static final C152367At A00 = new C152367At();

    public static final boolean A00(char c) {
        return !C05B.A00(c) && (Character.isLetterOrDigit(c) || c == '_' || (C18N.A1X(C1CO.A08(), 36315099542726085L) && Character.isAlphabetic(c)));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(CharSequence charSequence, int i) {
        boolean z;
        C1BN.A0A();
        if (i != 0) {
            z = i == charSequence.length();
        }
        if (z) {
            return true;
        }
        return !A00(charSequence.charAt(i)) ? !AbstractC18130li.A0R(charSequence, r4) : !A00(charSequence.charAt(i - 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A02(CharSequence charSequence, Set set, int i) {
        boolean z;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (i != 0) {
            z = i == charSequence.length();
        }
        boolean z2 = true;
        if (z) {
            set.add(Integer.valueOf(i));
        } else {
            int i2 = i - 1;
            if (A00(charSequence.charAt(i))) {
                char cCharAt = charSequence.charAt(i2);
                if (!set.contains(Integer.valueOf(i2)) || A00(cCharAt)) {
                    return false;
                }
            } else {
                z2 = !AbstractC18130li.A0R(charSequence, i2);
                if (z2) {
                }
            }
            set.add(Integer.valueOf(i));
        }
        return z2;
    }
}
