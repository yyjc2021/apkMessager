package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.ScaleGestureDetector;
import android.view.TextureView;
import android.view.WindowManager;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.OsA */
/* loaded from: classes10.dex */
public final class TextureViewSurfaceTextureListenerC51385OsA extends TextureView implements TextureView.SurfaceTextureListener {
    public int A00;
    public int A01;
    public OrientationEventListener A02;
    public PfD A03;
    public PfD A04;
    public InterfaceC55913RsF A05;
    public C53689QWx A06;
    public InterfaceC55807Rq1 A07;
    public InterfaceC56020RuQ A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public int A0I;
    public int A0J;
    public TextureView.SurfaceTextureListener A0K;
    public final GestureDetector.SimpleOnGestureListener A0L;
    public final GestureDetector A0M;
    public final ScaleGestureDetector.SimpleOnScaleGestureListener A0N;
    public final ScaleGestureDetector A0O;
    public final QQJ A0P;
    public final InterfaceC56033Ruf A0Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextureViewSurfaceTextureListenerC51385OsA(Context context) {
        super(context, null, 0);
        String strA0X = AnonymousClass001.A0X(context);
        this.A01 = 0;
        this.A00 = -1;
        this.A0H = true;
        this.A0E = true;
        this.A0A = true;
        this.A0P = new C51795P3a(this, 16);
        C37216HkY c37216HkY = new C37216HkY(this, 11);
        this.A0L = c37216HkY;
        C51377Orx c51377Orx = new C51377Orx(this);
        this.A0N = c51377Orx;
        this.A09 = strA0X;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, AbstractC53299QBe.A00, 0, 0);
        try {
            int i = typedArrayObtainStyledAttributes.getInt(4, 1);
            EnumC52151Pdb enumC52151Pdb = (i == 1 || i != 2) ? EnumC52151Pdb.CAMERA1 : EnumC52151Pdb.CAMERA2;
            int i2 = typedArrayObtainStyledAttributes.getInt(6, 0);
            for (PfD pfD : PfD.values()) {
                if (pfD.mId == i2) {
                    this.A04 = pfD;
                    int i3 = typedArrayObtainStyledAttributes.getInt(3, 0);
                    for (PfD pfD2 : PfD.values()) {
                        if (pfD2.mId == i3) {
                            this.A03 = pfD2;
                            this.A0C = typedArrayObtainStyledAttributes.getBoolean(0, true);
                            int i4 = typedArrayObtainStyledAttributes.getInt(1, 0);
                            this.A01 = i4;
                            AbstractC54007Qlg.A01("CameraPreviewView", AbstractC10760Rg.A0V("Initial camera facing set to: ", i4));
                            int i5 = typedArrayObtainStyledAttributes.getInt(5, 3);
                            this.A0F = AnonymousClass001.A1P(i5 & 1, 1);
                            this.A0G = (i5 & 2) == 2;
                            boolean z = typedArrayObtainStyledAttributes.getBoolean(2, false);
                            typedArrayObtainStyledAttributes.recycle();
                            R8F r8fA00 = Q6K.A00(getContext(), null, enumC52151Pdb, false);
                            this.A0Q = r8fA00;
                            r8fA00.D1F(z);
                            super.setSurfaceTextureListener(this);
                            this.A0M = new GestureDetector(context, c37216HkY);
                            this.A0O = new ScaleGestureDetector(context, c51377Orx);
                            return;
                        }
                    }
                    throw AbstractC50863Ofy.A0f();
                }
            }
            throw AbstractC50863Ofy.A0f();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private C54488R7v A00() {
        Map map = C54488R7v.A01;
        PfD pfD = this.A03;
        if (pfD == null) {
            pfD = PfD.HIGH;
        }
        PfD pfD2 = this.A04;
        if (pfD2 == null) {
            pfD2 = PfD.HIGH;
        }
        InterfaceC55913RsF c54490R7x = this.A05;
        if (c54490R7x == null) {
            c54490R7x = new C54490R7x();
        }
        return new C54488R7v(pfD, pfD2, new C54486R7t(), c54490R7x, false, false, false);
    }

    public static void A01(C53689QWx c53689QWx, TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA) {
        InterfaceC56033Ruf interfaceC56033Ruf = textureViewSurfaceTextureListenerC51385OsA.A0Q;
        if (interfaceC56033Ruf.isConnected()) {
            WindowManager windowManagerA0X = AbstractC50864Ofz.A0X(textureViewSurfaceTextureListenerC51385OsA.getContext());
            int rotation = windowManagerA0X != null ? windowManagerA0X.getDefaultDisplay().getRotation() : 0;
            if (textureViewSurfaceTextureListenerC51385OsA.A00 != rotation) {
                textureViewSurfaceTextureListenerC51385OsA.A00 = rotation;
                textureViewSurfaceTextureListenerC51385OsA.A00().AWK(InterfaceC56101Rvr.A0a);
                interfaceC56033Ruf.D3O(new C51795P3a(textureViewSurfaceTextureListenerC51385OsA, 18), textureViewSurfaceTextureListenerC51385OsA.A00);
            } else {
                if (c53689QWx == null || c53689QWx.A03.A05(AbstractC53883Qhv.A0r) == null) {
                    return;
                }
                A02(c53689QWx, textureViewSurfaceTextureListenerC51385OsA, textureViewSurfaceTextureListenerC51385OsA.getWidth(), textureViewSurfaceTextureListenerC51385OsA.getHeight());
            }
        }
    }

    public static void A02(C53689QWx c53689QWx, TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA, int i, int i2) {
        AbstractC53883Qhv abstractC53883Qhv = c53689QWx.A03;
        C53992Qki c53992QkiA0a = AbstractC50864Ofz.A0a(abstractC53883Qhv);
        if (c53992QkiA0a == null) {
            throw AbstractC10760Rg.A06("Cannot get preview size, maybe camera was never initialised.\n characteristics.settings=\n", (String) abstractC53883Qhv.A05(AbstractC53883Qhv.A0v));
        }
        int i3 = c53992QkiA0a.A02;
        int i4 = c53992QkiA0a.A01;
        Matrix transform = textureViewSurfaceTextureListenerC51385OsA.getTransform(AbstractC36435HSq.A0T());
        InterfaceC56033Ruf interfaceC56033Ruf = textureViewSurfaceTextureListenerC51385OsA.A0Q;
        if (!interfaceC56033Ruf.D7A(transform, i, i2, i3, i4, textureViewSurfaceTextureListenerC51385OsA.A0A)) {
            throw AnonymousClass001.A0T("CameraService doesn't support setting up preview matrix.");
        }
        if (textureViewSurfaceTextureListenerC51385OsA.A0H) {
            textureViewSurfaceTextureListenerC51385OsA.setTransform(transform);
        }
        interfaceC56033Ruf.BTq(transform, textureViewSurfaceTextureListenerC51385OsA.getWidth(), textureViewSurfaceTextureListenerC51385OsA.getHeight(), c53689QWx.A01);
        if (textureViewSurfaceTextureListenerC51385OsA.A0E) {
            textureViewSurfaceTextureListenerC51385OsA.A0D = true;
        }
    }

    public static void A03(TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA) {
        InterfaceC56033Ruf interfaceC56033Ruf = textureViewSurfaceTextureListenerC51385OsA.A0Q;
        interfaceC56033Ruf.ClZ(textureViewSurfaceTextureListenerC51385OsA, "initialise");
        String str = textureViewSurfaceTextureListenerC51385OsA.A09;
        int i = textureViewSurfaceTextureListenerC51385OsA.A01;
        C54488R7v c54488R7vA00 = textureViewSurfaceTextureListenerC51385OsA.A00();
        int i2 = textureViewSurfaceTextureListenerC51385OsA.A0J;
        int i3 = textureViewSurfaceTextureListenerC51385OsA.A0I;
        InterfaceC56020RuQ r8i = textureViewSurfaceTextureListenerC51385OsA.A08;
        if (r8i == null) {
            r8i = new R8I(textureViewSurfaceTextureListenerC51385OsA.getSurfaceTexture());
            textureViewSurfaceTextureListenerC51385OsA.A08 = r8i;
        }
        QPx qPxA00 = QPx.A00(r8i, null, i2, i3, true);
        qPxA00.A04 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        WindowManager windowManagerA0X = AbstractC50864Ofz.A0X(textureViewSurfaceTextureListenerC51385OsA.getContext());
        interfaceC56033Ruf.AHl(null, textureViewSurfaceTextureListenerC51385OsA.A0P, c54488R7vA00, qPxA00, str, i, windowManagerA0X != null ? windowManagerA0X.getDefaultDisplay().getRotation() : 0);
        InterfaceC56020RuQ r8i2 = textureViewSurfaceTextureListenerC51385OsA.A08;
        if (r8i2 == null) {
            r8i2 = new R8I(textureViewSurfaceTextureListenerC51385OsA.getSurfaceTexture());
            textureViewSurfaceTextureListenerC51385OsA.A08 = r8i2;
        }
        r8i2.CRf(textureViewSurfaceTextureListenerC51385OsA.getSurfaceTexture(), textureViewSurfaceTextureListenerC51385OsA.A0J, textureViewSurfaceTextureListenerC51385OsA.A0I);
    }

    public void A04() {
        this.A0B = true;
        this.A0D = false;
        OrientationEventListener orientationEventListener = this.A02;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        InterfaceC56033Ruf interfaceC56033Ruf = this.A0Q;
        interfaceC56033Ruf.ClZ(this, "onPause");
        interfaceC56033Ruf.AOd(new C51795P3a(this, 17));
    }

    public void A05(InterfaceC55914RsG interfaceC55914RsG) {
        C53719QZa c53719QZa = new C53719QZa();
        c53719QZa.A01(C53719QZa.A08, new Rect(0, 0, getWidth(), getHeight()));
        c53719QZa.A01(C53719QZa.A04, false);
        c53719QZa.A01(C53719QZa.A07, true);
        this.A0Q.DEf(new R88(interfaceC55914RsG, this, 2), c53719QZa);
    }

    @Override // android.view.TextureView
    public TextureView.SurfaceTextureListener getSurfaceTextureListener() {
        return this.A0K;
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1124652081);
        super.onAttachedToWindow();
        C0DX.A0C(574050395, iA06);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        A01(this.A06, this);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1122086947);
        super.onDetachedFromWindow();
        OrientationEventListener orientationEventListener = this.A02;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.A07 = null;
        C0DX.A0C(-1972273118, iA06);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.A0J = i;
        this.A0I = i2;
        if (!this.A0B) {
            A03(this);
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.A0K;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        OrientationEventListener orientationEventListener = this.A02;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.A0D = false;
        InterfaceC56033Ruf interfaceC56033Ruf = this.A0Q;
        interfaceC56033Ruf.ClZ(this, "onSurfaceTextureDestroyed");
        interfaceC56033Ruf.AOd(new P3T(surfaceTexture, this, 7));
        TextureView.SurfaceTextureListener surfaceTextureListener = this.A0K;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        this.A0J = i;
        this.A0I = i2;
        if (!this.A0B) {
            InterfaceC56020RuQ r8i = this.A08;
            if (r8i == null) {
                r8i = new R8I(getSurfaceTexture());
                this.A08 = r8i;
            }
            r8i.CRe(i, i2);
            A01(this.A06, this);
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.A0K;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.A0Q.Blw();
        C53911QiT.A00().A03();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int iA05 = C0DX.A05(2112489534);
        if (this.A0D && this.A0Q.isConnected()) {
            z = this.A0M.onTouchEvent(motionEvent) || this.A0O.onTouchEvent(motionEvent);
            i = 1333841855;
        } else {
            i = 1507126315;
        }
        C0DX.A0B(i, iA05);
        return z;
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.A0K = surfaceTextureListener;
    }
}
