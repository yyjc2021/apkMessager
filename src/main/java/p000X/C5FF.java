package p000X;

import android.text.TextUtils;

/* renamed from: X.5FF */
/* loaded from: classes4.dex */
public final class C5FF {
    public final C0M4 A01 = AbstractC93744aC.A0F();
    public final C0M4 A00 = C271818c.A00(65987);

    public String A00() {
        String strBGI = C18N.A0Q(this.A01).BGI(C1E9.A07, null);
        if (strBGI != null && !TextUtils.isEmpty(strBGI)) {
            this.A00.get();
            if (!strBGI.equals("facebook.com")) {
                return strBGI;
            }
        }
        return null;
    }

    public String A01() {
        String strBGI = C18N.A0Q(this.A01).BGI(C1E9.A0e, null);
        if (strBGI != null && !TextUtils.isEmpty(strBGI)) {
            this.A00.get();
            if (!strBGI.equals("facebook.com")) {
                return strBGI;
            }
        }
        return null;
    }
}
