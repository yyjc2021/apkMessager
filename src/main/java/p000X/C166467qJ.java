package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7qJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166467qJ implements InterfaceC22135AgL {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final InterfaceC90084Ig A04;
    public final C0K4 A05;
    public final boolean A06;

    public C166467qJ(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig, boolean z) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        C24750yX.A0G(interfaceC90084Ig, 5);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A03 = threadKey;
        this.A06 = z;
        this.A04 = interfaceC90084Ig;
        this.A02 = C273318u.A00(68523);
        this.A05 = AnonymousClass016.A00(C0RG.A01, new C186568qF(this, 26));
    }

    @Override // p000X.InterfaceC22135AgL
    public InterfaceC22233AiB B7Q(InterfaceC21908AcS interfaceC21908AcS) {
        return ((C169907wj) this.A05.getValue()).B7Q(interfaceC21908AcS);
    }

    @Override // p000X.InterfaceC22135AgL
    public InterfaceC22233AiB BEb(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS, Integer num) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(num, 1);
        return ((C169907wj) this.A05.getValue()).BEb(fbUserSession, interfaceC21908AcS, num);
    }
}
