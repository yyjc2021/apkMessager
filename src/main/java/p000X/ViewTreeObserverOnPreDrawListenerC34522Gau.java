package p000X;

import android.view.ViewTreeObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;

/* renamed from: X.Gau, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewTreeObserverOnPreDrawListenerC34522Gau implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: $t */
    public final int f1799$t;
    public final Object A00;

    public ViewTreeObserverOnPreDrawListenerC34522Gau(EVk eVk, int i) {
        this.f1799$t = i;
        this.A00 = eVk;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        short s;
        int i = this.f1799$t;
        EVk eVk = (EVk) this.A00;
        GBs gBs = eVk.A0A;
        Preconditions.checkNotNull(gBs);
        FbUserSession fbUserSession = eVk.A00;
        if (i != 0) {
            AnonymousClass066.A00(fbUserSession);
            s = 2;
        } else {
            AnonymousClass066.A00(fbUserSession);
            s = 3;
        }
        gBs.A01(s);
        eVk.A03.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}
