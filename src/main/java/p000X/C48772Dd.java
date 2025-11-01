package p000X;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: X.2Dd */
/* loaded from: classes2.dex */
public final class C48772Dd implements InterfaceC75693dT {
    @Override // p000X.InterfaceC75693dT
    public /* bridge */ /* synthetic */ C4LQ AMc(C2C8 c2c8, C2CF c2cf, InterfaceC75343ct interfaceC75343ct, int i) throws Throwable {
        InputStream inputStreamA06;
        C6QN c6qn = null;
        try {
            try {
                inputStreamA06 = c2cf.A06();
            } catch (Exception e) {
                e = e;
                inputStreamA06 = null;
            } catch (Throwable th) {
                th = th;
                C4FW.A00(null);
                throw th;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C0DY.A00(inputStreamA06, byteArrayOutputStream);
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
                C6QN c6qn2 = null;
                if (byteBufferWrap != null) {
                    try {
                        c6qn2 = new C6QN(new C6Q4().A00(byteBufferWrap), byteBufferWrap);
                    } catch (Exception unused) {
                    }
                }
                c6qn = c6qn2;
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                C4FW.A00(inputStreamA06);
                return c6qn;
            }
            C4FW.A00(inputStreamA06);
            return c6qn;
        } catch (Throwable th2) {
            th = th2;
            C4FW.A00(null);
            throw th;
        }
    }
}
