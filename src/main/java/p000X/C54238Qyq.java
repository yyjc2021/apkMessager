package p000X;

import android.net.Uri;
import android.util.Base64;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.Qyq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54238Qyq implements InterfaceC56106Rw6 {
    public final C51426Ot9 A00;

    public C54238Qyq(String str, String str2) {
        byte[] bArr;
        if (str.length() == 0 || str2.length() == 0) {
            bArr = new byte[0];
        } else {
            byte[] bArrDecode = Base64.decode(str2, 0);
            byte[] bArrDecode2 = Base64.decode(str, 0);
            int length = bArrDecode2.length;
            int length2 = bArrDecode.length;
            bArr = new byte[length + length2];
            System.arraycopy(bArrDecode2, 0, bArr, 0, length);
            System.arraycopy(bArrDecode, 0, bArr, length, length2);
        }
        this.A00 = new C51426Ot9(bArr);
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        C24750yX.A0G(interfaceC55897Rrz, 0);
        this.A00.A7p(interfaceC55897Rrz);
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public /* synthetic */ Map BAo() {
        return Collections.emptyMap();
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        return null;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) {
        C24750yX.A0G(c6ob, 0);
        return this.A00.Cf9(c6ob);
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
        this.A00.close();
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        return this.A00.read(bArr, i, i2);
    }
}
