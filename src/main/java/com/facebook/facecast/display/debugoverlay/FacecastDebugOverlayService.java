package com.facebook.facecast.display.debugoverlay;

import android.app.Service;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.ViewManager;
import android.view.WindowManager;
import com.facebook.orca.R$dimen.C01882;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22360AkL;
import p000X.AbstractC41929Jru;
import p000X.C0DX;
import p000X.C18N;
import p000X.EnumC41571rt;
import p000X.LHb;
import p000X.M2I;
import p000X.ViewOnTouchListenerC48826Nbd;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FacecastDebugOverlayService extends Service {
    public M2I A00;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new LHb(this);
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 166735107);
        int iA04 = C0DX.A04(1162581229);
        super.onCreate();
        WindowManager windowManager = (WindowManager) AbstractC22360AkL.A0o(this);
        M2I m2i = new M2I(this, null, 0);
        m2i.A05 = C18N.A10();
        m2i.A01 = LayoutInflater.from(AbstractC41929Jru.A02(this));
        Paint paint = new Paint();
        m2i.A00 = paint;
        m2i.setOrientation(1);
        paint.setColor(AbstractC22353AkE.A03(this, EnumC41571rt.A1f));
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        Resources resources = m2i.getResources();
        paint.setStrokeWidth(resources.getDimension(C01882._name_removed__res_0x7f19002f));
        m2i.A02 = new WindowManager.LayoutParams(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190071), -2, 2038, 8, -3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = m2i;
        m2i.A03 = windowManager;
        m2i.setOnTouchListener(new ViewOnTouchListenerC48826Nbd(m2i));
        WindowManager.LayoutParams layoutParams = m2i.A02;
        layoutParams.gravity = 51;
        if (windowManager != null) {
            windowManager.addView(m2i, layoutParams);
        }
        C0DX.A0A(1140345808, iA04);
        AbstractC07770Ce.A02(-826836626, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(-1006202437);
        super.onDestroy();
        ((ViewManager) AbstractC22360AkL.A0o(this)).removeView(this.A00);
        this.A00 = null;
        C0DX.A0A(955221402, iA04);
        AbstractC058102y.A00(this);
    }
}
