package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.82r */
/* loaded from: classes5.dex */
public final class C1722582r {
    public Context A00;
    public EnumC32520FNw A01;
    public GLQ A02;
    public C35508GtX A03;
    public final C273418w A08 = C273318u.A00(67543);
    public final C273418w A07 = C273318u.A00(100610);
    public final C273418w A06 = C273318u.A00(100608);
    public final C273418w A05 = C273318u.A00(100609);
    public final C273418w A04 = C273518x.A00(101072);

    public static ArrayList A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        C24750yX.A0G(fbUserSession, 1);
        ArrayList arrayList = new ArrayList();
        C48332Ba c48332Ba = (C48332Ba) C1C7.A02(null, fbUserSession, 65744);
        C4GG it = threadSummary.A1B.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
            C24750yX.A0F(threadParticipant);
            User userA00 = c48332Ba.A00(C2NN.A00(threadParticipant));
            if (userA00 != null && userA00.A02() != C2MA.NOT_BLOCKED) {
                arrayList.add(userA00);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x010b A[LOOP:2: B:101:0x0109->B:102:0x010b, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        List listA0t;
        C24750yX.A0G(threadSummary, 0);
        C24750yX.A0G(fbUserSession, 1);
        ThreadKey threadKey = threadSummary.A0i;
        if ((!threadKey.A1L() && !threadKey.A11() && !ThreadKey.A0a(threadKey) && !C2TH.A04(threadSummary)) || !C5T5.A04(threadSummary, ((FbUserSessionImpl) fbUserSession).A00)) {
            return false;
        }
        C8AR c8ar = (C8AR) this.A08.A00.get();
        ArrayList arrayListA00 = A00(fbUserSession, threadSummary);
        boolean zContainsAll = true;
        String strValueOf = String.valueOf(threadKey.A0x());
        if (threadKey.A1J() || C2TH.A07(threadSummary)) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = arrayListA00.iterator();
            while (it.hasNext()) {
                User userA0Z = C18N.A0Z(it);
                if (((C113355Tl) C273418w.A0D(c8ar.A01)).A0B(threadSummary, userA0Z.A0n)) {
                    arrayListA0t.add(userA0Z);
                }
            }
            arrayListA00 = arrayListA0t;
        }
        if (arrayListA00.isEmpty()) {
            C48c c48cEdit = ((FbSharedPreferences) c8ar.A00.A00.get()).edit();
            C28051Cd c28051Cd = C1DM.A5F;
            c48cEdit.Co4(C18O.A0K(C1DM.A46.A06(Uri.encode(strValueOf)), "/blockee_warning_was_dismissed"));
            c48cEdit.commit();
        } else {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Iterator it2 = arrayListA00.iterator();
            while (it2.hasNext()) {
                hashSetA0x.add(C18N.A0Z(it2).A17);
            }
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c8ar.A00);
            C28051Cd c28051Cd2 = C1DM.A5F;
            List listA04 = new C03L("\\.").A04(AbstractC93754aD.A0q(fbSharedPreferencesA0B, C18O.A0K(C1DM.A46.A06(Uri.encode(strValueOf)), "/blockee_warning_was_dismissed")), 0);
            if (listA04.isEmpty()) {
                listA0t = C17700kr.A00;
                String[] strArrA1b = C18N.A1b(listA0t, 0);
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                while (i < r1) {
                }
                zContainsAll = hashSetA0x2.containsAll(hashSetA0x);
                if (zContainsAll) {
                    C8AR.A00(c8ar, strValueOf, hashSetA0x);
                }
            } else {
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA04, listIteratorA0z);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
                String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                HashSet hashSetA0x22 = AnonymousClass001.A0x();
                for (String str : strArrA1b2) {
                    hashSetA0x22.add(str);
                }
                zContainsAll = hashSetA0x22.containsAll(hashSetA0x);
                if (zContainsAll && hashSetA0x22.size() != hashSetA0x.size()) {
                    C8AR.A00(c8ar, strValueOf, hashSetA0x);
                }
            }
        }
        return !zContainsAll;
    }
}
