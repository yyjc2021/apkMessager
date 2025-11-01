package p000X;

import android.net.Uri;
import com.facebook.stickers.model.Sticker;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.JsP */
/* loaded from: classes8.dex */
public final class C41954JsP {
    public String A00;
    public final C273418w A05 = C273318u.A00(65552);
    public final C273418w A02 = C273318u.A00(115573);
    public final C273418w A04 = C273318u.A00(69268);
    public final C273418w A03 = C273518x.A00(115599);
    public final C273418w A01 = C273518x.A00(16469);
    public final Set A06 = AbstractC165607oQ.A1B();

    public static final int A00(List list) {
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strA00 = ((Sticker) it.next()).A00();
                if (strA00 != null && strA00.length() != 0 && (i = i + 1) < 0) {
                    AbstractC16250gj.A1K();
                    throw C0RU.createAndThrow();
                }
            }
        }
        return i;
    }

    public static final Integer A01(Sticker sticker) {
        String string;
        Uri uri = sticker.A01;
        return (uri == null || (string = uri.toString()) == null || string.length() == 0) ? C0RG.A01 : C0RG.A00;
    }

    public static final boolean A02(C41954JsP c41954JsP) {
        return ((C209329xN) C273418w.A0D(c41954JsP.A03)).A01 == C0RG.A02;
    }
}
