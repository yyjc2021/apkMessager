package p000X;

import com.facebook.darts.EventId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.Mxq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48245Mxq {
    public final Map A00 = C18N.A10();

    public final synchronized ArrayList A00(EventId eventId, Float f, long j) {
        ArrayList arrayListA0t;
        arrayListA0t = AnonymousClass001.A0t();
        List listA0y = AbstractC44810L6p.A0y(eventId, this.A00);
        if (listA0y != null) {
            for (int iA05 = AnonymousClass001.A05(listA0y); -1 < iA05; iA05--) {
                BSi bSi = (BSi) listA0y.get(iA05);
                if (bSi.A00 < j) {
                    break;
                }
                if (bSi.A03 != null && (f == null || (((Float) bSi.A02) != null && ((Float) bSi.A02).floatValue() >= f.floatValue()))) {
                    arrayListA0t.add(bSi.A03);
                }
            }
        }
        return arrayListA0t;
    }
}
