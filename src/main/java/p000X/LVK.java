package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.browser.lite.BrowserLiteWebChromeClient;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.iabeventlogging.model.IABLandingPageFinishedEvent;
import com.facebook.iabeventlogging.model.IABLandingPageInteractiveEvent;
import com.facebook.orca.R;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class LVK extends AbstractC46992MZn implements ORU {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public Intent A0A;
    public MWN A0B;
    public C47656Mm1 A0C;
    public C48157Mur A0D;
    public BrowserLiteWebChromeClient A0E;
    public C47657Mm2 A0F;
    public MYB A0G;
    public C48216Mw7 A0H;
    public OTF A0I;
    public OXX A0J;
    public MOQ A0K;
    public MVK A0L;
    public ORU A0M;
    public Integer A0N;
    public String A0O;
    public String A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public AbstractC46988MZj A0e;

    public static MVK A00(LVK lvk) {
        MVK mvk = lvk.A0L;
        if (mvk != null) {
            return mvk;
        }
        C24750yX.A0O("navigationTimingLogger");
        throw C0RU.createAndThrow();
    }

    public static final String A01(LVK lvk) {
        O6F o6fA06 = lvk.A06();
        if (o6fA06.historyEntryList.size() <= 0) {
            return lvk.A0H();
        }
        O6G o6gA00 = o6fA06.A00(0);
        if (o6gA00 != null) {
            return o6gA00.A03;
        }
        return null;
    }

    public static final void A02(OW2 ow2, LVK lvk, String str) {
        int iA02 = AbstractC44810L6p.A02(str, 0);
        boolean zA1S = AnonymousClass001.A1S(ow2);
        OTF otf = lvk.A0I;
        int i = lvk.A00;
        lvk.A00 = i + 1;
        OY0 oy0AJR = otf.AJR(i);
        QuickPerformanceLogger quickPerformanceLoggerB8G = oy0AJR.B8G();
        int markerId = oy0AJR.getMarkerId();
        int iAtq = oy0AJR.Atq();
        quickPerformanceLoggerB8G.markerStart(markerId, iAtq, System.nanoTime(), TimeUnit.NANOSECONDS);
        quickPerformanceLoggerB8G.markerAnnotate(markerId, iAtq, "length", iA02);
        oy0AJR.Bg4("should_fallback", true);
        oy0AJR.Bg4("has_listener", zA1S);
        oy0AJR.Bg4("in_page_world", true);
        try {
            lvk.A0D(str, new C48836Nbn(oy0AJR, ow2));
        } catch (IllegalStateException unused) {
            AbstractC48721NNh.A04(oy0AJR, (short) 3);
            lvk.A0C(AbstractC10760Rg.A0Z("javascript: ", str));
            if (ow2 != null) {
                ow2.C4R();
            }
        }
    }

    public final BrowserLiteWebChromeClient A0E() {
        BrowserLiteWebChromeClient browserLiteWebChromeClient;
        LJA lja = ((LVJ) this).A01;
        if (lja == null || (browserLiteWebChromeClient = lja.A00) == null) {
            return null;
        }
        return browserLiteWebChromeClient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00eb: MOVE (r12 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:153:0x00eb */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00ee: CHECK_CAST (r7 I:X.LVJ) = (X.LVJ) (r7 I:??[OBJECT, ARRAY]), block:B:155:0x00ee */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00f4  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [android.graphics.Bitmap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File A0F() throws Throwable {
        Bitmap bitmapCreateBitmap;
        LVJ lvj;
        M1G m1g;
        Bitmap bitmap;
        M1G m1g2;
        LVJ lvj2;
        M1G m1g3;
        FileOutputStream fileOutputStream;
        File filesDir = A03().getFilesDir();
        C24750yX.A0C(filesDir);
        ?? CreateScaledBitmap = 1065353216;
        Bitmap bitmap2 = null;
        file = null;
        File file = null;
        try {
            try {
                lvj2 = (LVJ) this;
                m1g3 = lvj2.A02;
            } catch (NullPointerException e) {
                e = e;
                bitmapCreateBitmap = null;
            } catch (Throwable th) {
                th = th;
                m1g = lvj.A02;
                if (m1g != null) {
                }
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th2) {
            th = th2;
            bitmap2 = bitmap;
            m1g = lvj.A02;
            if (m1g != null) {
                m1g.setDrawingCacheEnabled(false);
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                throw th;
            }
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        if (m1g3 == null) {
            AbstractC44810L6p.A14();
        } else {
            m1g3.setDrawingCacheEnabled(true);
            M1G m1g4 = lvj2.A02;
            if (m1g4 != null) {
                Bitmap drawingCache = m1g4.getDrawingCache(true);
                if (drawingCache != null) {
                    AbstractC11090Sv.A00(drawingCache);
                    bitmapCreateBitmap = Bitmap.createBitmap(drawingCache);
                } else {
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap != null) {
                    try {
                        try {
                            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                            File fileA0F = AnonymousClass001.A0F(filesDir, "iab_screenshot.jpg");
                            fileA0F.delete();
                            int iRound = Math.round(bitmapCreateBitmap.getWidth() * 1.0f);
                            int iRound2 = Math.round(bitmapCreateBitmap.getHeight() * 1.0f);
                            CreateScaledBitmap = 0;
                            CreateScaledBitmap = 0;
                            try {
                                fileOutputStream = new FileOutputStream(fileA0F.getCanonicalPath());
                            } catch (IOException e2) {
                                e = e2;
                                CreateScaledBitmap = 0;
                                fileOutputStream = null;
                            } catch (Throwable th3) {
                                th = th3;
                                fileOutputStream = null;
                            }
                            try {
                                AbstractC11090Sv.A00(bitmapCreateBitmap);
                                CreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, iRound, iRound2, true);
                            } catch (IOException e3) {
                                e = e3;
                                CreateScaledBitmap = 0;
                            } catch (Throwable th4) {
                                th = th4;
                                if (CreateScaledBitmap != 0) {
                                    CreateScaledBitmap.recycle();
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e4) {
                                        NBY.A01.A02("BrowserLiteWebView", "Unable to close file stream", e4, new Object[0]);
                                    }
                                }
                                throw th;
                            }
                            try {
                                CreateScaledBitmap.compress(compressFormat, 50, fileOutputStream);
                                fileOutputStream.flush();
                                CreateScaledBitmap.recycle();
                                try {
                                    fileOutputStream.close();
                                    CreateScaledBitmap = CreateScaledBitmap;
                                } catch (IOException e5) {
                                    NBY.A01.A02("BrowserLiteWebView", "Unable to close file stream", e5, new Object[0]);
                                    CreateScaledBitmap = CreateScaledBitmap;
                                }
                            } catch (IOException e6) {
                                e = e6;
                                C48710NLy c48710NLy = NBY.A01;
                                c48710NLy.A02("BrowserLiteWebView", "Unable to capture screenshot", e, new Object[0]);
                                if (CreateScaledBitmap != 0) {
                                    CreateScaledBitmap.recycle();
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e7) {
                                        c48710NLy.A02("BrowserLiteWebView", "Unable to close file stream", e7, new Object[0]);
                                    }
                                }
                                fileA0F = null;
                                CreateScaledBitmap = CreateScaledBitmap;
                                file = fileA0F;
                                m1g2 = ((LVJ) this).A02;
                                if (m1g2 != null) {
                                }
                                AbstractC44810L6p.A14();
                                throw C0RU.createAndThrow();
                            }
                            file = fileA0F;
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (NullPointerException e8) {
                        e = e8;
                        NBY.A01.A02("BrowserLiteWebView", "Unable to capture screenshot, the drawing cache may not be ready yet.", e, new Object[0]);
                        m1g2 = ((LVJ) this).A02;
                        if (m1g2 != null) {
                        }
                        AbstractC44810L6p.A14();
                        throw C0RU.createAndThrow();
                    }
                }
                m1g2 = ((LVJ) this).A02;
                if (m1g2 != null) {
                    m1g2.setDrawingCacheEnabled(false);
                    if (bitmapCreateBitmap != null) {
                        bitmapCreateBitmap.recycle();
                    }
                    return file;
                }
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            AbstractC44810L6p.A14();
        }
        throw C0RU.createAndThrow();
    }

    public final String A0G() {
        M1G m1g = ((LVJ) this).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        String title = m1g.getTitle();
        return title == null ? "" : title;
    }

    public final String A0H() {
        C47656Mm1 c47656Mm1 = this.A0C;
        if (c47656Mm1 != null) {
            Iterator it = c47656Mm1.A00.A0q.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        String str = null;
        try {
            O6F o6fA06 = A06();
            O6G o6gA00 = o6fA06.historyEntryList.size() == 0 ? null : o6fA06.A00(o6fA06.currentIndex);
            if (o6gA00 != null) {
                str = o6gA00.A03;
            }
        } catch (Throwable unused) {
        }
        if (str != null && str.length() != 0) {
            return str;
        }
        M1G m1g = ((LVJ) this).A02;
        if (m1g != null) {
            return m1g.getUrl();
        }
        AbstractC44810L6p.A14();
        throw C0RU.createAndThrow();
    }

    public final String A0I() {
        if (this.A0d) {
            return "";
        }
        String strA01 = this.A0O;
        if (strA01 == null) {
            strA01 = A01(this);
        }
        this.A0O = strA01;
        return strA01;
    }

    public final void A0J() {
        M1G m1g;
        A0C("about:blank");
        LVJ lvj = (LVJ) this;
        M1G m1g2 = lvj.A02;
        if (m1g2 != null) {
            m1g2.setTag(null);
            M1G m1g3 = lvj.A02;
            if (m1g3 != null) {
                m1g3.clearHistory();
                M1G m1g4 = lvj.A02;
                if (m1g4 != null) {
                    m1g4.removeAllViews();
                    try {
                        m1g = lvj.A02;
                    } catch (Exception unused) {
                    }
                    if (m1g == null) {
                        AbstractC44810L6p.A14();
                        throw C0RU.createAndThrow();
                    }
                    m1g.onPause();
                    A07();
                    this.A0Z = false;
                    this.A0X = true;
                    return;
                }
            }
        }
        AbstractC44810L6p.A14();
        throw C0RU.createAndThrow();
    }

    public final void A0K(long j) {
        C48157Mur c48157Mur;
        C48157Mur c48157Mur2;
        IABEvent iABEvent;
        Bundle extras;
        if (!A0R() && this.A04 < j) {
            this.A04 = j;
            Intent intent = this.A0A;
            if (intent != null && (extras = intent.getExtras()) != null && extras.getBoolean("BrowserLiteIntent.EXTRA_EXECUTE_ADS_PREVIEW_JS", false)) {
                A02(null, this, "var f = function () {\n  var preview = document.body.getElementsByTagName('div')[0];\n  var width = window.innerWidth\n    || window.outerWidth\n    || document.documentElement.clientWidth\n    || document.body.clientWidth\n    || document.body.offsetWidth\n    || screen.width;\n  var ratio = width / 320.0 || 1;\n  var scale = 'scale(' + ratio + ',' + ratio + ')';\n  preview.style.transform = scale;\n  preview.style.webkitTransform = scale;\n  preview.style.position = 'relative';\n  preview.style.transformOrigin = 'top left';\n  preview.style.webkitTransformOrigin = 'top left';\n};\nf();");
                extras.putBoolean("BrowserLiteIntent.EXTRA_EXECUTE_ADS_PREVIEW_JS", false);
            }
            long j2 = this.A06;
            if (j2 != -1) {
                NBY.A01.A03("BrowserLiteWebView", "==DomContentLoaded: %d ms==", C18N.A1a(j - j2));
            }
        }
        if (!this.A0R && (c48157Mur2 = this.A0D) != null) {
            LLK llk = c48157Mur2.A05;
            AbstractC48721NNh.A01(llk.A1M, "BLWV.onDOMContentLoaded", Mb0.A00(j));
            AbstractC44812L6r.A1O(llk);
            AbstractC44812L6r.A1O(llk);
            AbstractC44812L6r.A1O(llk);
            if (!llk.A11) {
                llk.A11 = true;
                llk.A0i = Long.valueOf(j);
                LLK.A0E(llk, this, j);
                C48408N3o c48408N3o = llk.A0f;
                String str = (String) llk.A0J.A02.getValue();
                if (c48408N3o.A0g) {
                    Parcelable.Creator creator = IABEvent.CREATOR;
                    String str2 = c48408N3o.A0a;
                    long j3 = c48408N3o.A0D;
                    long jA00 = C48408N3o.A00(c48408N3o);
                    ZonedValue zonedValue = c48408N3o.A0R;
                    int i = c48408N3o.A07;
                    int i2 = c48408N3o.A06;
                    boolean z = c48408N3o.A0j;
                    String str3 = c48408N3o.A0X;
                    long j4 = c48408N3o.A0M;
                    IabCommonTrait iabCommonTrait = c48408N3o.A0P;
                    List list = c48408N3o.A0f;
                    C18O.A1M(str2, 1, zonedValue);
                    C24750yX.A0G(list, 12);
                    IABLandingPageInteractiveEvent iABLandingPageInteractiveEvent = new IABLandingPageInteractiveEvent(MJe.A0H, str2, j3, jA00);
                    iABLandingPageInteractiveEvent.A02 = jA00;
                    iABLandingPageInteractiveEvent.A05 = zonedValue;
                    iABLandingPageInteractiveEvent.A07 = str;
                    iABLandingPageInteractiveEvent.A01 = i;
                    iABLandingPageInteractiveEvent.A00 = i2;
                    iABLandingPageInteractiveEvent.A0A = z;
                    iABLandingPageInteractiveEvent.A06 = str3;
                    iABLandingPageInteractiveEvent.A03 = j4;
                    iABLandingPageInteractiveEvent.A04 = iabCommonTrait;
                    iABLandingPageInteractiveEvent.A09 = list;
                    iABLandingPageInteractiveEvent.A08 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iABEvent = iABLandingPageInteractiveEvent;
                } else {
                    iABEvent = IABEvent.A04;
                }
                AbstractC44810L6p.A1C(llk, iABEvent);
                llk.A0a.A01 = SystemClock.elapsedRealtime();
                C48706NLt c48706NLt = llk.A0O;
                if (c48706NLt != null && c48706NLt.A04()) {
                    long j5 = llk.A0Q() != null ? Long.parseLong(llk.A0Q()) : 0L;
                    AbstractC44812L6r.A1O(llk);
                    String strA0A = LLK.A0A(llk);
                    Intent intent2 = llk.A08;
                    String stringExtra = intent2 == null ? null : intent2.getStringExtra("BWP_MEDIA_ID");
                    HashMap mapA0q = AbstractC44811L6q.A0q("pageLoadSource", "NEWS_FEED");
                    mapA0q.put("tokenSource", AbstractC47021Mao.A00(llk.A0O.A00.A01));
                    mapA0q.put("is_organic", String.valueOf(llk.A0O.A06));
                    mapA0q.put("media_id", stringExtra);
                    NOT.A00().A09("PAGE_LOADED", strA0A, mapA0q, j5);
                }
                NG3 ng3 = llk.A0N;
                if (ng3 != null && ng3.A02()) {
                    long j6 = llk.A0Q() != null ? Long.parseLong(llk.A0Q()) : 0L;
                    AbstractC44812L6r.A1O(llk);
                    String strA0A2 = LLK.A0A(llk);
                    HashMap mapA0q2 = AbstractC44811L6q.A0q("pageLoadSource", "NEWS_FEED");
                    mapA0q2.put("tokenSource", AbstractC47019Mam.A00(llk.A0N.A00.A01));
                    NOT.A00().A08("PAGE_LOADED", strA0A2, mapA0q2, j6);
                }
            }
            AbstractC44812L6r.A1O(llk);
            MOO moo = llk.A1O;
            ArrayList arrayList = llk.A0q;
            if (arrayList != null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                String strA0g = AbstractC44813L6s.A0g("onDomLoaded", sbA0k);
                long jA06 = AbstractC44812L6r.A06(strA0g);
                OY0 oy0 = moo.A00;
                AbstractC48721NNh.A03(oy0, sbA0k);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC50583Oaz) it.next()).onDomLoaded(this);
                }
                AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
            }
            this.A0R = true;
        }
        if (this.A0T || (c48157Mur = this.A0D) == null) {
            return;
        }
        long j7 = c48157Mur.A03;
        if (j7 > 0) {
            OY0 oy02 = c48157Mur.A05.A1M;
            AbstractC48721NNh.A01(oy02, "BLWV.onPageInteractive", Mb0.A00(j));
            AbstractC48721NNh.A01(oy02, "web_view_interactive_ts", Mb0.A00(j) - j7);
        }
        LLK llk2 = c48157Mur.A05;
        AbstractC44812L6r.A1O(llk2);
        AbstractC44812L6r.A1O(llk2);
        if (llk2.A0P() != null && llk2.A0G != null) {
            llk2.A0P();
        }
        String strA0Q = llk2.A0Q();
        if (strA0Q != null && !strA0Q.isEmpty()) {
            AbstractC44812L6r.A1O(llk2);
        }
        LLK.A0G(llk2, "BLWV.onPageInteractive");
        llk2.A1P.add(A0H());
        if (!c48157Mur.A02) {
            c48157Mur.A02 = true;
            llk2.A0u = true;
        }
        if (llk2.A10 && llk2.A0d != null) {
            M1G m1g = ((LVJ) this).A02;
            if (m1g == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            m1g.setBackgroundColor(-1);
        }
        MOO moo2 = llk2.A1O;
        ArrayList arrayList2 = llk2.A0q;
        if (arrayList2 != null) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            String strA0g2 = AbstractC44813L6s.A0g("onPageInteractive", sbA0k2);
            long jA062 = AbstractC44812L6r.A06(strA0g2);
            OY0 oy03 = moo2.A00;
            AbstractC48721NNh.A03(oy03, sbA0k2);
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((InterfaceC50583Oaz) it2.next()).onPageInteractive(this, j);
            }
            AbstractC48721NNh.A02(oy03, strA0g2, sbA0k2, jA062);
        }
        Bundle bundleExtra = llk2.A08.getBundleExtra("BrowserLiteIntent.EXTRA_TRACKING");
        String stringExtra2 = llk2.A08.getStringExtra("BrowserLiteIntent.EXTRA_AUTOFILL_OPTOUT_INFO_BUNDLE_DOMAIN_KEY");
        boolean booleanExtra = llk2.A08.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_OPTOUT_INFO_BUNDLE_IS_OPTOUT_KEY", true);
        if (!TextUtils.isEmpty(stringExtra2)) {
            if (bundleExtra == null) {
                bundleExtra = C18N.A0G();
            }
            bundleExtra.putString("BrowserLiteIntent.EXTRA_AUTOFILL_OPTOUT_INFO_BUNDLE_DOMAIN_KEY", stringExtra2);
            bundleExtra.putBoolean("BrowserLiteIntent.EXTRA_AUTOFILL_OPTOUT_INFO_BUNDLE_IS_OPTOUT_KEY", booleanExtra);
        }
        NOT not = llk2.A0R;
        NOT.A01(new LUD(bundleExtra, not, A0H(), llk2.A0O(), j), not);
        this.A0T = true;
    }

    public final void A0L(long j) {
        IABEvent iABEvent;
        AbstractC139386fo.A00.set(EnumC139396fp.A02);
        if (A0R()) {
            return;
        }
        long j2 = this.A05;
        if (j2 >= j || j2 != -1 || j == -1) {
            return;
        }
        this.A05 = j;
        C48157Mur c48157Mur = this.A0D;
        if (c48157Mur != null) {
            LLK llk = c48157Mur.A05;
            AbstractC48721NNh.A01(llk.A1M, "BLWV.onLoadEvent", Mb0.A00(j));
            if (!llk.A12) {
                String strA0I = A0I();
                llk.A12 = true;
                C48408N3o c48408N3o = llk.A0f;
                if (c48408N3o.A0g) {
                    c48408N3o.A0H = j;
                }
                llk.A0J.A02.setValue(strA0I);
                C48408N3o c48408N3o2 = llk.A0f;
                if (c48408N3o2.A0g) {
                    Parcelable.Creator creator = IABEvent.CREATOR;
                    String str = c48408N3o2.A0a;
                    long j3 = c48408N3o2.A0H;
                    long jA00 = C48408N3o.A00(c48408N3o2);
                    ZonedValue zonedValue = c48408N3o2.A0R;
                    IabCommonTrait iabCommonTrait = c48408N3o2.A0P;
                    List list = c48408N3o2.A0f;
                    C18O.A1M(str, 1, zonedValue);
                    IABLandingPageFinishedEvent iABLandingPageFinishedEvent = new IABLandingPageFinishedEvent(MJe.A0G, str, j3, jA00);
                    iABLandingPageFinishedEvent.A00 = jA00;
                    iABLandingPageFinishedEvent.A02 = zonedValue;
                    iABLandingPageFinishedEvent.A03 = strA0I;
                    iABLandingPageFinishedEvent.A01 = iabCommonTrait;
                    iABLandingPageFinishedEvent.A04 = list;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iABEvent = iABLandingPageFinishedEvent;
                } else {
                    iABEvent = IABEvent.A04;
                }
                AbstractC44810L6p.A1C(llk, iABEvent);
            }
            if (llk.A0m == null) {
                llk.A0m = A0H();
            }
        }
        NBY.A01.A03("BrowserLiteWebView", "==onLoadEventEnd: %d ms==", C18N.A1a(this.A05 - this.A06));
    }

    public final void A0M(long j) {
        if (A0R()) {
            return;
        }
        long j2 = this.A07;
        if (j2 >= j || j2 != -1) {
            return;
        }
        this.A07 = j;
        long j3 = this.A06;
        if (j3 != -1) {
            NBY.A01.A03("BrowserLiteWebView", "onResponseEnd: %d ms", C18N.A1a(j - j3));
        }
    }

    public final void A0N(Intent intent) {
        C24750yX.A0G(intent, 0);
        this.A0A = intent;
        A00(this).A04 = intent.getBooleanExtra("BrowserLiteIntent.EXTRA_NAVIGATION_TIMING_LOGGER_ENABLED", true);
        A00(this).A06 = intent.getBooleanExtra("BrowserLiteIntent.EXTRA_MAX_LONGTASK_MS_LOGGING_ENABLED", true);
        A00(this).A02 = intent.getBooleanExtra("BrowserLiteIntent.EXTRA_CUMULATIVE_LAYOUT_SHIFT_SCORE_ENABLED", false);
        A00(this).A03 = intent.getBooleanExtra("BrowserLiteIntent.EXTRA_NAVIGATION_TIMING_LOGGER_DEDUP_ENABLED", false);
        this.A0Q = intent.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_PAYMENT_ENABLED", false);
        intent.getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_FRAMEWORK_FORM_DETECTION_LOGGING", false);
    }

    public final void A0O(AbstractC46988MZj abstractC46988MZj) {
        LVJ lvj = (LVJ) this;
        LJC ljc = new LJC();
        ljc.A00 = abstractC46988MZj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lvj.A03 = ljc;
        M1G m1g = lvj.A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        m1g.setWebViewClient(ljc);
        this.A0e = abstractC46988MZj;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x004b A[Catch: IOException -> 0x0054, TryCatch #0 {IOException -> 0x0054, blocks: (B:28:0x0000, B:30:0x0020, B:32:0x0027, B:43:0x0051, B:33:0x0029, B:40:0x0040, B:42:0x004b, B:38:0x003c, B:39:0x003f, B:34:0x0034, B:36:0x003a), top: B:46:0x0000, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0P(OTK otk) throws Resources.NotFoundException, IOException {
        String strA00;
        try {
            Context contextA03 = A03();
            File filesDir = contextA03.getFilesDir();
            C24750yX.A0E(filesDir);
            AnonymousClass001.A0F(filesDir, "iab_source.html").delete();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C49131NhE c49131NhE = new C49131NhE(otk, filesDir);
            WeakReference weakReference = AbstractC49045Nfb.A00;
            if (weakReference == null) {
                InputStreamReader inputStreamReaderA0V = AbstractC44813L6s.A0V(contextA03.getResources(), R.raw.iabjs_capture_html_source);
                try {
                    strA00 = AnonymousClass063.A00(inputStreamReaderA0V);
                    inputStreamReaderA0V.close();
                    if (strA00.length() < 2048) {
                        AbstractC49045Nfb.A00 = AbstractC93734aB.A1C(strA00);
                    }
                } finally {
                }
            } else {
                strA00 = AbstractC44810L6p.A0s(weakReference);
                if (strA00 == null) {
                    AbstractC49045Nfb.A00 = null;
                    InputStreamReader inputStreamReaderA0V2 = AbstractC44813L6s.A0V(contextA03.getResources(), R.raw.iabjs_capture_html_source);
                    strA00 = AnonymousClass063.A00(inputStreamReaderA0V2);
                    inputStreamReaderA0V2.close();
                    if (strA00.length() < 2048) {
                    }
                }
            }
            A02(c49131NhE, this, strA00);
        } catch (IOException unused) {
        }
    }

    public void A0Q(Object obj, String str) {
        M1G m1g = ((LVJ) this).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        m1g.addJavascriptInterface(obj, str);
    }

    public boolean A0R() {
        if (A0S()) {
            return true;
        }
        M1G m1g = ((LVJ) this).A02;
        if (m1g != null) {
            return m1g.canGoForward();
        }
        AbstractC44810L6p.A14();
        throw C0RU.createAndThrow();
    }

    public final boolean A0S() {
        M1G m1g = ((LVJ) this).A02;
        if (m1g == null) {
            AbstractC44810L6p.A14();
            throw C0RU.createAndThrow();
        }
        if (m1g.canGoBack()) {
            O6F o6fA06 = A06();
            if (o6fA06.historyEntryList.size() >= 2 && o6fA06.currentIndex == 1) {
                O6G o6gA00 = o6fA06.A00(0);
                String str = o6gA00 != null ? o6gA00.A03 : null;
                O6G o6gA002 = o6fA06.A00(1);
                String str2 = o6gA002 != null ? o6gA002.A03 : null;
                if ("about:blank".equals(str) || C24750yX.areEqual(str, str2)) {
                }
            }
            return true;
        }
        return false;
    }
}
