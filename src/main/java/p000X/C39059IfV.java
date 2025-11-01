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
import com.google.common.collect.ImmutableList;

/* renamed from: X.IfV */
/* loaded from: classes8.dex */
public final class C39059IfV extends AbstractC57340Slf {
    public C0X0 A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public ThreadKey A05;
    public InterfaceC44608KzS A06;
    public InterfaceC30094E8g A07;
    public String A08;
    public MigColorScheme A09;
    public StickerGridView A0A;
    public Capabilities A0B;

    @Override // p000X.AbstractC57340Slf
    public void A07(ThreadKey threadKey) {
        this.A05 = threadKey;
    }

    @Override // p000X.AbstractC57340Slf
    public void A08(Capabilities capabilities) {
        this.A0B = capabilities;
    }

    @Override // p000X.AbstractC57340Slf
    public int A0B() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b  */
    @Override // p000X.AbstractC57340Slf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View A0C(Context context, View view, FbUserSession fbUserSession) {
        boolean z;
        this.A0A = (view == null || !(view instanceof StickerGridView)) ? new StickerGridView(context) : (StickerGridView) view;
        C139266fc c139266fc = (C139266fc) C1C7.A04(fbUserSession, 66663);
        Capabilities capabilities = this.A0B;
        if (capabilities != null) {
            z = capabilities.A00(149) ? false : true;
        }
        ImmutableList immutableListA06 = c139266fc.A06(z, true);
        if (immutableListA06 == null) {
            immutableListA06 = ImmutableList.m410of();
        }
        if (this.A0B != null) {
            if (((C146606sq) this.A03.get()).A05(this.A05, this.A0B)) {
                if (C18N.A1X(C146606sq.A00((C146606sq) this.A03.get()), 36319566308064708L)) {
                    this.A0A.A0e(this.A07, StickerGridView.A00(immutableListA06, C0RG.A01), null, null, super.A00);
                } else {
                    this.A0A.A0i(immutableListA06, this.A08, null, super.A00);
                }
            }
        }
        this.A0A.A0g(C5VY.A0F);
        this.A0A.A0d(this.A06);
        StickerGridView stickerGridView = this.A0A;
        MigColorScheme migColorSchemeA00 = this.A09;
        if (migColorSchemeA00 == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        stickerGridView.A0c(migColorSchemeA00);
        this.A0A.setTag("recent_tab_id");
        StickerGridView stickerGridView2 = this.A0A;
        stickerGridView2.A0j("recent_tab_id");
        C0X0 c0x0 = this.A00;
        if (c0x0 != null) {
            stickerGridView2.A0b(c0x0);
        }
        return this.A0A;
    }

    @Override // p000X.AbstractC57340Slf
    public EnumC34131dQ A0D() {
        return EnumC34131dQ.A22;
    }

    @Override // p000X.AbstractC57340Slf
    public String A0E() {
        return "recent_tab_id";
    }

    @Override // p000X.AbstractC57340Slf
    public String A0F() {
        return this.A08;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0G() {
        super.A00 = false;
        StickerGridView stickerGridView = this.A0A;
        if (stickerGridView != null) {
            stickerGridView.A0X();
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A0H(C0X0 c0x0) {
        StickerGridView stickerGridView = this.A0A;
        if (stickerGridView != null) {
            stickerGridView.A0b(c0x0);
        }
        this.A00 = c0x0;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0I(LifecycleOwner lifecycleOwner) {
        this.A01 = lifecycleOwner;
    }

    @Override // p000X.AbstractC57340Slf
    public void A0J(FbUserSession fbUserSession) {
        super.A00 = true;
        StickerGridView stickerGridView = this.A0A;
        if (stickerGridView != null) {
            stickerGridView.A0W();
        }
    }

    @Override // p000X.AbstractC57340Slf
    public void A0K(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        this.A09 = migColorScheme;
        StickerGridView stickerGridView = this.A0A;
        if (stickerGridView != null) {
            stickerGridView.A0c(migColorScheme);
        }
    }

    @Override // p000X.AbstractC57340Slf
    public boolean A0L() {
        StickerGridView stickerGridView = this.A0A;
        if (stickerGridView != null) {
            return AbstractC22354AkF.A1Z(stickerGridView);
        }
        return false;
    }
}
