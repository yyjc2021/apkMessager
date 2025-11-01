package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Window;
import android.webkit.WebResourceRequest;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LV0 extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz, InterfaceC50582Oay {
    public static final Integer A0R;
    public static final Integer A0S;
    public static final Integer A0T;
    public int A00;
    public C48214Mw3 A01;
    public File A02;
    public File A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public List A09;
    public Map A0A;
    public Map A0B;
    public Map A0C;
    public Map A0D;
    public Executor A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public LVK A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;

    static {
        Integer numA11 = AbstractC165607oQ.A11();
        A0R = AbstractC36436HSr.A0m();
        A0S = AbstractC22354AkF.A0s();
        A0T = numA11;
    }

    public static void A00(LV0 lv0) {
        if (lv0.A0K == 3) {
            int i = lv0.A0J + 1;
            lv0.A0J = i;
            if (i == lv0.A00) {
                LVK lvk = lv0.A0M;
                if (lvk == null || !lv0.A0G) {
                    A01(lv0);
                } else {
                    lv0.A02(lvk, A0T);
                }
            }
        }
    }

    public static void A01(LV0 lv0) {
        Bundle bundle;
        if (lv0.A0F) {
            return;
        }
        C48214Mw3 c48214Mw3 = lv0.A01;
        List list = lv0.A09;
        C24750yX.A0G(list, 0);
        c48214Mw3.A0H = list;
        c48214Mw3.A0O = AnonymousClass001.A1N(lv0.A0L);
        c48214Mw3.A0J = lv0.A0B;
        c48214Mw3.A0L = lv0.A0D;
        c48214Mw3.A0K = lv0.A0C;
        if (lv0.A0G) {
            c48214Mw3.A09 = lv0.A04;
            c48214Mw3.A0A = lv0.A05;
            c48214Mw3.A0C = lv0.A06;
            c48214Mw3.A0E = lv0.A08;
            c48214Mw3.A0D = lv0.A07;
            Map map = lv0.A0A;
            C24750yX.A0G(map, 0);
            c48214Mw3.A0I = map;
            c48214Mw3.A0M = new C50612Kw(map.keySet());
        }
        File file = lv0.A02;
        if (file != null) {
            try {
                c48214Mw3.A06 = file.getCanonicalPath();
            } catch (IOException unused) {
            }
        }
        NOT notA00 = NOT.A00();
        O6D o6d = new O6D();
        o6d._redirectChain = c48214Mw3.A0H;
        o6d._resourceDomains = c48214Mw3.A0N;
        o6d.simHash = c48214Mw3.A0C;
        o6d.simHashText = c48214Mw3.A0E;
        o6d.simHashDOM = c48214Mw3.A0D;
        o6d._imagesUrl = c48214Mw3.A0M;
        o6d.isPageLoaded = Boolean.valueOf(c48214Mw3.A0O);
        o6d.trackingCodes = c48214Mw3.A0F;
        o6d.originalUrl = c48214Mw3.A08;
        o6d.clickedUrl = c48214Mw3.A05;
        o6d._imagesSizes = c48214Mw3.A0I;
        o6d._originToSimHash = c48214Mw3.A0J;
        o6d._originToSimHashText = c48214Mw3.A0L;
        o6d._originToSimHashDOM = c48214Mw3.A0K;
        o6d.pageText = c48214Mw3.A09;
        o6d.pageTitle = c48214Mw3.A0A;
        o6d.userAgent = c48214Mw3.A0G;
        o6d._isE2EE = c48214Mw3.A00;
        o6d._isEPD = c48214Mw3.A01;
        o6d._clickSource = c48214Mw3.A04;
        o6d._iabSessionId = c48214Mw3.A07;
        o6d._htmlSourceUri = c48214Mw3.A06;
        o6d._screenshotUri = c48214Mw3.A0B;
        o6d._proactiveSignalType = c48214Mw3.A03;
        o6d._organicChainLength = c48214Mw3.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map mapSingletonMap = Collections.singletonMap("INTEGRITY_LOGGER", o6d);
        InterfaceC50561OYr interfaceC50561OYr = lv0.mFragmentController;
        ZonePolicy zonePolicy = null;
        if (interfaceC50561OYr == null) {
            bundle = null;
        } else {
            LLK llk = (LLK) interfaceC50561OYr;
            bundle = llk.A0A;
            zonePolicy = llk.A0g;
        }
        notA00.A05(bundle, zonePolicy, "INTEGRITY_LOGGER", mapSingletonMap);
        lv0.A0F = true;
    }

    private void A02(LVK lvk, Integer num) {
        Window window;
        if (this.A0I && !this.A0P) {
            this.A0P = true;
            Context contextA03 = lvk.A03();
            Activity activityA04 = C0DE.A04(contextA03);
            if (activityA04 != null && (window = activityA04.getWindow()) != null) {
                int width = lvk.A05().getWidth();
                int height = lvk.A05().getHeight();
                if (width > 0 && height > 0) {
                    int[] iArr = new int[2];
                    lvk.A05().getLocationInWindow(iArr);
                    int i = iArr[0];
                    int i2 = iArr[1];
                    Rect rect = new Rect(i, i2, i + width, i2 + height);
                    MUF muf = new MUF();
                    muf.A02 = contextA03;
                    muf.A04 = window;
                    muf.A03 = rect;
                    muf.A01 = width;
                    muf.A00 = height;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Handler handlerA09 = AnonymousClass001.A09();
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(muf.A01, muf.A00, Bitmap.Config.ARGB_8888);
                    try {
                        PixelCopy.request(muf.A04, muf.A03, bitmapCreateBitmap, new PixelCopyOnPixelCopyFinishedListenerC48789Nb2(0, muf, num, bitmapCreateBitmap, this), handlerA09);
                        return;
                    } catch (Exception unused) {
                        if (bitmapCreateBitmap != null && !bitmapCreateBitmap.isRecycled()) {
                            bitmapCreateBitmap.recycle();
                        }
                    }
                }
            }
        }
        A01(this);
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onBrowserClose() {
        if (this.A0F) {
            return;
        }
        LVK lvk = this.A0M;
        if (lvk == null || !this.A0G) {
            A01(this);
        } else {
            A02(lvk, A0R);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageFinished(LVK lvk, String str) throws Resources.NotFoundException, IOException {
        InterfaceC50550OYb interfaceC50550OYb;
        LVK lvkBKL;
        if (lvk == null || this.A0F || this.A0N || this.A0P || this.A0J != 0 || this.A0K > 3 || (interfaceC50550OYb = this.mWebViewController) == null || (lvkBKL = interfaceC50550OYb.BKL()) == null || lvk != lvkBKL || this.A0G) {
            return;
        }
        this.A04 = null;
        this.A06 = null;
        this.A08 = null;
        this.A07 = null;
        this.A0A.clear();
        this.A02 = null;
        this.A0G = true;
        this.A0M = lvk;
        if (!this.A0Q) {
            this.A01.A0G = lvk.A04().getUserAgentString();
            this.A0Q = true;
        }
        OXX oxx = lvk.A0J;
        if (oxx != null) {
            lvk.A0J = new C49129NhC(this, oxx);
        }
        this.A01.A08 = lvk.A0H();
        MWN mwn = lvk.A0B;
        Integer num = C0RG.A00;
        Context contextA03 = lvk.A03();
        C49056Nfm c49056Nfm = new C49056Nfm();
        c49056Nfm.A00 = contextA03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mwn.A00(new C49039NfV(this, 4), c49056Nfm, num, num);
        MWN mwn2 = lvk.A0B;
        Context contextA032 = lvk.A03();
        C49055Nfl c49055Nfl = new C49055Nfl();
        c49055Nfl.A00 = contextA032;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mwn2.A00(new C49039NfV(this, 2), c49055Nfl, num, num);
        if (this.A0H) {
            lvk.A0P(new C49132NhF(this));
        }
        MWN mwn3 = lvk.A0B;
        Context contextA033 = lvk.A03();
        C49062Nfs c49062Nfs = new C49062Nfs();
        c49062Nfs.A00 = contextA033;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mwn3.A00(new C49039NfV(this, 3), c49062Nfs, num, num);
        this.A0L++;
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageStart(String str) {
        Uri uriA0D;
        if (this.A0F || this.A0N || this.A0P || this.A0J != 0 || this.A0K > 3 || (uriA0D = AbstractC44812L6r.A0D(str)) == null || uriA0D.getHost() == null) {
            return;
        }
        this.A0G = false;
        this.A09.add(str);
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onSoftKeyboardOrOrientationChanged(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        if (this.A0F || !z2) {
            return;
        }
        this.A0N = true;
        LVK lvk = this.A0M;
        if (lvk == null || !this.A0G) {
            A01(this);
        } else {
            A02(lvk, A0S);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void shouldInterceptRequestInternal(LVK lvk, WebResourceRequest webResourceRequest) {
        if (!this.A0F && webResourceRequest.isForMainFrame() && webResourceRequest.hasGesture()) {
            this.A0K++;
            if (this.A0O) {
                return;
            }
            this.A01.A02 = Integer.valueOf(this.A09.size());
            this.A0O = true;
        }
    }
}
