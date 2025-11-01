package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.63x */
/* loaded from: classes4.dex */
public final class C63x {
    public static final int A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        String string;
        InterfaceC78183kB interfaceC78183kBA0P = ((C36571hz) C1C7.A05(fbUserSession, 16670)).A0P(threadSummary);
        if (interfaceC78183kBA0P.B2h() == 0) {
            Uri uriAnu = interfaceC78183kBA0P.Anu(0, 0, 0);
            if (uriAnu == null || (string = uriAnu.toString()) == null) {
                return 0;
            }
            return string.hashCode();
        }
        ImmutableList immutableListBMH = interfaceC78183kBA0P.BMH(0, 0);
        C24750yX.A0C(immutableListBMH);
        int size = immutableListBMH.size();
        int iA05 = 0;
        for (int i = 0; i < size; i++) {
            iA05 = AbstractC93734aB.A05(immutableListBMH.toString(), iA05);
        }
        return iA05;
    }
}
