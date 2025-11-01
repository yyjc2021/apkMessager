package p000X;

import android.content.res.Resources;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import java.util.Iterator;

/* loaded from: classes5.dex */
public final class ALT implements InterfaceC22060Aew {
    public static final ALT A00 = new ALT();

    @Override // p000X.InterfaceC22060Aew
    public String AWP(Resources resources, C4G6 c4g6) throws Resources.NotFoundException {
        String strA0t;
        C24750yX.A0G(c4g6, 1);
        int size = c4g6.keySet().size();
        int size2 = c4g6.size();
        if (size == 0) {
            return "";
        }
        if (size == 1) {
            Integer numValueOf = Integer.valueOf(size2);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            Iterator it = c4g6.keySet().iterator();
            while (it.hasNext()) {
                AbstractC49542Gf.A08(((Reaction) it.next()).A01, sbA0k, true);
            }
            strA0t = resources.getQuantityString(R.plurals._name_removed__res_0x7f120104, size2, numValueOf, C24750yX.A03(sbA0k));
        } else {
            Integer numValueOf2 = Integer.valueOf(size2);
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            Iterator it2 = c4g6.keySet().iterator();
            while (it2.hasNext()) {
                AbstractC49542Gf.A08(((Reaction) it2.next()).A01, sbA0k2, true);
            }
            strA0t = AbstractC165617oR.A0t(resources, numValueOf2, C24750yX.A03(sbA0k2), 2132028798);
        }
        C24750yX.A0C(strA0t);
        return strA0t;
    }
}
