package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.GdF */
/* loaded from: classes7.dex */
public final class C34661GdF implements CallerContextable {
    public static final CallerContext A04 = CallerContext.A0A(C34670GdO.class, XplatRemoteAsset.UNKNOWN, "new_broadcast_flow");
    public static final String __redex_internal_original_name = "HoistedThreadsLoader";
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public SettableFuture A03;

    public final SettableFuture A00(FbUserSession fbUserSession, ListenableFuture listenableFuture) {
        C24750yX.A0I(fbUserSession, listenableFuture);
        SettableFuture settableFuture = this.A03;
        if (settableFuture == null) {
            this.A03 = C18N.A0f();
            C273418w.A0E(this.A01).execute(new HEE(fbUserSession, this, listenableFuture));
            settableFuture = this.A03;
            if (settableFuture == null) {
                C24750yX.A0O("resultFuture");
                throw C0RU.createAndThrow();
            }
        }
        return settableFuture;
    }
}
