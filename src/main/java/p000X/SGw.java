package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.WindowManager;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SGw extends AbstractC878046y {
    public static final SAB A00(C45U c45u) {
        C1Ae c1Ae = new C1Ae(c45u, new int[0]);
        boolean zA06 = ((C1A9) C272118f.A01(66220)).A06(1, false);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 768, -3);
        if (!zA06) {
            layoutParams.flags |= EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING;
        }
        layoutParams.layoutInDisplayCutoutMode = 1;
        layoutParams.gravity = 51;
        SAB sab = new SAB();
        ((AbstractC57339Sle) sab).A02 = layoutParams;
        ((AbstractC57339Sle) sab).A00 = AnonymousClass001.A09();
        sab.setTouchable(true);
        sab.setFocusable(false);
        sab.A04 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        Handler handler = (Handler) AbstractC272018e.A09(interfaceC76673fl, 16396);
        sab.A02 = context;
        sab.A03 = handler;
        sab.setX(LocationComponentCompassEngine.SENSOR_DELAY_MICROS);
        sab.setFocusable(false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sab;
    }

    public static final C58538TMj A01(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C58538TMj c58538TMj = new C58538TMj();
        c58538TMj.A03 = c1AeA0D;
        c58538TMj.A04 = C273518x.A00(3);
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        C44818L6z c44818L6z = new C44818L6z(context, 17);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        Handler handler = (Handler) AbstractC272018e.A09(interfaceC76673fl, 16396);
        C0NH c0nhA0O = C18P.A0O();
        c58538TMj.A00 = context;
        c58538TMj.A08 = c44818L6z;
        c58538TMj.A07 = fbSharedPreferences;
        c58538TMj.A02 = c0nhA0O;
        c58538TMj.A01 = handler;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58538TMj;
    }
}
