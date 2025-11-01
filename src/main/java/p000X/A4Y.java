package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* loaded from: classes5.dex */
public final class A4Y {
    public static final C7ZE A09 = new C7ZE();
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;

    public static final int A00(ThreadSummary threadSummary, A4Y a4y, MigColorScheme migColorScheme) {
        ThreadThemeInfo threadThemeInfoA00;
        C273418w.A0G(a4y.A07);
        if (threadSummary != null) {
            CompositeThreadThemeInfo compositeThreadThemeInfoAfc = threadSummary.Afc();
            C24750yX.A0C(compositeThreadThemeInfoAfc);
            threadThemeInfoA00 = C113965Wh.A00(migColorScheme, compositeThreadThemeInfoAfc);
        } else {
            threadThemeInfoA00 = null;
        }
        return ((C84583wT) C273418w.A0D(a4y.A06)).A03(migColorScheme, threadThemeInfoA00);
    }

    public static final String A01(ParticipantInfo participantInfo, A4Y a4y) {
        UserKey userKey = participantInfo.A0G;
        if (userKey != null) {
            String strA01 = ((C2NL) C272118f.A01(16776)).A01(((C48332Ba) C273418w.A0D(a4y.A08)).A00(userKey));
            if (strA01 != null && strA01.length() != 0) {
                return strA01;
            }
        }
        String str = participantInfo.A0A.A00;
        return str == null ? "" : str;
    }
}
