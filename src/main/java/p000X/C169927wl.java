package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169927wl implements InterfaceC22049Ael {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final InterfaceC875945w A03;
    public final C0K4 A04;

    public C169927wl(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC875945w interfaceC875945w) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(interfaceC875945w, 3);
        C24750yX.A0G(threadKey, 4);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = interfaceC875945w;
        this.A02 = threadKey;
        this.A04 = AnonymousClass016.A00(C0RG.A01, new C186568qF(this, 28));
    }

    @Override // p000X.InterfaceC22049Ael
    public InterfaceC22220Ahx Azj(InterfaceC21908AcS interfaceC21908AcS) {
        return ((C169967wp) this.A04.getValue()).Azj(interfaceC21908AcS);
    }
}
