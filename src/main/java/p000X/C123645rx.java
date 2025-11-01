package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageCard;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.5rx */
/* loaded from: classes4.dex */
public final class C123645rx {
    public final C273418w A00 = AbstractC93734aB.A0d();

    public static final boolean A00(MontageBucketInfo montageBucketInfo) {
        if (montageBucketInfo != null) {
            ImmutableList immutableList = montageBucketInfo.A02;
            C24750yX.A0C(immutableList);
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    if (((MontageCard) it.next()).A0R) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean A01(FbUserSession fbUserSession, String str) {
        return !(((C51442Pk) C1C7.A02(null, fbUserSession, 65743)).A02(str) == null ? false : A00(r0));
    }
}
