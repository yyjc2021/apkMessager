package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.IhH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39143IhH extends AbstractC39178Ihz {
    public ImageView A00;
    public TextView A01;
    public Fragment A02;
    public GlyphView A03;
    public InterfaceC44356KvJ A04;
    public boolean A05;
    public C39140IhC A06;

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "VideoSeekBarAndControlsPlugin";
    }

    @Override // p000X.AbstractC39178Ihz, p000X.AbstractC36482HUz
    public void A0N() {
        super.A0N();
        A0h(this.A06);
        this.A06 = null;
    }

    @Override // p000X.AbstractC36482HUz
    public void A0O() {
        super.A0O();
        A0h(this.A06);
        this.A06 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    @Override // p000X.AbstractC39178Ihz, p000X.AbstractC36482HUz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0d(C6J9 c6j9, boolean z) {
        boolean z2;
        C24750yX.A0G(c6j9, 0);
        super.A0d(c6j9, z);
        A0j();
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        if (!this.A05 || videoPlayerParams == null) {
            z2 = false;
        } else {
            boolean z3 = videoPlayerParams.A22;
            z2 = true;
            if (z3) {
            }
        }
        ImageView imageView = this.A00;
        if (imageView == null) {
            C24750yX.A0O("videoSaveButton");
            throw C0RU.createAndThrow();
        }
        imageView.setVisibility(z2 ? 0 : 8);
    }

    @Override // p000X.AbstractC39178Ihz
    public void A0j() {
        super.A0j();
        C39140IhC c39140IhCA00 = C39140IhC.A00(this, 80);
        this.A06 = c39140IhCA00;
        AbstractC36436HSr.A1R(c39140IhCA00, this);
    }

    @Override // p000X.AbstractC39178Ihz
    public void A0m(FbUserSession fbUserSession) {
        String str;
        C24750yX.A0G(fbUserSession, 0);
        super.A0m(fbUserSession);
        GlyphView glyphView = this.A03;
        if (glyphView == null) {
            str = "videoStateButton";
        } else {
            glyphView.setOnClickListener(new ViewOnClickListenerC42216JzZ(this));
            ImageView imageView = this.A00;
            if (imageView != null) {
                imageView.setOnClickListener(new ViewOnClickListenerC42217Jza(this));
                return;
            }
            str = "videoSaveButton";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC39178Ihz
    public void A0n(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        super.A0n(fbUserSession);
        this.A01 = ECG.A08(this, R.id._name_removed__res_0x7f0b1843);
        this.A03 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1847);
        this.A00 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b1846);
        AbstractC272018e.A05(147646);
        Context contextA0B = AbstractC93734aB.A0B(this);
        Drawable drawableA0A = AbstractC93754aD.A0O().A0A(EnumC34131dQ.A2q, AbstractC93754aD.A0Y(contextA0B).AYk());
        ImageView imageView = this.A00;
        if (imageView == null) {
            C24750yX.A0O("videoSaveButton");
            throw C0RU.createAndThrow();
        }
        imageView.setImageDrawable(drawableA0A);
        this.A05 = true;
        AbstractC272018e.A05(147647);
        LinearLayout.LayoutParams layoutParamsA0X = AbstractC36438HSt.A0X();
        layoutParamsA0X.gravity = 17;
        ((ViewGroup.MarginLayoutParams) layoutParamsA0X).bottomMargin = AbstractC36436HSr.A05(5.0f, AbstractC36438HSt.A05(contextA0B));
        AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1409).setLayoutParams(layoutParamsA0X);
    }
}
