package p000X;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Arrays;

/* renamed from: X.5vs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125715vs {
    public IconCompat A00;
    public CharSequence A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    public C125715vs(IconCompat iconCompat, CharSequence charSequence, String str) {
        this.A01 = charSequence;
        this.A00 = iconCompat;
        this.A03 = null;
        this.A02 = str;
        this.A04 = false;
        this.A05 = false;
    }

    public C125715vs(IconCompat iconCompat, CharSequence charSequence, String str, String str2, boolean z, boolean z2) {
        this.A01 = charSequence;
        this.A00 = iconCompat;
        this.A03 = str2;
        this.A02 = str;
        this.A04 = z;
        this.A05 = z2;
    }

    public static C125715vs A00(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        return new C125715vs(bundle2 != null ? IconCompat.A02(bundle2) : null, bundle.getCharSequence("name"), bundle.getString("key"), bundle.getString(TraceFieldType.Uri), bundle.getBoolean("isBot"), bundle.getBoolean("isImportant"));
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C125715vs)) {
            return false;
        }
        C125715vs c125715vs = (C125715vs) obj;
        String str = this.A02;
        String str2 = c125715vs.A02;
        if (str != null || str2 != null) {
            return AbstractC57752iI.A00(str, str2);
        }
        CharSequence charSequence = this.A01;
        String string = StrictModeDI.empty;
        String string2 = StrictModeDI.empty;
        if (charSequence != null) {
            string2 = charSequence.toString();
        }
        CharSequence charSequence2 = c125715vs.A01;
        if (charSequence2 != null) {
            string = charSequence2.toString();
        }
        return AbstractC57752iI.A00(string2, string) && AbstractC57752iI.A00(this.A03, c125715vs.A03) && AbstractC57752iI.A00(Boolean.valueOf(this.A04), Boolean.valueOf(c125715vs.A04)) && AbstractC57752iI.A00(Boolean.valueOf(this.A05), Boolean.valueOf(c125715vs.A05));
    }

    public int hashCode() {
        String str = this.A02;
        return str != null ? str.hashCode() : Arrays.hashCode(new Object[]{this.A01, this.A03, Boolean.valueOf(this.A04), Boolean.valueOf(this.A05)});
    }
}
