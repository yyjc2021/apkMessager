package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;
import com.google.common.base.Optional;
import java.util.Map;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;

/* renamed from: X.2qR */
/* loaded from: classes2.dex */
public final class C61402qR {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final CallerContext A06;
    public final C61242q8 A07;
    public final C48S A08;
    public final EnumC61472qa A09;
    public final EnumC61312qG A0A;
    public final C4M1 A0B;
    public final Optional A0C;
    public final Integer A0D;
    public final String A0E;
    public final Map A0F;
    public final Map A0G;
    public final ResponseHandler A0H;
    public final HttpUriRequest A0I;
    public final boolean A0J;

    public /* synthetic */ C61402qR(CallerContext callerContext, C61242q8 c61242q8, C48S c48s, EnumC61472qa enumC61472qa, EnumC61312qG enumC61312qG, C4M1 c4m1, Optional optional, Integer num, String str, Map map, Map map2, ResponseHandler responseHandler, HttpUriRequest httpUriRequest, int i, int i2, int i3, int i4, long j, long j2, boolean z) {
        this.A0I = httpUriRequest;
        this.A0E = str;
        this.A06 = callerContext;
        this.A0H = responseHandler;
        this.A07 = c61242q8;
        this.A0D = num;
        this.A03 = i;
        this.A04 = j;
        this.A0C = optional;
        this.A08 = c48s;
        this.A05 = j2;
        this.A0G = map;
        this.A0F = map2;
        this.A09 = enumC61472qa;
        this.A0A = enumC61312qG;
        this.A0B = c4m1;
        this.A0J = z;
        this.A01 = i2;
        this.A00 = i3;
        this.A02 = i4;
    }

    public static final C2q2 A00(String str, ResponseHandler responseHandler, HttpUriRequest httpUriRequest) {
        return AbstractC85523yc.A00(str, responseHandler, httpUriRequest);
    }

    public final ResponseHandler A01() {
        return this.A0H;
    }

    public final HttpUriRequest A02() {
        return this.A0I;
    }

    public String toString() {
        String strA0G;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A03);
        sbA0k.append(" [");
        RequestPriority requestPriority = this.A07.A00;
        C24750yX.A0C(requestPriority);
        sbA0k.append(requestPriority.ordinal() == 4 ? "?" : C24750yX.A05(requestPriority.name(), 0, 1));
        sbA0k.append("] ");
        sbA0k.append(this.A0E);
        sbA0k.append("__");
        CallerContext callerContext = this.A06;
        if (callerContext != null) {
            strA0G = callerContext.A0G();
            if (AbstractC18130li.A0V(strA0G, ".", false)) {
                strA0G = strA0G.substring(AbstractC18130li.A05(strA0G, '.', strA0G.length() - 1) + 1);
                C24750yX.A0C(strA0G);
            }
            if (AbstractC18130li.A0V(strA0G, "$", false)) {
                strA0G = C24750yX.A05(strA0G, 0, AbstractC18130li.A05(strA0G, '$', strA0G.length() - 1));
            }
        } else {
            strA0G = "Unknown";
        }
        String strA0e = AnonymousClass001.A0e(strA0G, sbA0k);
        C24750yX.A0C(strA0e);
        return strA0e;
    }
}
