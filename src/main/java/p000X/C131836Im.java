package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6Im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C131836Im extends AbstractC51089Ojq {
    public SurfaceTexture A00;
    public TextureView A01;
    public Integer A02;
    public boolean A03;
    public boolean A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final InterfaceC55704Rn5 A08;
    public final TextureViewSurfaceTextureListenerC131846In A09;
    public final InterfaceC162837jT A0A;
    public final FbUserSession A0B;
    public final boolean A0C;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.6In] */
    public C131836Im(FbUserSession fbUserSession, InterfaceC162837jT interfaceC162837jT) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC162837jT, 2);
        this.A0B = fbUserSession;
        this.A0A = interfaceC162837jT;
        this.A09 = new TextureView.SurfaceTextureListener(this) { // from class: X.6In
            public final C131836Im A00;

            {
                this.A00 = this;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                C24750yX.A0G(surfaceTexture, 0);
                this.A00.A0D(surfaceTexture, true);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                C24750yX.A0G(surfaceTexture, 0);
                C131836Im c131836Im = this.A00;
                Integer num = c131836Im.A02;
                if (num != C0RG.A0C && num != C0RG.A0Y) {
                    c131836Im.A0C(surfaceTexture, "onSurfaceTextureDestroyed");
                }
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                C51064OjR c51064OjR = ((AbstractC51089Ojq) this.A00).A02;
                if (c51064OjR != null) {
                    C02M.A05("FbHeroPlayer.onSurfaceSizeChanged", -940145860);
                    try {
                        C51063OjQ c51063OjQ = c51064OjR.A00;
                        c51063OjQ.A0S.A01(c51063OjQ.A05);
                        C02M.A00(454311643);
                    } catch (Throwable th) {
                        C02M.A00(-379337284);
                        throw th;
                    }
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                C131836Im c131836Im = this.A00;
                c131836Im.A03 = true;
                C51064OjR c51064OjR = ((AbstractC51089Ojq) c131836Im).A02;
                if (c51064OjR != null) {
                    c51064OjR.A00();
                }
            }
        };
        this.A02 = C0RG.A00;
        this.A08 = new C131856Io();
        this.A06 = C273518x.A00(65727);
        this.A07 = C273518x.A00(147566);
        this.A05 = C273518x.A00(16424);
        this.A0C = true;
    }

    public static final void A00(SurfaceTexture surfaceTexture, Surface surface) {
        if (surface != null) {
            if ((surfaceTexture instanceof C51016Oia) && ((C51016Oia) surfaceTexture).A00 == surface) {
                return;
            }
            surface.release();
        }
    }

    public static void A01(C131836Im c131836Im, String str, String str2, Throwable th) {
        C09E c09eA01 = C09D.A01(AbstractC10760Rg.A0Z("VideoViewSurface.TextureView.", str), str2);
        c09eA01.A04 = th;
        C273418w.A06(c131836Im.A06).DBH(new C09D(c09eA01));
    }

    @Override // p000X.AbstractC51089Ojq
    public Bitmap A04(double d, double d2) {
        Bitmap bitmap = null;
        try {
            TextureView textureView = this.A01;
            if (textureView == null) {
                return null;
            }
            bitmap = textureView.getBitmap((int) (textureView.getWidth() * d), (int) (textureView.getHeight() * d2));
            return bitmap;
        } catch (OutOfMemoryError e) {
            A01(this, "getCurrentFrameAsBitmapSLOW", "Error encountered in getting current frame bitmap from textureView", e);
            return bitmap;
        }
    }

    @Override // p000X.AbstractC51089Ojq
    public View A05() {
        return this.A01;
    }

    @Override // p000X.AbstractC51089Ojq
    public String A06() {
        TextureView textureView = this.A01;
        if (textureView == null) {
            return "TextureView";
        }
        String strA0X = AnonymousClass001.A0X(textureView);
        C24750yX.A0C(strA0X);
        return strA0X;
    }

    @Override // p000X.AbstractC51089Ojq
    public void A07() {
        if (super.A01 == null) {
            throw AnonymousClass001.A0O();
        }
        A06();
        TextureView textureView = this.A01;
        if (textureView == null) {
            throw AnonymousClass001.A0O();
        }
        if (textureView.getParent() == null) {
            A01(this, "detachFromView", "TextureView must be attached", null);
        }
        if (!this.A03 && !this.A04 && !C18N.A1X(C103434sb.A01((C103434sb) C273418w.A0D(this.A07)), 36323938583466913L)) {
            try {
                TextureView textureView2 = this.A01;
                if (textureView2 != null) {
                    textureView2.getBitmap(1, 1);
                }
            } catch (RuntimeException e) {
                A01(this, "detachFromView", "Failed to call TextureView.getBitmap", e);
            }
        }
        try {
            ViewGroup viewGroup = super.A01;
            if (viewGroup != null) {
                viewGroup.removeView(this.A01);
            }
            TextureView textureView3 = this.A01;
            if (textureView3 != null && textureView3.getParent() != null) {
                A01(this, "detachFromView", "mTextureView.getParent is not null after removeView", null);
            }
        } catch (RuntimeException e2) {
            A01(this, "detachFromView", "removeView TextureView failed", e2);
            TextureView textureView4 = this.A01;
            if (textureView4 != null) {
                textureView4.setSurfaceTextureListener(null);
            }
            this.A01 = null;
        }
        this.A03 = false;
        super.A01 = null;
    }

    @Override // p000X.AbstractC51089Ojq
    public void A08(Matrix matrix) {
        C24750yX.A0G(matrix, 0);
        TextureView textureView = this.A01;
        if (textureView != null) {
            textureView.setTransform(matrix);
        }
    }

    @Override // p000X.AbstractC51089Ojq
    public void A09(C51016Oia c51016Oia) {
        TextureView textureView;
        SurfaceTexture surfaceTexture = this.A00;
        if (c51016Oia != surfaceTexture) {
            A00(surfaceTexture, super.A00);
            SurfaceTexture surfaceTexture2 = this.A00;
            if (surfaceTexture2 != null) {
                surfaceTexture2.release();
            }
            super.A00 = c51016Oia.A00;
            this.A00 = c51016Oia;
            TextureView textureView2 = this.A01;
            if (textureView2 != null) {
                ViewParent parent = textureView2.getParent();
                C24750yX.A0K(parent, AbstractC165597oP.A00(54));
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup != null) {
                    int iIndexOfChild = viewGroup.indexOfChild(this.A01);
                    viewGroup.removeView(this.A01);
                    SurfaceTexture surfaceTexture3 = this.A00;
                    if (surfaceTexture3 != null && (textureView = this.A01) != null) {
                        textureView.setSurfaceTexture(surfaceTexture3);
                    }
                    viewGroup.addView(this.A01, iIndexOfChild);
                }
            }
        }
    }

    @Override // p000X.AbstractC51089Ojq
    public void A0A(boolean z) {
        ((C1CI) this.A05.A00.get()).A06(new RunnableC36515HWs(this.A01, z));
    }

    @Override // p000X.AbstractC51089Ojq
    public boolean A0B() {
        return this.A0C;
    }

    public final void A0C(SurfaceTexture surfaceTexture, String str) {
        String str2;
        SurfaceTexture surfaceTexture2 = this.A00;
        if (surfaceTexture2 == null) {
            str2 = "releaseSurfaceTexture was called before setUpSurfaceTexture, or error occured";
        } else {
            if (surfaceTexture2 == surfaceTexture) {
                Surface surface = super.A00;
                Integer num = this.A02;
                C51064OjR c51064OjR = super.A02;
                if (c51064OjR != null) {
                    c51064OjR.A02(new R91(surfaceTexture, surface, this, num), str);
                } else {
                    A00(surfaceTexture, surface);
                    if (num == C0RG.A01) {
                        surfaceTexture.release();
                    }
                }
                this.A00 = null;
                super.A00 = null;
                return;
            }
            str2 = "Destroying a different SurfaceTexture?";
        }
        A01(this, "releaseSurfaceTexture", str2, null);
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0D(SurfaceTexture surfaceTexture, boolean z) {
        Surface surface;
        C51064OjR c51064OjR;
        try {
            if (super.A00 != null) {
                Integer num = this.A02;
                if (num != C0RG.A0C && num != C0RG.A0Y) {
                    A01(this, "setUpSurfaceTexture", "setUpSurfaceTexture was called before releaseSurfaceTexture", null);
                    A00(this.A00, super.A00);
                    super.A00 = null;
                } else if (z) {
                    C18960nH.A0O("TextureView", "setUpSurfaceTexture received a new surfaceTexture[%s] while there's already a surface[%s] and surfaceTexture[%s] allocated", Integer.toHexString(surfaceTexture.hashCode()), super.A00, AbstractC18990nK.A00(this.A00));
                }
            }
            this.A00 = surfaceTexture;
            if (!(surfaceTexture instanceof C51016Oia)) {
                surface = super.A00;
                if (surface == null) {
                    surface = new Surface(surfaceTexture);
                    super.A00 = surface;
                }
                if (surface.isValid()) {
                    Surface surface2 = super.A00;
                    if (surface2 == null || (c51064OjR = super.A02) == null) {
                        return;
                    }
                    c51064OjR.A01(surface2, true);
                    return;
                }
                A01(this, "setUpSurfaceTexture", "Surface is not valid", null);
            }
            surface = ((C51016Oia) surfaceTexture).A00;
            super.A00 = surface;
            if (surface != null) {
                if (surface.isValid()) {
                }
            }
            A01(this, "setUpSurfaceTexture", "Surface is not valid", null);
        } catch (Surface.OutOfResourcesException e) {
            A01(this, "setUpSurfaceTexture", "Error encountered in creating Surface", e);
        }
    }

    @Override // p000X.AbstractC51089Ojq, p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        String str;
        C24750yX.A0G(c6g2, 0);
        super.Cqg(c6g2);
        TextureView textureView = this.A01;
        if (textureView == null) {
            c6g2.A05("VideoViewSurface", "TextureViewNull", "");
            c6g2.A03("TextureViewNull", C0RG.A00);
        } else {
            AbstractC40458JFb.A00(textureView, c6g2, "TextureView");
        }
        switch (this.A02.intValue()) {
            case 1:
                str = "NEEDS_TO_RELEASE_SURFACETEXTURE";
                break;
            case 2:
                str = "USES_MANAGED_SURFACETEXTURE";
                break;
            case 3:
                str = "USES_SPHERICAL_SURFACETEXTURE";
                break;
            case 4:
                str = "USES_SPHERICAL_MANAGED_SURFACETEXTURE";
                break;
            default:
                str = "NOT_INITIALIZED";
                break;
        }
        c6g2.A05("VideoViewSurface", "surfaceTextureManagement", str);
        c6g2.A05("VideoViewSurface", "surfaceTextureUpdated", String.valueOf(this.A03));
        c6g2.A05("VideoViewSurface", "mUseManagedTextureView", String.valueOf(this.A04));
    }
}
