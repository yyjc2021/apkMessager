package p000X;

import android.content.LocusId;
import android.os.Build;
import android.text.TextUtils;

/* renamed from: X.5yu */
/* loaded from: classes4.dex */
public final class C127135yu {
    public final String A00;
    public final LocusId A01;

    public C127135yu(String str) {
        if (TextUtils.isEmpty(str)) {
            throw AnonymousClass001.A0L(String.valueOf("id cannot be empty"));
        }
        this.A00 = str;
        this.A01 = Build.VERSION.SDK_INT >= 29 ? C7Zf.A00(str) : null;
    }

    public static C127135yu A00(LocusId locusId) {
        C06D.A03(locusId, "locusId cannot be null");
        String strA01 = C7Zf.A01(locusId);
        if (TextUtils.isEmpty(strA01)) {
            throw AnonymousClass001.A0L(String.valueOf("id cannot be empty"));
        }
        return new C127135yu(strA01);
    }

    public LocusId A01() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            String str = this.A00;
            String str2 = ((C127135yu) obj).A00;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 != null) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return C18P.A05(this.A00) + 31;
    }

    public String toString() {
        return AbstractC10760Rg.A0k("LocusIdCompat[", AbstractC10760Rg.A0D(this.A00.length(), "_chars"), "]");
    }
}
