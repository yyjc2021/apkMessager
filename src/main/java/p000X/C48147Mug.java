package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Mug, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48147Mug {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ AnonymousClass463 A02;
    public final /* synthetic */ RtcCallStartParams A03;
    public final /* synthetic */ SettableFuture A04;

    @NeverInline
    public C48147Mug(Context context, FbUserSession fbUserSession, AnonymousClass463 anonymousClass463, RtcCallStartParams rtcCallStartParams, SettableFuture settableFuture) {
        this.A04 = settableFuture;
        this.A02 = anonymousClass463;
        this.A03 = rtcCallStartParams;
        this.A00 = context;
        this.A01 = fbUserSession;
    }
}
