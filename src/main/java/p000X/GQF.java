package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.thread.MsysThreadTypeMetadata;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GQF {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Context A03;

    public GQF(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 2);
        this.A03 = context;
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(284);
        this.A02 = C273518x.A00(68565);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if (r1 != 15) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ThreadKey A00(FbUserSession fbUserSession, C2M9 c2m9, Long l, Long l2) {
        if (l2 != null) {
            int iOrdinal = c2m9.ordinal();
            if (iOrdinal != 12) {
                if (iOrdinal != 13) {
                    if (iOrdinal != 14) {
                    }
                }
                return ThreadKey.A01(l2.longValue());
            }
            return ThreadKey.A02(l2.longValue());
        }
        if (l != null) {
            switch (c2m9.ordinal()) {
            }
        }
        return null;
    }

    public static final ImmutableList A01(String str, String str2) {
        ImmutableList.Builder builder = ImmutableList.builder();
        HashMap mapA0w = AnonymousClass001.A0w();
        String[] strArrSplit = TextUtils.split(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        C24750yX.A0C(strArrSplit);
        String[] strArrSplit2 = str2 != null ? TextUtils.split(str2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1) : null;
        int length = strArrSplit.length;
        int i = 0;
        while (i < length) {
            if (!mapA0w.containsKey(strArrSplit[i])) {
                C2ME c2me = new C2ME();
                AbstractC40221pF abstractC40221pF = ParticipantInfo.A0R;
                C1CS c1cs = C1CS.A05;
                C79113lz c79113lzA0l = ECF.A0l();
                c79113lzA0l.A0C = c1cs;
                ECF.A1T(c79113lzA0l, EnumC27841Bf.FACEBOOK, strArrSplit[i]);
                c79113lzA0l.A0E = (strArrSplit2 == null || strArrSplit2.length <= i) ? "" : strArrSplit2[i];
                c79113lzA0l.A08 = C1CR.A03;
                mapA0w.put(strArrSplit[i], ECI.A0Q(c79113lzA0l, c2me));
            }
            i++;
        }
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Object objA0g = C18P.A0g(itA10);
            if (objA0g == null) {
                throw AnonymousClass001.A0O();
            }
            builder.add(objA0g);
        }
        return C1C4.A01(builder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ThreadSummary A02(C32836Fd3 c32836Fd3) {
        ThreadKey threadKeyA00;
        boolean z;
        String str;
        Long l;
        Integer num = c32836Fd3.A08;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        C2M9 c2m9A00 = ((C2M8) C273418w.A0D(this.A02)).A00(iIntValue);
        if (c2m9A00 == C2M9.A02 || c2m9A00 == C2M9.A01 || c2m9A00 == C2M9.A0K || c2m9A00 == C2M9.A0L) {
            threadKeyA00 = A00(this.A00, c2m9A00, c32836Fd3.A0I, c32836Fd3.A0A);
        } else {
            String str2 = c32836Fd3.A0d;
            if (str2 == null) {
                return null;
            }
            threadKeyA00 = A00(this.A00, c2m9A00, Long.valueOf(str2), null);
        }
        String str3 = c32836Fd3.A0e;
        if (threadKeyA00 == null) {
            return null;
        }
        C2MQ c2mq = new C2MQ();
        c2mq.A0i = threadKeyA00;
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        AnonymousClass289 anonymousClass289 = MsysThreadTypeMetadata.A01;
        MsysThreadTypeMetadata msysThreadTypeMetadata = new MsysThreadTypeMetadata(iIntValue);
        C24750yX.A0G(anonymousClass289, 0);
        C35821gg c35821ggA00 = C35811gf.A00();
        c35821ggA00.A01(anonymousClass289, msysThreadTypeMetadata);
        c2mq.A0B(c35821ggA00.A00());
        c2mq.A1Y = c32836Fd3.A0I;
        c2mq.A26 = String.valueOf(c32836Fd3.A0G);
        c2mq.A0c = EnumC28011By.A0M;
        c2mq.A1s = str3;
        if (iIntValue == 18 || iIntValue == 21 || iIntValue == 23 || iIntValue == 150 || iIntValue == 152) {
            z = true;
        } else {
            z = false;
            if (iIntValue == 154) {
            }
        }
        c2mq.A2W = z;
        if (threadKeyA00.A14() && (l = c32836Fd3.A09) != null) {
            c2mq.A1V = l;
        }
        String str4 = c32836Fd3.A0P;
        if (str4 != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str4);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c2mq.A0R = uriA04;
        }
        String str5 = c32836Fd3.A0c;
        if (str5 != null) {
            c2mq.A1k = str5;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        String str6 = c32836Fd3.A0V;
        if (str6 != null) {
            builder.addAll(AbstractC118585iB.A00((C0C9) C273418w.A0D(this.A01), AbstractC118585iB.A01(str6), AbstractC118585iB.A01(c32836Fd3.A0U)));
        }
        String str7 = c32836Fd3.A0X;
        if (str7 != null) {
            Uri uriA042 = null;
            try {
                uriA042 = C0C4.A04(str7);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            builder.add((Object) uriA042);
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        if (!immutableListA01.isEmpty()) {
            if (threadKeyA00.A17()) {
                c2mq.A0S = (Uri) immutableListA01.get(0);
                c2mq.A0Q = immutableListA01.size() > 1 ? (Uri) immutableListA01.get(1) : null;
            } else if (threadKeyA00.A1L() || threadKeyA00.A1P()) {
                c2mq.A1A = immutableListA01;
            } else if (threadKeyA00.A11() || threadKeyA00.A06 == C2M9.A0K) {
                c2mq.A16 = immutableListA01;
            } else {
                c2mq.A0S = (Uri) immutableListA01.get(0);
            }
        }
        if (immutableListA01.isEmpty() && (str = c32836Fd3.A0O) != null) {
            c2mq.A1A = AbstractC118585iB.A01(str);
        }
        String str8 = c32836Fd3.A0N;
        if (str8 != null) {
            c2mq.A0D(A01(str8, null));
        }
        String str9 = c32836Fd3.A0T;
        if (str9 != null) {
            c2mq.A0D(A01(str9, null));
        }
        Long l2 = c32836Fd3.A0J;
        if ((l2 != null && !threadKeyA00.A12()) || (l2 = c32836Fd3.A0C) != null) {
            c2mq.A13 = Capabilities.A01.A03(new long[]{l2.longValue()});
        }
        c2mq.A2L = c32836Fd3.A0g;
        c2mq.A1M = c32836Fd3.A02;
        c2mq.A20 = c32836Fd3.A0Y;
        Double d = c32836Fd3.A03;
        if (d != null) {
            c2mq.A00 = (float) d.doubleValue();
        }
        return ECF.A0q(c2mq);
    }
}
