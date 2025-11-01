package p000X;

import com.facebook.common.util.TriState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.56K, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C56K {
    public static final C56K A08 = new C56K(TriState.UNSET, null, C0RG.A01, 0, 0, 0, -1, false);
    public long A00;
    public long A01;
    public final int A02;
    public final long A03;
    public final TriState A04;
    public final ImmutableMap A05;
    public final Integer A06;
    public final boolean A07;

    public C56K(TriState triState, ImmutableMap immutableMap, Integer num, int i, long j, long j2, long j3, boolean z) {
        this.A06 = num;
        this.A03 = j3;
        this.A07 = z;
        this.A04 = triState;
        this.A02 = i;
        this.A00 = j;
        this.A01 = j2;
        this.A05 = immutableMap == null ? RegularImmutableMap.A03 : immutableMap;
    }

    @NeverInline
    public boolean A00(ThreadKey threadKey) {
        if (threadKey != null) {
            return this.A05.containsKey(threadKey) || ThreadKey.A0k(threadKey);
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C56K c56k = (C56K) obj;
                if (this.A07 != c56k.A07 || this.A06 != c56k.A06 || this.A03 != c56k.A03 || this.A02 != c56k.A02 || this.A04 != c56k.A04 || this.A00 != c56k.A00 || this.A01 != c56k.A01 || !this.A05.equals(c56k.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A06.intValue() != 0 ? "NONE" : MessageAvailabilityResponseId$Companion.AVAILABLE, Long.valueOf(this.A03), Boolean.valueOf(this.A07), this.A04, Long.valueOf(this.A00), Long.valueOf(this.A01), this.A05});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Availability: ");
        sb.append(this.A06.intValue() != 0 ? "NONE" : MessageAvailabilityResponseId$Companion.AVAILABLE);
        sb.append(", LastActiveTimeMs: ");
        sb.append(this.A03);
        sb.append(", HasMobile: ");
        sb.append(this.A07);
        sb.append(", IsOnMessenger: ");
        sb.append(this.A04);
        sb.append(", AllCapabilities: ");
        sb.append(this.A00);
        sb.append(", AlohaProxyUserId: ");
        sb.append(this.A01);
        sb.append(", Typing in threads:");
        sb.append(this.A05);
        return sb.toString();
    }
}
