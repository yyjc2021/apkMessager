package p000X;

import android.view.View;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.plugins.SeekBarPreviewThumbnailPlugin;
import com.facebook.video.plugins.SeekBarPreviewThumbnailView;

/* renamed from: X.IhG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39142IhG extends AbstractC39178Ihz {
    public SeekBarPreviewThumbnailPlugin A00;

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "MessengerReelsViewerPluginPack";
    }

    @Override // p000X.AbstractC36482HUz
    public void A0L() {
        super.A0L();
        SeekBarPreviewThumbnailPlugin seekBarPreviewThumbnailPlugin = this.A00;
        if (seekBarPreviewThumbnailPlugin != null) {
            seekBarPreviewThumbnailPlugin.A0L();
            seekBarPreviewThumbnailPlugin.A0H();
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0T(C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899) {
        C24750yX.A0G(c167227rv, 0);
        AbstractC22363AkO.A1U(playerOrigin, c6i3, c6j9, c6ic);
        C24750yX.A0G(anonymousClass899, 5);
        super.A0T(c6i3, playerOrigin, c167227rv, c6j9, c6ic, l6q, anonymousClass899);
        SeekBarPreviewThumbnailPlugin seekBarPreviewThumbnailPlugin = this.A00;
        if (seekBarPreviewThumbnailPlugin != null) {
            seekBarPreviewThumbnailPlugin.A0S(this);
            seekBarPreviewThumbnailPlugin.A0T(c6i3, playerOrigin, c167227rv, c6j9, c6ic, l6q, anonymousClass899);
        }
    }

    @Override // p000X.AbstractC39178Ihz, p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        int i;
        C24750yX.A0G(c6j9, 0);
        super.A0d(c6j9, z);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b1410);
        if (viewFindViewById != null) {
            SeekBarPreviewThumbnailPlugin seekBarPreviewThumbnailPlugin = (SeekBarPreviewThumbnailPlugin) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b140f);
            this.A00 = seekBarPreviewThumbnailPlugin;
            if (seekBarPreviewThumbnailPlugin == null) {
                throw AnonymousClass001.A0O();
            }
            ViewStub viewStub = (ViewStub) viewFindViewById;
            C24750yX.A0G(viewStub, 0);
            C02M.A05("SeekBarPreviewThumbnailPlugin.setScrubberPreviewThumbnailViewStub", -1564279759);
            try {
                C02M.A05("SeekBarPreviewThumbnailPlugin.setScrubberPreviewThumbnailViewStub", -263806147);
                try {
                    FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(seekBarPreviewThumbnailPlugin);
                    C0M4 c0m4 = seekBarPreviewThumbnailPlugin.A02.A00.A00;
                    C18N.A0W(c0m4).markerStart(1058414457);
                    C24750yX.A0G(fbUserSessionA0H, 0);
                    if (AbstractC17240jy.A00) {
                        C18N.A0W(c0m4).markerEnd(1058414457, (short) 2);
                        View viewInflate = viewStub.inflate();
                        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.video.plugins.SeekBarPreviewThumbnailView");
                        seekBarPreviewThumbnailPlugin.A01 = (SeekBarPreviewThumbnailView) viewInflate;
                        seekBarPreviewThumbnailPlugin.A0g(new C39141IhD(fbUserSessionA0H, seekBarPreviewThumbnailPlugin, 12), new C39141IhD(fbUserSessionA0H, seekBarPreviewThumbnailPlugin, 13), new C39141IhD(fbUserSessionA0H, seekBarPreviewThumbnailPlugin, 10), new C39141IhD(fbUserSessionA0H, seekBarPreviewThumbnailPlugin, 11));
                        i = -695207520;
                    } else {
                        C24750yX.A0G(C0RG.A00, 1);
                        C18N.A0W(c0m4).markerAnnotate(1058414457, AbstractC44809L6o.A00(444), "vm_version");
                        C18N.A0W(c0m4).markerEnd(1058414457, (short) 3);
                        i = -483627451;
                    }
                    C02M.A00(i);
                    C02M.A00(600052900);
                    View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b11fe);
                    viewA02.setPadding(1, 1, 1, 1);
                    viewA02.setBackgroundResource(C01903.reels_seek_bar_preview_thumbnail_background);
                    viewA02.setClipToOutline(true);
                } catch (Throwable th) {
                    C02M.A00(33263987);
                    throw th;
                }
            } catch (Throwable th2) {
                C02M.A00(-153040322);
                throw th2;
            }
        }
    }
}
