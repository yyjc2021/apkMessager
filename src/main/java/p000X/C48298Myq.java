package p000X;

import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Myq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48298Myq {
    public final /* synthetic */ O5Z A00;

    public C48298Myq(O5Z o5z) {
        this.A00 = o5z;
    }

    public void A00(Writer writer, Object obj) throws IOException {
        O5Z o5z = this.A00;
        InterfaceC50853OfP interfaceC50853OfP = O5Z.A05;
        Map map = o5z.A02;
        Map map2 = o5z.A03;
        InterfaceC60205UDk interfaceC60205UDk = o5z.A00;
        boolean z = o5z.A01;
        O5V o5v = new O5V();
        o5v.A04 = true;
        o5v.A00 = new JsonWriter(writer);
        o5v.A02 = map;
        o5v.A03 = map2;
        o5v.A01 = interfaceC60205UDk;
        o5v.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        o5v.A02(obj);
        O5V.A00(o5v);
        o5v.A00.flush();
    }
}
