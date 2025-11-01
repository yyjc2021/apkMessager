package p000X;

import android.graphics.Bitmap;
import com.facebook.platform.server.protocol.UploadStagingResourcePhotoMethod$Params;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* renamed from: X.GhS */
/* loaded from: classes7.dex */
public final class C34913GhS implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "UploadStagingResourcePhotoMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        UploadStagingResourcePhotoMethod$Params uploadStagingResourcePhotoMethod$Params = (UploadStagingResourcePhotoMethod$Params) obj;
        C24750yX.A0G(uploadStagingResourcePhotoMethod$Params, 0);
        Bitmap bitmap = uploadStagingResourcePhotoMethod$Params.A00;
        if (bitmap == null) {
            throw AnonymousClass001.A0O();
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        String str = uploadStagingResourcePhotoMethod$Params.A01;
        C864240o c864240o = new C864240o(new C46046LoZ(byteArray, "image/jpeg", str), str);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "uploadStagingResourcePhoto");
        c864640t.A0F = "me/staging_resources";
        c864640t.A06 = C0RG.A01;
        c864640t.A0I = ImmutableList.m411of((Object) c864240o);
        c864640t.A0J = arrayListA0t;
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C24750yX.A0G(c867842a, 1);
        AbstractC38141kx abstractC38141kxA0G = c867842a.A01().A0G(TraceFieldType.Uri);
        if (abstractC38141kxA0G == null) {
            throw AnonymousClass001.A0O();
        }
        String strA0L = abstractC38141kxA0G.A0L();
        C24750yX.A0C(strA0L);
        return strA0L;
    }
}
