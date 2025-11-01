package p000X;

import androidx.media3.common.util.Util;
import com.google.common.base.Joiner;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.7bY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158267bY implements InterfaceC164057lV {
    public int A00;
    public int A01;
    public String A02;
    public byte[] A03;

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
                C158267bY c158267bY = (C158267bY) obj;
                if (!this.A02.equals(c158267bY.A02) || !Arrays.equals(this.A03, c158267bY.A03) || this.A00 != c158267bY.A00 || this.A01 != c158267bY.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass001.A04(this.A02, 527) + Arrays.hashCode(this.A03)) * 31) + this.A00) * 31) + this.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String string;
        int i = this.A01;
        if (i != 0) {
            string = i != 1 ? i != 23 ? i != 67 ? i != 75 ? i == 78 ? String.valueOf(new C6OJ(this.A03).A0M()) : Util.A0M(this.A03) : String.valueOf(this.A03[0] & 255) : String.valueOf(C1TD.A02(this.A03)) : String.valueOf(Float.intBitsToFloat(C1TD.A02(this.A03))) : new String(this.A03, StandardCharsets.UTF_8);
        } else if (this.A02.equals(AbstractC50862Ofx.A00(70))) {
            byte[] bArr = this.A03;
            byte b = bArr[1];
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (int i2 = 0; i2 < b; i2++) {
                AnonymousClass001.A1J(arrayListA0t, bArr[i2 + 2]);
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("track types = ");
            Joiner.m405on(',').appendTo(sbA0k, arrayListA0t);
            string = sbA0k.toString();
        }
        return AbstractC10760Rg.A0x("mdta: key=", this.A02, ", value=", string);
    }
}
