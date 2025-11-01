package p000X;

import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.base.Platform;
import java.util.Locale;

/* renamed from: X.2NL */
/* loaded from: classes2.dex */
public final class C2NL {
    public static final String A01;
    public static final String A02;
    public static final String A03;
    public final C1D3 A00 = (C1D3) C272118f.A01(16469);

    static {
        String language = Locale.JAPANESE.getLanguage();
        Locale locale = Locale.US;
        A02 = language.toLowerCase(locale);
        A03 = Locale.KOREAN.getLanguage().toLowerCase(locale);
        A01 = Locale.CHINESE.getLanguage().toLowerCase(locale);
    }

    public static boolean A00(C2NL c2nl) {
        String language = c2nl.A00.A04().getLanguage();
        return A02.equalsIgnoreCase(language) || A03.equalsIgnoreCase(language) || A01.equalsIgnoreCase(language);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x001c A[PHI: r0
      0x001c: PHI (r0v2 java.lang.String) = (r0v1 java.lang.String), (r0v7 java.lang.String) binds: [B:31:0x0015, B:33:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A01(User user) {
        String strA00;
        if (user == null) {
            return null;
        }
        if (!A00(this) || (strA00 = user.A0a.A00()) == null) {
            Name name = user.A0a;
            String str = name.firstName;
            if (str == null) {
                str = name.displayName;
                strA00 = str != null ? str : null;
                if (Platform.stringIsNullOrEmpty(strA00)) {
                    if (!user.A0u.isEmpty()) {
                        return user.A07();
                    }
                    return null;
                }
            }
        }
        return strA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0018 A[PHI: r0
      0x0018: PHI (r0v1 java.lang.String) = (r0v0 java.lang.String), (r0v6 java.lang.String) binds: [B:29:0x0011, B:31:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A02(User user, boolean z) {
        String strA00;
        if (user == null) {
            return null;
        }
        if (!z || (strA00 = user.A0a.A00()) == null) {
            Name name = user.A0a;
            String str = name.firstName;
            if (str == null) {
                str = name.displayName;
                strA00 = str != null ? str : null;
                if (Platform.stringIsNullOrEmpty(strA00)) {
                    if (!user.A0u.isEmpty()) {
                        return user.A07();
                    }
                    return null;
                }
            }
        }
        return strA00;
    }
}
