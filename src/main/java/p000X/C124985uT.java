package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import java.util.Iterator;

/* renamed from: X.5uT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124985uT {
    public static final C124985uT A00 = new C124985uT();

    public static final String A00(String str) {
        Object obj = null;
        if (str == null) {
            return null;
        }
        Iterator it = new C03L("\\s+").A04(str, 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((String) next).length() > 0) {
                obj = next;
                break;
            }
        }
        return (String) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A01(FbUserSession fbUserSession, C41681s6 c41681s6, C78453ki c78453ki, C2QS c2qs, User user, int i, boolean z) {
        Name name;
        String strA00;
        String strA02;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(c2qs, 4);
        MontageBucketPreview montageBucketPreview = c78453ki.A06;
        if (montageBucketPreview == null || c78453ki.A03() != null) {
            if (!z) {
                name = user.A0a;
                String str = name.firstName;
                if (str != null && str.length() != 0) {
                    return str;
                }
                if (user.A0C() && ((strA00 = name.A00()) == null || strA00.length() == 0)) {
                    return user.A1S;
                }
            }
            return name.A00();
        }
        if (!z) {
            Context context = c41681s6.A0C;
            C24750yX.A0C(context);
            return c2qs.A01(context, fbUserSession, montageBucketPreview);
        }
        if (i > 0) {
            name = user.A0a;
            String str2 = name.firstName;
            if (str2 != null && name.lastName != null) {
                if (i == 1) {
                    strA02 = name.A02();
                    if (strA02 != null && !AbstractC18130li.A0Q(strA02)) {
                        return name.A02();
                    }
                } else if (i == 2) {
                    String strA002 = A00(str2);
                    String strA003 = A00(name.lastName);
                    if (strA002 != null && !AbstractC18130li.A0Q(strA002) && strA003 != null && !AbstractC18130li.A0Q(strA003)) {
                        return AbstractC10760Rg.A0b(strA002, strA003, ' ');
                    }
                    strA02 = name.A02();
                    if (strA02 != null) {
                        return name.A02();
                    }
                } else if (i == 3) {
                    String strA004 = A00(str2);
                    String strA005 = A00(name.lastName);
                    if (strA004 != null && !AbstractC18130li.A0Q(strA004) && strA005 != null && !AbstractC18130li.A0Q(strA005)) {
                        return AbstractC10760Rg.A0c(strA004, C24750yX.A05(strA005, 0, 1), ' ', '.');
                    }
                    String strA01 = name.A01();
                    if (strA01 != null && !AbstractC18130li.A0Q(strA01)) {
                        return name.A01();
                    }
                }
            }
        }
        return name.A00();
    }
}
