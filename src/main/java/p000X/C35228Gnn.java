package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gnn */
/* loaded from: classes7.dex */
public final class C35228Gnn implements InterfaceC76553fX {
    public final C273418w A00 = C273518x.A00(99582);

    @Override // p000X.InterfaceC76553fX
    public /* bridge */ /* synthetic */ void AAV(Context context, Fragment fragment, FbUserSession fbUserSession, InterfaceC883249o interfaceC883249o) {
        EVZ evz = (EVZ) fragment;
        C18P.A1I(evz, interfaceC883249o);
        evz.A03 = new C33744Fut(interfaceC883249o);
    }

    @Override // p000X.InterfaceC76553fX
    public /* bridge */ /* synthetic */ Fragment AJo() {
        return new EVZ();
    }

    @Override // p000X.InterfaceC76553fX
    public Class AgO() {
        return EVZ.class;
    }

    @Override // p000X.InterfaceC76553fX
    public C45901zy BHc(Context context) {
        Drawable drawable = context.getDrawable(AbstractC93754aD.A0O().A06(EnumC34131dQ.A3d, EnumC45771zl.SIZE_32));
        if (drawable != null) {
            return AbstractC45891zx.A00(drawable, 22, -1, 28, -1);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC76553fX
    public String BHd(Context context) {
        return C18N.A0t(context, 2132021577);
    }

    @Override // p000X.InterfaceC76553fX
    public String BK0(Context context) {
        C24750yX.A0G(context, 0);
        return C18N.A0t(context, 2132034608);
    }

    @Override // p000X.InterfaceC76553fX
    public ImmutableList BKF() {
        return C18N.A0c();
    }

    @Override // p000X.InterfaceC76553fX
    public boolean Bay(Fragment fragment) {
        return false;
    }

    @Override // p000X.InterfaceC76553fX
    public boolean Bb0(Fragment fragment) {
        return ((EVZ) fragment).A07;
    }

    @Override // p000X.InterfaceC76553fX
    public void BvZ(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if (z) {
            return;
        }
        C273418w.A0G(this.A00);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1044));
        if (c62112rgA0A.isSampled()) {
            AbstractC165617oR.A12(c62112rgA0A, ((FbUserSessionImpl) fbUserSession).A00);
        }
    }

    @Override // p000X.InterfaceC76553fX
    public void CuG(Fragment fragment) {
        ((EVZ) fragment).A0C.A05(0, true);
    }

    @Override // p000X.InterfaceC76553fX
    public void D59(Fragment fragment, C33931d2 c33931d2) {
        C24750yX.A0G(c33931d2, 1);
        ((EVZ) fragment).A04 = new C33745Fuu(c33931d2);
    }
}
