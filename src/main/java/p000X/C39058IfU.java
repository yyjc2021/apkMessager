package p000X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.IfU */
/* loaded from: classes8.dex */
public final class C39058IfU extends AbstractC57340Slf {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public InterfaceC44608KzS A07;
    public InterfaceC30094E8g A08;
    public StickerGridView A09;
    public String A0A;
    public MigColorScheme A0B;

    @Override // p000X.AbstractC57340Slf
    public boolean A0A(FbUserSession fbUserSession, ThreadKey threadKey, Capabilities capabilities) {
        C24750yX.A0G(fbUserSession, 0);
        if (!capabilities.A00(149)) {
            return false;
        }
        C146606sq c146606sq = (C146606sq) C273418w.A0D(this.A05);
        return c146606sq.A05(threadKey, capabilities) || c146606sq.A06(threadKey, capabilities);
    }

    @Override // p000X.AbstractC57340Slf
    public int A0B() {
        return 1;
    }

    @Override // p000X.AbstractC57340Slf
    public View A0C(Context context, View view, FbUserSession fbUserSession) {
        C24750yX.A0I(fbUserSession, context);
        StickerGridView stickerGridView = (view == null || !(view instanceof StickerGridView)) ? new StickerGridView(context) : (StickerGridView) view;
        stickerGridView.A0e(this.A08, StickerGridView.A00(C18N.A0d(C17700kr.A00), C0RG.A01), this.A0A, null, super.A00);
        C1E6.A0D(KJX.A01(this, 28), ((C71T) C273418w.A0D(this.A04)).A02(fbUserSession));
        stickerGridView.A0g(C5VY.A08);
        stickerGridView.A0d(this.A07);
        MigColorScheme migColorSchemeA00 = this.A0B;
        if (migColorSchemeA00 == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        stickerGridView.A0c(migColorSchemeA00);
        stickerGridView.setTag("generated_tab_id");
        stickerGridView.A0j("generated_tab_id");
        CKJ ckj = CKJ.A03;
        C37489Hrk c37489Hrk = stickerGridView.A05;
        if (c37489Hrk == null) {
            throw AnonymousClass001.A0O();
        }
        c37489Hrk.A0H = ckj;
        C0X0 c0x0 = this.A01;
        if (c0x0 != null) {
            stickerGridView.A0b(c0x0);
        }
        this.A09 = stickerGridView;
        return stickerGridView;
    }

    @Override // p000X.AbstractC57340Slf
    public EnumC34131dQ A0D() {
        return EnumC34131dQ.A3u;
    }

    @Override // p000X.AbstractC57340Slf
    public String A0E() {
        return "generated_tab_id";
    }

    @Override // p000X.AbstractC57340Slf
    public String A0F() {
        return this.A0A;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0G() {
        super.A00 = false;
        StickerGridView stickerGridView = this.A09;
        if (stickerGridView != null) {
            stickerGridView.A0X();
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A0H(C0X0 c0x0) {
        C24750yX.A0G(c0x0, 0);
        StickerGridView stickerGridView = this.A09;
        if (stickerGridView != null) {
            stickerGridView.A0b(c0x0);
        }
        this.A01 = c0x0;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0I(LifecycleOwner lifecycleOwner) {
        this.A02 = lifecycleOwner;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0J(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        super.A00 = true;
        C1E6.A0D(KJX.A01(this, 28), ((C71T) C273418w.A0D(this.A04)).A02(fbUserSession));
        StickerGridView stickerGridView = this.A09;
        if (stickerGridView != null) {
            stickerGridView.A0W();
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A0K(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A0B = migColorScheme;
        StickerGridView stickerGridView = this.A09;
        if (stickerGridView != null) {
            stickerGridView.A0c(migColorScheme);
        }
    }

    @Override // p000X.AbstractC57340Slf
    public boolean A0L() {
        StickerGridView stickerGridView = this.A09;
        if (stickerGridView != null) {
            return AbstractC22354AkF.A1Z(stickerGridView);
        }
        return false;
    }
}
