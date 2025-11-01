package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.widget.ImageView;
import java.io.IOException;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kpa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44038Kpa extends C0RQ implements Function2 {
    public static final C44038Kpa A00 = new C44038Kpa();

    public C44038Kpa() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
        String path;
        C120955my c120955my = (C120955my) obj;
        JZV jzv = (JZV) obj2;
        boolean zA0Q = C24750yX.A0Q(0, c120955my, jzv);
        String str = jzv.A05;
        Uri uriA04 = (str == null || str.length() == 0) ? jzv.A00 : C0C4.A04(str);
        C24750yX.A0F(uriA04);
        Context contextA00 = AbstractC480329m.A00(c120955my);
        C24750yX.A0G(uriA04, zA0Q ? 1 : 0);
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(((C24750yX.areEqual(uriA04.getScheme(), "file") || uriA04.getScheme() == null) && (path = uriA04.getPath()) != null) ? ImageDecoder.createSource(AnonymousClass001.A0G(path)) : ImageDecoder.createSource(contextA00.getContentResolver(), uriA04));
        C24750yX.A0F(bitmapDecodeBitmap);
        C24750yX.A0G(bitmapDecodeBitmap, 0);
        C5M1 c5m1 = new C5M1(bitmapDecodeBitmap);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        C29Y c29y = C29X.A02;
        return new C38594IRl(null, null, null, scaleType, null, null, c5m1, null, AbstractC22362AkN.A0P(AbstractC165647oU.A0P(null, C0RG.A00, 0, Double.doubleToRawLongBits(50.0d)), 2.0d, 0), "MEmuPickedImagesButtonBarComponent", 0, false, zA0Q);
    }
}
