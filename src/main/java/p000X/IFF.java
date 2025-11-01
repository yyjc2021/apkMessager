package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;

/* loaded from: classes8.dex */
public final class IFF extends C0JW {

    /* renamed from: $t */
    public final int f2245$t = 2;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public IFF(String str, UUID uuid, byte[] bArr, int i) {
        AbstractC22360AkL.A1O(uuid, bArr);
        this.A03 = str;
        this.A00 = i;
        this.A02 = uuid;
        this.A01 = bArr;
    }

    public String toString() {
        StringBuilder sbA0k;
        switch (this.f2245$t) {
            case 1:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("LinkedDeviceMetadata(deviceName=");
                sbA0k.append(this.A03);
                sbA0k.append(", deviceType=");
                sbA0k.append(this.A00);
                sbA0k.append(", deviceUUID=");
                sbA0k.append(this.A02);
                sbA0k.append(", deviceStableId=");
                sbA0k.append(Arrays.toString((byte[]) this.A01));
                sbA0k.append(')');
                break;
            case 2:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(this.A03);
                sbA0k.append(" - id=");
                sbA0k.append(this.A01);
                sbA0k.append(" | attribution=");
                sbA0k.append(this.A00);
                sbA0k.append(" | state=");
                sbA0k.append(this.A02);
                break;
            default:
                return super.toString();
        }
        return sbA0k.toString();
    }

    @NeverInline
    public IFF(EnumC39796Iv3 enumC39796Iv3, String str, Locale locale, int i) {
        C24750yX.A0G(locale, 3);
        this.A03 = str;
        this.A00 = i;
        this.A01 = locale;
        this.A02 = enumC39796Iv3;
    }

    public IFF(EnumC39757IuQ enumC39757IuQ, String str, UUID uuid, int i) {
        this.A03 = str;
        this.A01 = uuid;
        this.A00 = i;
        this.A02 = enumC39757IuQ;
    }
}
