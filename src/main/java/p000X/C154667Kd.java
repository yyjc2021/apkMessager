package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.7Kd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154667Kd extends C1H4 {
    public FbUserSession A00;
    public C79793nF A01;
    public C109645Ch A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        ArrayList arrayListA1R;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2GK c2gkA05 = C2GI.A05(c41681s6);
        c2gkA05.A0L();
        FbUserSession fbUserSession = this.A00;
        C109645Ch c109645Ch = this.A02;
        ImmutableList immutableList = c109645Ch.A02;
        C79793nF c79793nF = this.A01;
        if (immutableList == null || immutableList.isEmpty()) {
            arrayListA1R = null;
        } else {
            arrayListA1R = AnonymousClass177.A1R(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                E7D e7d = (E7D) it.next();
                C5CP c5cpA05 = C5CO.A05(c41681s6);
                c5cpA05.A2P(fbUserSession);
                c5cpA05.A2Q(e7d);
                c5cpA05.A2R(c79793nF);
                arrayListA1R.add(c5cpA05.A2N());
            }
        }
        c2gkA05.A2Q(arrayListA1R);
        c2gkA05.A01.A00 = c109645Ch.A00;
        c2gkA05.A0D();
        C2GI c2gi = c2gkA05.A01;
        C24750yX.A0C(c2gi);
        return c2gi;
    }
}
