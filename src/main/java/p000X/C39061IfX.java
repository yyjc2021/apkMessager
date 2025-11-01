package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;

/* renamed from: X.IfX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39061IfX extends AbstractC57340Slf {
    public Context A00;
    public FbUserSession A01;
    public InterfaceC44608KzS A02;
    public StickerGridView A03;
    public C147156tk A04;
    public String A05;
    public C0X0 A06;
    public MigColorScheme A07;

    public static final void A00(C39061IfX c39061IfX) {
        C147156tk c147156tk = c39061IfX.A04;
        Bundle bundle = Bundle.EMPTY;
        C24750yX.A0D(bundle);
        C1E6.A0D(KJX.A01(c39061IfX, 27), c147156tk.AWD(bundle));
    }

    @Override // p000X.AbstractC57340Slf
    public int A0B() {
        return 1;
    }

    @Override // p000X.AbstractC57340Slf
    public View A0C(Context context, View view, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 1);
        StickerGridView stickerGridView = (view == null || !(view instanceof StickerGridView)) ? new StickerGridView(context) : (StickerGridView) view;
        stickerGridView.A0a(null, C18N.A0t(context, 2132033450), null);
        A00(this);
        stickerGridView.A0g(C5VY.A0F);
        stickerGridView.A0d(this.A02);
        MigColorScheme migColorSchemeA00 = this.A07;
        if (migColorSchemeA00 == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        stickerGridView.A0c(migColorSchemeA00);
        stickerGridView.setTag("favorites_tab_id");
        stickerGridView.A0j("favorites_tab_id");
        C0X0 c0x0 = this.A06;
        if (c0x0 != null) {
            stickerGridView.A0b(c0x0);
        }
        this.A03 = stickerGridView;
        return stickerGridView;
    }

    @Override // p000X.AbstractC57340Slf
    public EnumC34131dQ A0D() {
        return EnumC34131dQ.A1B;
    }

    @Override // p000X.AbstractC57340Slf
    public String A0E() {
        return "favorites_tab_id";
    }

    @Override // p000X.AbstractC57340Slf
    public String A0F() {
        return this.A05;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0G() {
        super.A00 = false;
        StickerGridView stickerGridView = this.A03;
        if (stickerGridView != null) {
            stickerGridView.A0X();
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A0H(C0X0 c0x0) {
        C24750yX.A0G(c0x0, 0);
        StickerGridView stickerGridView = this.A03;
        if (stickerGridView != null) {
            stickerGridView.A0b(c0x0);
        }
        this.A06 = c0x0;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0I(LifecycleOwner lifecycleOwner) {
        C147696uf c147696uf = new C147696uf(this.A00);
        c147696uf.A00 = new C50888OgQ(this, 20);
        lifecycleOwner.getLifecycle().addObserver(c147696uf);
    }

    @Override // p000X.AbstractC57340Slf
    public void A0J(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        super.A00 = true;
        StickerGridView stickerGridView = this.A03;
        if (stickerGridView != null) {
            stickerGridView.A0W();
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A0K(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A07 = migColorScheme;
        StickerGridView stickerGridView = this.A03;
        if (stickerGridView != null) {
            stickerGridView.A0c(migColorScheme);
        }
    }

    @Override // p000X.AbstractC57340Slf
    public boolean A0L() {
        StickerGridView stickerGridView = this.A03;
        if (stickerGridView != null) {
            return AbstractC22354AkF.A1Z(stickerGridView);
        }
        return false;
    }
}
