package p000X;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Date;

/* loaded from: classes7.dex */
public abstract class GEZ {
    public static final String A00(Context context, C31747Erm c31747Erm, ThreadKey threadKey, int i, int i2) {
        String string;
        C273418w c273418wA01 = C273318u.A01(context, 16689);
        Date date = c31747Erm.A00;
        if (date != null) {
            string = C18O.A0f(context, threadKey.A1H() ? DateFormat.getMediumDateFormat(context).format(date) : ECH.A0Q(c273418wA01).A03(AbstractC93734aB.A07(date.getTime())), i);
        } else {
            string = context.getString(i2);
        }
        C24750yX.A0C(string);
        return string;
    }

    public static final void A01(Context context, FbUserSession fbUserSession, InterfaceC50461OTu interfaceC50461OTu, ThreadKey threadKey, long j) {
        AbstractC165637oT.A1P(threadKey, context, fbUserSession);
        MutableLiveData mutableLiveDataA00 = ((GDW) AbstractC272018e.A05(101066)).A00(context, fbUserSession, j);
        C03G c03g = new C03G();
        C48888Nck c48888Nck = new C48888Nck(0, context, mutableLiveDataA00, interfaceC50461OTu, threadKey, c03g);
        c03g.element = c48888Nck;
        mutableLiveDataA00.observeForever(c48888Nck);
    }
}
