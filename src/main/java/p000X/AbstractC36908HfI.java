package p000X;

import android.util.Log;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.HfI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36908HfI {
    public void A00(Object obj) {
        HTZ htz;
        List list;
        int iA01;
        List list2;
        String str;
        String str2;
        HTZ htz2;
        int iA1B;
        Object objA0v;
        if (this instanceof C36913HfN) {
            C36913HfN c36913HfN = (C36913HfN) this;
            htz = (HTZ) obj;
            Pair pairA01 = AbstractC36910HfK.A01(htz, c36913HfN.A00);
            iA01 = AnonymousClass001.A01(pairA01.second);
            if (iA01 < 0) {
                str = "ComponentTree";
                str2 = "replaceChild: No existing child found with specified ID in parent. New children have not been added to parent.";
                Log.w(str, str2);
                return;
            } else {
                list = (List) pairA01.first;
                list.remove(iA01);
                list2 = c36913HfN.A01;
                list.addAll(iA01, AbstractC36910HfK.A02(htz, list2));
                return;
            }
        }
        if (this instanceof C39377Iny) {
            C39377Iny c39377Iny = (C39377Iny) this;
            switch (c39377Iny.f2270$t) {
                case 0:
                    htz2 = (HTZ) obj;
                    C22681Aph c22681Aph = HY0.A00().A03;
                    C24750yX.A0G(htz2, 0);
                    iA1B = c22681Aph.A1B(htz2);
                    ArrayList arrayListA0v = AnonymousClass001.A0v(htz2.AeZ(iA1B));
                    arrayListA0v.addAll(0, AbstractC36910HfK.A02(htz2, (List) c39377Iny.A00));
                    objA0v = arrayListA0v;
                    break;
                case 1:
                    htz2 = (HTZ) obj;
                    C22681Aph c22681Aph2 = HY0.A00().A03;
                    C24750yX.A0G(htz2, 0);
                    iA1B = c22681Aph2.A1B(htz2);
                    ArrayList arrayListA0v2 = AnonymousClass001.A0v(htz2.AeZ(iA1B));
                    arrayListA0v2.addAll(AbstractC36910HfK.A02(htz2, (List) c39377Iny.A00));
                    objA0v = arrayListA0v2;
                    break;
                case 2:
                    htz2 = (HTZ) obj;
                    C22681Aph c22681Aph3 = HY0.A00().A03;
                    C24750yX.A0G(htz2, 0);
                    iA1B = c22681Aph3.A1B(htz2);
                    objA0v = AnonymousClass001.A0v(AbstractC36910HfK.A02(htz2, (List) c39377Iny.A00));
                    break;
                default:
                    return;
            }
        } else {
            if (this instanceof C39376Inx) {
                C39376Inx c39376Inx = (C39376Inx) this;
                htz = (HTZ) obj;
                Pair pairA012 = AbstractC36910HfK.A01(htz, new C36941Hfr(c39376Inx.A00));
                int iA012 = AnonymousClass001.A01(pairA012.second);
                if (iA012 < 0) {
                    str = "ComponentTreeMutator";
                    str2 = "replaceChildrenAfter: No existing child found with specified ID in parent. New children have not been added to parent.";
                    Log.w(str, str2);
                    return;
                }
                list = (List) pairA012.first;
                int size = list.size();
                while (true) {
                    size--;
                    if (size <= iA012) {
                        break;
                    } else {
                        list.remove(size);
                    }
                }
                iA01 = iA012 + 1;
                list2 = c39376Inx.A01;
                list.addAll(iA01, AbstractC36910HfK.A02(htz, list2));
                return;
            }
            if (!(this instanceof C39373Inu)) {
                if (this instanceof C39374Inv) {
                    Pair pairA013 = AbstractC36910HfK.A01((HTZ) obj, new C36941Hfr(((C39374Inv) this).A00));
                    int iA013 = AnonymousClass001.A01(pairA013.second);
                    if (iA013 >= 0) {
                        ((List) pairA013.first).remove(iA013);
                        return;
                    } else {
                        str = "ComponentTreeMutator";
                        str2 = "removeChildById: No existing child found with specified ID in parent. No child has been removed from the parent.";
                    }
                } else if (this instanceof C39375Inw) {
                    C39375Inw c39375Inw = (C39375Inw) this;
                    Pair pairA014 = AbstractC36910HfK.A01((HTZ) obj, new C36941Hfr(c39375Inw.A01));
                    List list3 = (List) pairA014.first;
                    int iA014 = AnonymousClass001.A01(pairA014.second);
                    int iA00 = AbstractC36910HfK.A00(new C36941Hfr(c39375Inw.A00), list3);
                    str = "ComponentTree";
                    if (iA014 == -1) {
                        str2 = "removeChildren: The starting id doesn't exist. No children have been removed.";
                    } else if (iA00 == -1) {
                        str2 = "removeChildren: The ending id doesn't exist. No children have been removed.";
                    } else {
                        if (iA014 <= iA00) {
                            Iterator it = list3.iterator();
                            int i = 0;
                            while (it.hasNext()) {
                                it.next();
                                if (i > iA014 && i < iA00) {
                                    it.remove();
                                }
                                i++;
                            }
                            return;
                        }
                        str2 = "removeChildren: The starting index is larger than the ending index. No children have been removed.";
                    }
                } else {
                    C39378Inz c39378Inz = (C39378Inz) this;
                    htz = (HTZ) obj;
                    Pair pairA015 = AbstractC36910HfK.A01(htz, new C36941Hfr(c39378Inz.A01));
                    int iA015 = AnonymousClass001.A01(pairA015.second);
                    if (iA015 >= 0) {
                        list = (List) pairA015.first;
                        iA01 = iA015 + c39378Inz.A00;
                        list2 = c39378Inz.A02;
                        list.addAll(iA01, AbstractC36910HfK.A02(htz, list2));
                        return;
                    }
                    str = "ComponentTree";
                    str2 = "insertChildrenRelativeToId: No existing child found with specified ID in parent. New children have not been added to parent.";
                }
                Log.w(str, str2);
                return;
            }
            C39373Inu c39373Inu = (C39373Inu) this;
            htz2 = (HTZ) obj;
            iA1B = c39373Inu.A00;
            objA0v = c39373Inu.A01;
        }
        htz2.A06.put(iA1B, objA0v);
    }

    public boolean A01(Object obj) {
        if (this instanceof C39373Inu) {
            C39373Inu c39373Inu = (C39373Inu) this;
            int i = c39373Inu.A00;
            Object obj2 = c39373Inu.A01;
            Object objA01 = HTZ.A01((HTZ) obj, i);
            if (objA01 == obj2) {
                return false;
            }
            if (!(obj2 instanceof Number)) {
                return !AbstractC36679HbS.A00(objA01, obj2);
            }
            if (objA01 instanceof Number) {
                Number number = (Number) objA01;
                Number number2 = (Number) obj2;
                if (number.longValue() == number2.longValue() && number.doubleValue() == number2.doubleValue()) {
                    return false;
                }
            }
        }
        return true;
    }
}
