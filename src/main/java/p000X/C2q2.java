package p000X;

import android.os.SystemClock;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;
import com.google.common.base.Absent;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;

/* renamed from: X.2q2 */
/* loaded from: classes2.dex */
public final class C2q2 {
    public static final AtomicInteger A0H = new AtomicInteger(0);
    public int A00;
    public int A01;
    public long A03;
    public long A04;
    public CallerContext A05;
    public RequestPriority A07;
    public C4M1 A0A;
    public Map A0C;
    public Map A0D;
    public final String A0E;
    public final ResponseHandler A0F;
    public final HttpUriRequest A0G;
    public int A02 = A0H.incrementAndGet();
    public C61242q8 A06 = new C61242q8();
    public Integer A0B = C0RG.A00;
    public EnumC61472qa A08 = EnumC61472qa.A0D;
    public EnumC61312qG A09 = EnumC61312qG.A04;

    public C2q2(String str, ResponseHandler responseHandler, HttpUriRequest httpUriRequest) {
        this.A0G = httpUriRequest;
        this.A0E = str;
        this.A0F = responseHandler;
    }

    public final C61402qR A00() {
        if (this.A03 == 0) {
            this.A03 = SystemClock.uptimeMillis();
        }
        RequestPriority requestPriority = this.A07;
        if (requestPriority != null) {
            this.A06.A00 = requestPriority;
        }
        HttpUriRequest httpUriRequest = this.A0G;
        String str = this.A0E;
        CallerContext callerContext = this.A05;
        ResponseHandler responseHandler = this.A0F;
        C61242q8 c61242q8 = this.A06;
        Integer num = this.A0B;
        int i = this.A02;
        long j = this.A03;
        Absent absent = Absent.INSTANCE;
        C24750yX.A0C(absent);
        long j2 = this.A04;
        return new C61402qR(callerContext, c61242q8, null, this.A08, this.A09, this.A0A, absent, num, str, this.A0D, this.A0C, responseHandler, httpUriRequest, i, this.A01, this.A00, -1, j, j2, true);
    }

    public final void A01(Integer num) {
        C24750yX.A0G(num, 0);
        this.A0B = num;
    }
}
