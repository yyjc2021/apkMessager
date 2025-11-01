package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.Either;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1dd */
/* loaded from: classes2.dex */
public final class C34241dd {
    public final Context A00;
    public final C273418w A01;

    public C34241dd() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = C273318u.A00(100098);
    }

    public final C34251de A00(FbUserSession fbUserSession, ThreadViewParams threadViewParams) {
        Either eitherA00;
        ArrayList arrayListA0v;
        ThreadKey threadKey = threadViewParams.A08;
        EnumC28021Bz enumC28021Bz = threadViewParams.A0E;
        HeterogeneousMap heterogeneousMapA00 = AbstractC1733587l.A00(fbUserSession, threadViewParams);
        MessageDeepLinkInfo messageDeepLinkInfo = threadViewParams.A0A;
        if (messageDeepLinkInfo != null) {
            eitherA00 = Either.A00(messageDeepLinkInfo.A04);
            ImmutableList immutableListA00 = messageDeepLinkInfo.A00();
            C24750yX.A0C(immutableListA00);
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA00);
            Iterator<E> it = immutableListA00.iterator();
            while (it.hasNext()) {
                C18Q.A0Z(arrayListA1R, it);
            }
            arrayListA0v = AnonymousClass001.A0v(arrayListA1R);
        } else {
            eitherA00 = null;
            arrayListA0v = null;
        }
        return C143516nI.A00(eitherA00, threadKey, enumC28021Bz, heterogeneousMapA00, null, threadViewParams.A0S, arrayListA0v, 0, threadViewParams.A0j);
    }
}
