package p000X;

import androidx.media3.common.util.Util;
import java.util.Arrays;

/* renamed from: X.6Kc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132246Kc {
    public static final C132246Kc A04 = new C132246Kc(-1, -1, -1);
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public C132246Kc(int i, int i2, int i3) {
        int iA01;
        this.A03 = i;
        this.A01 = i2;
        this.A02 = i3;
        if (Util.A0S(i3)) {
            iA01 = (i3 != 2 ? Util.A01(i3) : 2) * i2;
        } else {
            iA01 = -1;
        }
        this.A00 = iA01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C132246Kc) {
                C132246Kc c132246Kc = (C132246Kc) obj;
                if (this.A03 != c132246Kc.A03 || this.A01 != c132246Kc.A01 || this.A02 != c132246Kc.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(C18O.A1a(Integer.valueOf(this.A03), Integer.valueOf(this.A01), this.A02));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioFormat[sampleRate=");
        sbA0k.append(this.A03);
        sbA0k.append(", channelCount=");
        sbA0k.append(this.A01);
        sbA0k.append(", encoding=");
        sbA0k.append(this.A02);
        return C18P.A0p(sbA0k);
    }
}
