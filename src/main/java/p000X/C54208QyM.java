package p000X;

import androidx.media3.common.util.Util;
import com.google.common.base.Joiner;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.QyM */
/* loaded from: classes10.dex */
public final class C54208QyM implements InterfaceC164057lV {
    public final int A00;
    public final int A01;
    public final String A02;
    public final byte[] A03;

    /* JADX WARN: Removed duplicated region for block: B:64:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C54208QyM(String str, byte[] bArr, int i, int i2) {
        String str2;
        byte b;
        boolean z = false;
        switch (str.hashCode()) {
            case -1949883051:
                if (str.equals(AbstractC93724aA.A00(314))) {
                    if (i2 == 23 && bArr.length == 4) {
                        z = true;
                    }
                    AbstractC116205dI.A05(z);
                    break;
                }
                break;
            case -269399509:
                if (str.equals("auxiliary.tracks.interleaved")) {
                    if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    }
                    AbstractC116205dI.A05(z);
                    break;
                }
                break;
            case 1011693540:
                str2 = "auxiliary.tracks.length";
                if (str.equals(str2)) {
                    if (i2 == 78 && bArr.length == 8) {
                    }
                    AbstractC116205dI.A05(z);
                    break;
                }
                break;
            case 1098277265:
                str2 = "auxiliary.tracks.offset";
                if (str.equals(str2)) {
                }
                break;
            case 2002123038:
                if (str.equals("auxiliary.tracks.map")) {
                    if (i2 == 0) {
                    }
                    AbstractC116205dI.A05(z);
                    break;
                }
                break;
        }
        this.A02 = str;
        this.A03 = bArr;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ byte[] BP2() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ C132756Mc BP3() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ void Chk(C132536Lg c132536Lg) {
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C54208QyM c54208QyM = (C54208QyM) obj;
                if (!this.A02.equals(c54208QyM.A02) || !Arrays.equals(this.A03, c54208QyM.A03) || this.A00 != c54208QyM.A00 || this.A01 != c54208QyM.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AbstractC50865Og0.A0F(this.A03, AnonymousClass001.A04(this.A02, 527)) * 31) + this.A00) * 31) + this.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String string;
        int i = this.A01;
        if (i != 0) {
            string = i != 1 ? i != 23 ? i != 67 ? i != 75 ? i == 78 ? String.valueOf(AbstractC50865Og0.A0P(this.A03).A0M()) : Util.A0M(this.A03) : String.valueOf(this.A03[0] & 255) : String.valueOf(C1TD.A02(this.A03)) : String.valueOf(Float.intBitsToFloat(C1TD.A02(this.A03))) : new String(this.A03, StandardCharsets.UTF_8);
        } else if (this.A02.equals("auxiliary.tracks.map")) {
            byte[] bArr = this.A03;
            byte b = bArr[1];
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (int i2 = 0; i2 < b; i2++) {
                AnonymousClass001.A1J(arrayListA0t, bArr[i2 + 2]);
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AbstractC93724aA.A00(1659));
            Joiner.m405on(',').appendTo(sbA0k, arrayListA0t);
            string = sbA0k.toString();
        }
        return AbstractC10760Rg.A0x("mdta: key=", this.A02, ", value=", string);
    }
}
