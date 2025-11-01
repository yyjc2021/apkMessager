package com.facebook.video.plugins.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.common.VideoPlugin;
import kotlin.Deprecated;
import p000X.AbstractC07540Bh;
import p000X.AbstractC1521779z;
import p000X.AbstractC272018e;
import p000X.AbstractC36482HUz;
import p000X.AbstractC40458JFb;
import p000X.AbstractC51089Ojq;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1070450z;
import p000X.C118835ih;
import p000X.C131766If;
import p000X.C131776Ig;
import p000X.C131826Il;
import p000X.C131836Im;
import p000X.C186198pb;
import p000X.C186208pc;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C19p;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C4MP;
import p000X.C51056OjJ;
import p000X.C51063OjQ;
import p000X.C51064OjR;
import p000X.C51073Oja;
import p000X.C51381Os6;
import p000X.C53404QFv;
import p000X.C6G2;
import p000X.C6IC;
import p000X.C6J9;
import p000X.C7Lo;
import p000X.EnumC105054wK;
import p000X.HWZ;
import p000X.InterfaceC90234Iy;
import p000X.L6Q;
import p000X.L6R;
import p000X.QG5;
import p000X.QHo;

@Deprecated(message = "")
/* loaded from: classes4.dex */
public class VideoPlugin extends C7Lo {
    public double A00;
    public double A01;
    public RectF A02;
    public FrameLayout A03;
    public AbstractC51089Ojq A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final ImageView A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C131776Ig A0C;
    public final int A0D;
    public final C131766If A0E;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoPlugin(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    private void A00() {
        TextureView textureView;
        L6Q l6q;
        AbstractC51089Ojq abstractC51089Ojq = this.A04;
        C131836Im c131836Im = (C131836Im) abstractC51089Ojq;
        c131836Im.A04 = false;
        L6R l6r = ((AbstractC36482HUz) this).A07;
        if (l6r != null && !l6r.ADY() && (l6q = ((AbstractC36482HUz) this).A08) != null) {
            l6q.D3z(abstractC51089Ojq);
        }
        TextureView textureView2 = c131836Im.A01;
        if (textureView2 == null || textureView2.getParent() == null) {
            FrameLayout frameLayout = this.A03;
            C24750yX.A0G(frameLayout, 0);
            ((AbstractC51089Ojq) c131836Im).A01 = frameLayout;
            c131836Im.A06();
            if (c131836Im.A00 != null && c131836Im.A02 == C0RG.A01) {
                C131836Im.A01(c131836Im, "attachToView", "onSurfaceTextureDestroyed wasn't called", null);
                c131836Im.A0C(c131836Im.A00, "missing_onSurfaceTextureDestroyed_on_attach_to_view");
                TextureView textureView3 = c131836Im.A01;
                if (textureView3 != null) {
                    textureView3.setSurfaceTextureListener(null);
                    c131836Im.A01 = null;
                }
            }
            TextureView textureViewBlN = c131836Im.A01;
            if (textureViewBlN == null) {
                textureViewBlN = c131836Im.A0A.BlN(c131836Im.A04);
                c131836Im.A01 = textureViewBlN;
                if (c131836Im.A04 && (textureViewBlN instanceof C51381Os6)) {
                    ((C51381Os6) textureViewBlN).A00(new C53404QFv(c131836Im));
                }
            }
            if (textureViewBlN != null) {
                textureViewBlN.setSurfaceTextureListener(c131836Im.A09);
            }
            TextureView textureView4 = c131836Im.A01;
            if (textureView4 == null || !textureView4.isAvailable()) {
                if (c131836Im.A01 instanceof C51381Os6) {
                    c131836Im.A02 = C0RG.A0C;
                } else {
                    c131836Im.A02 = C0RG.A01;
                }
            }
            if (!c131836Im.A04 && c131836Im.A02 == C0RG.A0C) {
                c131836Im.A04 = true;
            }
            if (c131836Im.A02 == C0RG.A00) {
                throw C18N.A0k();
            }
            TextureView textureView5 = c131836Im.A01;
            if (textureView5 != null && textureView5.getParent() != null) {
                throw AnonymousClass001.A0P("Must detach before re-attaching");
            }
            TextureView textureView6 = c131836Im.A01;
            if (textureView6 != null) {
                textureView6.setTransform(null);
            }
            SurfaceTexture surfaceTexture = c131836Im.A00;
            if (surfaceTexture != null && ((textureView = c131836Im.A01) == null || textureView.getSurfaceTexture() != surfaceTexture)) {
                try {
                    TextureView textureView7 = c131836Im.A01;
                    if (textureView7 != null) {
                        textureView7.setSurfaceTexture(surfaceTexture);
                    }
                } catch (IllegalArgumentException e) {
                    C18960nH.A0N("TextureView", "IAE happens when invoking TextureView[%s]#setSurfaceTexture %s", c131836Im.A01, e.toString());
                }
            }
            ViewGroup viewGroup = ((AbstractC51089Ojq) c131836Im).A01;
            if (viewGroup != null) {
                viewGroup.addView(c131836Im.A01);
            }
            c131836Im.A03 = false;
            TextureView textureView8 = c131836Im.A01;
            if (textureView8 == null || textureView8.getParent() == null) {
                C131836Im.A01(c131836Im, "attachToView", "addView TextureView failed", null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(VideoPlugin videoPlugin) {
        boolean z = videoPlugin.A05;
        boolean z2 = !z;
        if (z) {
            L6Q l6q = ((AbstractC36482HUz) videoPlugin).A08;
            if (l6q != null) {
                z2 = true;
                if (!l6q.isPlaying()) {
                    z2 = false;
                }
            }
        }
        videoPlugin.A0B.A00.get();
        videoPlugin.A08.setVisibility(z2 ? 8 : 0);
        videoPlugin.A03.setVisibility(z2 ? 0 : 4);
    }

    private final void A02(boolean z) {
        L6R l6r;
        QHo qHo;
        Bitmap bitmap;
        if ((z || !this.A05) && (l6r = ((AbstractC36482HUz) this).A07) != null && l6r.Ahp() > 0) {
            L6R l6r2 = ((AbstractC36482HUz) this).A07;
            Bitmap bitmapCopy = null;
            if (l6r2 != null) {
                QG5 qg5 = (QG5) C273418w.A0D(this.A0A);
                String strBNI = l6r2.BNI();
                if (strBNI == null || (qHo = (QHo) qg5.A00.A03(strBNI)) == null || (bitmap = qHo.A00) == null || bitmap.isRecycled()) {
                    ((C1070450z) C273418w.A0D(this.A0B)).A02();
                } else {
                    Bitmap.Config config = bitmap.getConfig();
                    if (config == null) {
                        throw AnonymousClass001.A0O();
                    }
                    bitmapCopy = bitmap.copy(config, bitmap.isMutable());
                }
            }
            this.A08.setImageBitmap(bitmapCopy);
            this.A05 = AnonymousClass001.A1S(bitmapCopy);
            A01(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A03(C6J9 c6j9, boolean z) {
        boolean z2;
        String strBNI;
        if (c6j9 == null) {
            return false;
        }
        double d = c6j9.A00;
        double width = 0.0d;
        if (d != 0.0d) {
            z2 = Math.abs(d - this.A00) > 0.001d;
        }
        if (!z) {
            if (z2) {
            }
            return z2;
        }
        this.A01 = -1.0d;
        if (d != 0.0d) {
            Object objA05 = AbstractC272018e.A05(66263);
            if (((Boolean) AbstractC272018e.A05(65945)).booleanValue() || objA05 == TriState.YES) {
                Double dValueOf = Double.valueOf(this.A00);
                Double dValueOf2 = Double.valueOf(d);
                Boolean boolValueOf = Boolean.valueOf(z);
                String hexString = Integer.toHexString(hashCode());
                L6R l6r = ((AbstractC36482HUz) this).A07;
                if (l6r == null || (strBNI = l6r.BNI()) == null) {
                    strBNI = "NullRVP";
                }
                Object obj = ((AbstractC36482HUz) this).A07;
                if (obj != null) {
                    width = ((View) obj).getHeight() != 0 ? r4.getWidth() / r4.getHeight() : 0.0d;
                }
                C18960nH.A0O("VideoPlugin", "Updating aspect ratio from [%f] to [%f]. IsInitial [%s]. VideoPlugin [%s]. VideoId [%s]. RVP Aspect Ratio. [%f]", dValueOf, dValueOf2, boolValueOf, hexString, strBNI, Double.valueOf(width));
            }
            this.A00 = d;
        }
        return z2;
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "VideoPlugin";
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        AbstractC51089Ojq abstractC51089Ojq = this.A04;
        TextureView textureView = ((C131836Im) abstractC51089Ojq).A01;
        if (textureView == null || textureView.getParent() == null) {
            return;
        }
        abstractC51089Ojq.A07();
    }

    @Override // p000X.AbstractC36482HUz
    public void A0O() {
        AbstractC51089Ojq abstractC51089Ojq = this.A04;
        TextureView textureView = ((C131836Im) abstractC51089Ojq).A01;
        if (textureView == null || textureView.getParent() == null) {
            return;
        }
        abstractC51089Ojq.A07();
    }

    @Override // p000X.AbstractC36482HUz
    public void A0W(C6J9 c6j9) {
        A03(c6j9, true);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0X(C6J9 c6j9) {
        A00();
        A0j();
        AbstractC93754aD.A13(AbstractC93734aB.A0B(this));
        A02(true);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0Y(C6J9 c6j9) {
        C51056OjJ c51056OjJ;
        C131836Im c131836Im;
        L6R l6r = ((AbstractC36482HUz) this).A07;
        if (l6r == null || (c51056OjJ = ((RichVideoPlayer) l6r).A05) == null || !c51056OjJ.A09.DE8()) {
            super.A0Y(c6j9);
            return;
        }
        AbstractC51089Ojq abstractC51089Ojq = this.A04;
        if ((abstractC51089Ojq instanceof C131836Im) && (c131836Im = (C131836Im) abstractC51089Ojq) != null) {
            C51064OjR c51064OjR = ((AbstractC51089Ojq) c131836Im).A02;
            if (c51064OjR != null) {
                if (!(!(c131836Im.A02 == C0RG.A0C ? !c131836Im.A04 : true))) {
                    C02M.A05("FbHeroPlayer.onCleanPlayerForReuse", -950804254);
                    try {
                        C51063OjQ c51063OjQ = c51064OjR.A00;
                        if (c51063OjQ.A0B) {
                            C51063OjQ.A08(c51063OjQ, new Object[0]);
                        }
                        c51063OjQ.A0s = null;
                        c51063OjQ.A0v = false;
                        C51073Oja c51073Oja = c51063OjQ.A06;
                        if (c51073Oja != null) {
                            c51073Oja.A0n = EnumC105054wK.A2V;
                            c51073Oja.A08();
                        }
                        C118835ih c118835ih = c51063OjQ.A08;
                        if (c118835ih != null) {
                            c118835ih.A0U(null);
                            C51063OjQ.A06(c51063OjQ, "onCleanPlayerForReuse invoking HeroPlayer.setSurface(null)", new Object[0]);
                            C118835ih c118835ih2 = c51063OjQ.A08;
                            if (c118835ih2 != null) {
                                c118835ih2.A0O(null);
                                c51063OjQ.A0C = false;
                                c51063OjQ.A0q = -1;
                                c51063OjQ.A0A = null;
                                C02M.A00(2109277840);
                            }
                        }
                        C24750yX.A0O("heroPlayer");
                        throw C0RU.createAndThrow();
                    } catch (Throwable th) {
                        C02M.A00(-1619907238);
                        throw th;
                    }
                }
                C51063OjQ c51063OjQ2 = c51064OjR.A00;
                if (c51063OjQ2.A0B) {
                    C51063OjQ.A08(c51063OjQ2, new Object[0]);
                }
                c51063OjQ2.A0C = false;
                c51063OjQ2.A0q = -1;
                c51063OjQ2.A0A = null;
                c51063OjQ2.A0s = null;
            }
            c131836Im.A03 = false;
        }
        A0d(c6j9, true);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0Z(C6J9 c6j9, C6IC c6ic, L6Q l6q) {
        if (A03(c6j9, false)) {
            A00();
            A0j();
        }
        C24750yX.A0B(c6j9.A01);
        A02(false);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        C24750yX.A0G(c6j9, 0);
        boolean zA03 = A03(c6j9, z);
        if (z || zA03) {
            A00();
            A0j();
        }
        C24750yX.A0B(c6j9.A01);
        A02(z);
    }

    public void A0j() {
        this.A0B.A00.get();
        TextureView textureView = ((C131836Im) this.A04).A01;
        ViewGroup viewGroup = ((AbstractC36482HUz) this).A01;
        if (textureView == null || viewGroup == null) {
            return;
        }
        RectF rectF = this.A02;
        if (rectF == null) {
            HWZ.A00(viewGroup, textureView, this.A00, this.A01, this.A07, this.A06);
            return;
        }
        double d = this.A00;
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
        if (width <= 0 || height <= 0 || rectF.height() <= 0.0f || rectF.width() <= 0.0f || d <= 0.0d) {
            return;
        }
        double dWidth = d * (rectF.width() / rectF.height());
        double d2 = width;
        double d3 = height;
        if (dWidth > d2 / d3) {
            height = (int) Math.rint(d2 / dWidth);
        } else {
            width = (int) Math.rint(d3 * dWidth);
        }
        ViewGroup.LayoutParams layoutParams = textureView.getLayoutParams();
        layoutParams.height = height;
        layoutParams.width = width;
        textureView.setLayoutParams(layoutParams);
    }

    @Override // p000X.AbstractC36482HUz, p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        C24750yX.A0G(c6g2, 0);
        super.Cqg(c6g2);
        c6g2.A05("VideoPlugin", "mAspectRatio", String.valueOf(this.A00));
        c6g2.A05("VideoPlugin", "minAspectRatio", String.valueOf(this.A01));
        c6g2.A05("VideoPlugin", "shouldCropToFit", String.valueOf(this.A07));
        c6g2.A05("VideoPlugin", "isPauseFrameSet", String.valueOf(this.A05));
        RectF rectF = this.A02;
        if (rectF != null) {
            c6g2.A05("VideoPlugin", "cropRect", rectF.toString());
        }
        c6g2.A05("VideoPlugin", "needCentering", String.valueOf(this.A06));
        c6g2.A05("VideoPlugin", "keyboardState", String.valueOf(this.A0D));
        String strValueOf = String.valueOf(0);
        c6g2.A05("VideoPlugin", "videoMaxHeight", strValueOf);
        c6g2.A05("VideoPlugin", "videoMaxWidth", strValueOf);
        AbstractC40458JFb.A00(this.A03, c6g2, "VideoContainer");
        this.A04.Cqg(c6g2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.6If] */
    public VideoPlugin(Context context, AttributeSet attributeSet, int i) {
        super(context, null, 0);
        C24750yX.A0G(context, 1);
        this.A0E = new Object() { // from class: X.6If
        };
        this.A0C = (C131776Ig) AbstractC272018e.A07(context, 67169);
        this.A0A = C273518x.A00(148473);
        this.A09 = C273518x.A00(16424);
        this.A0B = C27791Ba.A00(context, 147526);
        this.A00 = 1.7777777777777777d;
        this.A01 = -1.0d;
        this.A06 = true;
        this.A0D = 1;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A0g(new AbstractC1521779z() { // from class: X.6Ih
            public boolean A00;

            {
                super(false);
            }

            @Override // p000X.HVH
            public Class A05() {
                return C6IN.class;
            }

            @Override // p000X.HVH
            public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
                C6IX c6ix;
                C6IN c6in = (C6IN) interfaceC21871Abq;
                C24750yX.A0G(c6in, 0);
                C02M.A05("VideoPlugin.handlePlayerStateChangedEvent", 1903047006);
                try {
                    VideoPlugin videoPlugin = this.A01;
                    L6Q l6q = ((AbstractC36482HUz) videoPlugin).A08;
                    boolean z = false;
                    if (!C24750yX.areEqual(l6q != null ? l6q.B6J() : null, PlayerOrigin.A0g) && ((c6ix = c6in.A01) == C6IX.A03 || c6ix == C6IX.A08)) {
                        z = true;
                    }
                    if (z != this.A00) {
                        ((C1CI) videoPlugin.A09.A00.get()).A06(new HWf(videoPlugin, z));
                        this.A00 = z;
                    }
                    VideoPlugin.A01(videoPlugin);
                    C02M.A00(-686690526);
                } catch (Throwable th) {
                    C02M.A00(-968812876);
                    throw th;
                }
            }
        }, new C186198pb(this, 34), new C186198pb(this, 36), new C186198pb(this, 37), new C186198pb(this, 33), new C186208pc(C1BN.A06(interfaceC90234Iy), this), new C186198pb(this, 35));
        A0D(C01932._name_removed__res_0x7f1e07ef);
        this.A03 = (FrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b182a);
        this.A08 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b10bb);
        C24750yX.A0G(C0RG.A00, 0);
        C131776Ig c131776Ig = this.A0C;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c131776Ig.A02.A00.get());
        C4MP c4mp = (C4MP) c131776Ig.A01.A00.get();
        C131826Il c131826Il = (C131826Il) c131776Ig.A00.A00.get();
        AbstractC272018e.A0F(c4mp);
        try {
            C131836Im c131836Im = new C131836Im(fbUserSessionA06, c131826Il);
            AbstractC272018e.A0D();
            this.A04 = c131836Im;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
