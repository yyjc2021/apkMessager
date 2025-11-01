package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class GPY {
    public final C273418w A01 = C273318u.A00(69081);
    public final C273418w A00 = ECG.A0N();

    public static final C34225GDi A00(Context context, ContextualProfileLoggingData contextualProfileLoggingData, String str, String str2) {
        AbstractC93754aD.A1L(context, contextualProfileLoggingData);
        C34225GDi c34225GDi = (C34225GDi) C28231Dh.A01(context, 100129);
        if (c34225GDi == null) {
            throw AnonymousClass001.A0O();
        }
        c34225GDi.A03(str2, str);
        String str3 = contextualProfileLoggingData.A02;
        C24750yX.A0C(str3);
        c34225GDi.A02("entry_point", str3);
        String str4 = contextualProfileLoggingData.A03;
        C24750yX.A0C(str4);
        c34225GDi.A02(AbstractC165597oP.A00(521), str4);
        c34225GDi.A02(AbstractC165597oP.A00(581), String.valueOf(contextualProfileLoggingData.A04));
        ThreadKey threadKey = contextualProfileLoggingData.A00;
        if (threadKey != null) {
            String strA0y = threadKey.A0y();
            C24750yX.A0C(strA0y);
            c34225GDi.A02("thread_key", strA0y);
        }
        return c34225GDi;
    }

    public static C34225GDi A01(EVt eVt) {
        eVt.A0I.get();
        Context context = eVt.A01;
        String str = EVt.A02(eVt).A17;
        ProfileFragmentParams profileFragmentParamsA01 = EVt.A01(eVt);
        Preconditions.checkNotNull(profileFragmentParamsA01, "profileFragmentParams should never be null");
        return A00(context, profileFragmentParamsA01.A01(), "profile_in_messenger_thread_action", str);
    }
}
