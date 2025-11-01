package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewStub;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.browser.lite.ipc.BrowserLiteCallback;
import com.facebook.browser.lite.views.BrowserLiteErrorScreen;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableMap;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.Executor;
import org.apache.http.client.methods.HttpGet;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LVI extends AbstractC46988MZj {
    public static final AnonymousClass154 A0S = new AnonymousClass154();
    public int A00;
    public long A01;
    public Context A02;
    public Intent A03;
    public SslError A04;
    public LLK A05;
    public C45180LUy A06;
    public NOT A07;
    public MTN A08;
    public C47661Mm7 A09;
    public OY0 A0A;
    public ViewOnTouchListenerC45174LUs A0B;
    public OZ4 A0C;
    public InterfaceC50550OYb A0D;
    public MOO A0E;
    public OZT A0F;
    public MQ3 A0G;
    public String A0H;
    public String A0I;
    public List A0J;
    public Map A0K;
    public Executor A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;

    public static WebResourceResponse A00(Uri uri, LVI lvi, String str) {
        int i;
        String str2;
        if (!AnonymousClass001.A1Q(uri, "properties")) {
            return null;
        }
        if (!"browser".equals(uri.getHost()) || !"/clickID".equals(uri.getPath())) {
            return A02("Bad Request", "", 400);
        }
        C48011Ms3 c48011Ms3A07 = lvi.A07(str);
        String str3 = c48011Ms3A07.A01;
        if (str3 != null) {
            i = 200;
            str2 = "OK";
        } else {
            str3 = c48011Ms3A07.A02;
            if (str3 == null) {
                str3 = "";
            }
            i = 404;
            str2 = "Not Found";
        }
        return A02(str2, str3, i);
    }

    public static WebResourceResponse A01(WebResourceRequest webResourceRequest, LVI lvi, LVK lvk, String str) {
        boolean z;
        boolean zA0W;
        String fileExtensionFromUrl;
        int size;
        String fileExtensionFromUrl2;
        MOO moo = lvi.A0E;
        List list = lvi.A0J;
        if (list != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String strA0g = AbstractC44813L6s.A0g("shouldInterceptRequestInternal", sbA0k);
            long jA06 = AbstractC44812L6r.A06(strA0g);
            OY0 oy0 = moo.A00;
            AbstractC48721NNh.A03(oy0, sbA0k);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC50582Oay) it.next()).shouldInterceptRequestInternal(lvk, webResourceRequest);
            }
            AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
        }
        if (lvi.A0N) {
            String str2 = null;
            if (str != null && str.length() != 0) {
                if (str.equals("https://connect.facebook.net/en_US/fbevents.js")) {
                    str2 = "fbevents";
                } else if (C24750yX.A0W("https://www.facebook.com/tr?", 1, str) || C24750yX.A0W("https://www.facebook.com/tr/?", 1, str)) {
                    str2 = "tr";
                } else if (str.equals("https://www.google-analytics.com/analytics.js")) {
                    str2 = "ga_js";
                } else if (C24750yX.A0W("https://www.google-analytics.com/r/collect?", 1, str) || C24750yX.A0W("https://www.google-analytics.com/r/collect/?", 1, str)) {
                    str2 = "ga_collect";
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (str2 != null) {
                N7R.A00(new OEX(lvi, lvk, str2, jCurrentTimeMillis));
            }
        }
        lvi.A00++;
        if (N01.A04) {
            Set set = NQ1.A05;
            String strA0h = "";
            if ((str == null || str.length() == 0 || (fileExtensionFromUrl2 = MimeTypeMap.getFileExtensionFromUrl(str)) == null || fileExtensionFromUrl2.length() == 0 || (strA0h = AbstractC44811L6q.A0h(fileExtensionFromUrl2)) != null) && (AbstractC44810L6p.A1a("/css", strA0h) || AbstractC44810L6p.A1a("/javascript", strA0h))) {
                NBY.A00(LLK.__redex_internal_original_name, "Download from Internet for %s", str);
            }
        }
        LLK llk = lvi.A05;
        if (llk.A1T == null) {
            return null;
        }
        String str3 = llk.A1T;
        int iHashCode = str3.hashCode();
        if (iHashCode != -1573203972) {
            if (iHashCode == 2402104 || iHashCode != 1838690780 || !str3.equals("DOMAINS_ONLY")) {
                return null;
            }
            z = true;
        } else {
            if (!str3.equals(ECE.A00(304))) {
                return null;
            }
            z = false;
        }
        C48334MzU c48334MzU = llk.A1L;
        if (z) {
            c48334MzU.A00(str);
        } else {
            C24750yX.A0G(str, 0);
            synchronized (c48334MzU.A02) {
                c48334MzU.A00(str);
                Set set2 = NQ1.A05;
                String strA0h2 = "";
                if ((str.length() == 0 || (fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str)) == null || fileExtensionFromUrl.length() == 0 || (strA0h2 = AbstractC44811L6q.A0h(fileExtensionFromUrl)) != null) && ((zA0W = C24750yX.A0W("image/", 1, strA0h2)) || AbstractC44810L6p.A1a("/css", strA0h2) || AbstractC44810L6p.A1a("/javascript", strA0h2))) {
                    Map map = c48334MzU.A00;
                    Integer num = (Integer) map.get(strA0h2);
                    C18N.A1N(strA0h2, map, (num != null ? num.intValue() : 0) + 1);
                    if (zA0W) {
                        c48334MzU.A01.add(str);
                    }
                }
            }
        }
        Set set3 = c48334MzU.A02;
        synchronized (set3) {
            size = c48334MzU.A00.size() + set3.size();
        }
        if (size < 50) {
            return null;
        }
        LLK.A0H(llk, false);
        return null;
    }

    public static WebResourceResponse A02(String str, String str2, int i) {
        if (str2 == null) {
            str2 = "";
        }
        Charset charset = StandardCharsets.UTF_8;
        WebResourceResponse webResourceResponse = new WebResourceResponse("text/plain", charset.name().toLowerCase(Locale.US), new ByteArrayInputStream(str2.getBytes(charset)));
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put("Access-Control-Allow-Origin", "*");
        builderA0O.put("Access-Control-Allow-Headers", "*");
        webResourceResponse.setResponseHeaders(ECF.A16(builderA0O, "Access-Control-Allow-Methods", "GET, OPTIONS"));
        webResourceResponse.setStatusCodeAndReasonPhrase(i, str);
        return webResourceResponse;
    }

    private String A03(Uri uri) {
        String queryParameter;
        if (uri == null) {
            return null;
        }
        String queryParameter2 = uri.getQueryParameter("fbclid");
        return (queryParameter2 != null || (queryParameter = uri.getQueryParameter("u")) == null) ? queryParameter2 : A03(C0C4.A01(A0S, queryParameter));
    }

    /* JADX WARN: Code restructure failed: missing block: B:287:0x0121, code lost:
    
        if (r11 == null) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0123, code lost:
    
        r3 = null;
        r10 = p000X.C0C4.A04(r11);
        p000X.C24750yX.A0G(r10, 0);
        r0 = r10.getHost();
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0131, code lost:
    
        if (r0 == null) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x013d, code lost:
    
        if (p000X.AbstractC44810L6p.A1a(".facebook.com", p000X.C24750yX.A04(r0)) != true) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x013f, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x014a, code lost:
    
        if ("m.me".equals(r10.getQueryParameter("handler")) != false) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x014c, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x014d, code lost:
    
        if (r13 == null) goto L300;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x014f, code lost:
    
        r1 = r13.getHost();
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0153, code lost:
    
        if (r1 == null) goto L300;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0155, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0160, code lost:
    
        if (p000X.NQ1.A09(p000X.AbstractC93754aD.A0u(java.util.Locale.ENGLISH, r1), "m.me") == true) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0162, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0163, code lost:
    
        if (r13 == null) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0165, code lost:
    
        r0 = r13.getHost();
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0169, code lost:
    
        if (r0 == null) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x016b, code lost:
    
        r2 = java.util.Locale.ENGLISH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0177, code lost:
    
        if (p000X.NQ1.A09(p000X.AbstractC93754aD.A0u(r2, r0), "messenger.com") != true) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0179, code lost:
    
        r0 = r13.getEncodedPath();
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x017d, code lost:
    
        if (r0 == null) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x017f, code lost:
    
        r1 = p000X.C24750yX.A0W("/t/", 1, p000X.AbstractC93734aB.A1B(r2, r0));
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x018a, code lost:
    
        if (r1 == true) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x018c, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x018d, code lost:
    
        if (r14 != false) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x018f, code lost:
    
        if (r10 != false) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0191, code lost:
    
        if (r0 == false) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0193, code lost:
    
        r2 = r22.A07;
        r0 = r22.A05;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0198, code lost:
    
        if (r0 == null) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x019a, code lost:
    
        r3 = r0.A0A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x019c, code lost:
    
        if (r0 == null) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x019e, code lost:
    
        r1 = r0.A0g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x01a0, code lost:
    
        r0 = r2.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x01a2, code lost:
    
        if (r0 == null) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x01a8, code lost:
    
        if (r0.BQQ(r3, r1, r5) != false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x01ab, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x01ac, code lost:
    
        p000X.C18960nH.A0J("BrowserLiteCallbacker", "Error in handleMDotMeUriRedirectSync", r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:273:0x00d0 A[Catch: all -> 0x041a, TryCatch #4 {all -> 0x041a, blocks: (B:247:0x0007, B:249:0x0017, B:251:0x001f, B:253:0x0030, B:254:0x004f, B:256:0x0055, B:259:0x0066, B:263:0x0081, B:265:0x0087, B:271:0x009a, B:273:0x00d0, B:275:0x00d8, B:341:0x01f5, B:344:0x0208, B:276:0x00dd, B:277:0x00e3, B:279:0x00e9, B:281:0x0102, B:283:0x010c, B:284:0x010f, B:286:0x011c, B:288:0x0123, B:290:0x0133, B:292:0x013f, B:296:0x014f, B:298:0x0155, B:302:0x0165, B:304:0x016b, B:306:0x0179, B:308:0x017f, B:314:0x0193, B:316:0x019a, B:318:0x019e, B:319:0x01a0, B:321:0x01a4, B:325:0x01ac, B:326:0x01b3, B:328:0x01bb, B:330:0x01c3, B:332:0x01cb, B:334:0x01dd, B:336:0x01e7, B:338:0x01ed, B:347:0x0211, B:348:0x0218, B:350:0x021e, B:355:0x022d, B:357:0x0233, B:359:0x023b, B:361:0x0245, B:363:0x024f, B:365:0x0259, B:367:0x0261, B:369:0x0269, B:371:0x0271, B:372:0x0275, B:374:0x027b, B:375:0x0283, B:377:0x0287, B:379:0x028f, B:381:0x0297, B:383:0x02a1, B:385:0x02a9, B:387:0x02af, B:389:0x02b3, B:392:0x02c1, B:394:0x02c9, B:396:0x02cf, B:397:0x02d4, B:399:0x02dc, B:401:0x02ec, B:403:0x02f2, B:405:0x02fc, B:407:0x0300, B:409:0x0308, B:411:0x030e, B:414:0x0316, B:416:0x0324, B:418:0x032a, B:420:0x0336, B:422:0x033c, B:425:0x0348, B:424:0x0341, B:427:0x0351, B:429:0x0359, B:431:0x0367, B:433:0x037f, B:434:0x0385, B:456:0x03eb, B:457:0x0402, B:459:0x0408, B:460:0x0416, B:435:0x038a, B:437:0x0396, B:439:0x03a2, B:440:0x03a5, B:442:0x03ab, B:446:0x03b7, B:448:0x03c3, B:450:0x03cb, B:453:0x03d9, B:443:0x03b0, B:454:0x03de, B:354:0x0226, B:269:0x0091), top: B:476:0x0007, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x00e9 A[Catch: all -> 0x041a, TryCatch #4 {all -> 0x041a, blocks: (B:247:0x0007, B:249:0x0017, B:251:0x001f, B:253:0x0030, B:254:0x004f, B:256:0x0055, B:259:0x0066, B:263:0x0081, B:265:0x0087, B:271:0x009a, B:273:0x00d0, B:275:0x00d8, B:341:0x01f5, B:344:0x0208, B:276:0x00dd, B:277:0x00e3, B:279:0x00e9, B:281:0x0102, B:283:0x010c, B:284:0x010f, B:286:0x011c, B:288:0x0123, B:290:0x0133, B:292:0x013f, B:296:0x014f, B:298:0x0155, B:302:0x0165, B:304:0x016b, B:306:0x0179, B:308:0x017f, B:314:0x0193, B:316:0x019a, B:318:0x019e, B:319:0x01a0, B:321:0x01a4, B:325:0x01ac, B:326:0x01b3, B:328:0x01bb, B:330:0x01c3, B:332:0x01cb, B:334:0x01dd, B:336:0x01e7, B:338:0x01ed, B:347:0x0211, B:348:0x0218, B:350:0x021e, B:355:0x022d, B:357:0x0233, B:359:0x023b, B:361:0x0245, B:363:0x024f, B:365:0x0259, B:367:0x0261, B:369:0x0269, B:371:0x0271, B:372:0x0275, B:374:0x027b, B:375:0x0283, B:377:0x0287, B:379:0x028f, B:381:0x0297, B:383:0x02a1, B:385:0x02a9, B:387:0x02af, B:389:0x02b3, B:392:0x02c1, B:394:0x02c9, B:396:0x02cf, B:397:0x02d4, B:399:0x02dc, B:401:0x02ec, B:403:0x02f2, B:405:0x02fc, B:407:0x0300, B:409:0x0308, B:411:0x030e, B:414:0x0316, B:416:0x0324, B:418:0x032a, B:420:0x0336, B:422:0x033c, B:425:0x0348, B:424:0x0341, B:427:0x0351, B:429:0x0359, B:431:0x0367, B:433:0x037f, B:434:0x0385, B:456:0x03eb, B:457:0x0402, B:459:0x0408, B:460:0x0416, B:435:0x038a, B:437:0x0396, B:439:0x03a2, B:440:0x03a5, B:442:0x03ab, B:446:0x03b7, B:448:0x03c3, B:450:0x03cb, B:453:0x03d9, B:443:0x03b0, B:454:0x03de, B:354:0x0226, B:269:0x0091), top: B:476:0x0007, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0233 A[Catch: all -> 0x041a, TryCatch #4 {all -> 0x041a, blocks: (B:247:0x0007, B:249:0x0017, B:251:0x001f, B:253:0x0030, B:254:0x004f, B:256:0x0055, B:259:0x0066, B:263:0x0081, B:265:0x0087, B:271:0x009a, B:273:0x00d0, B:275:0x00d8, B:341:0x01f5, B:344:0x0208, B:276:0x00dd, B:277:0x00e3, B:279:0x00e9, B:281:0x0102, B:283:0x010c, B:284:0x010f, B:286:0x011c, B:288:0x0123, B:290:0x0133, B:292:0x013f, B:296:0x014f, B:298:0x0155, B:302:0x0165, B:304:0x016b, B:306:0x0179, B:308:0x017f, B:314:0x0193, B:316:0x019a, B:318:0x019e, B:319:0x01a0, B:321:0x01a4, B:325:0x01ac, B:326:0x01b3, B:328:0x01bb, B:330:0x01c3, B:332:0x01cb, B:334:0x01dd, B:336:0x01e7, B:338:0x01ed, B:347:0x0211, B:348:0x0218, B:350:0x021e, B:355:0x022d, B:357:0x0233, B:359:0x023b, B:361:0x0245, B:363:0x024f, B:365:0x0259, B:367:0x0261, B:369:0x0269, B:371:0x0271, B:372:0x0275, B:374:0x027b, B:375:0x0283, B:377:0x0287, B:379:0x028f, B:381:0x0297, B:383:0x02a1, B:385:0x02a9, B:387:0x02af, B:389:0x02b3, B:392:0x02c1, B:394:0x02c9, B:396:0x02cf, B:397:0x02d4, B:399:0x02dc, B:401:0x02ec, B:403:0x02f2, B:405:0x02fc, B:407:0x0300, B:409:0x0308, B:411:0x030e, B:414:0x0316, B:416:0x0324, B:418:0x032a, B:420:0x0336, B:422:0x033c, B:425:0x0348, B:424:0x0341, B:427:0x0351, B:429:0x0359, B:431:0x0367, B:433:0x037f, B:434:0x0385, B:456:0x03eb, B:457:0x0402, B:459:0x0408, B:460:0x0416, B:435:0x038a, B:437:0x0396, B:439:0x03a2, B:440:0x03a5, B:442:0x03ab, B:446:0x03b7, B:448:0x03c3, B:450:0x03cb, B:453:0x03d9, B:443:0x03b0, B:454:0x03de, B:354:0x0226, B:269:0x0091), top: B:476:0x0007, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x027b A[Catch: all -> 0x041a, TryCatch #4 {all -> 0x041a, blocks: (B:247:0x0007, B:249:0x0017, B:251:0x001f, B:253:0x0030, B:254:0x004f, B:256:0x0055, B:259:0x0066, B:263:0x0081, B:265:0x0087, B:271:0x009a, B:273:0x00d0, B:275:0x00d8, B:341:0x01f5, B:344:0x0208, B:276:0x00dd, B:277:0x00e3, B:279:0x00e9, B:281:0x0102, B:283:0x010c, B:284:0x010f, B:286:0x011c, B:288:0x0123, B:290:0x0133, B:292:0x013f, B:296:0x014f, B:298:0x0155, B:302:0x0165, B:304:0x016b, B:306:0x0179, B:308:0x017f, B:314:0x0193, B:316:0x019a, B:318:0x019e, B:319:0x01a0, B:321:0x01a4, B:325:0x01ac, B:326:0x01b3, B:328:0x01bb, B:330:0x01c3, B:332:0x01cb, B:334:0x01dd, B:336:0x01e7, B:338:0x01ed, B:347:0x0211, B:348:0x0218, B:350:0x021e, B:355:0x022d, B:357:0x0233, B:359:0x023b, B:361:0x0245, B:363:0x024f, B:365:0x0259, B:367:0x0261, B:369:0x0269, B:371:0x0271, B:372:0x0275, B:374:0x027b, B:375:0x0283, B:377:0x0287, B:379:0x028f, B:381:0x0297, B:383:0x02a1, B:385:0x02a9, B:387:0x02af, B:389:0x02b3, B:392:0x02c1, B:394:0x02c9, B:396:0x02cf, B:397:0x02d4, B:399:0x02dc, B:401:0x02ec, B:403:0x02f2, B:405:0x02fc, B:407:0x0300, B:409:0x0308, B:411:0x030e, B:414:0x0316, B:416:0x0324, B:418:0x032a, B:420:0x0336, B:422:0x033c, B:425:0x0348, B:424:0x0341, B:427:0x0351, B:429:0x0359, B:431:0x0367, B:433:0x037f, B:434:0x0385, B:456:0x03eb, B:457:0x0402, B:459:0x0408, B:460:0x0416, B:435:0x038a, B:437:0x0396, B:439:0x03a2, B:440:0x03a5, B:442:0x03ab, B:446:0x03b7, B:448:0x03c3, B:450:0x03cb, B:453:0x03d9, B:443:0x03b0, B:454:0x03de, B:354:0x0226, B:269:0x0091), top: B:476:0x0007, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x030e A[Catch: all -> 0x041a, TryCatch #4 {all -> 0x041a, blocks: (B:247:0x0007, B:249:0x0017, B:251:0x001f, B:253:0x0030, B:254:0x004f, B:256:0x0055, B:259:0x0066, B:263:0x0081, B:265:0x0087, B:271:0x009a, B:273:0x00d0, B:275:0x00d8, B:341:0x01f5, B:344:0x0208, B:276:0x00dd, B:277:0x00e3, B:279:0x00e9, B:281:0x0102, B:283:0x010c, B:284:0x010f, B:286:0x011c, B:288:0x0123, B:290:0x0133, B:292:0x013f, B:296:0x014f, B:298:0x0155, B:302:0x0165, B:304:0x016b, B:306:0x0179, B:308:0x017f, B:314:0x0193, B:316:0x019a, B:318:0x019e, B:319:0x01a0, B:321:0x01a4, B:325:0x01ac, B:326:0x01b3, B:328:0x01bb, B:330:0x01c3, B:332:0x01cb, B:334:0x01dd, B:336:0x01e7, B:338:0x01ed, B:347:0x0211, B:348:0x0218, B:350:0x021e, B:355:0x022d, B:357:0x0233, B:359:0x023b, B:361:0x0245, B:363:0x024f, B:365:0x0259, B:367:0x0261, B:369:0x0269, B:371:0x0271, B:372:0x0275, B:374:0x027b, B:375:0x0283, B:377:0x0287, B:379:0x028f, B:381:0x0297, B:383:0x02a1, B:385:0x02a9, B:387:0x02af, B:389:0x02b3, B:392:0x02c1, B:394:0x02c9, B:396:0x02cf, B:397:0x02d4, B:399:0x02dc, B:401:0x02ec, B:403:0x02f2, B:405:0x02fc, B:407:0x0300, B:409:0x0308, B:411:0x030e, B:414:0x0316, B:416:0x0324, B:418:0x032a, B:420:0x0336, B:422:0x033c, B:425:0x0348, B:424:0x0341, B:427:0x0351, B:429:0x0359, B:431:0x0367, B:433:0x037f, B:434:0x0385, B:456:0x03eb, B:457:0x0402, B:459:0x0408, B:460:0x0416, B:435:0x038a, B:437:0x0396, B:439:0x03a2, B:440:0x03a5, B:442:0x03ab, B:446:0x03b7, B:448:0x03c3, B:450:0x03cb, B:453:0x03d9, B:443:0x03b0, B:454:0x03de, B:354:0x0226, B:269:0x0091), top: B:476:0x0007, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0316 A[Catch: all -> 0x041a, TryCatch #4 {all -> 0x041a, blocks: (B:247:0x0007, B:249:0x0017, B:251:0x001f, B:253:0x0030, B:254:0x004f, B:256:0x0055, B:259:0x0066, B:263:0x0081, B:265:0x0087, B:271:0x009a, B:273:0x00d0, B:275:0x00d8, B:341:0x01f5, B:344:0x0208, B:276:0x00dd, B:277:0x00e3, B:279:0x00e9, B:281:0x0102, B:283:0x010c, B:284:0x010f, B:286:0x011c, B:288:0x0123, B:290:0x0133, B:292:0x013f, B:296:0x014f, B:298:0x0155, B:302:0x0165, B:304:0x016b, B:306:0x0179, B:308:0x017f, B:314:0x0193, B:316:0x019a, B:318:0x019e, B:319:0x01a0, B:321:0x01a4, B:325:0x01ac, B:326:0x01b3, B:328:0x01bb, B:330:0x01c3, B:332:0x01cb, B:334:0x01dd, B:336:0x01e7, B:338:0x01ed, B:347:0x0211, B:348:0x0218, B:350:0x021e, B:355:0x022d, B:357:0x0233, B:359:0x023b, B:361:0x0245, B:363:0x024f, B:365:0x0259, B:367:0x0261, B:369:0x0269, B:371:0x0271, B:372:0x0275, B:374:0x027b, B:375:0x0283, B:377:0x0287, B:379:0x028f, B:381:0x0297, B:383:0x02a1, B:385:0x02a9, B:387:0x02af, B:389:0x02b3, B:392:0x02c1, B:394:0x02c9, B:396:0x02cf, B:397:0x02d4, B:399:0x02dc, B:401:0x02ec, B:403:0x02f2, B:405:0x02fc, B:407:0x0300, B:409:0x0308, B:411:0x030e, B:414:0x0316, B:416:0x0324, B:418:0x032a, B:420:0x0336, B:422:0x033c, B:425:0x0348, B:424:0x0341, B:427:0x0351, B:429:0x0359, B:431:0x0367, B:433:0x037f, B:434:0x0385, B:456:0x03eb, B:457:0x0402, B:459:0x0408, B:460:0x0416, B:435:0x038a, B:437:0x0396, B:439:0x03a2, B:440:0x03a5, B:442:0x03ab, B:446:0x03b7, B:448:0x03c3, B:450:0x03cb, B:453:0x03d9, B:443:0x03b0, B:454:0x03de, B:354:0x0226, B:269:0x0091), top: B:476:0x0007, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:418:0x032a A[Catch: all -> 0x041a, TryCatch #4 {all -> 0x041a, blocks: (B:247:0x0007, B:249:0x0017, B:251:0x001f, B:253:0x0030, B:254:0x004f, B:256:0x0055, B:259:0x0066, B:263:0x0081, B:265:0x0087, B:271:0x009a, B:273:0x00d0, B:275:0x00d8, B:341:0x01f5, B:344:0x0208, B:276:0x00dd, B:277:0x00e3, B:279:0x00e9, B:281:0x0102, B:283:0x010c, B:284:0x010f, B:286:0x011c, B:288:0x0123, B:290:0x0133, B:292:0x013f, B:296:0x014f, B:298:0x0155, B:302:0x0165, B:304:0x016b, B:306:0x0179, B:308:0x017f, B:314:0x0193, B:316:0x019a, B:318:0x019e, B:319:0x01a0, B:321:0x01a4, B:325:0x01ac, B:326:0x01b3, B:328:0x01bb, B:330:0x01c3, B:332:0x01cb, B:334:0x01dd, B:336:0x01e7, B:338:0x01ed, B:347:0x0211, B:348:0x0218, B:350:0x021e, B:355:0x022d, B:357:0x0233, B:359:0x023b, B:361:0x0245, B:363:0x024f, B:365:0x0259, B:367:0x0261, B:369:0x0269, B:371:0x0271, B:372:0x0275, B:374:0x027b, B:375:0x0283, B:377:0x0287, B:379:0x028f, B:381:0x0297, B:383:0x02a1, B:385:0x02a9, B:387:0x02af, B:389:0x02b3, B:392:0x02c1, B:394:0x02c9, B:396:0x02cf, B:397:0x02d4, B:399:0x02dc, B:401:0x02ec, B:403:0x02f2, B:405:0x02fc, B:407:0x0300, B:409:0x0308, B:411:0x030e, B:414:0x0316, B:416:0x0324, B:418:0x032a, B:420:0x0336, B:422:0x033c, B:425:0x0348, B:424:0x0341, B:427:0x0351, B:429:0x0359, B:431:0x0367, B:433:0x037f, B:434:0x0385, B:456:0x03eb, B:457:0x0402, B:459:0x0408, B:460:0x0416, B:435:0x038a, B:437:0x0396, B:439:0x03a2, B:440:0x03a5, B:442:0x03ab, B:446:0x03b7, B:448:0x03c3, B:450:0x03cb, B:453:0x03d9, B:443:0x03b0, B:454:0x03de, B:354:0x0226, B:269:0x0091), top: B:476:0x0007, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0351 A[Catch: all -> 0x041a, TryCatch #4 {all -> 0x041a, blocks: (B:247:0x0007, B:249:0x0017, B:251:0x001f, B:253:0x0030, B:254:0x004f, B:256:0x0055, B:259:0x0066, B:263:0x0081, B:265:0x0087, B:271:0x009a, B:273:0x00d0, B:275:0x00d8, B:341:0x01f5, B:344:0x0208, B:276:0x00dd, B:277:0x00e3, B:279:0x00e9, B:281:0x0102, B:283:0x010c, B:284:0x010f, B:286:0x011c, B:288:0x0123, B:290:0x0133, B:292:0x013f, B:296:0x014f, B:298:0x0155, B:302:0x0165, B:304:0x016b, B:306:0x0179, B:308:0x017f, B:314:0x0193, B:316:0x019a, B:318:0x019e, B:319:0x01a0, B:321:0x01a4, B:325:0x01ac, B:326:0x01b3, B:328:0x01bb, B:330:0x01c3, B:332:0x01cb, B:334:0x01dd, B:336:0x01e7, B:338:0x01ed, B:347:0x0211, B:348:0x0218, B:350:0x021e, B:355:0x022d, B:357:0x0233, B:359:0x023b, B:361:0x0245, B:363:0x024f, B:365:0x0259, B:367:0x0261, B:369:0x0269, B:371:0x0271, B:372:0x0275, B:374:0x027b, B:375:0x0283, B:377:0x0287, B:379:0x028f, B:381:0x0297, B:383:0x02a1, B:385:0x02a9, B:387:0x02af, B:389:0x02b3, B:392:0x02c1, B:394:0x02c9, B:396:0x02cf, B:397:0x02d4, B:399:0x02dc, B:401:0x02ec, B:403:0x02f2, B:405:0x02fc, B:407:0x0300, B:409:0x0308, B:411:0x030e, B:414:0x0316, B:416:0x0324, B:418:0x032a, B:420:0x0336, B:422:0x033c, B:425:0x0348, B:424:0x0341, B:427:0x0351, B:429:0x0359, B:431:0x0367, B:433:0x037f, B:434:0x0385, B:456:0x03eb, B:457:0x0402, B:459:0x0408, B:460:0x0416, B:435:0x038a, B:437:0x0396, B:439:0x03a2, B:440:0x03a5, B:442:0x03ab, B:446:0x03b7, B:448:0x03c3, B:450:0x03cb, B:453:0x03d9, B:443:0x03b0, B:454:0x03de, B:354:0x0226, B:269:0x0091), top: B:476:0x0007, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0396 A[Catch: all -> 0x041a, TryCatch #4 {all -> 0x041a, blocks: (B:247:0x0007, B:249:0x0017, B:251:0x001f, B:253:0x0030, B:254:0x004f, B:256:0x0055, B:259:0x0066, B:263:0x0081, B:265:0x0087, B:271:0x009a, B:273:0x00d0, B:275:0x00d8, B:341:0x01f5, B:344:0x0208, B:276:0x00dd, B:277:0x00e3, B:279:0x00e9, B:281:0x0102, B:283:0x010c, B:284:0x010f, B:286:0x011c, B:288:0x0123, B:290:0x0133, B:292:0x013f, B:296:0x014f, B:298:0x0155, B:302:0x0165, B:304:0x016b, B:306:0x0179, B:308:0x017f, B:314:0x0193, B:316:0x019a, B:318:0x019e, B:319:0x01a0, B:321:0x01a4, B:325:0x01ac, B:326:0x01b3, B:328:0x01bb, B:330:0x01c3, B:332:0x01cb, B:334:0x01dd, B:336:0x01e7, B:338:0x01ed, B:347:0x0211, B:348:0x0218, B:350:0x021e, B:355:0x022d, B:357:0x0233, B:359:0x023b, B:361:0x0245, B:363:0x024f, B:365:0x0259, B:367:0x0261, B:369:0x0269, B:371:0x0271, B:372:0x0275, B:374:0x027b, B:375:0x0283, B:377:0x0287, B:379:0x028f, B:381:0x0297, B:383:0x02a1, B:385:0x02a9, B:387:0x02af, B:389:0x02b3, B:392:0x02c1, B:394:0x02c9, B:396:0x02cf, B:397:0x02d4, B:399:0x02dc, B:401:0x02ec, B:403:0x02f2, B:405:0x02fc, B:407:0x0300, B:409:0x0308, B:411:0x030e, B:414:0x0316, B:416:0x0324, B:418:0x032a, B:420:0x0336, B:422:0x033c, B:425:0x0348, B:424:0x0341, B:427:0x0351, B:429:0x0359, B:431:0x0367, B:433:0x037f, B:434:0x0385, B:456:0x03eb, B:457:0x0402, B:459:0x0408, B:460:0x0416, B:435:0x038a, B:437:0x0396, B:439:0x03a2, B:440:0x03a5, B:442:0x03ab, B:446:0x03b7, B:448:0x03c3, B:450:0x03cb, B:453:0x03d9, B:443:0x03b0, B:454:0x03de, B:354:0x0226, B:269:0x0091), top: B:476:0x0007, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:454:0x03de A[Catch: all -> 0x041a, TryCatch #4 {all -> 0x041a, blocks: (B:247:0x0007, B:249:0x0017, B:251:0x001f, B:253:0x0030, B:254:0x004f, B:256:0x0055, B:259:0x0066, B:263:0x0081, B:265:0x0087, B:271:0x009a, B:273:0x00d0, B:275:0x00d8, B:341:0x01f5, B:344:0x0208, B:276:0x00dd, B:277:0x00e3, B:279:0x00e9, B:281:0x0102, B:283:0x010c, B:284:0x010f, B:286:0x011c, B:288:0x0123, B:290:0x0133, B:292:0x013f, B:296:0x014f, B:298:0x0155, B:302:0x0165, B:304:0x016b, B:306:0x0179, B:308:0x017f, B:314:0x0193, B:316:0x019a, B:318:0x019e, B:319:0x01a0, B:321:0x01a4, B:325:0x01ac, B:326:0x01b3, B:328:0x01bb, B:330:0x01c3, B:332:0x01cb, B:334:0x01dd, B:336:0x01e7, B:338:0x01ed, B:347:0x0211, B:348:0x0218, B:350:0x021e, B:355:0x022d, B:357:0x0233, B:359:0x023b, B:361:0x0245, B:363:0x024f, B:365:0x0259, B:367:0x0261, B:369:0x0269, B:371:0x0271, B:372:0x0275, B:374:0x027b, B:375:0x0283, B:377:0x0287, B:379:0x028f, B:381:0x0297, B:383:0x02a1, B:385:0x02a9, B:387:0x02af, B:389:0x02b3, B:392:0x02c1, B:394:0x02c9, B:396:0x02cf, B:397:0x02d4, B:399:0x02dc, B:401:0x02ec, B:403:0x02f2, B:405:0x02fc, B:407:0x0300, B:409:0x0308, B:411:0x030e, B:414:0x0316, B:416:0x0324, B:418:0x032a, B:420:0x0336, B:422:0x033c, B:425:0x0348, B:424:0x0341, B:427:0x0351, B:429:0x0359, B:431:0x0367, B:433:0x037f, B:434:0x0385, B:456:0x03eb, B:457:0x0402, B:459:0x0408, B:460:0x0416, B:435:0x038a, B:437:0x0396, B:439:0x03a2, B:440:0x03a5, B:442:0x03ab, B:446:0x03b7, B:448:0x03c3, B:450:0x03cb, B:453:0x03d9, B:443:0x03b0, B:454:0x03de, B:354:0x0226, B:269:0x0091), top: B:476:0x0007, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:477:0x021e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0121 A[EDGE_INSN: B:484:0x0121->B:287:0x0121 BREAK  A[LOOP:1: B:277:0x00e3->B:486:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(LVI lvi, LVK lvk, Boolean bool, Boolean bool2, String str) {
        MOO moo;
        List list;
        String strBjU;
        Uri uriA01;
        Uri uriA04;
        String strA0H;
        LLK llk;
        Iterator it;
        BrowserLiteCallback browserLiteCallback;
        LLK llk2;
        Intent intent;
        O6G o6gA00;
        Intent intent2;
        Intent intent3;
        Uri uriA042;
        String host;
        Intent intent4;
        Intent intent5;
        String stringExtra;
        String path;
        String str2 = str;
        try {
            OY0 oy0 = lvi.A0A;
            AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_start");
            if (!TextUtils.isEmpty(str2) && !str2.startsWith("about:blank")) {
                moo = lvi.A0E;
                list = lvi.A0J;
                boolean z = false;
                if (list != null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    C0CT.A01(1L, AbstractC44813L6s.A0g("shouldInterceptShouldOverrideUrlLoading", sbA0k), 816672587);
                    OY0 oy02 = moo.A00;
                    AbstractC48721NNh.A03(oy02, AbstractC44811L6q.A0o(sbA0k));
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (((InterfaceC50582Oay) it2.next()).shouldInterceptShouldOverrideUrlLoading(lvk, str2, bool, bool2)) {
                            z = true;
                            break;
                        }
                    }
                    AbstractC48721NNh.A00(oy02, AnonymousClass001.A0e("_end", AbstractC44811L6q.A0o(sbA0k)));
                    C0CT.A00(1L, 1323293114);
                    if (!z) {
                    }
                }
                BrowserLiteCallback browserLiteCallback2 = lvi.A07.A04;
                if (browserLiteCallback2 != null) {
                    try {
                        strBjU = browserLiteCallback2.BjU(str2);
                        if (strBjU != null) {
                            str2 = strBjU;
                        }
                    } catch (RemoteException e) {
                        C18960nH.A0J("BrowserLiteCallbacker", "Error in maybeOverrideUrl", e);
                    }
                    uriA01 = NQ1.A01(str2);
                    uriA04 = C0C4.A04(str2);
                    strA0H = lvk.A0H();
                    String strA00 = str2;
                    llk = lvi.A05;
                    Intent intent6 = lvi.A03;
                    boolean zA01 = LVG.A01(str2, intent6.getStringExtra("BrowserLiteIntent.EXTRA_ALLEYOOP_CAMPAIGN_GROUP_IDS"), intent6.getStringExtra("BrowserLiteIntent.EXTRA_ALLEYOOP_AD_ACCOUNT_IDS"), intent6.getStringExtra("BrowserLiteIntent.EXTRA_ALLEYOOP_PACKAGE_NAME"), intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_IAB_PLAY_STORE_ALLEYOOP_ENABLED", false));
                    if (lvk.A0I() != null) {
                        if (intent6.getBooleanExtra("BrowserLiteIntent.EXTRA_ENABLE_APP_LAUNCH_UTM_PROPAGATION", false)) {
                            strA00 = AbstractC47078Mbw.A00(new NDP(C0C4.A04(lvk.A0I())), str2, lvi.A09 != null ? "" : null, false);
                        } else {
                            lvi.A09.getClass();
                        }
                    }
                    it = AbstractC48714NMp.A00.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            break;
                        }
                        OZW ozw = (OZW) it.next();
                        Bundle bundleAJe = ozw.AJe(strA00, null, zA01);
                        bundleAJe.putBoolean("skip_twilight_url_loading", lvk.A0Z);
                        if (ozw.DG5(lvi.A02, bundleAJe)) {
                            if (bundleAJe.getStringArrayList("package_names") == LVG.A00) {
                                AbstractC44813L6s.A10(llk, strA00, zA01);
                            }
                            llk.A0J.A01.setValue(strA00);
                            if (LLK.A0N(lvk, strA00)) {
                            }
                        }
                    }
                }
                strBjU = null;
                uriA01 = NQ1.A01(str2);
                uriA04 = C0C4.A04(str2);
                strA0H = lvk.A0H();
                String strA002 = str2;
                llk = lvi.A05;
                Intent intent62 = lvi.A03;
                boolean zA012 = LVG.A01(str2, intent62.getStringExtra("BrowserLiteIntent.EXTRA_ALLEYOOP_CAMPAIGN_GROUP_IDS"), intent62.getStringExtra("BrowserLiteIntent.EXTRA_ALLEYOOP_AD_ACCOUNT_IDS"), intent62.getStringExtra("BrowserLiteIntent.EXTRA_ALLEYOOP_PACKAGE_NAME"), intent62.getBooleanExtra("BrowserLiteIntent.EXTRA_IAB_PLAY_STORE_ALLEYOOP_ENABLED", false));
                if (lvk.A0I() != null) {
                }
                it = AbstractC48714NMp.A00.iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
            }
            AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_end");
            return true;
        } finally {
            try {
                return false;
            } finally {
            }
        }
        llk2 = lvi.A05;
        intent = llk2.A08;
        if (intent != null && (intent.hasExtra("OAUTH_REDIRECT_URI") || llk2.A08.hasExtra("OAUTH_REDIRECT_SCHEME") || (llk2.A08.hasExtra("OAUTH_REDIRECT_HTTPS_HOST") && llk2.A08.hasExtra("OAUTH_REDIRECT_HTTPS_PATH")))) {
            Uri uriA043 = C0C4.A04(str2);
            intent2 = llk2.A08;
            if (intent2 == null && intent2.hasExtra("OAUTH_REDIRECT_SCHEME")) {
                stringExtra = llk2.A08.getStringExtra("OAUTH_REDIRECT_SCHEME");
                if (stringExtra != null) {
                    path = uriA043.getScheme();
                    if (!stringExtra.equals(path)) {
                    }
                    AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_end");
                    return true;
                }
            } else {
                intent3 = llk2.A08;
                if (intent3 == null && intent3.hasExtra("OAUTH_REDIRECT_HTTPS_HOST") && llk2.A08.getStringExtra("OAUTH_REDIRECT_HTTPS_HOST") != null && llk2.A08.hasExtra("OAUTH_REDIRECT_HTTPS_PATH") && llk2.A08.getStringExtra("OAUTH_REDIRECT_HTTPS_PATH") != null) {
                    String scheme = uriA043.getScheme();
                    if (scheme != null && (intent5 = llk2.A08) != null) {
                        String stringExtra2 = intent5.getStringExtra("OAUTH_REDIRECT_HTTPS_HOST");
                        stringExtra = llk2.A08.getStringExtra("OAUTH_REDIRECT_HTTPS_PATH");
                        if (stringExtra2 != null && stringExtra != null && scheme.equals("https") && AbstractC44811L6q.A1U(uriA043, stringExtra2)) {
                            path = uriA043.getPath();
                            if (!stringExtra.equals(path)) {
                                llk2.A00 = -1;
                                llk2.AGL(str2);
                            }
                            AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_end");
                            return true;
                        }
                    }
                } else if (llk2.A08.getStringExtra("OAUTH_REDIRECT_URI") != null && (host = (uriA042 = C0C4.A04(llk2.A08.getStringExtra("OAUTH_REDIRECT_URI"))).getHost()) != null && AbstractC44811L6q.A1U(uriA043, host) && uriA042.getPort() == uriA043.getPort()) {
                    intent4 = llk2.A08;
                    if (intent4 != null && intent4.getBooleanExtra("OAUTH_STRICT_URI_MATCHING", false)) {
                        if (uriA042.getPath() == null) {
                            if (!uriA042.getPath().equals(uriA043.getPath())) {
                            }
                            AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_end");
                            return true;
                        }
                        if (uriA043.getPath() == null) {
                        }
                    }
                    llk2.A00 = -1;
                    llk2.AGL(str2);
                    AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_end");
                    return true;
                }
            }
        }
        if (!NQ1.A06(uriA04) && uriA04.getQueryParameterNames().contains("force_faceweb")) {
            BrowserLiteCallback browserLiteCallback3 = lvi.A07.A04;
            if (browserLiteCallback3 != null) {
                try {
                    browserLiteCallback3.BdX(str2);
                } catch (RemoteException e2) {
                    C18960nH.A0J("BrowserLiteCallbacker", "Error in launchUrlInFaceweb", e2);
                }
            }
            AbstractC22353AkE.A1B(lvi.A05);
        } else {
            if (strBjU != null && uriA04.equals(uriA01)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - lvi.A01 > 1000) {
                    LLK llk3 = lvi.A05;
                    llk3.A05++;
                    if (TextUtils.equals(llk3.A09.getHost(), uriA04.getHost())) {
                        llk3.A04++;
                    }
                } else {
                    NBY.A01.A05("Redirect detected.", new Object[0]);
                }
                lvi.A01 = jCurrentTimeMillis;
                if (list != null) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    String strA0g = AbstractC44813L6s.A0g("shouldOverrideUrlLoading", sbA0k2);
                    long jA06 = AbstractC44812L6r.A06(strA0g);
                    OY0 oy03 = moo.A00;
                    AbstractC48721NNh.A03(oy03, sbA0k2);
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC50582Oay) it3.next()).shouldOverrideUrlLoading(lvk, str2, bool, bool2);
                    }
                    AbstractC48721NNh.A02(oy03, strA0g, sbA0k2, jA06);
                }
                return false;
            }
            if (uriA01 == null) {
                boolean booleanExtra = lvi.A03.getBooleanExtra("BrowserLiteIntent.IAB_EXTERNAL_INTERSTITIAL_ENABLED", false);
                LLK llk4 = lvi.A05;
                if (!booleanExtra) {
                    llk4.A0V(str2);
                } else if (llk4.A0V(str2)) {
                }
                if (LLK.A0N(lvk, str2)) {
                    LLK.A0D(llk4);
                } else {
                    O6F o6fA06 = lvk.A06();
                    if (o6fA06.historyEntryList.size() == 0 || (o6gA00 = o6fA06.A00(o6fA06.currentIndex)) == null || !NQ1.A04(C0C4.A04(o6gA00.A03))) {
                        llk4.Bqj(1);
                    }
                }
            } else {
                lvi.A05.A0S(uriA01, lvk, null, AnonymousClass001.A0w());
            }
        }
        AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_end");
        return true;
        if (NQ1.A08(uriA01, NQ1.A02)) {
            llk = lvi.A05;
            if (LLK.A0N(lvk, str2)) {
                Stack stack = llk.A1Q;
                if (stack.size() > 1) {
                    strA0H = ((LVK) stack.get(stack.size() - 2)).A0H();
                }
            }
            if (strA0H != null) {
                NOT not = lvi.A07;
                String string = uriA01.toString();
                BrowserLiteCallback browserLiteCallback4 = not.A04;
                if (browserLiteCallback4 != null) {
                    try {
                        if (browserLiteCallback4.BQz(string, strA0H)) {
                            if (LLK.A0N(lvk, str2)) {
                                LLK.A0D(llk);
                            }
                        }
                    } catch (RemoteException e3) {
                        C18960nH.A0J("BrowserLiteCallbacker", "Error in handleShareUriRedirectSync", e3);
                    }
                    AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_end");
                    return true;
                }
            }
        }
        browserLiteCallback = lvi.A07.A04;
        if (browserLiteCallback != null) {
            try {
                if (!browserLiteCallback.BQe(str2)) {
                }
            } catch (RemoteException e4) {
                C18960nH.A0J("BrowserLiteCallbacker", "Error in handleOpenBrowserExtensionUrl", e4);
            }
            AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_end");
            return true;
        }
        llk2 = lvi.A05;
        intent = llk2.A08;
        if (intent != null) {
            Uri uriA0432 = C0C4.A04(str2);
            intent2 = llk2.A08;
            if (intent2 == null) {
            }
            intent3 = llk2.A08;
            if (intent3 == null) {
            }
            if (llk2.A08.getStringExtra("OAUTH_REDIRECT_URI") != null) {
                intent4 = llk2.A08;
                if (intent4 != null) {
                    if (uriA042.getPath() == null) {
                    }
                }
                llk2.A00 = -1;
                llk2.AGL(str2);
                AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_end");
                return true;
            }
        }
        if (!NQ1.A06(uriA04)) {
        }
        if (strBjU != null) {
        }
        if (uriA01 == null) {
        }
        AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_end");
        return true;
        AbstractC22353AkE.A1B(lvi.A05);
        AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_end");
        return true;
        browserLiteCallback = lvi.A07.A04;
        if (browserLiteCallback != null) {
        }
        llk2 = lvi.A05;
        intent = llk2.A08;
        if (intent != null) {
        }
        if (!NQ1.A06(uriA04)) {
        }
        if (strBjU != null) {
        }
        if (uriA01 == null) {
        }
        AbstractC48721NNh.A00(oy0, "BLWVC.shouldOverrideUrlLoading_end");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x00b3  */
    @Override // p000X.AbstractC46988MZj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WebResourceResponse A06(WebResourceRequest webResourceRequest, LVK lvk) {
        Uri uriA0C;
        boolean z;
        OZT ozt = this.A0F;
        if (ozt != null) {
            String method = webResourceRequest.getMethod();
            Uri url = webResourceRequest.getUrl();
            String host = url.getHost();
            String path = url.getPath();
            boolean z2 = false;
            if (host != null && path != null && C24750yX.areEqual(method, "GET") && ((host.equalsIgnoreCase("facebook.com") || AbstractC44810L6p.A1a(".facebook.com", C24750yX.A04(host))) && (path.equals("/tr") || path.equals("/tr/")))) {
                z2 = true;
            }
            if (z2) {
                String strA03 = C24750yX.A03(webResourceRequest.getUrl());
                if (!AbstractC18130li.A0V(strA03, "?fbc=", false) && !AbstractC18130li.A0V(strA03, "&fbc=", false)) {
                    try {
                        new HttpGet(strA03);
                        z = true;
                    } catch (Throwable th) {
                        C18960nH.A0H("IPixelRequestBuffer", "Url invalid to buffer", th);
                    }
                    if (z) {
                        return ozt.BQn(webResourceRequest, this.A0G, this);
                    }
                }
                ozt.BjC(strA03);
                z = false;
                if (z) {
                }
            } else {
                z = false;
                if (z) {
                }
            }
        }
        Uri url2 = webResourceRequest.getUrl();
        boolean zA1Z = AbstractC44811L6q.A1Z("BrowserLiteIntent.EXTRA_ENABLE_GET_DOMAIN_FROM_REFERER_HEADER", this.A03);
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        String strA0c = AnonymousClass001.A0c("Origin", requestHeaders);
        if (zA1Z && strA0c == null) {
            strA0c = AbstractC93744aC.A0t("Referer", requestHeaders);
        }
        String host2 = null;
        if (strA0c != null && (uriA0C = AbstractC44812L6r.A0C(strA0c)) != null) {
            host2 = uriA0C.getHost();
        }
        WebResourceResponse webResourceResponseA00 = A00(url2, this, host2);
        return webResourceResponseA00 == null ? A01(webResourceRequest, this, lvk, url2.toString()) : webResourceResponseA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x00b9  */
    @Override // p000X.AbstractC46988MZj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C48011Ms3 A07(String str) {
        String stringExtra;
        String[] stringArrayExtra;
        int length;
        Intent intent = this.A03;
        if (!intent.getBooleanExtra("BrowserLiteIntent.EXTRA_ENABLE_BROWSER_PROPERTY_CLICK_ID", false)) {
            return new C48011Ms3(null, null, "Handling is disabled");
        }
        if (intent.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_EPD_OPT_OUT", false)) {
            return new C48011Ms3(null, null, "User is EPD opt-out");
        }
        Map map = this.A0K;
        MQ5 mq5 = (MQ5) map.get(str);
        if (mq5 != null) {
            String str2 = mq5.A01;
            if (!TextUtils.isEmpty(str2)) {
                return new C48011Ms3(mq5.A00, str2, null);
            }
        }
        if (this.A0R) {
            stringExtra = null;
        } else {
            if (intent.getBooleanExtra("BrowserLiteIntent.EXTRA_GET_CLICKID_FROM_IAB_ADS_CONTEXT", false)) {
                int i = Build.VERSION.SDK_INT;
                Intent intent2 = this.A03;
                IabCommonTrait iabCommonTrait = (IabCommonTrait) (i >= 33 ? intent2.getParcelableExtra("EXTRA_IAB_CONTEXT", IabCommonTrait.class) : intent2.getParcelableExtra("EXTRA_IAB_CONTEXT"));
                if (iabCommonTrait != null) {
                    List listAem = iabCommonTrait.Aem();
                    stringExtra = !listAem.isEmpty() ? C18N.A0w(listAem, 0) : null;
                }
            } else {
                stringExtra = intent.getStringExtra("BrowserLiteIntent.EXTRA_IAB_CLICKID");
            }
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = A03(intent.getData());
            }
            this.A0R = true;
        }
        if (TextUtils.isEmpty(stringExtra) && (stringArrayExtra = intent.getStringArrayExtra("BrowserLiteIntent.EXTRA_CLICK_IDS")) != null && (length = stringArrayExtra.length) > 0) {
            stringExtra = stringArrayExtra[new Random().nextInt(length)];
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return new C48011Ms3(null, null, AbstractC10760Rg.A0V("Cannot fetch from pool, state: ", intent.getIntExtra("BrowserLiteIntent.EXTRA_CLICK_ID_POOL_FETCH_STATE", -1)));
        }
        Long lValueOf = Long.valueOf(AnonymousClass001.A06());
        MQ5 mq52 = new MQ5();
        mq52.A01 = stringExtra;
        mq52.A00 = lValueOf;
        map.put(str, mq52);
        return new C48011Ms3(lValueOf, stringExtra, null);
    }

    @Override // p000X.AbstractC46988MZj
    public void A08(LVK lvk, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        ViewStub viewStub;
        LVK lvkBKL;
        int errorCode = webResourceError.getErrorCode();
        String string = webResourceError.getDescription().toString();
        String strA0V = AbstractC44811L6q.A0V(webResourceRequest);
        boolean zIsForMainFrame = webResourceRequest.isForMainFrame();
        NBY.A01.A05("onReceivedError %d, %s, %s", Integer.valueOf(errorCode), string, strA0V);
        AbstractC48721NNh.A00(this.A0A, "BLWVC.onReceivedError");
        if (-10 == errorCode && !TextUtils.isEmpty(strA0V) && strA0V.equals(((LLK) this.A0D).A0l) && !NQ1.A04(C0C4.A02(A0S, strA0V)) && this.A05.A0V(strA0V)) {
            M1G m1g = ((LVJ) lvk).A02;
            if (m1g == null) {
                AbstractC44810L6p.A14();
                throw C0RU.createAndThrow();
            }
            m1g.stopLoading();
            OD6 od6 = new OD6(this, lvk, strA0V);
            if (AbstractC165637oT.A1V()) {
                od6.run();
            } else {
                N7R.A00.postDelayed(od6, 1000L);
            }
        }
        if (strA0V.equals(((LLK) this.A0D).A0l) && ((lvkBKL = this.A05.BKL()) == null || !lvkBKL.A0S())) {
            LLK llk = this.A05;
            if (llk.A01 == 0) {
                llk.A01 = errorCode;
                C48408N3o c48408N3o = llk.A0f;
                if (c48408N3o.A0g) {
                    c48408N3o.A02 = errorCode;
                }
            }
        }
        if (zIsForMainFrame) {
            this.A0O = true;
            LLK llk2 = this.A05;
            if (llk2.A08 != null) {
                BrowserLiteErrorScreen browserLiteErrorScreen = null;
                BrowserLiteErrorScreen browserLiteErrorScreen2 = llk2.A0b;
                if (browserLiteErrorScreen2 != null) {
                    browserLiteErrorScreen = browserLiteErrorScreen2;
                    llk2.A0b = browserLiteErrorScreen;
                    if (browserLiteErrorScreen != null && llk2.A0H == null) {
                        MTL mtl = new MTL();
                        mtl.A01 = 0;
                        mtl.A00 = 0;
                        mtl.A02 = new Handler();
                        mtl.A03 = new OAG(mtl, lvk);
                        llk2.A0H = mtl;
                    }
                } else {
                    View view = llk2.mView;
                    if (view != null && (viewStub = (ViewStub) view.findViewById(R.id._name_removed__res_0x7f0b0303)) != null) {
                        browserLiteErrorScreen2 = (BrowserLiteErrorScreen) AbstractC44811L6q.A04(viewStub, C01932._name_removed__res_0x7f1e00d0);
                        browserLiteErrorScreen = browserLiteErrorScreen2;
                    }
                    llk2.A0b = browserLiteErrorScreen;
                    if (browserLiteErrorScreen != null) {
                        MTL mtl2 = new MTL();
                        mtl2.A01 = 0;
                        mtl2.A00 = 0;
                        mtl2.A02 = new Handler();
                        mtl2.A03 = new OAG(mtl2, lvk);
                        llk2.A0H = mtl2;
                    }
                }
            }
        }
        Iterator it = this.A0J.iterator();
        while (it.hasNext()) {
            it.next();
        }
        super.A08(lvk, webResourceRequest, webResourceError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0228  */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.InputStreamReader, java.io.Reader] */
    @Override // p000X.AbstractC46988MZj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(LVK lvk, String str) throws Resources.NotFoundException {
        ?? A0f;
        int length;
        String str2;
        String strA0f;
        ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs;
        AbstractC48721NNh.A00(this.A0A, "BLWVC.onPageStarted");
        C48710NLy c48710NLy = NBY.A01;
        c48710NLy.A05("onPageStarted %s", str);
        this.A0O = false;
        this.A0I = str;
        if (this.A01 == -1) {
            this.A01 = System.currentTimeMillis();
        }
        if (!"file:///android_asset/".equals(str)) {
            NOT not = this.A07;
            NOT.A01(new LU9(this.A03.getBundleExtra("BrowserLiteIntent.EXTRA_TRACKING"), not, lvk.A0H(), str), not);
        }
        MOO moo = this.A0E;
        List list = this.A0J;
        if (list != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String strA0g = AbstractC44813L6s.A0g("onPageStart", sbA0k);
            long jA06 = AbstractC44812L6r.A06(strA0g);
            OY0 oy0 = moo.A00;
            AbstractC48721NNh.A03(oy0, sbA0k);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC50582Oay) it.next()).onPageStart(str);
            }
            AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
        }
        AbstractC139386fo.A00.set(EnumC139396fp.A05);
        lvk.A0T = false;
        lvk.A0R = false;
        lvk.A0U = true;
        C48157Mur c48157Mur = lvk.A0D;
        if (c48157Mur != null) {
            LLK llk = c48157Mur.A05;
            AbstractC44812L6r.A1O(llk);
            if (NQ1.A05(Uri.parse(str)) && str.contains("/dialog/oauth")) {
                C48408N3o c48408N3o = llk.A0f;
                if (c48408N3o.A0g) {
                    c48408N3o.A0T = true;
                }
            }
            if (llk.A0u && !llk.A13) {
                String strA01 = lvk.A0O;
                if (strA01 == null) {
                    strA01 = LVK.A01(lvk);
                }
                lvk.A0O = strA01;
                if (!str.equals(strA01)) {
                    llk.A13 = true;
                    lvk.A0c = true;
                    C48408N3o c48408N3o2 = llk.A0f;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (c48408N3o2.A0g) {
                        c48408N3o2.A0J = jCurrentTimeMillis;
                    }
                    AbstractC44810L6p.A1C(llk, c48408N3o2.A01());
                }
            }
            C48706NLt c48706NLt = llk.A0O;
            if (c48706NLt.A04()) {
                LVK lvk2 = c48157Mur.A04;
                C03R c03rA01 = NHA.A01(c48706NLt);
                if (AnonymousClass001.A1U(c03rA01.first)) {
                    C48710NLy.A01(c48710NLy, AbstractC10760Rg.A0k("For url ", (String) c03rA01.second, ", setting local storage"));
                    lvk2.A0D("window.localStorage.setItem('session-aa-os-name', 'Android');", C48840Nbr.A00);
                    lvk2.A0D(AbstractC10760Rg.A0i("window.localStorage.setItem('session-aa-os-version', '", "');", Build.VERSION.SDK_INT), C48841Nbs.A00);
                }
            }
            NG3 ng3 = llk.A0N;
            if (ng3.A02()) {
                LVK lvk3 = c48157Mur.A04;
                Pair pairA01 = NH9.A01(ng3);
                if (AnonymousClass001.A1U(pairA01.first)) {
                    c48710NLy.A05("For url %s, setting local storage", pairA01.second);
                    lvk3.A0D("window.localStorage.setItem('session-aa-os-name', 'Android');", C48838Nbp.A00);
                    lvk3.A0D(AbstractC10760Rg.A0i("window.localStorage.setItem('session-aa-os-version', '", "');", Build.VERSION.SDK_INT), C48839Nbq.A00);
                }
            }
            C45180LUy c45180LUy = llk.A0K;
            if (c45180LUy != null && (viewOnTouchListenerC45174LUs = c45180LUy.A07) != null) {
                AbstractC93744aC.A17(viewOnTouchListenerC45174LUs.A00);
                MZ0 mz0 = viewOnTouchListenerC45174LUs.A02;
                if (!mz0.A03 && !mz0.A04) {
                    mz0.A00(viewOnTouchListenerC45174LUs);
                }
            }
        }
        MVK mvkA00 = LVK.A00(lvk);
        if (mvkA00.A03) {
            mvkA00.A05 = false;
        }
        MVK mvkA002 = LVK.A00(lvk);
        if (mvkA002.A04) {
            MWN mwn = mvkA002.A01.A0B;
            Integer num = C0RG.A00;
            Context context = mvkA002.A00;
            C24750yX.A0G(context, 1);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C24750yX.A0G(num, 0);
            if (!AbstractC165637oT.A1V()) {
                throw AnonymousClass001.A0P("IABJSExecutor.oneshot() must be called on the main thread.");
            }
            LVK lvk4 = mwn.A00.A00;
            C49130NhD c49130NhD = new C49130NhD(null);
            WeakReference weakReference = AbstractC49050Nfg.A00;
            if (weakReference == null) {
                A0f = AbstractC44813L6s.A0V(context.getResources(), R.raw.iabjs_web_vital_reporter);
                try {
                    strA0f = AbstractC44811L6q.A0f(A0f);
                    if (strA0f.length() < 2048) {
                        AbstractC49050Nfg.A00 = AbstractC93734aB.A1C(strA0f);
                    }
                    LVK.A02(c49130NhD, lvk4, strA0f);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(A0f, th);
                        throw th2;
                    }
                }
            } else {
                strA0f = AbstractC44810L6p.A0s(weakReference);
                if (strA0f == null) {
                    AbstractC49050Nfg.A00 = null;
                    A0f = AbstractC44813L6s.A0V(context.getResources(), R.raw.iabjs_web_vital_reporter);
                    strA0f = AbstractC44811L6q.A0f(A0f);
                    if (strA0f.length() < 2048) {
                    }
                }
                LVK.A02(c49130NhD, lvk4, strA0f);
            }
        }
        if (lvk.A0c) {
            return;
        }
        MVK mvkA003 = LVK.A00(lvk);
        if (mvkA003.A04 && mvkA003.A06) {
            MWN mwn2 = mvkA003.A01.A0B;
            Integer num2 = C0RG.A00;
            Context context2 = mvkA003.A00;
            C24750yX.A0G(context2, 1);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C24750yX.A0G(num2, 0);
            if (!AbstractC165637oT.A1V()) {
                throw AnonymousClass001.A0P("IABJSExecutor.oneshot() must be called on the main thread.");
            }
            LVK lvk5 = mwn2.A00.A00;
            C49130NhD c49130NhD2 = new C49130NhD(null);
            WeakReference weakReference2 = AbstractC49048Nfe.A00;
            if (weakReference2 != null) {
                String strA0s = AbstractC44810L6p.A0s(weakReference2);
                str2 = strA0s;
                if (strA0s == null) {
                    AbstractC49048Nfe.A00 = null;
                    A0f = AbstractC44811L6q.A0f(AbstractC44813L6s.A0V(context2.getResources(), R.raw.iabjs_max_longtask_reporter));
                    length = A0f.length();
                    str2 = A0f;
                    if (length < 2048) {
                        AbstractC49048Nfe.A00 = AbstractC93734aB.A1C(A0f);
                        str2 = A0f;
                    }
                }
            } else {
                A0f = AbstractC44811L6q.A0f(AbstractC44813L6s.A0V(context2.getResources(), R.raw.iabjs_max_longtask_reporter));
                length = A0f.length();
                str2 = A0f;
                if (length < 2048) {
                }
            }
            LVK.A02(c49130NhD2, lvk5, str2);
        }
    }

    public void A0A(LVK lvk) {
        AbstractC45006LJm abstractC45006LJm;
        String strA0H = lvk.A0H();
        if (strA0H == null) {
            strA0H = "about:blank";
        }
        LLK llk = this.A05;
        if (llk.BKL() == lvk) {
            llk.A0l = strA0H;
            if (!TextUtils.isEmpty(strA0H) && !strA0H.equals("about:blank")) {
                llk.A0n = strA0H;
            }
            C45180LUy c45180LUy = this.A06;
            if (c45180LUy != null) {
                c45180LUy.onUrlMayChange(strA0H);
            }
            MTN mtn = this.A08;
            if (mtn != null) {
                LVK lvkBKL = mtn.A02.BKL();
                if ((lvkBKL == null || !lvkBKL.A0a) && (abstractC45006LJm = mtn.A01) != null) {
                    abstractC45006LJm.A00(strA0H);
                }
            } else {
                OZ4 oz4 = this.A0C;
                if (oz4 != null && !this.A0O) {
                    oz4.Ccp(strA0H);
                }
            }
            MOO moo = this.A0E;
            List list = this.A0J;
            if (list != null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                String strA0g = AbstractC44813L6s.A0g("onUrlMayChange", sbA0k);
                long jA06 = AbstractC44812L6r.A06(strA0g);
                OY0 oy0 = moo.A00;
                AbstractC48721NNh.A03(oy0, sbA0k);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC50582Oay) it.next()).onUrlMayChange(strA0H);
                }
                AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
            }
            ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs = this.A0B;
            if (viewOnTouchListenerC45174LUs != null) {
                viewOnTouchListenerC45174LUs.onUrlMayChange(strA0H);
            }
            NOT not = this.A07;
            if (not != null) {
                Bundle bundleA0G = C18N.A0G();
                BrowserLiteCallback browserLiteCallback = not.A04;
                if (browserLiteCallback != null) {
                    try {
                        browserLiteCallback.Cco(strA0H, bundleA0G);
                    } catch (RemoteException e) {
                        C18960nH.A0J("BrowserLiteCallbacker", "Error in onUrlChange", e);
                    }
                }
            }
        }
    }
}
