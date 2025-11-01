package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.IfT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39057IfT extends AbstractC57340Slf {
    public Context A00;
    public Uri A01;
    public FbUserSession A02;
    public C273418w A03;
    public InterfaceC44608KzS A04;
    public StickerGridView A05;
    public C5VY A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public String A09;
    public String A0A;
    public C0X0 A0B;
    public MigColorScheme A0C;

    @Override // p000X.AbstractC57340Slf
    public Uri A01() {
        return this.A01;
    }

    @Override // p000X.AbstractC57340Slf
    public void A05() {
        ((C125375vG) C273418w.A0D(this.A03)).AEA();
    }

    @Override // p000X.AbstractC57340Slf
    public int A0B() {
        return 1;
    }

    @Override // p000X.AbstractC57340Slf
    public View A0C(Context context, View view, FbUserSession fbUserSession) {
        C24750yX.A0I(fbUserSession, context);
        StickerGridView stickerGridView = view instanceof StickerGridView ? (StickerGridView) view : new StickerGridView(context);
        ImmutableList immutableList = this.A07;
        if (immutableList != null) {
            stickerGridView.A0i(immutableList, null, null, super.A00);
        } else {
            stickerGridView.A0a(null, C18N.A0t(this.A00, 2132033450), null);
            ((C125375vG) C273418w.A0D(this.A03)).AEA();
            ((C125375vG) C273418w.A0D(this.A03)).A00 = new C42358K4m(this, 2);
            ((C125375vG) C273418w.A0D(this.A03)).A00(new C156977Xi(this.A08));
        }
        C0X0 c0x0 = this.A0B;
        if (c0x0 != null) {
            stickerGridView.A0b(c0x0);
        }
        stickerGridView.A0d(this.A04);
        stickerGridView.A0g(this.A06);
        MigColorScheme migColorSchemeA00 = this.A0C;
        if (migColorSchemeA00 == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        stickerGridView.A0c(migColorSchemeA00);
        String str = this.A09;
        C24750yX.A0C(str);
        stickerGridView.setTag(str);
        String str2 = this.A09;
        C24750yX.A0C(str2);
        stickerGridView.A0j(str2);
        this.A05 = stickerGridView;
        return stickerGridView;
    }

    @Override // p000X.AbstractC57340Slf
    public String A0E() {
        String str = this.A09;
        C24750yX.A0C(str);
        return str;
    }

    @Override // p000X.AbstractC57340Slf
    public String A0F() {
        return this.A0A;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0G() {
        super.A00 = false;
        StickerGridView stickerGridView = this.A05;
        if (stickerGridView != null) {
            stickerGridView.A0X();
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A0H(C0X0 c0x0) {
        C24750yX.A0G(c0x0, 0);
        StickerGridView stickerGridView = this.A05;
        if (stickerGridView != null) {
            stickerGridView.A0b(c0x0);
        }
        this.A0B = c0x0;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0J(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        super.A00 = true;
        StickerGridView stickerGridView = this.A05;
        if (stickerGridView != null) {
            stickerGridView.A0W();
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A0K(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A0C = migColorScheme;
        StickerGridView stickerGridView = this.A05;
        if (stickerGridView != null) {
            stickerGridView.A0c(migColorScheme);
        }
    }

    @Override // p000X.AbstractC57340Slf
    public boolean A0L() {
        StickerGridView stickerGridView = this.A05;
        return stickerGridView != null && AbstractC22354AkF.A1Z(stickerGridView);
    }
}
