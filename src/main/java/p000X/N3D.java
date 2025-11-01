package p000X;

import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class N3D {
    public int A00;
    public int A01;
    public Uri A02;
    public String A03;
    public String A04;

    public static Object A00(Bundle bundle, Class cls, String str) {
        if (!bundle.containsKey(str)) {
            throw AbstractC44815L6u.A0e("key %s is missing but required", new Object[]{str});
        }
        Object objCast = cls.cast(bundle.get(str));
        if (objCast != null) {
            return objCast;
        }
        throw AbstractC44815L6u.A0e("value for required key %s is null", new Object[]{str});
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                N3D n3d = (N3D) obj;
                if (this.A00 != n3d.A00 || !this.A04.equals(n3d.A04) || !this.A03.equals(n3d.A03) || this.A01 != n3d.A01 || !this.A02.equals(n3d.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A00), this.A04, this.A03, Integer.valueOf(this.A01), this.A02});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ModuleFileInfo={protocol=");
        sbA0k.append(this.A00);
        sbA0k.append(", packageName=");
        sbA0k.append(this.A04);
        sbA0k.append(", moduleName=");
        sbA0k.append(this.A03);
        sbA0k.append(", versionCode=");
        sbA0k.append(this.A01);
        sbA0k.append(", fileUri=");
        return AbstractC165647oU.A0b(this.A02.toString(), sbA0k);
    }
}
