package p000X;

import android.os.SystemClock;
import android.text.Html;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.IDN;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.regex.Matcher;

/* renamed from: X.OFh */
/* loaded from: classes9.dex */
public final class RunnableC50173OFh implements Runnable {
    public static final String __redex_internal_original_name = "WebPageLoader$loadPage$runnable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ NQD A01;
    public final /* synthetic */ QuickPerformanceLogger A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Locale A05;

    public RunnableC50173OFh(NQD nqd, QuickPerformanceLogger quickPerformanceLogger, String str, String str2, Locale locale, int i) {
        this.A01 = nqd;
        this.A05 = locale;
        this.A04 = str;
        this.A02 = quickPerformanceLogger;
        this.A00 = i;
        this.A03 = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:369:0x013a A[Catch: URISyntaxException -> 0x044c, IOException -> 0x0454, IllegalArgumentException -> 0x045c, TryCatch #17 {IOException -> 0x0454, IllegalArgumentException -> 0x045c, URISyntaxException -> 0x044c, blocks: (B:310:0x0000, B:312:0x0012, B:314:0x001a, B:316:0x0028, B:317:0x0031, B:321:0x0041, B:324:0x004e, B:323:0x0047, B:325:0x0055, B:327:0x005b, B:328:0x005f, B:330:0x0083, B:331:0x0091, B:333:0x009b, B:334:0x00a4, B:342:0x00ca, B:346:0x00d1, B:348:0x00df, B:349:0x00ef, B:353:0x00f7, B:355:0x00ff, B:357:0x0105, B:359:0x0111, B:361:0x011d, B:362:0x0121, B:364:0x0127, B:366:0x012d, B:367:0x0133, B:369:0x013a, B:370:0x013d, B:372:0x0142, B:374:0x0148, B:375:0x014e, B:377:0x0162, B:378:0x0179, B:466:0x02de, B:440:0x0293, B:442:0x029a, B:444:0x02a0, B:445:0x02aa, B:447:0x02ae, B:449:0x02b4, B:450:0x02be, B:452:0x02c3, B:464:0x02da, B:465:0x02dd, B:336:0x00ad, B:338:0x00be, B:340:0x00c7, B:467:0x02e1, B:470:0x02e9, B:472:0x02f1, B:473:0x02fb, B:474:0x0302, B:476:0x0308, B:478:0x0311, B:479:0x0318, B:480:0x031a, B:482:0x031f, B:485:0x0326, B:486:0x032b, B:488:0x0331, B:490:0x0337, B:493:0x0348, B:495:0x0357, B:497:0x036a, B:498:0x038f, B:500:0x0396, B:510:0x03ce, B:512:0x03f0, B:518:0x0415, B:514:0x03f4, B:516:0x03fc, B:517:0x0405, B:519:0x0419, B:521:0x0426, B:532:0x043e, B:533:0x0441, B:494:0x034f, B:535:0x0443, B:382:0x0181, B:384:0x0189, B:386:0x0195, B:388:0x019b, B:393:0x01a7, B:403:0x01cc, B:404:0x01d4, B:406:0x01de, B:408:0x01e7, B:410:0x01ef, B:412:0x01f8, B:413:0x01fc, B:425:0x0247, B:426:0x024a, B:428:0x0250, B:429:0x0252, B:433:0x0261, B:434:0x026d, B:437:0x027c, B:439:0x0282, B:431:0x0259, B:461:0x02d5, B:462:0x02d8, B:414:0x020c, B:401:0x01c3, B:415:0x0211, B:424:0x0244, B:456:0x02ce, B:457:0x02d1, B:416:0x0216, B:417:0x021b, B:419:0x0222, B:421:0x0228, B:423:0x023d, B:454:0x02cc, B:459:0x02d3), top: B:581:0x0000, inners: #3, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x02de A[Catch: URISyntaxException -> 0x044c, IOException -> 0x0454, IllegalArgumentException -> 0x045c, DONT_GENERATE, PHI: r10
      0x02de: PHI (r10v5 java.net.HttpURLConnection) = (r10v1 java.net.HttpURLConnection), (r10v7 java.net.HttpURLConnection) binds: [B:345:0x00cf, B:379:0x017b] A[DONT_GENERATE, DONT_INLINE], TryCatch #17 {IOException -> 0x0454, IllegalArgumentException -> 0x045c, URISyntaxException -> 0x044c, blocks: (B:310:0x0000, B:312:0x0012, B:314:0x001a, B:316:0x0028, B:317:0x0031, B:321:0x0041, B:324:0x004e, B:323:0x0047, B:325:0x0055, B:327:0x005b, B:328:0x005f, B:330:0x0083, B:331:0x0091, B:333:0x009b, B:334:0x00a4, B:342:0x00ca, B:346:0x00d1, B:348:0x00df, B:349:0x00ef, B:353:0x00f7, B:355:0x00ff, B:357:0x0105, B:359:0x0111, B:361:0x011d, B:362:0x0121, B:364:0x0127, B:366:0x012d, B:367:0x0133, B:369:0x013a, B:370:0x013d, B:372:0x0142, B:374:0x0148, B:375:0x014e, B:377:0x0162, B:378:0x0179, B:466:0x02de, B:440:0x0293, B:442:0x029a, B:444:0x02a0, B:445:0x02aa, B:447:0x02ae, B:449:0x02b4, B:450:0x02be, B:452:0x02c3, B:464:0x02da, B:465:0x02dd, B:336:0x00ad, B:338:0x00be, B:340:0x00c7, B:467:0x02e1, B:470:0x02e9, B:472:0x02f1, B:473:0x02fb, B:474:0x0302, B:476:0x0308, B:478:0x0311, B:479:0x0318, B:480:0x031a, B:482:0x031f, B:485:0x0326, B:486:0x032b, B:488:0x0331, B:490:0x0337, B:493:0x0348, B:495:0x0357, B:497:0x036a, B:498:0x038f, B:500:0x0396, B:510:0x03ce, B:512:0x03f0, B:518:0x0415, B:514:0x03f4, B:516:0x03fc, B:517:0x0405, B:519:0x0419, B:521:0x0426, B:532:0x043e, B:533:0x0441, B:494:0x034f, B:535:0x0443, B:382:0x0181, B:384:0x0189, B:386:0x0195, B:388:0x019b, B:393:0x01a7, B:403:0x01cc, B:404:0x01d4, B:406:0x01de, B:408:0x01e7, B:410:0x01ef, B:412:0x01f8, B:413:0x01fc, B:425:0x0247, B:426:0x024a, B:428:0x0250, B:429:0x0252, B:433:0x0261, B:434:0x026d, B:437:0x027c, B:439:0x0282, B:431:0x0259, B:461:0x02d5, B:462:0x02d8, B:414:0x020c, B:401:0x01c3, B:415:0x0211, B:424:0x0244, B:456:0x02ce, B:457:0x02d1, B:416:0x0216, B:417:0x021b, B:419:0x0222, B:421:0x0228, B:423:0x023d, B:454:0x02cc, B:459:0x02d3), top: B:581:0x0000, inners: #3, #11, #12, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:545:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0181 A[EXC_TOP_SPLITTER, PHI: r10
      0x0181: PHI (r10v4 java.net.HttpURLConnection) = (r10v1 java.net.HttpURLConnection), (r10v7 java.net.HttpURLConnection) binds: [B:343:0x00cc, B:380:0x017d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:615:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws URISyntaxException, IOException {
        String str;
        String str2;
        NQD nqd;
        AbstractCollection abstractCollection;
        NQD nqd2;
        QuickPerformanceLogger quickPerformanceLogger;
        String host;
        URL url;
        HttpURLConnection httpURLConnectionA04;
        C0FV c0fvA00;
        ByteArrayOutputStream byteArrayOutputStream;
        int iMin;
        int iMin2;
        int length;
        int responseCode;
        String strA0t;
        C46972MYr c46972MYr;
        int i;
        String strA0j;
        byte[] byteArray;
        String headerField;
        List listA0t;
        String[] strArrA1b;
        try {
            nqd2 = this.A01;
            Locale locale = this.A05;
            C52J c52j = C52M.A01;
            String language = locale.getLanguage();
            if (language == null || !C18O.A1V(language, AbstractC47489Miy.A00)) {
                language = "zz";
            }
            String str3 = nqd2.A0P;
            SystemClock.uptimeMillis();
            quickPerformanceLogger = nqd2.A0O;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerPoint(637347993, nqd2.A0N.A00, "prepare_url_start");
            }
            URL url2 = new URL(str3);
            host = url2.getHost();
            if (host != null) {
                try {
                    host = IDN.toASCII(host);
                } catch (Exception e) {
                    C18960nH.A0H("WebPageInfo", "WebPageInfo/IDNtoASCII fails.", e);
                }
                C24750yX.A0F(host);
                host = C24750yX.A04(host);
            }
            String protocol = url2.getProtocol();
            if (protocol != null) {
                protocol = C24750yX.A04(protocol);
            }
            URI uri = url2.toURI();
            url = new URI(protocol, uri.getUserInfo(), host, uri.getPort(), uri.getPath(), uri.getQuery(), url2.getRef()).toURL();
            if (quickPerformanceLogger != null) {
                int i2 = nqd2.A0N.A00;
                quickPerformanceLogger.markerPoint(637347993, i2, "prepare_url_end");
                quickPerformanceLogger.markerPoint(637347993, i2, "create_http_connection_and_get_data_start");
            }
            httpURLConnectionA04 = NQD.A04(language, url);
        } catch (IOException e2) {
            e = e2;
            C52J c52j2 = C52M.A01;
            str = "WebPageInfo";
            str2 = "IO exception when loading page";
            C18960nH.A0Q(str, e, str2);
            String str4 = this.A04;
            nqd = this.A01;
            QuickPerformanceLogger quickPerformanceLogger2 = this.A02;
            int i3 = this.A00;
            String str5 = this.A03;
            abstractCollection = (AbstractCollection) C52M.A02.remove(str4);
            if (abstractCollection != null) {
            }
            if (nqd.A0C()) {
            }
        } catch (IllegalArgumentException e3) {
            e = e3;
            C52J c52j3 = C52M.A01;
            str = "WebPageInfo";
            str2 = "IllegalArgumentException when loading page";
            C18960nH.A0Q(str, e, str2);
            String str42 = this.A04;
            nqd = this.A01;
            QuickPerformanceLogger quickPerformanceLogger22 = this.A02;
            int i32 = this.A00;
            String str52 = this.A03;
            abstractCollection = (AbstractCollection) C52M.A02.remove(str42);
            if (abstractCollection != null) {
            }
            if (nqd.A0C()) {
            }
        } catch (URISyntaxException e4) {
            e = e4;
            C52J c52j4 = C52M.A01;
            str = "WebPageInfo";
            str2 = "URISyntaxException when loading page";
            C18960nH.A0Q(str, e, str2);
            String str422 = this.A04;
            nqd = this.A01;
            QuickPerformanceLogger quickPerformanceLogger222 = this.A02;
            int i322 = this.A00;
            String str522 = this.A03;
            abstractCollection = (AbstractCollection) C52M.A02.remove(str422);
            if (abstractCollection != null) {
            }
            if (nqd.A0C()) {
            }
        }
        if (httpURLConnectionA04 != null) {
            httpURLConnectionA04.setInstanceFollowRedirects(true);
            try {
                C0F9.A02(httpURLConnectionA04, -1780768136);
                responseCode = httpURLConnectionA04.getResponseCode();
            } catch (ProtocolException e5) {
                String strA04 = C24750yX.A04(e5.toString());
                if (!AbstractC18130li.A0V(strA04, "too many redirects", false) && !AbstractC18130li.A0V(strA04, "too many follow-up requests", false)) {
                    throw e5;
                }
                responseCode = 303;
            }
            int i4 = responseCode / 100;
            if (i4 == 2) {
                try {
                    String headerField2 = httpURLConnectionA04.getHeaderField("Content-Type");
                    if (headerField2 != null) {
                        Matcher matcher = NQD.A0Q.matcher(headerField2);
                        if (matcher.find()) {
                            String strGroup = matcher.group(1);
                            if (strGroup == null) {
                                throw AnonymousClass001.A0O();
                            }
                            int iA03 = AbstractC44810L6p.A03(strGroup, 1);
                            int i5 = 0;
                            boolean z = false;
                            while (i5 <= iA03) {
                                int i6 = iA03;
                                if (!z) {
                                    i6 = i5;
                                }
                                boolean zA1Z = ECH.A1Z(C24750yX.A00(strGroup.charAt(i6), 32));
                                if (z) {
                                    if (!zA1Z) {
                                        break;
                                    } else {
                                        iA03--;
                                    }
                                } else if (zA1Z) {
                                    i5++;
                                } else {
                                    z = true;
                                }
                            }
                            strA0t = AbstractC93754aD.A0t(AbstractC93754aD.A0o(iA03, i5, strGroup));
                        } else {
                            strA0t = "";
                        }
                        String contentType = httpURLConnectionA04.getContentType();
                        int contentLength = httpURLConnectionA04.getContentLength();
                        if (host == null || !(C24750yX.A0W("youtu", 1, host) || C24750yX.A0W("m.youtu", 1, host) || C24750yX.A0W("www.youtu", 1, host))) {
                            c46972MYr = nqd2.A0N;
                            i = c46972MYr.A01;
                        } else {
                            c46972MYr = nqd2.A0N;
                            i = 128;
                        }
                        int iMax = Math.max(i, c46972MYr.A01) * 1024;
                        c0fvA00 = C0F9.A00(httpURLConnectionA04, 1327568618);
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                int i7 = 0;
                                do {
                                    int i8 = c0fvA00.read(bArr, 0, 1024);
                                    if (i8 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i8);
                                    i7 += i8;
                                    if (i7 > iMax) {
                                        break;
                                    }
                                    byteArray = byteArrayOutputStream.toByteArray();
                                    C24750yX.A0C(byteArray);
                                } while (!AbstractC44811L6q.A1Y(AbstractC44813L6s.A0j(byteArray, AbstractC47564MkU.A00), NQD.A0R));
                                byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                                C24750yX.A0C(byteArray2);
                                byteArrayOutputStream.close();
                                c0fvA00.close();
                                try {
                                    strA0j = AbstractC44813L6s.A0j(byteArray2, strA0t.length() == 0 ? AbstractC47564MkU.A00 : strA0t);
                                } catch (UnsupportedEncodingException unused) {
                                    strA0j = AbstractC44813L6s.A0j(byteArray2, AbstractC47564MkU.A00);
                                }
                                if (quickPerformanceLogger != null) {
                                    int i9 = c46972MYr.A00;
                                    quickPerformanceLogger.markerPoint(637347993, i9, "create_http_connection_and_get_data_end");
                                    quickPerformanceLogger.markerPoint(637347993, i9, "parser_html_start");
                                }
                                String strA02 = NQD.A02(nqd2, strA0j, strA0t, contentType, url, contentLength);
                                if (strA0t.length() == 0 && strA02 != null && strA02.length() != 0) {
                                    try {
                                        String strA0j2 = AbstractC44813L6s.A0j(byteArray2, strA02);
                                        NQD.A06(nqd2);
                                        NQD.A02(nqd2, strA0j2, strA02, contentType, url, contentLength);
                                    } catch (UnsupportedEncodingException unused2) {
                                    }
                                }
                                NQD.A08(httpURLConnectionA04);
                                String str6 = nqd2.A0H;
                                if (str6 != null && str6.length() != 0) {
                                    nqd2.A0H = Html.fromHtml(str6).toString();
                                }
                                String str7 = nqd2.A0G;
                                if (str7 != null && str7.length() != 0) {
                                    nqd2.A0G = Html.fromHtml(str7).toString();
                                }
                                SystemClock.uptimeMillis();
                                if (quickPerformanceLogger != null) {
                                    quickPerformanceLogger.markerPoint(637347993, c46972MYr.A00, "parser_html_end");
                                }
                            } finally {
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } finally {
                    NQD.A08(httpURLConnectionA04);
                }
            } else if (i4 == 3) {
                NQD.A08(httpURLConnectionA04);
                HttpURLConnection httpURLConnectionA042 = NQD.A04(null, url);
                httpURLConnectionA04 = httpURLConnectionA042;
                if (httpURLConnectionA042 != null) {
                    httpURLConnectionA042.setInstanceFollowRedirects(false);
                    C0F9.A02(httpURLConnectionA042, -740744513);
                    int responseCode2 = httpURLConnectionA042.getResponseCode();
                    String strA0Z = "";
                    int i10 = 0;
                    while (responseCode2 / 100 == 3 && i10 < 20 && (headerField = httpURLConnectionA042.getHeaderField("Location")) != null && headerField.length() != 0) {
                        String headerField3 = httpURLConnectionA042.getHeaderField(AnonymousClass000.A00(105));
                        if (headerField3 != null) {
                            List listA0x = AbstractC93744aC.A0x(headerField3, ";", 0);
                            if (listA0x.isEmpty()) {
                                listA0t = C17700kr.A00;
                                strArrA1b = C18N.A1b(listA0t, 0);
                                if (strArrA1b.length > 0) {
                                }
                            } else {
                                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                                while (listIteratorA0z.hasPrevious()) {
                                    if (C18P.A09(listIteratorA0z) != 0) {
                                        listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                        break;
                                    }
                                }
                                listA0t = C17700kr.A00;
                                strArrA1b = C18N.A1b(listA0t, 0);
                                if (strArrA1b.length > 0) {
                                    headerField3 = strArrA1b[0];
                                }
                            }
                        }
                        if (strA0Z != null && strA0Z.length() != 0) {
                            strA0Z = AbstractC10760Rg.A0Z(strA0Z, "; ");
                        }
                        strA0Z = AbstractC10760Rg.A0Z(strA0Z, headerField3);
                        NQD.A08(httpURLConnectionA042);
                        httpURLConnectionA042 = NQD.A04(null, new URL(headerField));
                        if (httpURLConnectionA042 == null) {
                            break;
                        }
                        httpURLConnectionA042.setInstanceFollowRedirects(false);
                        httpURLConnectionA042.setRequestProperty("Cookie", strA0Z);
                        C0F9.A02(httpURLConnectionA042, 1478364463);
                        responseCode2 = httpURLConnectionA042.getResponseCode();
                        i10++;
                        httpURLConnectionA04 = httpURLConnectionA042;
                    }
                    if (responseCode2 / 100 == 2) {
                        if (httpURLConnectionA04 == null) {
                        }
                    }
                }
            }
            String str4222 = this.A04;
            nqd = this.A01;
            QuickPerformanceLogger quickPerformanceLogger2222 = this.A02;
            int i3222 = this.A00;
            String str5222 = this.A03;
            abstractCollection = (AbstractCollection) C52M.A02.remove(str4222);
            if (abstractCollection != null) {
                Iterator itA0z = C18N.A0z(abstractCollection);
                while (itA0z.hasNext()) {
                    C52K c52k = (C52K) itA0z.next();
                    if (c52k != null) {
                        c52k.A00(nqd, quickPerformanceLogger2222, str5222, i3222);
                    }
                }
            }
            if (nqd.A0C()) {
                C52M.A01.put(str4222, nqd);
                return;
            }
            return;
        }
        if (nqd2.A0C()) {
            if (quickPerformanceLogger != null && nqd2.A0I.isEmpty()) {
                quickPerformanceLogger.markerAnnotate(637347993, nqd2.A0N.A00, "no image is parsed", true);
            }
            Iterator itA0z2 = C18N.A0z(nqd2.A0I);
            int i11 = 0;
            while (true) {
                if (!itA0z2.hasNext()) {
                    break;
                }
                String str8 = (String) C18N.A0o(itA0z2);
                if (i11 >= 2) {
                    nqd2.A0I.size();
                    break;
                }
                i11++;
                try {
                    System.currentTimeMillis();
                    if (str8 != null && str8.length() != 0) {
                        String strA05 = null;
                        try {
                            String path = new URL(str8).getPath();
                            if (path != null && (length = path.length()) != 0) {
                                int i12 = length - 1;
                                int iA05 = AbstractC18130li.A05(path, ':', i12);
                                int iA052 = AbstractC18130li.A05(path, '.', i12);
                                if (iA05 <= iA052) {
                                    iA05 = length;
                                }
                                strA05 = C24750yX.A05(path, iA052 + 1, iA05);
                            }
                        } catch (MalformedURLException unused3) {
                            C18960nH.A0E("WebPageInfo", "wrong url format when parsing mime type!!!");
                        }
                        nqd2.A0E = strA05;
                        URL url3 = new URL(str8);
                        if (str8.equals(URLDecoder.decode(str8, AbstractC47564MkU.A00))) {
                            url3 = new URI(url3.getProtocol(), url3.getUserInfo(), url3.getHost(), url3.getPort(), url3.getPath(), url3.getQuery(), url3.getRef()).toURL();
                        }
                        HttpURLConnection httpURLConnectionA043 = NQD.A04(null, url3);
                        if (httpURLConnectionA043 != null) {
                            httpURLConnectionA043.setConnectTimeout(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                            httpURLConnectionA043.setReadTimeout(20000);
                            int i13 = nqd2.A0N.A02 * 1024;
                            c0fvA00 = C0F9.A00(httpURLConnectionA043, 350321235);
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byte[] bArr2 = new byte[1024];
                                    int i14 = 0;
                                    do {
                                        int i15 = c0fvA00.read(bArr2, 0, 1024);
                                        if (i15 == -1) {
                                            byte[] byteArray3 = byteArrayOutputStream.toByteArray();
                                            byteArrayOutputStream.close();
                                            c0fvA00.close();
                                            nqd2.A0K = NQD.A0B(nqd2, byteArray3, 100, 100, 140, 140, false);
                                            if (!AbstractC44811L6q.A1Y(C52L.A02(str8, C52L.A02), NQD.A0T) || nqd2.A06 != 0) {
                                                int i16 = nqd2.A01;
                                                int i17 = nqd2.A00;
                                                if (i16 > i17) {
                                                    iMin2 = (int) Math.min(i16, 1024.0d);
                                                    iMin = (i17 * iMin2) / i16;
                                                } else {
                                                    iMin = (int) Math.min(i17, 1024.0d);
                                                    iMin2 = (iMin * i16) / i17;
                                                    if (iMin2 < 300) {
                                                        iMin = (i17 * MapboxConstants.ANIMATION_DURATION) / i16;
                                                        iMin2 = MapboxConstants.ANIMATION_DURATION;
                                                    }
                                                }
                                                nqd2.A0L = NQD.A0B(nqd2, byteArray3, MapboxConstants.ANIMATION_DURATION, 75, iMin2, iMin, true);
                                            }
                                            System.currentTimeMillis();
                                        } else {
                                            byteArrayOutputStream.write(bArr2, 0, i15);
                                            i14 += i15;
                                        }
                                    } while (i14 <= i13);
                                    throw new C46547MEx("image too large");
                                } finally {
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } finally {
                                    C0GM.A00(c0fvA00, th3);
                                }
                            }
                        }
                    }
                } catch (C46547MEx e6) {
                    C18960nH.A0I("WebPageInfo", "WebPageInfo/loadThumbRetrySmall Cannot fetch large thumbnail", e6);
                }
            }
        }
        String str42222 = this.A04;
        nqd = this.A01;
        QuickPerformanceLogger quickPerformanceLogger22222 = this.A02;
        int i32222 = this.A00;
        String str52222 = this.A03;
        abstractCollection = (AbstractCollection) C52M.A02.remove(str42222);
        if (abstractCollection != null) {
        }
        if (nqd.A0C()) {
        }
    }
}
