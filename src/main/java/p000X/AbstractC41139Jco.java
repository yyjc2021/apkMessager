package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jco, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41139Jco {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImagineVideoGeneration A00(L41 l41, String str, String str2) {
        Integer num;
        HT4 ht4 = (HT4) l41;
        String strA0m = ht4.A0m();
        if (strA0m == null) {
            return null;
        }
        EnumC40017Iyg enumC40017Iyg = (EnumC40017Iyg) ht4.A0f(EnumC40017Iyg.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        if (enumC40017Iyg != null) {
            switch (enumC40017Iyg.ordinal()) {
                case 1:
                    num = C0RG.A0j;
                    break;
                case 2:
                case 7:
                default:
                    num = C0RG.A15;
                    break;
                case 3:
                    num = C0RG.A00;
                    break;
                case 4:
                    num = C0RG.A01;
                    break;
                case 5:
                    num = C0RG.A0C;
                    break;
                case 6:
                    num = C0RG.A0N;
                    break;
                case 8:
                    num = C0RG.A0u;
                    break;
                case 9:
                    num = C0RG.A0Y;
                    break;
            }
        }
        return new ImagineVideoGeneration(num, strA0m, str, str2, ht4.A0t(-907509512), AbstractC36438HSt.A0u(ht4, -237854632), null, ht4.getTimeValue(-2045178035), ht4.getTimeValue(1932333101));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C40343JAm A01(L4A l4a, boolean z, boolean z2) {
        String strA0o;
        String strA0o2;
        Object next;
        Object obj;
        HT4 ht4 = (HT4) l4a;
        Object obj2 = (L49) ht4.A0L(598659311, ICD.class, -549812621);
        if (obj2 != null) {
            Iterator<E> it = AbstractC22354AkF.A0q((HT4) obj2, ICC.class, -582918863).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                HT4 ht42 = (HT4) ((L48) next);
                Object obj3 = (L47) ht42.A0T(ICB.class, -95143094);
                if ((obj3 != null ? ((HT4) obj3).A0h(EnumC39994IyJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1409823508) : null) == EnumC39994IyJ.SQUARE) {
                    Object obj4 = (L47) ht42.A0T(ICB.class, -95143094);
                    if ((obj4 != null ? ((HT4) obj4).A0h(EnumC39995IyK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 2129769257) : null) == EnumC39995IyK.IMAGE) {
                        break;
                    }
                }
            }
            Object obj5 = (L48) next;
            strA0o = (obj5 == null || (obj = (L47) ((HT4) obj5).A0T(ICB.class, -95143094)) == null) ? null : ((HT4) obj).A0o();
        }
        EnumC39994IyJ enumC39994IyJ = EnumC39994IyJ.LANDSCAPE;
        Object obj6 = (L49) ht4.A0L(598659311, ICD.class, -549812621);
        if (obj6 != null) {
            ImmutableList immutableListA0b = ((HT4) obj6).A0b(-582918863, ICC.class);
            ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0b);
            Iterator<E> it2 = immutableListA0b.iterator();
            while (it2.hasNext()) {
                TreeJNI treeJNIA0T = ((HT4) ((L48) it2.next())).A0T(ICB.class, -95143094);
                if (treeJNIA0T != null) {
                    arrayListA0y.add(treeJNIA0T);
                }
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj7 : arrayListA0y) {
                HT4 ht43 = (HT4) ((L47) obj7);
                if (ht43.A0h(EnumC39995IyK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 2129769257) == EnumC39995IyK.VIDEO && !ht43.getBooleanValue(228800083) && ht43.A0h(EnumC39994IyJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1409823508) == enumC39994IyJ) {
                    arrayListA0t.add(obj7);
                }
            }
            Iterator it3 = arrayListA0t.iterator();
            while (it3.hasNext()) {
                strA0o2 = ((HT4) ((L47) it3.next())).A0o();
                if (strA0o2 != null) {
                    break;
                }
            }
            strA0o2 = null;
        } else {
            strA0o2 = null;
        }
        String strA0m = ht4.A0m();
        if (strA0m == null) {
            return null;
        }
        String strA0t = ht4.A0t(1615086568);
        if (strA0t == null) {
            strA0t = "";
        }
        String strA0t2 = ht4.A0t(-1537373049);
        if (strA0t2 == null) {
            strA0t2 = "";
        }
        String strA0j = ht4.A0j();
        if (strA0j == null) {
            strA0j = "";
        }
        C40343JAm c40343JAm = new C40343JAm();
        c40343JAm.A02 = strA0m;
        c40343JAm.A01 = strA0t;
        c40343JAm.A04 = strA0t2;
        c40343JAm.A00 = strA0j;
        c40343JAm.A03 = strA0o;
        c40343JAm.A05 = strA0o2;
        c40343JAm.A07 = z;
        c40343JAm.A06 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40343JAm;
    }
}
