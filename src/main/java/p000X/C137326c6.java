package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6c6 */
/* loaded from: classes4.dex */
public final class C137326c6 extends AbstractC187838sf {
    public final C867341v A00;
    public final FbUserSession A01;

    public C137326c6(Context context, FbUserSession fbUserSession, C867341v c867341v) {
        super(context);
        this.A01 = fbUserSession;
        this.A00 = c867341v;
    }

    @Override // p000X.AbstractC187838sf
    public void A01() {
        this.A00.A04(super.A01);
        C137916d8 c137916d8A00 = A00();
        if (c137916d8A00 != null) {
            c137916d8A00.A0A(super.A01);
        }
    }

    @Override // p000X.AbstractC187838sf
    public void A02() {
        this.A00.A04(false);
        C137916d8 c137916d8A00 = A00();
        if (c137916d8A00 != null) {
            c137916d8A00.A08(true);
            c137916d8A00.A0A(false);
        }
    }

    @Override // p000X.AbstractC187838sf
    public boolean A03() {
        return this.A00.A02 != C0RG.A0N;
    }

    @Override // p000X.AbstractC187838sf
    public boolean A04(View view, int i) {
        int width = view.getRootView().getWidth();
        FbUserSession fbUserSession = this.A01;
        this.A03.get();
        return i < (C157327Zo.A00(fbUserSession) ? width / 8 : width / 4);
    }
}
