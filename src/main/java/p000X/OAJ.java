package p000X;

import android.content.Context;
import android.os.Bundle;
import android.webkit.CookieSyncManager;
import com.facebook.browser.lite.ipc.AutofillContactDataCallback;
import com.facebook.browser.lite.ipc.BrowserLiteCallback;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCallback;
import com.facebook.browser.lite.ipc.IsUrlSavedCallback;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.IOException;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class OAJ implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteCallbacker$3";
    public final /* synthetic */ AbstractC47658Mm4 A00;
    public final /* synthetic */ NOT A01;

    public OAJ(AbstractC47658Mm4 abstractC47658Mm4, NOT not) {
        this.A01 = not;
        this.A00 = abstractC47658Mm4;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException, IOException {
        String str;
        String str2;
        NOT not = this.A01;
        int i = MapboxConstants.ANIMATION_DURATION;
        while (not.A04 == null) {
            try {
                int i2 = i - 1;
                if (i <= 0) {
                    break;
                }
                Thread.sleep(10L);
                i = i2;
            } catch (InterruptedException unused) {
            }
        }
        BrowserLiteCallback browserLiteCallback = not.A04;
        if (browserLiteCallback == null) {
            NBY.A00("BrowserLiteCallbacker", "Callback service is not available.", C18N.A1Z());
            C18960nH.A0G("BrowserLiteCallbacker", "Callback service is not available");
            return;
        }
        try {
            AbstractC47658Mm4 abstractC47658Mm4 = this.A00;
            if (abstractC47658Mm4 instanceof LUL) {
                LUL lul = (LUL) abstractC47658Mm4;
                switch (lul.f2728$t) {
                    case 0:
                        browserLiteCallback.Cr3((Bundle) lul.A02, (long[]) lul.A01);
                        break;
                    case 1:
                        browserLiteCallback.Ccr((Bundle) lul.A02, (Map) lul.A01);
                        break;
                    case 2:
                        browserLiteCallback.BhS((Bundle) lul.A02, (Map) lul.A01);
                        break;
                    default:
                        browserLiteCallback.CAg((BrowserLiteJSBridgeCall) lul.A02, (BrowserLiteJSBridgeCallback) lul.A01);
                        break;
                }
                return;
            }
            if (abstractC47658Mm4 instanceof LUA) {
                LUA lua = (LUA) abstractC47658Mm4;
                browserLiteCallback.CJ0(lua.A00, lua.A03, lua.A01);
                return;
            }
            if (abstractC47658Mm4 instanceof LU7) {
                LU7 lu7 = (LU7) abstractC47658Mm4;
                browserLiteCallback.C8c(lu7.A00, lu7.A02, lu7.A03);
                return;
            }
            if (abstractC47658Mm4 instanceof LU9) {
                LU9 lu9 = (LU9) abstractC47658Mm4;
                browserLiteCallback.CJ8(lu9.A00, lu9.A03, lu9.A02);
                return;
            }
            if (abstractC47658Mm4 instanceof LUD) {
                LUD lud = (LUD) abstractC47658Mm4;
                browserLiteCallback.CJ2(lud.A02, lud.A04, lud.A00, lud.A01);
                return;
            }
            if (abstractC47658Mm4 instanceof LU5) {
                if (((LU5) abstractC47658Mm4).f2722$t != 0) {
                    browserLiteCallback.CTY();
                    return;
                } else {
                    browserLiteCallback.C6D();
                    return;
                }
            }
            if (abstractC47658Mm4 instanceof LUM) {
                LUM lum = (LUM) abstractC47658Mm4;
                switch (lum.f2729$t) {
                    case 0:
                        browserLiteCallback.BcI((IsUrlSavedCallback) lum.A01, lum.A02);
                        break;
                    case 1:
                        browserLiteCallback.ByX(lum.A02, (Bundle) lum.A01);
                        break;
                    default:
                        browserLiteCallback.CFx(AnonymousClass001.A01(lum.A01) != 0 ? "open_page" : ECE.A00(204), lum.A02);
                        break;
                }
                return;
            }
            if (abstractC47658Mm4 instanceof LUK) {
                LUK luk = (LUK) abstractC47658Mm4;
                switch (luk.f2727$t) {
                    case 0:
                        browserLiteCallback.CII((Map) luk.A01);
                        break;
                    case 1:
                        Context context = (Context) luk.A01;
                        Pattern pattern = AbstractC48728NNx.A01;
                        CookieSyncManager.createInstance(context);
                        NHI.A01(C49101NgX.A00());
                        browserLiteCallback.DEW();
                        break;
                    default:
                        browserLiteCallback.ATS((AutofillContactDataCallback) luk.A01);
                        break;
                }
                return;
            }
            if (abstractC47658Mm4 instanceof LUG) {
                LUG lug = (LUG) abstractC47658Mm4;
                long[] jArr = lug.A05;
                if (jArr.length > 0) {
                    browserLiteCallback.Cr3(lug.A00, jArr);
                }
                browserLiteCallback.CJM(lug.A00, lug.A02, lug.A03, lug.A04);
                return;
            }
            if (abstractC47658Mm4 instanceof LU8) {
                LU8 lu8 = (LU8) abstractC47658Mm4;
                browserLiteCallback.CQc(lu8.A00, lu8.A02, lu8.A03);
                return;
            }
            if (abstractC47658Mm4 instanceof LUF) {
                LUF luf = (LUF) abstractC47658Mm4;
                browserLiteCallback.C3z(luf.A00, luf.A02, luf.A04, luf.A03, luf.A05);
                return;
            }
            if (abstractC47658Mm4 instanceof LUJ) {
                LUJ luj = (LUJ) abstractC47658Mm4;
                browserLiteCallback.Bfw(luj.A06, luj.A08, luj.A09, luj.A0A, null, null, luj.A00, luj.A03, luj.A04, luj.A01, luj.A02, -1L, luj.A0C, luj.A0E, luj.A0D, luj.A0B);
                return;
            }
            if (abstractC47658Mm4 instanceof LUH) {
                LUH luh = (LUH) abstractC47658Mm4;
                if (luh.f2725$t != 0) {
                    browserLiteCallback.ACM((Bundle) luh.A02, (ZonePolicy) luh.A03, luh.A04, (Map) luh.A01);
                    return;
                } else {
                    browserLiteCallback.BfE((Bundle) luh.A02, (ZonePolicy) luh.A03, luh.A04, (Map) luh.A01);
                    return;
                }
            }
            if (abstractC47658Mm4 instanceof LUI) {
                LUI lui = (LUI) abstractC47658Mm4;
                if (lui.f2726$t != 0) {
                    browserLiteCallback.BfF(lui.A03, lui.A04, (Map) lui.A02, lui.A00);
                    return;
                } else {
                    browserLiteCallback.BfG(lui.A03, lui.A04, (Map) lui.A02, lui.A00);
                    return;
                }
            }
            if (abstractC47658Mm4 instanceof LUB) {
                LUB lub = (LUB) abstractC47658Mm4;
                if (lub.f2724$t != 0) {
                    browserLiteCallback.BQ1(lub.A01, lub.A02);
                    return;
                } else {
                    browserLiteCallback.BhA(lub.A02, lub.A01);
                    return;
                }
            }
            if (abstractC47658Mm4 instanceof LU6) {
                LU6 lu6 = (LU6) abstractC47658Mm4;
                switch (lu6.f2723$t) {
                    case 0:
                        browserLiteCallback.BfY(lu6.A01);
                        break;
                    case 1:
                        browserLiteCallback.BPv(lu6.A01);
                        break;
                    default:
                        browserLiteCallback.BQ0(lu6.A01);
                        break;
                }
                return;
            }
            if (abstractC47658Mm4 instanceof LUC) {
                LUC luc = (LUC) abstractC47658Mm4;
                browserLiteCallback.Bft(luc.A00, luc.A03, luc.A02, luc.A04);
            } else {
                LUE lue = (LUE) abstractC47658Mm4;
                browserLiteCallback.Bg3(lue.A01, lue.A03, lue.A04, lue.A00, lue.A05);
            }
        } catch (Exception e) {
            AbstractC47658Mm4 abstractC47658Mm42 = this.A00;
            if (abstractC47658Mm42 instanceof LUJ) {
                C18960nH.A0J("BrowserLiteCallbacker", "Error in logInitialUrlTiming", e);
                try {
                    AnonymousClass001.A0F(((LUJ) abstractC47658Mm42).A05.getFilesDir(), "browser_ipc_failed").createNewFile();
                    return;
                } catch (IOException unused2) {
                    return;
                }
            }
            if ((abstractC47658Mm42 instanceof LUC) || (abstractC47658Mm42 instanceof LUE)) {
                str = "BrowserLiteCallbacker";
                str2 = "Error in logMAIPlayStoreEvent";
            } else {
                str = "BrowserLiteCallbacker";
                str2 = "BrowserLiteService remote exception happened";
            }
            C18960nH.A0J(str, str2, e);
        }
    }
}
