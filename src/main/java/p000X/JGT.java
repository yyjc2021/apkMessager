package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.MimeTypeMap;
import java.io.File;

/* loaded from: classes8.dex */
public abstract class JGT {
    public static final Object A00(Context context, Bitmap bitmap, AnonymousClass473 anonymousClass473, KLH klh, InterfaceC09350Kg interfaceC09350Kg) {
        C24750yX.A0H(bitmap, 1, klh);
        C42811uK c42811uKA0w = AbstractC22360AkL.A0w(interfaceC09350Kg);
        C24750yX.A0G(anonymousClass473, 0);
        C104054tn c104054tn = ((C104034tl) C272118f.A01(49403)).A00;
        C24750yX.A0C(c104054tn);
        C24750yX.A0G(context, 0);
        File fileA01 = ((N22) AbstractC29061Hl.A06(anonymousClass473, 114893)).A01("tmp", ".jpg");
        C41869Jqp.A01(Bitmap.CompressFormat.JPEG, bitmap, fileA01, klh.A00);
        C44926LCt c44926LCt = new C44926LCt(fileA01, MimeTypeMap.getSingleton().getMimeTypeFromExtension(".jpg"));
        bitmap.getWidth();
        File file = c44926LCt.A01;
        if (file == null) {
            throw AnonymousClass001.A0O();
        }
        C24750yX.A0C(file.getPath());
        C51316OqH c51316OqH = new C51316OqH(AbstractC47450MiK.A00(klh));
        C03G c03gA0x = AbstractC22352AkD.A0x();
        c03gA0x.element = c104054tn.DBu(c51316OqH, c44926LCt, new DIU(c104054tn, c03gA0x, c42811uKA0w, 2));
        c42811uKA0w.BUr(C36646Hav.A00(c104054tn, c03gA0x, 17));
        return c42811uKA0w.A0F();
    }
}
