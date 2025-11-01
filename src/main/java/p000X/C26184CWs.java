package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.CWs */
/* loaded from: classes6.dex */
public final class C26184CWs {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;

    public final void A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, String str) {
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (!threadKeyA0b.A11()) {
            ((C1289265n) C273418w.A0D(this.A02)).A06(threadKeyA0b, str);
            return;
        }
        Object objA03 = C1C7.A03(this.A01.A00.A00, fbUserSession, 82943);
        ImmutableList immutableList = threadSummary.A1B;
        C24750yX.A0C(immutableList);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            ParticipantInfo participantInfo = AbstractC93734aB.A0j(it).A05;
            String str2 = participantInfo.A0G.f3830id;
            if (str2 == null) {
                throw AnonymousClass001.A0P("userFbid must not be null");
            }
            C1CP c1cpA0g = AbstractC22352AkD.A0g();
            c1cpA0g.A04(str2);
            c1cpA0g.A0v = participantInfo.A0A.A00;
            arrayListA1R.add(new User(c1cpA0g));
        }
        ImmutableList immutableListA0d = C18N.A0d(arrayListA1R);
        String str3 = threadSummary.A1s;
        if (Platform.stringIsNullOrEmpty(str3)) {
            str3 = null;
        }
        EnumC28021Bz enumC28021Bz = EnumC28021Bz.A2X;
        AbstractC42681u7.A02(null, null, new C29050DmC(context, enumC28021Bz, immutableListA0d, objA03, str3, null, 9), AbstractC93754aD.A10(), 3);
    }
}
