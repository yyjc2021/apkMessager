package p000X;

import com.facebook.http.interfaces.RequestPriority;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import java.io.InputStream;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.4WU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4WU implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FFLoggerHttpUploadMethod";
    public C4ZA A00;
    public String A01;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        byte[] bArr = (byte[]) obj;
        C24750yX.A0G(bArr, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("compressed", ConstantsKt.CAMERA_ID_FRONT));
        arrayListA0t.add(new BasicNameValuePair("cmethod", "gzip"));
        arrayListA0t.add(new BasicNameValuePair("thrift_protocol", "compact"));
        arrayListA0t.add(new BasicNameValuePair("access_token", this.A01));
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        C46043LoW c46043LoW = new C46043LoW("application/octet-stream");
        c46043LoW.A00 = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0t2.add(new C864240o(c46043LoW, "cmsg"));
        C864640t c864640t = new C864640t();
        c864640t.A0D = "FFLoggerHttpUpload";
        c864640t.A0E = "POST";
        c864640t.A0F = "pigeon_nest";
        c864640t.A03(RequestPriority.CAN_WAIT);
        c864640t.A06 = C0RG.A0N;
        c864640t.A04 = EnumC61472qa.A03;
        c864640t.A07 = C0RG.A01;
        c864640t.A0J = arrayListA0t;
        c864640t.A0I = arrayListA0t2;
        C864640t.A00(c864640t);
        return new C864740u(c864640t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C24750yX.A0G(c867842a, 1);
        C4ZA c4za = this.A00;
        Object obj2 = c867842a.A03;
        boolean z = obj2 instanceof InputStream;
        if (z) {
            c4za.CYL((InputStream) obj2);
            return null;
        }
        Preconditions.checkState(z, "No response input stream.");
        throw C0RU.createAndThrow();
    }
}
