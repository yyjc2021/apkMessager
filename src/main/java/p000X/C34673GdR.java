package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.FetchMessagesContextParams;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GdR */
/* loaded from: classes7.dex */
public final class C34673GdR implements CallerContextable {
    public static final AtomicInteger A06 = new AtomicInteger(0);
    public static final String __redex_internal_original_name = "MessagesContextThreadLoader";
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2AC A00(FbUserSession fbUserSession, ThreadKey threadKey, C34673GdR c34673GdR, String str, long j) {
        boolean z;
        boolean z2;
        Bundle bundleA0G = C18N.A0G();
        Preconditions.checkNotNull(threadKey);
        Preconditions.checkNotNull(threadKey);
        if (AbstractC29281Ij.A0A(str)) {
            z = j > 0;
        }
        Preconditions.checkArgument(z);
        FetchMessagesContextParams fetchMessagesContextParams = new FetchMessagesContextParams();
        if (AbstractC29281Ij.A0A(str)) {
            z2 = j > 0;
        }
        Preconditions.checkArgument(z2);
        fetchMessagesContextParams.A03 = threadKey;
        fetchMessagesContextParams.A04 = str;
        fetchMessagesContextParams.A01 = 20;
        fetchMessagesContextParams.A00 = 20;
        fetchMessagesContextParams.A02 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable(C18M.A00(1297), fetchMessagesContextParams);
        return C2AA.A00(new C35926H7q(threadKey, str, j), ECG.A09(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(C34673GdR.class), ECH.A0A(c34673GdR.A02), C18M.A00(1304), -1940330181), true), C273418w.A0E(c34673GdR.A01));
    }
}
