package psi_odin_android;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C19p;
import p000X.C22446Alm;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C29984E3z;
import p000X.C46107LqW;
import p000X.C49275Nl7;

/* loaded from: classes6.dex */
public final class PsiOdinAndroidBridge {
    public static final PsiOdinAndroidBridge INSTANCE = new PsiOdinAndroidBridge();

    public static final float[][] createBatchPsiEmbeddings(List list) {
        C24750yX.A0G(list, 0);
        list.size();
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        C49275Nl7 c49275Nl7 = (C49275Nl7) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 132718);
        ArrayList arrayListA0c = AbstractC12100Xa.A0c(list, C18N.A08(AbstractC93734aB.A0o(fbUserSessionA02, 1), 72623954197480962L));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = arrayListA0c.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            List list2 = (List) next;
            C24750yX.A0G(list2, 0);
            C46107LqW c46107LqWA00 = C49275Nl7.A00(c49275Nl7, C17700kr.A00, new C22446Alm(list2, 39));
            if (c46107LqWA00.A02) {
                Object obj = c46107LqWA00.A00;
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                List list3 = (List) obj;
                int size = list3.size();
                for (int i3 = 0; i3 < size; i3++) {
                    List list4 = (List) list3.get(i3);
                    arrayListA0t.add((list4 == null || list4.size() <= 1) ? new float[0] : list4.get(1));
                }
            } else {
                int size2 = list2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    arrayListA0t.add(new float[0]);
                }
            }
            i = i2;
        }
        return (float[][]) arrayListA0t.toArray(new float[0][]);
    }

    public static final float[] createPsiEmbeddings(String str) {
        C24750yX.A0G(str, 0);
        C46107LqW c46107LqWA00 = C49275Nl7.A00((C49275Nl7) AbstractC29061Hl.A06(C18P.A0K(), 132718), C17700kr.A00, new C29984E3z(str, 0));
        List list = (List) c46107LqWA00.A00;
        return (!c46107LqWA00.A02 || list == null || list.size() <= 1) ? new float[0] : (float[]) list.get(1);
    }
}
