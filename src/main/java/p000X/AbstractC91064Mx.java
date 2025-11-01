package p000X;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: X.4Mx */
/* loaded from: classes3.dex */
public abstract class AbstractC91064Mx implements InterfaceC89604Fx {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public C06A A05;
    public C06A A06;
    public C53582a8 A07;
    public EnumC84823wx A08;
    public String A09;
    public String A0A;
    public String A0B;
    public ArrayList A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public final C84783ws A0N;

    public AbstractC91064Mx(AbstractC91064Mx abstractC91064Mx) {
        A01(this);
        this.A0N = abstractC91064Mx.A0N;
        this.A0C = abstractC91064Mx.A0C;
        this.A06 = abstractC91064Mx.A06;
        this.A00 = abstractC91064Mx.A00;
        this.A02 = abstractC91064Mx.A02;
        this.A0J = abstractC91064Mx.A0J;
        this.A0H = abstractC91064Mx.A0H;
        this.A09 = abstractC91064Mx.A09;
        this.A0A = abstractC91064Mx.A0A;
        this.A03 = abstractC91064Mx.A03;
        this.A04 = abstractC91064Mx.A04;
        this.A0E = abstractC91064Mx.A0E;
        this.A0L = abstractC91064Mx.A0L;
        this.A0I = abstractC91064Mx.A0I;
        this.A05 = abstractC91064Mx.A05;
        this.A07 = abstractC91064Mx.A07;
        this.A0G = abstractC91064Mx.A0G;
    }

    public static void A01(AbstractC91064Mx abstractC91064Mx) {
        abstractC91064Mx.A0C = new ArrayList();
        abstractC91064Mx.A06 = new C06A(0);
        abstractC91064Mx.A00 = -1;
        abstractC91064Mx.A02 = 0;
        abstractC91064Mx.A0J = false;
        abstractC91064Mx.A0H = false;
        abstractC91064Mx.A09 = "";
        abstractC91064Mx.A08 = EnumC84823wx.A02;
        abstractC91064Mx.A07 = null;
        abstractC91064Mx.A01 = 0;
        abstractC91064Mx.A0B = "";
        abstractC91064Mx.A0G = false;
        abstractC91064Mx.A0M = false;
        abstractC91064Mx.A03 = 0L;
        abstractC91064Mx.A04 = 604800000L;
        abstractC91064Mx.A0F = true;
        abstractC91064Mx.A0D = false;
        abstractC91064Mx.A0E = false;
        abstractC91064Mx.A0I = false;
        abstractC91064Mx.A0L = false;
        abstractC91064Mx.A0K = false;
    }

    public C84783ws A03() {
        return this.A0N;
    }

    public void A04(int i) {
        if (i <= -1) {
            i = -1;
        }
        this.A00 = i;
    }

    public void A05(C92254Sz c92254Sz) {
        this.A0N.A0D = c92254Sz;
    }

    public void A06(C92234Sw c92234Sw) {
        this.A0N.A0E = c92234Sw;
    }

    public void A07(String str, String str2) {
        C06A c06a = this.A06;
        if (str2 != null) {
            c06a.put(str, str2);
        } else {
            c06a.remove(str);
        }
    }

    public void A08(boolean z) {
        this.A0D = true;
        this.A0F = z;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx enableStreamBatching() {
        this.A0K = true;
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public Map getAdaptiveFetchClientParams() {
        return this.A05;
    }

    @Override // p000X.InterfaceC89604Fx
    public String getAdditionalCacheKeyValue() {
        return "";
    }

    @Override // p000X.InterfaceC89604Fx
    public Map getAdditionalHttpHeaders() {
        return this.A06;
    }

    @Override // p000X.InterfaceC89604Fx
    public List getAnalyticTags() {
        return Collections.unmodifiableList(this.A0C);
    }

    @Override // p000X.InterfaceC89604Fx
    public String getClientTraceId() {
        return this.A09;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getDidSetEnsureCacheWrite() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getEnableOfflineCaching() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getEnsureCacheWrite() {
        return this.A0F;
    }

    @Override // p000X.InterfaceC89604Fx
    public long getFreshCacheAgeMs() {
        return this.A03;
    }

    @Override // p000X.InterfaceC89604Fx
    public String getFriendlyName() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getIsStreamBatchingEnabled() {
        return this.A0K;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getMarkHttpRequestAsReplaySafe() {
        return this.A0H;
    }

    @Override // p000X.InterfaceC89604Fx
    public long getMaxToleratedCacheAgeMs() {
        return this.A04;
    }

    @Override // p000X.InterfaceC89604Fx
    public int getNetworkTimeoutSeconds() {
        return this.A00;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getOnlyCacheInitialNetworkResponse() {
        return this.A0I;
    }

    @Override // p000X.InterfaceC89604Fx
    public String getOverrideRequestURL() {
        return this.A08.url;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getParseOnClientExecutor() {
        return this.A0J;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC93174Yd getQuery() {
        return this.A0N;
    }

    @Override // p000X.InterfaceC89604Fx
    public int getRequestPurpose() {
        return this.A01;
    }

    @Override // p000X.InterfaceC89604Fx
    public int getRetryPolicy() {
        return this.A02;
    }

    @Override // p000X.InterfaceC89604Fx
    public String getSequencingKey() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean getTerminateAfterFreshResponse() {
        return this.A0L;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean hasAcsToken() {
        return this.A0N.A0D != null;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean hasOhaiConfig() {
        return this.A0N.A0E != null;
    }

    @Override // p000X.InterfaceC89604Fx
    public boolean isMutation() {
        return this.A0N instanceof C84803wu;
    }

    @Override // p000X.InterfaceC89604Fx
    public Boolean isOhaiStreamed() {
        return Boolean.valueOf(this.A0G);
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setAcsToken(C92254Sz c92254Sz) {
        A05(c92254Sz);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setEnsureCacheWrite(boolean z) {
        A08(false);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setFreshCacheAgeMs(long j) {
        this.A03 = j;
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setMaxToleratedCacheAgeMs(long j) {
        this.A04 = j;
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setNetworkTimeoutSeconds(int i) {
        A04(i);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setOhaiConfig(C92234Sw c92234Sw) {
        A06(c92234Sw);
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public InterfaceC89604Fx setOverrideRequestURL(EnumC84823wx enumC84823wx) {
        this.A08 = enumC84823wx;
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setRequestPurpose(int i) {
        this.A01 = i;
        return this;
    }

    @Override // p000X.InterfaceC89604Fx
    public /* bridge */ /* synthetic */ InterfaceC89604Fx setRetryPolicy(int i) {
        this.A02 = i;
        return this;
    }

    public AbstractC91064Mx(C84783ws c84783ws) {
        A01(this);
        Preconditions.checkNotNull(c84783ws);
        this.A0N = c84783ws;
        this.A0A = c84783ws.A08;
        synchronized (c84783ws) {
        }
    }
}
