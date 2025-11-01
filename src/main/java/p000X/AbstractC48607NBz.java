package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.net.Uri;
import java.util.List;

/* renamed from: X.NBz */
/* loaded from: classes9.dex */
public abstract class AbstractC48607NBz {
    public static int A00;
    public static RectF A01;
    public static HTZ A02;
    public static HTZ A03;

    public static String A00(int i) {
        String string;
        HTZ htz = A02;
        if (htz == null || (string = htz.getString(i)) == null) {
            return "";
        }
        C44899LBa c44899LBa = C44899LBa.A01;
        return AbstractC44900LBb.A01(C0C4.A04(string), false).toString();
    }

    public static void A01(Uri uri, C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        Bitmap bitmapDecodeFile;
        List list = c44871L9k.A00;
        Object obj = list.get(2);
        Object obj2 = list.get(3);
        if ((obj2 instanceof Number) && (obj instanceof LDQ)) {
            int iA01 = AnonymousClass001.A01(obj2);
            InterfaceC44543KyP interfaceC44543KyP = ((LDQ) obj).A00;
            String path = uri.getPath();
            if (path == null || (bitmapDecodeFile = BitmapFactory.decodeFile(path)) == null) {
                return;
            }
            int height = bitmapDecodeFile.getHeight();
            int width = bitmapDecodeFile.getWidth();
            if ((height > 0 && height < iA01) || (width > 0 && width < iA01)) {
                AbstractC48586NBb.A00 = c36624HaZ;
                C44871L9k c44871L9kA0a = AbstractC44810L6p.A0a(AbstractC44810L6p.A0Y(), "SIZE_SMALL", 0);
                C36624HaZ c36624HaZ2 = AbstractC48586NBb.A00;
                if (c36624HaZ2 != null) {
                    AbstractC36680HbT.A00(c36624HaZ2, c44871L9kA0a, interfaceC44543KyP);
                    return;
                }
                return;
            }
        }
        Object obj3 = list.get(0);
        if (obj3 instanceof LDQ) {
            InterfaceC44543KyP interfaceC44543KyP2 = ((LDQ) obj3).A00;
            AbstractC48586NBb.A00 = c36624HaZ;
            C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
            C44899LBa c44899LBa = C44899LBa.A01;
            C44871L9k c44871L9kA0a2 = AbstractC44810L6p.A0a(c36443HSzA0Y, AbstractC44900LBb.A00(uri).toString(), 0);
            C36624HaZ c36624HaZ3 = AbstractC48586NBb.A00;
            if (c36624HaZ3 != null) {
                AbstractC36680HbT.A00(c36624HaZ3, c44871L9kA0a2, interfaceC44543KyP2);
            }
            A00 = 0;
            A01 = null;
        }
    }
}
