package p000X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.facebook.browser.lite.tabs.file.TabsFileRepository$compressAndSaveBitmapToFile$1;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NM0 {
    public final Handler A00;
    public final NOT A01;
    public final C46925MWo A02;
    public final C4D0 A03;

    public /* synthetic */ NM0(Handler handler, MOP mop) {
        C46925MWo c46925MWo = new C46925MWo();
        c46925MWo.A00 = mop;
        c46925MWo.A01 = C273518x.A00(131131);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C43081up c43081upA10 = AbstractC93754aD.A10();
        NOT notA00 = NOT.A00();
        C24750yX.A0G(c43081upA10, 4);
        this.A00 = handler;
        this.A02 = c46925MWo;
        this.A03 = c43081upA10;
        this.A01 = notA00;
    }

    public static final void A00(NM0 nm0, Exception exc, String str, String str2, String str3, String str4, String str5, int i) {
        Bundle bundleA0G = C18N.A0G();
        HashMap mapA15 = ECI.A15("tab_id", str3);
        if (str5 != null) {
            mapA15.put("ad_id", str5);
        }
        if (exc != null) {
            mapA15.put("tabs_screenshot_failure_type", exc.getClass().toString());
        }
        C03R c03rA17 = C18N.A17("action", str);
        C03R c03rA172 = C18N.A17("iaw_session_id", str4);
        C03R c03rA173 = C18N.A17("tab_count", String.valueOf(i));
        C5I5 c5i5 = C5I4.A03;
        C5IV c5iv = C5IV.A01;
        nm0.A01.A06(bundleA0G, ZonePolicy.A03, str2, AbstractC165637oT.A10("tabs_extra_data", c5i5.A01(mapA15, new C55431Rhl(c5iv, c5iv)), c03rA17, c03rA172, c03rA173));
    }

    public static final void A01(NM0 nm0, String str) {
        C24750yX.A0G(str, 0);
        AbstractC42681u7.A02(null, null, new C22550AnU(nm0, str, null, 1), nm0.A03, 3);
    }

    public final Bundle A02(String str) {
        C24750yX.A0G(str, 0);
        C46925MWo c46925MWo = this.A02;
        String strA0Z = AbstractC10760Rg.A0Z(str, "_web_view_bundle.dat");
        C24750yX.A0G(strA0Z, 0);
        File fileA0F = AnonymousClass001.A0F(c46925MWo.A00(), strA0Z);
        int length = (int) fileA0F.length();
        byte[] bArr = new byte[length];
        Parcel parcelObtain = Parcel.obtain();
        C24750yX.A0C(parcelObtain);
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(fileA0F);
                try {
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                    parcelObtain.unmarshall(bArr, 0, length);
                    parcelObtain.setDataPosition(0);
                    return parcelObtain.readBundle(Bundle.class.getClassLoader());
                } finally {
                }
            } catch (IOException e) {
                C18960nH.A0H("BROWSER_LITE_TABS_DB_HELPER", "Error opening bundle file", e);
                parcelObtain.recycle();
                return null;
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    public final void A03(View view, Window window, String str, String str2, String str3, int i) {
        float f;
        C24750yX.A0G(str, 0);
        C273418w c273418w = AbstractC47559MkP.A01;
        if (C18N.A1X(AbstractC93744aC.A0L(c273418w), 2342163971385869337L)) {
            double dAkJ = ((MobileConfigUnsafeContext) AbstractC93744aC.A0L(c273418w)).AkJ(37165387099996821L);
            if (dAkJ > 0.0d) {
                f = (float) dAkJ;
                if (f <= 0.0f || f > 1.0f) {
                    return;
                }
            } else {
                f = 0.5f;
            }
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                A00(this, AnonymousClass001.A0P("Invalid WebView dimensions"), "ACTION_TABS_CAPTURE_SCREENSHOT_FAILED", "CALL_EXTENSION_BROWSER_TABS_SCREENSHOT_CAPTURE_FAILED", str, str2, str3, i);
                return;
            }
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                C24750yX.A0C(bitmapCreateBitmap);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                int i2 = iArr[0];
                PixelCopy.request(window, new Rect(i2, iArr[1], view.getWidth() + i2, iArr[1] + view.getHeight()), bitmapCreateBitmap, new PixelCopyOnPixelCopyFinishedListenerC48790Nb3(bitmapCreateBitmap, this, str, str2, str3, f, i), this.A00);
            } catch (Exception e) {
                A00(this, e, "ACTION_TABS_CAPTURE_SCREENSHOT_FAILED", "CALL_EXTENSION_BROWSER_TABS_SCREENSHOT_CAPTURE_FAILED", str, str2, str3, i);
            }
        }
    }

    public final void A04(LVK lvk, String str) {
        C24750yX.A0G(str, 0);
        if (C18N.A1X(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 2342163971385869337L)) {
            M1G m1g = ((LVJ) lvk).A02;
            if (m1g == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            Bitmap favicon = m1g.getFavicon();
            if (favicon != null) {
                File fileA0F = AnonymousClass001.A0F(this.A02.A00(), AbstractC10760Rg.A0Z(str, "_favicon_capture.png"));
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
                AbstractC42681u7.A02(null, null, new TabsFileRepository$compressAndSaveBitmapToFile$1(compressFormat, favicon, fileA0F, null, 1.0f), this.A03, 3);
            }
        }
    }

    public final void A05(String str, Bundle bundle) {
        FileOutputStream fileOutputStreamA0b;
        C24750yX.A0G(str, 0);
        C46925MWo c46925MWo = this.A02;
        String strA0Z = AbstractC10760Rg.A0Z(str, "_web_view_bundle.dat");
        C24750yX.A0G(strA0Z, 0);
        File fileA0F = AnonymousClass001.A0F(c46925MWo.A00(), strA0Z);
        Parcel parcelObtain = Parcel.obtain();
        C24750yX.A0C(parcelObtain);
        try {
            try {
                fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA0F);
            } catch (IOException e) {
                C18960nH.A0H("BROWSER_LITE_TABS_DB_HELPER", "Error marshalling Bundle", e);
            }
            try {
                bundle.writeToParcel(parcelObtain, 0);
                fileOutputStreamA0b.write(parcelObtain.marshall());
                fileOutputStreamA0b.close();
            } finally {
            }
        } finally {
            parcelObtain.recycle();
        }
    }
}
