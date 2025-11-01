package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rtc.interfaces.CallSurfaceLoggingParams;
import com.facebook.rtc.interfaces.RoomsJoinOptions;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.8zD */
/* loaded from: classes5.dex */
public final class C191148zD {
    public long A00;
    public ThreadKey A01;
    public CallSurfaceLoggingParams A02;
    public RoomsJoinOptions A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public ImmutableMap A07;
    public Integer A08;
    public Long A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public Set A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;

    public C191148zD(RtcCallStartParams rtcCallStartParams) {
        this.A0I = AnonymousClass001.A0x();
        if (rtcCallStartParams == null) {
            C2N6.A06(rtcCallStartParams);
            throw C0RU.createAndThrow();
        }
        this.A04 = rtcCallStartParams.A04;
        this.A07 = rtcCallStartParams.A07;
        this.A0A = rtcCallStartParams.A0A;
        this.A02 = rtcCallStartParams.A02;
        this.A08 = rtcCallStartParams.A08;
        this.A0B = rtcCallStartParams.A0B;
        this.A05 = rtcCallStartParams.A05;
        this.A0C = rtcCallStartParams.A0C;
        this.A0D = rtcCallStartParams.A0D;
        this.A0J = rtcCallStartParams.A0J;
        this.A0K = rtcCallStartParams.A0K;
        this.A0L = rtcCallStartParams.A0L;
        this.A0M = rtcCallStartParams.A0M;
        this.A0E = rtcCallStartParams.A0E;
        this.A0F = rtcCallStartParams.A0F;
        this.A06 = rtcCallStartParams.A06;
        this.A00 = rtcCallStartParams.A00;
        this.A03 = rtcCallStartParams.A03;
        this.A0G = rtcCallStartParams.A0G;
        this.A0N = rtcCallStartParams.A0N;
        this.A0O = rtcCallStartParams.A0O;
        this.A0P = rtcCallStartParams.A0P;
        this.A0Q = rtcCallStartParams.A0Q;
        this.A0R = rtcCallStartParams.A0R;
        this.A09 = rtcCallStartParams.A09;
        this.A01 = rtcCallStartParams.A01;
        this.A0H = rtcCallStartParams.A0H;
        this.A0I = C18N.A0y(rtcCallStartParams.A0I);
    }

    @NeverInline
    public void A00(ImmutableList immutableList) {
        this.A04 = immutableList;
        if (immutableList != null) {
            return;
        }
        C2N6.A07(immutableList, "allParticipants");
        throw C0RU.createAndThrow();
    }

    public void A01(Integer num) {
        this.A08 = num;
        if (this.A0I.contains("callType")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A0I);
        this.A0I = hashSetA0y;
        hashSetA0y.add("callType");
    }

    public void A02(String str) {
        this.A0B = str;
        if (this.A0I.contains("connectFunnelOrigin")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A0I);
        this.A0I = hashSetA0y;
        hashSetA0y.add("connectFunnelOrigin");
    }

    public C191148zD() {
        this.A0I = AnonymousClass001.A0x();
        this.A04 = ImmutableList.m410of();
        this.A05 = ImmutableList.m410of();
        this.A0E = "";
        this.A06 = ImmutableList.m410of();
        this.A0O = true;
        this.A0P = true;
        this.A0H = "";
    }
}
