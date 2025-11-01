package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.thread.MsysThreadTypeMetadata;

/* renamed from: X.GKz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34384GKz {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final String A03;
    public final Context A04;

    public C34384GKz(Context context, String str) {
        C24750yX.A0G(context, 1);
        this.A04 = context;
        this.A03 = str;
        this.A00 = C273318u.A01(context, 68401);
        this.A01 = AbstractC22354AkF.A0U(context);
        this.A02 = C273518x.A00(100340);
    }

    public static final void A00(Context context, ThreadKey threadKey, ThreadKey threadKey2, Long l, String str, String str2) {
        if (threadKey.A17()) {
            ((C22724AqU) C273318u.A05(context, 83048)).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(threadKey2), String.valueOf(l), threadKey.toString(), null, str, "resume_chat_popup", str2, null, null, null));
        }
    }

    public final void A01(Context context, EnumC52332Tp enumC52332Tp, FbUserSession fbUserSession, ThreadKey threadKey, ThreadKey threadKey2, Integer num, Long l) throws Resources.NotFoundException {
        int i;
        C273418w.A0G(this.A00);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(context, this.A01);
        AbstractC22355AkG.A14(context.getResources(), c23061AwOA0U, 2132034898);
        Resources resources = context.getResources();
        if (C2TH.A02(enumC52332Tp, threadKey, num)) {
            i = 2132034895;
        } else {
            i = 2132034896;
            if (threadKey.A17()) {
                i = 2132034901;
            }
        }
        AbstractC22354AkF.A13(resources, c23061AwOA0U, i);
        c23061AwOA0U.A0G(new DialogInterfaceOnClickListenerC34458GTn(1, context, threadKey2, num, threadKey, enumC52332Tp, fbUserSession, l, this), context.getResources().getString(2132034897));
        c23061AwOA0U.A0E(new DialogInterfaceOnClickListenerC34458GTn(2, context, threadKey2, num, threadKey, enumC52332Tp, fbUserSession, l, this), context.getResources().getString(R.string.cancel));
        c23061AwOA0U.A06(new GTL(enumC52332Tp, fbUserSession, threadKey, this, num));
        AbstractC22355AkG.A17(c23061AwOA0U);
    }

    public final void A02(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0I(fbUserSession, context);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        ThreadKey threadKey = threadSummary.A0g;
        Long lA1A = ECF.A1A(threadSummary);
        EnumC52332Tp enumC52332Tp = threadSummary.A0U;
        MsysThreadTypeMetadata msysThreadTypeMetadata = (MsysThreadTypeMetadata) threadSummary.B06().A00(MsysThreadTypeMetadata.A01);
        A01(context, enumC52332Tp, fbUserSession, threadKeyA0b, threadKey, msysThreadTypeMetadata != null ? Integer.valueOf(msysThreadTypeMetadata.A00) : null, lA1A);
    }
}
