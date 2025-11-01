package p000X;

import android.content.Context;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserKey;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Deprecated;

/* renamed from: X.51S */
/* loaded from: classes4.dex */
public final class C51S {
    public final Context A00;
    public final C273418w A01;
    public final C77713jH A02;

    public C51S(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A02 = (C77713jH) C272118f.A01(32774);
        this.A01 = C273518x.A00(16421);
    }

    @NeverInline
    public static final ThreadKey A00(C51S c51s, UserKey userKey) {
        EnumC27841Bf enumC27841Bf = userKey.type;
        if (enumC27841Bf == null || enumC27841Bf.ordinal() != 0) {
            throw AnonymousClass001.A0L("Unsupported UserKey type.");
        }
        String str = userKey.f3830id;
        C24750yX.A0C(str);
        return c51s.A02(Long.parseLong(str));
    }

    public ThreadKey A01(long j) {
        String str;
        ViewerContext viewerContextBO7 = ((InterfaceC90234Iy) AbstractC93744aC.A0c(this.A00, 1, 66268)).BO7();
        if (viewerContextBO7 == null || (str = viewerContextBO7.mUserId) == null) {
            return null;
        }
        return ThreadKey.A0K(j, Long.parseLong(str));
    }

    @NeverInline
    public ThreadKey A02(long j) {
        String str;
        ViewerContext viewerContextBO7 = ((InterfaceC90234Iy) C28231Dh.A01(this.A00, 66268)).BO7();
        if (viewerContextBO7 == null || (str = viewerContextBO7.mUserId) == null) {
            return null;
        }
        return ThreadKey.A0N(j, Long.parseLong(str));
    }

    public ThreadKey A03(long j) {
        String str;
        ViewerContext viewerContextBO7 = ((InterfaceC90234Iy) AbstractC93744aC.A0c(this.A00, 1, 66268)).BO7();
        if (viewerContextBO7 == null || (str = viewerContextBO7.mUserId) == null) {
            return null;
        }
        return ThreadKey.A0O(j, Long.parseLong(str));
    }

    public ThreadKey A04(UserFbidIdentifier userFbidIdentifier) {
        String str = userFbidIdentifier.A00;
        C24750yX.A0C(str);
        return A02(Long.parseLong(str));
    }

    @Deprecated(message = "This method is deprecated in favor of resolveThreadKeyForOtherUser")
    public ThreadKey A05(UserKey userKey) {
        C24750yX.A0G(userKey, 0);
        return A00(this, userKey);
    }

    public ListenableFuture A06(UserKey userKey) {
        SingletonImmutableSet singletonImmutableSet = new SingletonImmutableSet(userKey);
        if (singletonImmutableSet.size() != 1) {
            throw AnonymousClass001.A0q("Can only resolve single user keys");
        }
        Object objA0N = AbstractC12100Xa.A0N(singletonImmutableSet);
        C24750yX.A0C(objA0N);
        ListenableFuture listenableFutureA09 = C1E6.A09(A00(this, (UserKey) objA0N));
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }

    public void A07(InterfaceC36295HMw interfaceC36295HMw, UserKey userKey) {
        ListenableFuture listenableFutureA06 = A06(userKey);
        listenableFutureA06.addListener(new HC3(interfaceC36295HMw, listenableFutureA06), C273418w.A0E(this.A01));
    }
}
