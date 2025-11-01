package p000X;

import android.content.Context;
import android.graphics.Bitmap;

/* renamed from: X.Nme */
/* loaded from: classes9.dex */
public final class C49354Nme implements OWH {
    @Override // p000X.OWH
    public void Brw(Context context, Bitmap bitmap, String str) {
        if (!"LOAD_PROPIC_FOR_PREVIEW".equals(str)) {
            if ("LOAD_FRAME".equals(str)) {
                NBU.A00 = bitmap;
                NBU.A00(context, bitmap);
                return;
            }
            return;
        }
        C37319HnP c37319HnP = NBU.A01;
        if (c37319HnP != null) {
            c37319HnP.setImageBitmap(bitmap);
            NBU.A01.invalidate();
        }
        AbstractC48586NBb.A01("ON_LOCAL_MEDIA_FETCH_SUCCESS");
        NBU.A01(context, "LOAD_FRAME");
    }

    @Override // p000X.OWH
    public void CCN(String str, Throwable th) {
        th.printStackTrace();
        if ("LOAD_PROPIC_FOR_PREVIEW".equals(str)) {
            AbstractC48586NBb.A01("ON_LOCAL_MEDIA_FETCH_ERROR");
        }
    }
}
