package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GJW {
    public static final List A00(List list, String str) {
        Object obj;
        EnumC32535FOl enumC32535FOl;
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            EEv eEv = (EEv) AbstractC12100Xa.A0V((List) next);
            if (eEv != null && (enumC32535FOl = eEv.A01) != null) {
                obj = enumC32535FOl._loggingName;
            }
            if (C24750yX.areEqual(obj, str)) {
                obj = next;
                break;
            }
        }
        return (List) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    public final C31760EsA A01(FbUserSession fbUserSession, List list) {
        EEv eEv;
        List list2;
        ArrayList arrayListA0o;
        EEv eEv2;
        C30246EEu c30246EEu;
        C30246EEu c30246EEu2;
        C24750yX.A0G(fbUserSession, 0);
        EEv eEv3 = (EEv) AbstractC12100Xa.A0V(list);
        if (eEv3 == null || (c30246EEu2 = (C30246EEu) eEv3.A03(EEv.A06)) == null || c30246EEu2.A00 == null) {
            eEv = null;
        } else {
            eEv = (EEv) AbstractC12100Xa.A0U(list);
            list = AbstractC12100Xa.A0o(list, 1);
        }
        ArrayList arrayListA1E = AbstractC16250gj.A1E(AnonymousClass001.A0t());
        for (EEv eEv4 : list) {
            if ((eEv4.A03(EEv.A05) == null || ((Collection) AbstractC12100Xa.A0W(arrayListA1E)).isEmpty()) && ((c30246EEu = (C30246EEu) eEv4.A03(EEv.A06)) == null || c30246EEu.A00 == null)) {
                ((List) AbstractC12100Xa.A0W(arrayListA1E)).add(eEv4);
            } else {
                arrayListA1E.add(AbstractC16250gj.A1E(eEv4));
            }
        }
        List list3 = (List) AbstractC12100Xa.A0V(arrayListA1E);
        if (list3 == null || (eEv2 = (EEv) AbstractC12100Xa.A0V(list3)) == null || eEv2.A03(EEv.A05) != null) {
            list2 = null;
            arrayListA0o = arrayListA1E;
        } else {
            list2 = (List) AbstractC12100Xa.A0U(arrayListA1E);
            arrayListA0o = AbstractC12100Xa.A0o(arrayListA1E, 1);
        }
        List listA00 = A00(arrayListA0o, "meta_ai_typeahead");
        ArrayList arrayListA0q = arrayListA0o;
        if (listA00 != null) {
            arrayListA0q = AbstractC12100Xa.A0q(arrayListA0o, C18N.A13(listA00));
        }
        List listA002 = A00(arrayListA0q, "message_search");
        Collection collectionA0q = arrayListA0q;
        if (listA002 != null) {
            collectionA0q = AbstractC12100Xa.A0q(arrayListA0q, C18N.A13(listA002));
        }
        ArrayList arrayListA1T = AnonymousClass177.A1T(collectionA0q);
        ArrayList arrayList = arrayListA1T.isEmpty() ? null : arrayListA1T;
        C31760EsA c31760EsA = new C31760EsA();
        c31760EsA.A00 = eEv;
        c31760EsA.A02 = list2;
        c31760EsA.A01 = listA00;
        c31760EsA.A03 = listA002;
        c31760EsA.A04 = arrayList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31760EsA;
    }
}
