package p000X;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import androidx.media3.common.util.Util;
import com.facebook.proxygen.LigerSamplePolicy;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParserException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R0B implements InterfaceC164417m8 {
    public C133176Ns A00;
    public Long A01;
    public final /* synthetic */ C51450OtX A02;

    public R0B(C51450OtX c51450OtX) {
        this.A02 = c51450OtX;
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CC4(InterfaceC163397kO interfaceC163397kO, boolean z) {
        this.A02.A0D((R0F) interfaceC163397kO);
    }

    /* JADX WARN: Code restructure failed: missing block: B:304:0x023b, code lost:
    
        if (r22 == false) goto L446;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x023e, code lost:
    
        if (r22 != false) goto L297;
     */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x023e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:454:0x02c2 A[SYNTHETIC] */
    @Override // p000X.InterfaceC164417m8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void CC6(InterfaceC163397kO interfaceC163397kO, long j, long j2) throws C52138Pcm {
        InterfaceC55612RlZ r0j;
        boolean z;
        boolean zA0A;
        int i;
        C52748Psj c52748Psj;
        Object[] objArr;
        String str;
        C6NL c6nl;
        long jBJk;
        long jBJk2;
        boolean z2;
        Iterator it;
        String str2;
        String strA0j;
        int i2;
        R0F r0f = (R0F) interfaceC163397kO;
        C51450OtX c51450OtX = this.A02;
        C6OB c6ob = r0f.A01;
        C133246Nz c133246Nz = r0f.A02;
        C6O1 c6o1A0Z = AbstractC50864Ofz.A0Z(c6ob, c133246Nz);
        int i3 = r0f.A00;
        C6O3 c6o3 = new C6O3(i3);
        Object obj = r0f.A04;
        C6NL c6nl2 = c51450OtX.A0F;
        C6N1 c6n1 = c51450OtX.A0Q;
        c6n1.A06(new C54214QyS(new C54220QyY(0, c6o3, obj, c6nl2), 1));
        c6n1.A04(null, c6o1A0Z, null, i3, -1, 0, -9223372036854775807L, -9223372036854775807L);
        C6NL c6nl3 = (C6NL) r0f.A04;
        C6NL c6nl4 = c51450OtX.A0F;
        int size = c6nl4 == null ? 0 : c6nl4.A0P.size();
        long j3 = C6NL.A00(c6nl3, 0).A00;
        int i4 = 0;
        while (true) {
            int i5 = i4;
            if (i5 >= size || C6NL.A00(c51450OtX.A0F, i5).A00 >= j3) {
                break;
            } else {
                i4++;
            }
        }
        boolean z3 = c6nl3.A0Q;
        if (z3) {
            if (size - i4 > c6nl3.A0P.size()) {
                str2 = "DashMediaSource";
                strA0j = "Loaded out of sync manifest";
            } else {
                long j4 = c51450OtX.A03;
                if (j4 != -9223372036854775807L) {
                    long j5 = c6nl3.A0B;
                    if (j5 * 1000 <= j4) {
                        str2 = "DashMediaSource";
                        strA0j = AbstractC10760Rg.A0j("Loaded stale dynamic manifest: ", ", ", j5, j4);
                    }
                }
                c51450OtX.A01 = 0;
                C7ZD c7zd = c51450OtX.A0T;
                if (!c7zd.A0q && (c6nl = c51450OtX.A0F) != null && !C6NL.A01(c6nl, 0).isEmpty() && !QXX.A00(c51450OtX.A0F).isEmpty() && AbstractC54000QlN.A01(QXX.A00(c51450OtX.A0F)) != null) {
                    if (C6NL.A01(c6nl3, 0).isEmpty() || QXX.A00(c6nl3).isEmpty() || AbstractC54000QlN.A01(QXX.A00(c6nl3)) == null) {
                        jBJk = 0;
                        jBJk2 = 0;
                    } else {
                        InterfaceC56096Rvl interfaceC56096RvlA01 = AbstractC54000QlN.A01(QXX.A00(c51450OtX.A0F));
                        jBJk = interfaceC56096RvlA01.BJk(interfaceC56096RvlA01.Aow());
                        long jBCc = interfaceC56096RvlA01.BCc(-9223372036854775807L);
                        InterfaceC56096Rvl interfaceC56096RvlA012 = AbstractC54000QlN.A01(QXX.A00(c6nl3));
                        jBJk2 = interfaceC56096RvlA012.BJk(interfaceC56096RvlA012.Aow());
                        long jBCc2 = interfaceC56096RvlA012.BCc(-9223372036854775807L);
                        if (jBJk2 < jBJk) {
                            z2 = true;
                            if (jBCc < jBCc2) {
                            }
                            List listA00 = QXX.A00(c51450OtX.A0F);
                            List listA002 = QXX.A00(c6nl3);
                            it = listA00.iterator();
                            loop1: while (true) {
                                if (!it.hasNext()) {
                                    AbstractC54000QlN abstractC54000QlNA0b = AbstractC50863Ofy.A0b(it);
                                    Iterator it2 = listA002.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        AbstractC54000QlN abstractC54000QlNA0b2 = AbstractC50863Ofy.A0b(it2);
                                        if (abstractC54000QlNA0b.A03.A0Y.equals(abstractC54000QlNA0b2.A03.A0Y)) {
                                            InterfaceC56096Rvl interfaceC56096RvlA03 = abstractC54000QlNA0b.A03();
                                            InterfaceC56096Rvl interfaceC56096RvlA032 = abstractC54000QlNA0b2.A03();
                                            long jAow = (interfaceC56096RvlA03.Aow() + interfaceC56096RvlA03.BCc(0L)) - 1;
                                            long jAow2 = (interfaceC56096RvlA032.Aow() + interfaceC56096RvlA032.BCc(0L)) - 1;
                                            Pair pairA0W = AbstractC50864Ofz.A0W(Long.valueOf(interfaceC56096RvlA03.BJk(jAow) + interfaceC56096RvlA03.Akt(jAow, -1L)), interfaceC56096RvlA032.BJk(jAow2) + interfaceC56096RvlA032.Akt(jAow2, -1L));
                                            if (AnonymousClass001.A07(pairA0W.first) > AnonymousClass001.A07(pairA0W.second)) {
                                                break loop1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z2 = false;
                        List listA003 = QXX.A00(c51450OtX.A0F);
                        List listA0022 = QXX.A00(c6nl3);
                        it = listA003.iterator();
                        loop1: while (true) {
                            if (!it.hasNext()) {
                            }
                        }
                    }
                    long j6 = c51450OtX.A0F.A09;
                    if (j6 == 0) {
                        j6 = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                    }
                    long jMax = Math.max(0L, ((j - j2) + j6) - SystemClock.elapsedRealtime());
                    RUN run = c51450OtX.A0U;
                    run.A00 = "scheduled_refresh";
                    c51450OtX.A08.postDelayed(run, jMax);
                    C52748Psj c52748Psj2 = c51450OtX.A0S;
                    if (c7zd.A0i) {
                        c52748Psj2.A00("MANIFEST", "MANIFEST_REFRESH_BACKWARDS", String.format("oldFirstSegmentStartMs=%s, newFirstSegmentStartMs=%s", AbstractC50863Ofy.A1Z(Long.valueOf(jBJk / 1000), jBJk2 / 1000)));
                        return;
                    }
                    return;
                }
            }
            Log.w(str2, strA0j);
            int i6 = c51450OtX.A01;
            int i7 = i6 + 1;
            c51450OtX.A01 = i7;
            int i8 = ((C132986Mz) c51450OtX.A0R).A00;
            if (i8 == -1) {
                i8 = 3;
            }
            C7ZD c7zd2 = c51450OtX.A0T;
            if (c7zd2.A0a && (i2 = c7zd2.A08) >= 0 && !c51450OtX.A0K) {
                i8 = i2;
            }
            if (i6 >= i8) {
                c51450OtX.A0G = new C52141Pcp();
                return;
            }
            long jA0F = AbstractC50866Og1.A0F(i7);
            RUN run2 = c51450OtX.A0U;
            run2.A00 = "scheduled_refresh";
            c51450OtX.A08.postDelayed(run2, jA0F);
            return;
        }
        C7ZD c7zd3 = c51450OtX.A0T;
        if (c7zd3.A0j && !c51450OtX.A0J && !C6NL.A01(c6nl3, 0).isEmpty() && !QXX.A00(c6nl3).isEmpty() && AbstractC54000QlN.A01(QXX.A00(c6nl3)) != null) {
            Iterator it3 = QXX.A00(c6nl3).iterator();
            AbstractC54000QlN abstractC54000QlN = null;
            long j7 = -1;
            int i9 = -1;
            while (it3.hasNext()) {
                AbstractC54000QlN abstractC54000QlNA0b3 = AbstractC50863Ofy.A0b(it3);
                InterfaceC56096Rvl interfaceC56096RvlA033 = abstractC54000QlNA0b3.A03();
                long jBJk3 = interfaceC56096RvlA033.BJk(AbstractC50864Ofz.A0M(interfaceC56096RvlA033.Aow(), interfaceC56096RvlA033.BCc(0L)));
                if (interfaceC56096RvlA033 instanceof PM9) {
                    PM9 pm9 = (PM9) interfaceC56096RvlA033;
                    zA0A = pm9.A0A();
                    PMD pmd = pm9.A00;
                    if ((pmd instanceof PMB) && zA0A) {
                        i = ((PMB) pmd).A00.A01;
                    }
                    if (j7 != -1) {
                        abstractC54000QlN = abstractC54000QlNA0b3;
                        i9 = i;
                        j7 = jBJk3;
                    } else {
                        if (i9 != i || (zA0A && i == -1)) {
                            c51450OtX.A0J = true;
                            c52748Psj = c51450OtX.A0S;
                            objArr = new Object[]{C6PB.A00(abstractC54000QlN.A03).A07, Integer.valueOf(i9), C6PB.A00(abstractC54000QlNA0b3.A03).A07, Integer.valueOf(i)};
                            str = "Predicted Warning: Reference_%s=%d, Misaligned_%s=%d";
                            c52748Psj.A00("MANIFEST", "MANIFEST_MISALIGNED", String.format(str, objArr));
                            break;
                        }
                        if (j7 != jBJk3) {
                            c51450OtX.A0J = true;
                            c52748Psj = c51450OtX.A0S;
                            objArr = new Object[]{C6PB.A00(abstractC54000QlN.A03).A07, Long.valueOf(j7 / 1000), C6PB.A00(abstractC54000QlNA0b3.A03).A07, Long.valueOf(jBJk3 / 1000)};
                            str = "Time: Reference_%s=%d, Misaligned_%s=%d";
                            c52748Psj.A00("MANIFEST", "MANIFEST_MISALIGNED", String.format(str, objArr));
                            break;
                        }
                    }
                } else {
                    zA0A = false;
                }
                i = -1;
                if (j7 != -1) {
                }
            }
        }
        if (c7zd3.A0V) {
            LinkedList linkedListA00 = C51450OtX.A00(c51450OtX.A0F);
            LinkedList linkedListA002 = C51450OtX.A00(c6nl3);
            if (linkedListA00 != null) {
                boolean z4 = linkedListA00.isEmpty() ? false : true;
                if (linkedListA002 != null) {
                    boolean z5 = linkedListA002.isEmpty() ? false : true;
                    if (z4 != z5) {
                        c51450OtX.A0S.A00("MANIFEST", "MANIFEST_TEXT_ADAPTATION_SET_NOT_FOUND", AbstractC10760Rg.A1A("Previous Manifest Text AdaptationSet Present: ", "New Manifest Text AdaptationSet Present: ", z4, z5));
                    }
                    boolean z6 = c6nl3.A0W;
                    C52748Psj c52748Psj3 = c51450OtX.A0S;
                    if (z6) {
                        if (!z4) {
                            c52748Psj3.A00("MANIFEST", "MANIFEST_TEXT_ADAPTATION_SET_NOT_FOUND", "Manifest that is ASR (Auto) Captions Enabled does NOT contain a text adaptation/representation in the manifest");
                        } else if (z5) {
                            Set setA01 = C51450OtX.A01(linkedListA00);
                            Set setA012 = C51450OtX.A01(linkedListA002);
                            if (!setA012.equals(setA01)) {
                                c52748Psj3.A00("MANIFEST", "MANIFEST_REPRESENTATION_FORMAT_MISMATCH", AbstractC10760Rg.A0x("Text Adaptation Set Languages are not consistent throughout the stream. prevTextLanguages=", setA01.toString(), " currentTextLanguages=", setA012.toString()));
                            }
                        }
                    } else if (z4) {
                    }
                }
            }
        }
        c51450OtX.A0F = c6nl3;
        c51450OtX.A0I &= z3;
        c51450OtX.A06 = j - j2;
        c51450OtX.A05 = j;
        synchronized (c51450OtX.A0V) {
            if (c6ob.A06 == c51450OtX.A07) {
                Uri uri = c51450OtX.A0F.A0E;
                if (uri == null) {
                    uri = c133246Nz.A01;
                }
                c51450OtX.A07 = uri;
            }
        }
        if (size == 0) {
            C52759Psu c52759Psu = c51450OtX.A0F.A0G;
            if (c52759Psu != null) {
                String str3 = c52759Psu.A00;
                if (AbstractC57752iI.A00(str3, "urn:mpeg:dash:utc:direct:2014") || AbstractC57752iI.A00(str3, "urn:mpeg:dash:utc:direct:2012")) {
                    try {
                        C51450OtX.A04(c51450OtX, Util.A0E(c52759Psu.A01) - c51450OtX.A05);
                        return;
                    } catch (C152217Ae e) {
                        C51450OtX.A05(c51450OtX, e);
                        return;
                    }
                }
                if (AbstractC57752iI.A00(str3, "urn:mpeg:dash:utc:http-iso:2014") || AbstractC57752iI.A00(str3, "urn:mpeg:dash:utc:http-iso:2012")) {
                    r0j = new R0J();
                } else {
                    if (!AbstractC57752iI.A00(str3, "urn:mpeg:dash:utc:http-xsdate:2014") && !AbstractC57752iI.A00(str3, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                        if (!AbstractC57752iI.A00(str3, "urn:mpeg:dash:utc:ntp:2014") && !AbstractC57752iI.A00(str3, "urn:mpeg:dash:utc:ntp:2012")) {
                            C51450OtX.A05(c51450OtX, AnonymousClass001.A0H("Unsupported UTC timing scheme"));
                            return;
                        }
                        C133166Nr c133166Nr = c51450OtX.A0C;
                        R0K r0k = new R0K(c51450OtX);
                        synchronized (AbstractC53844QhB.A03) {
                            z = AbstractC53844QhB.A01;
                        }
                        if (z) {
                            r0k.C9N();
                            return;
                        }
                        if (c133166Nr == null) {
                            c133166Nr = new C133166Nr("SntpClient");
                        }
                        R0E r0e = new R0E();
                        R09 r09 = new R09();
                        r09.A00 = r0k;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c133166Nr.A01(r09, r0e, 1);
                        return;
                    }
                    r0j = new R0I();
                }
                InterfaceC56106Rw6 interfaceC56106Rw6 = c51450OtX.A0A;
                Uri uri2 = Uri.parse(c52759Psu.A01);
                C53713QYu c53713QYu = new C53713QYu();
                c53713QYu.A05 = uri2;
                c53713QYu.A00 = 1;
                C51450OtX.A02(new R0A(c51450OtX), new R0F(interfaceC56106Rw6, c53713QYu.A00(), r0j, 5), c51450OtX, 1);
                return;
            }
        } else {
            c51450OtX.A00 += i4;
        }
        if (c7zd3.A10) {
            C51450OtX.A08(c51450OtX, true);
        } else {
            C51450OtX.A07(c51450OtX, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0051  */
    @Override // p000X.InterfaceC164417m8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C133176Ns CCE(InterfaceC163397kO interfaceC163397kO, IOException iOException, int i, long j, long j2) {
        boolean z;
        boolean z2;
        C115825ca c115825ca;
        ConnectivityManager connectivityManagerA00;
        NetworkInfo activeNetworkInfo;
        R0F r0f = (R0F) interfaceC163397kO;
        C51450OtX c51450OtX = this.A02;
        C51450OtX c51450OtX2 = C51450OtX.$redex_init_class;
        C7ZD c7zd = c51450OtX.A0T;
        if (c7zd.A0b && this.A00 != null && (c115825ca = c51450OtX.A0D) != null && (connectivityManagerA00 = c115825ca.A00()) != null && ((activeNetworkInfo = connectivityManagerA00.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected())) {
            Long l = this.A01;
            return new C133176Ns(1, l == null ? -9223372036854775807L : l.longValue());
        }
        boolean z3 = iOException instanceof C127345zI;
        boolean z4 = true;
        if (z3) {
            z = C158077bC.A02(((C127345zI) iOException).headerFields, c7zd.A01);
        }
        if (c7zd.A0e && z3) {
            z2 = true;
            if (((C127345zI) iOException).responseCode != 304) {
            }
        } else {
            z2 = false;
        }
        if (!c7zd.A0d ? !(iOException instanceof C152217Ae) : !((iOException instanceof C152217Ae) && (!(iOException.getCause() instanceof XmlPullParserException) || !(((XmlPullParserException) iOException.getCause()).getDetail() instanceof OlL)))) {
            if (!C155127Mi.A00(iOException)) {
                z4 = false;
            }
        }
        C6O1 c6o1A0Z = AbstractC50864Ofz.A0Z(r0f.A01, r0f.A02);
        int i2 = r0f.A00;
        QJS qjs = new QJS(c6o1A0Z, new C6O3(i2), iOException, i);
        if (z2) {
            C6O3 c6o3 = new C6O3(i2);
            C6NL c6nl = c51450OtX.A0F;
            C6N1 c6n1 = c51450OtX.A0Q;
            c6n1.A06(new C54214QyS(new C54220QyY(0, c6o3, c6nl, null), 1));
            c6n1.A04(null, c6o1A0Z, null, i2, -1, 0, -9223372036854775807L, -9223372036854775807L);
        } else {
            c51450OtX.A0Q.A01(null, c6o1A0Z, iOException, null, i2, -1, 0, -9223372036854775807L, -9223372036854775807L, z4);
        }
        C133176Ns c133176Ns = z4 ? C133166Nr.A04 : new C133176Ns(0, AbstractC50863Ofy.A09(AbstractC22355AkG.A04(i - 1) + 500, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT));
        long j3 = -9223372036854775807L;
        if (z2) {
            c51450OtX.A06 = j - j2;
            C6NL c6nl2 = c51450OtX.A0F;
            if (c6nl2 != null && c6nl2.A0Q && c6nl2.A09 != -9223372036854775807L) {
                C51450OtX.A03(c51450OtX);
            }
            c133176Ns = C133166Nr.A03;
        } else if (z) {
            long jBAx = c51450OtX.A0R.BAx(qjs);
            c133176Ns = jBAx == -9223372036854775807L ? C133166Nr.A04 : new C133176Ns(0, jBAx);
            j3 = jBAx;
        }
        Pair pairA0W = AbstractC50864Ofz.A0W(c133176Ns, j3);
        C133176Ns c133176Ns2 = (C133176Ns) pairA0W.first;
        this.A00 = c133176Ns2;
        this.A01 = (Long) pairA0W.second;
        return c133176Ns2;
    }

    @Override // p000X.InterfaceC164417m8
    public /* bridge */ /* synthetic */ void CCg(InterfaceC163397kO interfaceC163397kO, int i) {
        R0F r0f = (R0F) interfaceC163397kO;
        C51450OtX c51450OtX = this.A02;
        C6O1 c6o1A0Z = AbstractC50864Ofz.A0Z(r0f.A01, r0f.A02);
        if (i > 0) {
            c51450OtX.A0Q.A02(null, c6o1A0Z, null, r0f.A00, -1, 0, i, -9223372036854775807L, -9223372036854775807L);
        }
    }
}
