package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8AO */
/* loaded from: classes5.dex */
public final class C8AO {
    public final C273418w A00 = C273518x.A00(66715);

    public final ArrayList A00(List list, boolean z) {
        String strA0j;
        String str;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            MediaResource mediaResource = (MediaResource) obj;
            C5VO c5vo = mediaResource.A0R;
            if (c5vo == C5VO.A0G || c5vo == C5VO.A03) {
                C273418w.A0G(this.A00);
                if (C183888l0.A00(mediaResource) && ((str = mediaResource.A0y) == null || !str.equals("image/gif") || mediaResource.A07 <= 20971520)) {
                    arrayListA0t.add(obj);
                }
            }
        }
        int size = arrayListA0t.size();
        RoundingMode roundingMode = RoundingMode.CEILING;
        int iA02 = AbstractC29171Hy.A02(roundingMode, size, 30);
        ArrayList arrayListA0c = AbstractC12100Xa.A0c(arrayListA0t, iA02 > 0 ? AbstractC29171Hy.A02(roundingMode, size, iA02) : 1);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = arrayListA0c.iterator();
        while (it.hasNext()) {
            List list2 = (List) it.next();
            if (list2.size() != 1 || (strA0j = AbstractC93734aB.A0r(list2, 0).A10) == null) {
                strA0j = AbstractC93744aC.A0j();
            }
            arrayListA0t2.add(new BTL(strA0j, list2, z));
        }
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj2 : list) {
            MediaResource mediaResource2 = (MediaResource) obj2;
            if (mediaResource2.A0R == C5VO.A0I) {
                C273418w.A0G(this.A00);
                if (C183888l0.A00(mediaResource2)) {
                    arrayListA0t3.add(obj2);
                }
            }
        }
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        Iterator it2 = arrayListA0t3.iterator();
        while (it2.hasNext()) {
            arrayListA0t4.add(new BTL(AbstractC93744aC.A0j(), C24750yX.A07(it2.next())));
        }
        return AbstractC12100Xa.A0e(arrayListA0t4, arrayListA0t2);
    }
}
