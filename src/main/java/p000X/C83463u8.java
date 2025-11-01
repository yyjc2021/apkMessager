package p000X;

import android.content.Context;
import android.os.RemoteException;
import com.facebook.inject.FbInjector;

/* renamed from: X.3u8 */
/* loaded from: classes3.dex */
public final class C83463u8 {
    public Context A00;
    public final HOL A01;

    public C83463u8() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A01 = (HOL) C28231Dh.A01(contextA00, 16843);
    }

    public int A00(C4ZH c4zh, Integer num, String str, byte[] bArr) {
        try {
            C81243pv c81243pvCfH = this.A01.CfH();
            try {
                return c81243pvCfH.A03(c4zh, num, str, bArr);
            } finally {
                c81243pvCfH.A07();
            }
        } catch (RemoteException e) {
            C1BN.A0B();
            C18960nH.A0L(C18M.A00(297), C18M.A00(258), e, "publish");
            return -1;
        }
    }
}
