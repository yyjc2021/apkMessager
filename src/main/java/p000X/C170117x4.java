package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7x4 */
/* loaded from: classes5.dex */
public final class C170117x4 implements InterfaceC22048Aek {
    public final Context A00;
    public final LifecycleOwner A01;
    public final FbUserSession A02;
    public final AbstractC90674Kz A03;
    public final ThreadKey A04;
    public final C170107x3 A05;
    public final C4H5 A06;
    public final InterfaceC22290AjA A07;
    public final InterfaceC90084Ig A08;
    public final C0K4 A09;

    public C170117x4(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, C170107x3 c170107x3, C4H5 c4h5, InterfaceC22290AjA interfaceC22290AjA, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(c170107x3, 3);
        C24750yX.A0G(fbUserSession, 4);
        C24750yX.A0G(c4h5, 5);
        C24750yX.A0G(lifecycleOwner, 6);
        C24750yX.A0G(interfaceC90084Ig, 7);
        C24750yX.A0G(interfaceC22290AjA, 8);
        C24750yX.A0G(abstractC90674Kz, 9);
        this.A00 = context;
        this.A04 = threadKey;
        this.A05 = c170107x3;
        this.A02 = fbUserSession;
        this.A06 = c4h5;
        this.A01 = lifecycleOwner;
        this.A08 = interfaceC90084Ig;
        this.A07 = interfaceC22290AjA;
        this.A03 = abstractC90674Kz;
        this.A09 = AnonymousClass016.A00(C0RG.A01, new C170127x5(this));
    }

    @Override // p000X.InterfaceC22048Aek
    public InterfaceC22237AiH B2t(InterfaceC21908AcS interfaceC21908AcS) {
        return ((C170297xM) this.A09.getValue()).B2t(interfaceC21908AcS);
    }
}
