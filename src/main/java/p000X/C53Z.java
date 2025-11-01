package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.53Z */
/* loaded from: classes4.dex */
public final class C53Z implements InterfaceC165267ne {
    public final EnumC49242Fa A00;
    public final Uri A01;
    public final C2CD A02;
    public final Map A03;

    @NeverInline
    public C53Z(EnumC49242Fa enumC49242Fa, C2CD c2cd, Map map) {
        this.A02 = c2cd;
        this.A00 = enumC49242Fa;
        this.A03 = map;
        Uri uri = c2cd.A05;
        C24750yX.A0C(uri);
        this.A01 = uri;
    }

    public C2CD A00(C1076453r c1076453r, C53F c53f) {
        C2F8 c2f8A02 = C2F8.A02(this.A02);
        EnumC49262Fc enumC49262Fc = ((HTH) c53f).A00;
        if (enumC49262Fc != null) {
            c2f8A02.A05 = enumC49262Fc;
        }
        return C1076453r.A00(c1076453r, c53f, c2f8A02).A04();
    }

    @Override // p000X.InterfaceC162197iL
    public String Aei() {
        return "ImageRequestImageSource#InternalSource";
    }

    @Override // p000X.InterfaceC165267ne
    public Map Anh() {
        return this.A03;
    }

    @Override // p000X.InterfaceC165267ne
    public Uri AsZ() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                C53Z c53z = (C53Z) obj;
                if (!C24750yX.areEqual(this.A02, c53z.A02) || this.A00 != c53z.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A02.hashCode() * 31) + this.A00.mValue;
    }
}
