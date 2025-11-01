package p000X;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.OjS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51065OjS implements InterfaceC56032Rue {
    public String A00 = "";
    public final C51073Oja A01;
    public final /* synthetic */ C51063OjQ A02;

    public C51065OjS(C51063OjQ c51063OjQ, C51073Oja c51073Oja) {
        this.A02 = c51063OjQ;
        this.A01 = c51073Oja;
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bq5(int i) {
        C51063OjQ c51063OjQ = this.A02;
        synchronized (c51063OjQ) {
            c51063OjQ.A0r += i;
            c51063OjQ.A0p++;
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void BqF(C6PD c6pd) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void Bw5(String str, boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bz2(List list) {
        C24750yX.A0G(list, 0);
        this.A02.A0R.Bz2(list);
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bzc(long j, String str, boolean z) {
        C24750yX.A0G(str, 0);
        C51063OjQ c51063OjQ = this.A02;
        if (!z) {
            c51063OjQ.A0W.set(str);
            return;
        }
        c51063OjQ.A0X.set(str);
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja != null) {
            c51073Oja.A0M = str;
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void C1s(C6PD c6pd, String str, List list, long j, boolean z) {
        String strA0e;
        String str2;
        StringBuilder sbA0n;
        String str3;
        String str4;
        C24750yX.A0G(str, 2);
        if (list != null) {
            C51063OjQ c51063OjQ = this.A02;
            List list2 = c51063OjQ.A09;
            if (list2.size() != list.size() || !list2.containsAll(list)) {
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
                c51063OjQ.A09 = copyOnWriteArrayList;
                c51063OjQ.A0R.Bz9(copyOnWriteArrayList);
            }
        }
        C51063OjQ c51063OjQ2 = this.A02;
        C188798v6 c188798v6 = c51063OjQ2.A03;
        if (c6pd == null || (str3 = c6pd.mimeType) == null || !C24750yX.A0W("video", 1, str3)) {
            strA0e = "";
            if (c6pd != null && (str2 = c6pd.mimeType) != null && C24750yX.A0W("audio", 1, str2)) {
                this.A00 = StringFormatUtil.formatStrLocaleSafe(", Audio: %dkbps", Integer.valueOf(c6pd.bitrate / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
                if (c188798v6 != null) {
                    String str5 = c188798v6.A03;
                    if (str5 == null || !AbstractC18130li.A0V(str5, "Audio:", false)) {
                        sbA0n = AnonymousClass001.A0n(str5);
                    } else {
                        sbA0n = AnonymousClass001.A0k();
                        sbA0n.append(C24750yX.A05(str5, 0, AbstractC18130li.A07(str5, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, str5.length() - 1)));
                    }
                    strA0e = AnonymousClass001.A0e(this.A00, sbA0n);
                    c188798v6.A03 = strA0e;
                }
            }
        } else {
            Integer numValueOf = Integer.valueOf(c6pd.bitrate / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            int i = c6pd.width;
            Integer numValueOf2 = Integer.valueOf(i);
            int i2 = c6pd.height;
            strA0e = StringFormatUtil.formatStrLocaleSafe("%dkbps, %dx%d, %s %s", numValueOf, numValueOf2, Integer.valueOf(i2), c6pd.fbQualityLabel, this.A00);
            if (c188798v6 != null) {
                c188798v6.A01 = i;
                c188798v6.A00 = i2;
                c188798v6.A03 = strA0e;
                c188798v6.A07 = c6pd.fbPlaybackResolutionMos;
                c188798v6.A04 = c6pd.fbPlaybackResolutionMosConfidence;
                c188798v6.A06 = c6pd.fbPlaybackResolutionCsvqm;
                c188798v6.A0C = c6pd.fbIsProtectedContent;
                ImmutableMap immutableMap = c51063OjQ2.A05.A0e;
                if (immutableMap != null && (str4 = (String) immutableMap.get("unified_upload_mos_client_side")) != null) {
                    try {
                        Float fValueOf = Float.valueOf(Float.parseFloat(str4));
                        if (fValueOf != null) {
                            String string = fValueOf.toString();
                            C24750yX.A0G(string, 0);
                            c188798v6.A0A = string;
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        RunnableC51086Ojn runnableC51086Ojn = new RunnableC51086Ojn(c51063OjQ2, strA0e);
        C1CI c1ci = c51063OjQ2.A0O;
        C24750yX.A0G(c1ci, 1);
        c1ci.A04(runnableC51086Ojn);
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja != null) {
            C51073Oja.A06(c51073Oja, new RunnableC51088Ojp(c51073Oja, c6pd, str, (int) j));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void C29() {
        C51063OjQ c51063OjQ = this.A02;
        RunnableC51132Okg runnableC51132Okg = new RunnableC51132Okg(this, c51063OjQ);
        C1CI c1ci = c51063OjQ.A0O;
        C24750yX.A0G(c1ci, 1);
        c1ci.A06(runnableC51132Okg);
    }

    @Override // p000X.InterfaceC56032Rue
    public void C3Z(C53860QhX c53860QhX, String str, String str2, String str3, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C6f() {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C6v(String str, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C93(String str, byte[] bArr, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C99(C53407QFy c53407QFy) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CAC(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBO(String str, long j, long j2, long j3, long j4) {
        C24750yX.A0G(str, 4);
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja == null || !C18N.A1X(C103434sb.A01(c51073Oja.A0X), 36310598422299325L)) {
            return;
        }
        c51073Oja.A0c.A0p(c51073Oja.A0D, c51073Oja.A0F, AbstractC132046Ji.A01(c51073Oja.A0p), c51073Oja.A0b.A0u, str, j, j2, j4, j3);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBn(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBo(String str, byte[] bArr, long j, long j2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CBt(C52648Pqw c52648Pqw) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CFU(Object obj) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CHB(byte[] bArr, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CHI(byte[] bArr) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CJb(String str, String str2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKU() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKY(QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str) {
        C24750yX.A0G(c6jp, 0);
        AbstractC93764aE.A0k(1, c6jq, c53860QhX, str);
        C51063OjQ c51063OjQ = this.A02;
        if (c51063OjQ.A0B) {
            C51063OjQ.A08(c51063OjQ, c53860QhX.A00, c53860QhX.A02);
        }
        c51063OjQ.getCurrentPosition();
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja != null) {
            C51063OjQ c51063OjQ2 = c51073Oja.A0d;
            C51073Oja.A06(c51073Oja, new RW0(c51073Oja, qxj, c53860QhX, c6jq, c6jp, str, c51063OjQ2.getCurrentPosition(), c51063OjQ2.AWp()));
        }
        RRQ rrq = new RRQ(c51063OjQ, c53860QhX);
        C1CI c1ci = c51063OjQ.A0O;
        C24750yX.A0G(c1ci, 1);
        c1ci.A06(rrq);
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CKg(EnumC116725e8 enumC116725e8) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKn(C6JP c6jp, float f, long j) {
        C24750yX.A0G(c6jp, 2);
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja != null) {
            C51073Oja.A06(c51073Oja, new RVM(c51073Oja, C51073Oja.A01(c51073Oja), c6jp, f, (int) j));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CLy(long j, String str) {
        C24750yX.A0G(str, 1);
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja != null) {
            C51073Oja.A06(c51073Oja, new Ok0(c51073Oja, str));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CM7() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CSj(long j, String str) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CVq(C6JQ c6jq, C6JP c6jp, String str, long j, boolean z, boolean z2) {
        C24750yX.A0G(c6jp, 0);
        C18O.A1N(c6jq, 1, str);
        C51063OjQ c51063OjQ = this.A02;
        C51063OjQ.A08(c51063OjQ, new Object[0]);
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja != null) {
            c51073Oja.A08();
            C51073Oja.A06(c51073Oja, new RW1(c51073Oja, c6jq, c6jp, str, c51063OjQ.getCurrentPosition(), j, z2, z));
        }
        RNX rnx = new RNX(c51063OjQ);
        C1CI c1ci = c51063OjQ.A0O;
        C24750yX.A0G(c1ci, 1);
        c1ci.A04(rnx);
    }

    @Override // p000X.InterfaceC56032Rue
    public void CWy(C6JP c6jp, long j, long j2, boolean z, boolean z2, boolean z3) {
        int i;
        C51063OjQ c51063OjQ = this.A02;
        C51063OjQ.A08(c51063OjQ, new Object[0]);
        RNY rny = new RNY(c51063OjQ);
        C1CI c1ci = c51063OjQ.A0O;
        C24750yX.A0G(c1ci, 1);
        c1ci.A04(rny);
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja != null) {
            if (c51073Oja.A0h && (i = c51073Oja.A0T) != 0) {
                c51073Oja.A08();
                C51073Oja.A03(c51073Oja);
                Handler handler = c51073Oja.A0U;
                handler.sendMessageDelayed(handler.obtainMessage(1, "buffering ends"), i);
            }
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c51063OjQ.A0N);
            int currentPosition = c51063OjQ.getCurrentPosition();
            C24750yX.A0G(fbUserSessionA0M, 0);
            C51073Oja.A06(c51073Oja, new RunnableC54972RVe(fbUserSessionA0M, c51073Oja, currentPosition, j2, z, z2));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CX8(QXJ qxj) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CXM(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CaF(List list) {
        C24750yX.A0G(list, 0);
        C51063OjQ c51063OjQ = this.A02;
        if (C18N.A1X(C103434sb.A01(c51063OjQ.A0Q), 2342154638433390103L)) {
            c51063OjQ.A0A = list;
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cb2(C53860QhX c53860QhX, C6PD c6pd, C6PD c6pd2, String str, String str2, List list, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdM(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, long j, boolean z) {
        AbstractC93764aE.A13(c6jp, c6jq, str);
        C18O.A1P(str3, 4, str4);
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja != null) {
            C51063OjQ c51063OjQ = this.A02;
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c51063OjQ.A0N);
            int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - c51063OjQ.A00);
            C24750yX.A0G(fbUserSessionA0M, 0);
            C51073Oja.A06(c51073Oja, new RunnableC51165OlH(fbUserSessionA0M, c51073Oja, c6jq, c6jp, str4, str, str2, str3, iElapsedRealtime, j));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdT(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, boolean z, boolean z2) {
        int iA00;
        AbstractC93764aE.A0k(0, c6jp, c6jq, qxj);
        AbstractC165617oR.A1U(num, 5, str3);
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja != null) {
            c51073Oja.A08();
        }
        C51063OjQ c51063OjQ = this.A02;
        VideoPlayerParams videoPlayerParams = c51063OjQ.A05;
        if (videoPlayerParams.A1a || (iA00 = videoPlayerParams.A0O) <= 0 || z) {
            iA00 = (int) c6jp.A00();
        }
        if (c51073Oja != null) {
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c51063OjQ.A0N);
            C24750yX.A0G(fbUserSessionA0M, 0);
            C51073Oja.A06(c51073Oja, new RunnableC54986RVt(fbUserSessionA0M, c51073Oja, qxj, c6jp, num, str3, iA00));
        }
        c51063OjQ.A0v = false;
        VideoPlayerParams videoPlayerParams2 = c51063OjQ.A05;
        if (videoPlayerParams2.A26 && (videoPlayerParams2.A0D == -1 || c51063OjQ.A0V.get() < c51063OjQ.A05.A0D)) {
            EnumC105054wK enumC105054wK = EnumC105054wK.A09;
            c51063OjQ.Cub(enumC105054wK, 0);
            C51063OjQ.A04(enumC105054wK, c51063OjQ, -1);
            c51063OjQ.A0V.incrementAndGet();
            return;
        }
        RNZ rnz = new RNZ(c51063OjQ);
        C1CI c1ci = c51063OjQ.A0O;
        C24750yX.A0G(c1ci, 1);
        c1ci.A06(rnz);
        C118835ih c118835ih = c51063OjQ.A08;
        if (c118835ih != null) {
            c118835ih.A0U(null);
            if (!c51063OjQ.A05.A1y) {
                return;
            }
            C118835ih c118835ih2 = c51063OjQ.A08;
            if (c118835ih2 != null) {
                c118835ih2.A0M(0, "", false);
                return;
            }
        }
        C24750yX.A0O("heroPlayer");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdY(String str, String str2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdf(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z) {
        AbstractC93764aE.A0k(0, c6jp, c6jq, qxj);
        AbstractC165617oR.A1U(num, 6, str3);
        C24750yX.A0G(str5, 11);
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja != null && this.A02.A0T.cleanUpHeartbeatMessagesOnPause) {
            c51073Oja.A08();
        } else if (c51073Oja == null) {
            return;
        }
        C51063OjQ c51063OjQ = this.A02;
        C51073Oja.A06(c51073Oja, new RWF(c51073Oja, qxj, c6jq, c6jp, num, str5, AbstractC18990nK.A00(c51063OjQ.A0s), str3, str4, (int) j, j2, c51063OjQ.AWp()));
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdm(C6JP c6jp) {
        Uri uri;
        C51063OjQ c51063OjQ = this.A02;
        c51063OjQ.A00 = SystemClock.elapsedRealtime();
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja != null) {
            C51073Oja.A06(c51073Oja, new RunnableC51095Ojw(c51073Oja, c51063OjQ.getCurrentPosition()));
        }
        if (c51063OjQ.A05.A0u == null || !C18N.A1X(C103434sb.A01(c51063OjQ.A0Q), 36316675791924534L)) {
            return;
        }
        VideoDataSource videoDataSource = c51063OjQ.A05.A0a;
        List<String> pathSegments = (videoDataSource == null || (uri = videoDataSource.A07) == null) ? null : uri.getPathSegments();
        AbstractC51066OjT.A00().D6L(c51063OjQ.A05.A0u, (!c51063OjQ.A04.A00.equals("messaging") || pathSegments == null || pathSegments.isEmpty() || AbstractC18180ln.A0e((String) AbstractC12100Xa.A0U(pathSegments)) == null) ? c51063OjQ.A05.A0u.hashCode() : Integer.parseInt((String) AbstractC12100Xa.A0U(pathSegments)));
        AbstractC51066OjT.A00().BiO(c51063OjQ.A05.A0u, null);
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdn() {
        C51073Oja c51073Oja = this.A01;
        if (c51073Oja != null) {
            C51073Oja.A06(c51073Oja, new RunnableC54785RNd(c51073Oja));
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdo(int i, int i2, float f) {
        C51063OjQ c51063OjQ = this.A02;
        RunnableC51130Oke runnableC51130Oke = new RunnableC51130Oke(c51063OjQ, i2, i);
        C1CI c1ci = c51063OjQ.A0O;
        C24750yX.A0G(c1ci, 1);
        c1ci.A04(runnableC51130Oke);
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdw(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, boolean z2) {
        int i;
        AbstractC93754aD.A1L(c6jp, c6jq);
        AbstractC165617oR.A1V(str3, 6, str7);
        C02M.A05("FbHeroPlayer.onVideoStartedPlaying", 662692226);
        try {
            C51063OjQ c51063OjQ = this.A02;
            c51063OjQ.A0D = z;
            if (c51063OjQ.A0v) {
                RunnableC51100Ok6 runnableC51100Ok6 = new RunnableC51100Ok6(this, c51063OjQ);
                C1CI c1ci = c51063OjQ.A0O;
                C24750yX.A0G(c1ci, 1);
                c1ci.A04(runnableC51100Ok6);
            }
            C51073Oja c51073Oja = this.A01;
            if (c51073Oja != null) {
                C51073Oja.A06(c51073Oja, new RunnableC51103Ok9(c51073Oja, c6jq, c6jp, str7, str4, str5, str6, str3, (int) (SystemClock.elapsedRealtime() - c51063OjQ.A00), c51063OjQ.AWp(), j, z, z2));
                if (c51073Oja.A0h && (i = c51073Oja.A0T) != 0) {
                    c51073Oja.A08();
                    C51073Oja.A03(c51073Oja);
                    Handler handler = c51073Oja.A0U;
                    handler.sendMessageDelayed(handler.obtainMessage(1, "start playing"), i);
                }
            }
            C02M.A00(-300485651);
        } catch (Throwable th) {
            C02M.A00(-2036103914);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void Cdy(C6JP c6jp) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CeX(boolean z, boolean z2) {
        AbstractC51089Ojq abstractC51089Ojq = this.A02.A07;
        if (abstractC51089Ojq != null) {
            abstractC51089Ojq.A0A(z);
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cei(C53860QhX c53860QhX) {
        C24750yX.A0G(c53860QhX, 0);
        C51063OjQ c51063OjQ = this.A02;
        C6G0 c6g0 = c51063OjQ.A0U;
        String strA0b = AbstractC10760Rg.A0b(c53860QhX.A01.name(), c53860QhX.A00.name(), ':');
        String str = c53860QhX.A02;
        C24750yX.A0B(str);
        c6g0.A05(strA0b, str, c51063OjQ.A05.A0u);
    }
}
