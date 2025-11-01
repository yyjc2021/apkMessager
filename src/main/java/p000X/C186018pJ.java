package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8pJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186018pJ {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final C4H5 A03;
    public final InterfaceC90084Ig A04;
    public final Integer A05;

    @NeverInline
    public C186018pJ(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C4H5 c4h5, InterfaceC90084Ig interfaceC90084Ig, Integer num) {
        C18Q.A0J(1, interfaceC90084Ig, threadKey, context, fbUserSession);
        this.A04 = interfaceC90084Ig;
        this.A02 = threadKey;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A03 = c4h5;
        this.A05 = num;
    }
}
