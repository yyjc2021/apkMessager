package p000X;

import android.os.SystemClock;
import com.facebook.tigon.TigonXplatTailingFileBodyProvider;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import org.apache.http.HttpEntityEnclosingRequest;

/* renamed from: X.3Oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70913Oa implements InterfaceC75603dK {
    public int A00 = 0;
    public long A01 = SystemClock.elapsedRealtime();
    public final /* synthetic */ C61562ql A02;
    public final /* synthetic */ TigonXplatTailingFileBodyProvider A03;
    public final /* synthetic */ HttpEntityEnclosingRequest A04;

    @NeverInline
    public C70913Oa(C61562ql c61562ql, TigonXplatTailingFileBodyProvider tigonXplatTailingFileBodyProvider, HttpEntityEnclosingRequest httpEntityEnclosingRequest) {
        this.A02 = c61562ql;
        this.A03 = tigonXplatTailingFileBodyProvider;
        this.A04 = httpEntityEnclosingRequest;
    }

    @Override // p000X.InterfaceC75603dK
    public void Bvl() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.A00 = (int) (this.A00 + (jElapsedRealtime - this.A01));
        this.A01 = jElapsedRealtime;
        this.A03.close();
        HttpEntityEnclosingRequest httpEntityEnclosingRequest = this.A04;
        long j = this.A00;
        Preconditions.checkNotNull(httpEntityEnclosingRequest);
        httpEntityEnclosingRequest.getParams().setLongParameter("fb_request_tailing_wait_time", j);
    }
}
