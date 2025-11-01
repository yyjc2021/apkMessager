package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class GRQ {
    public static final Long A06 = 6000L;
    public final Fv8 A03 = (Fv8) C272118f.A01(LocationComponentCompassEngine.SENSOR_DELAY_MICROS);
    public final MessagingPerformanceLogger A05 = (MessagingPerformanceLogger) C272118f.A01(66918);
    public final C0M4 A01 = C271918d.A00(100813);
    public final C0M4 A02 = C271918d.A00(100031);
    public final C0M4 A04 = C271818c.A00(67424);
    public final C0M4 A00 = C271818c.A00(100399);

    /* JADX WARN: Removed duplicated region for block: B:53:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MontageCard A00(Message message) {
        boolean z;
        Object[] objArr;
        String str;
        ParticipantInfo participantInfo = message.A0L;
        Preconditions.checkNotNull(participantInfo);
        String str2 = participantInfo.A0D.A00;
        ImmutableList immutableList = message.A18;
        if (immutableList.isEmpty() || AbstractC93734aB.A0r(immutableList, 0).A0R != C5VO.A0I) {
            ImmutableList immutableList2 = message.A10;
            z = (immutableList2.isEmpty() || ECF.A0j(immutableList2, 0).A08 == null) ? false : true;
        }
        Long lValueOf = 0L;
        if (z) {
            if (immutableList.isEmpty()) {
                ImmutableList immutableList3 = message.A10;
                if (!immutableList3.isEmpty()) {
                    long j = ECF.A0j(immutableList3, 0).A08.A02;
                    lValueOf = Long.valueOf(j);
                    if (j < 0) {
                        objArr = new Object[]{lValueOf};
                        str = "T220997690 getAttachments getDurationMs is negative %d";
                        C18960nH.A0O("MessageMontageHandler", str, objArr);
                    }
                }
            } else {
                long j2 = AbstractC93734aB.A0r(immutableList, 0).A08;
                lValueOf = Long.valueOf(j2);
                if (j2 < 0) {
                    objArr = new Object[]{lValueOf};
                    str = "getSentMediaAttachments mediaDurationMs is negative %d";
                    C18960nH.A0O("MessageMontageHandler", str, objArr);
                }
            }
        }
        UserKey userKey = participantInfo.A0G;
        if (userKey == null) {
            C2N6.A07(userKey, "userKey");
            throw C0RU.createAndThrow();
        }
        if (str2 == null) {
            str2 = "";
        }
        MontageUser montageUser = new MontageUser(userKey, str2, 0L);
        ThreadKey threadKey = message.A0V;
        Preconditions.checkNotNull(threadKey);
        long jA0w = threadKey.A0w();
        String str3 = message.A1f;
        Preconditions.checkNotNull(str3);
        long j3 = message.A05;
        String str4 = message.A1n;
        ImmutableList immutableList4 = message.A15;
        MontageAttributionData montageAttributionData = message.A0W;
        ImmutableList immutableList5 = message.A10;
        String str5 = message.A1q;
        String str6 = message.A1i;
        Long l = message.A1V;
        String str7 = message.A1w;
        ContentAppAttribution contentAppAttribution = message.A0A;
        EnumC54922cc enumC54922cc = z ? EnumC54922cc.A06 : EnumC54922cc.A03;
        ImmutableMap immutableMap = message.A1C;
        if (!z) {
            lValueOf = A06;
        }
        long jLongValue = lValueOf.longValue();
        String strA13 = AbstractC93734aB.A13(message);
        return new MontageCard(contentAppAttribution, message, enumC54922cc, montageUser, montageAttributionData, null, immutableList4, immutableList5, immutableList, null, immutableMap, null, l, str3, str4, null, str5, str6, strA13 != null ? strA13 : null, str7, 1, 0, jA0w, j3, jLongValue, false, true, false, false, false);
    }

    public static void A01(FbUserSession fbUserSession, C5QV c5qv, Message message, GRQ grq, NavigationTrigger navigationTrigger, String str) {
        ImmutableList immutableListM411of;
        String str2;
        C34210GCq c34210GCq;
        String str3 = message.A1q;
        if (str3 != null) {
            grq.A05.A0l(str3);
        }
        grq.A04.get();
        C64N c64n = (C64N) C1C7.A04(fbUserSession, 98407);
        ParticipantInfo participantInfo = message.A0L;
        Preconditions.checkNotNull(participantInfo);
        UserKey userKey = participantInfo.A0G;
        MontageBucketInfo montageBucketInfoA04 = c64n.A04(userKey);
        MontageCard montageCardA00 = A00(message);
        if (montageBucketInfoA04 == null) {
            HashSet hashSetA12 = ECH.A12();
            immutableListM411of = ImmutableList.m411of((Object) montageCardA00);
            str2 = "cards";
            if (immutableListM411of != null) {
                MontageBucketInfo montageBucketInfo = new MontageBucketInfo(immutableListM411of, null, hashSetA12, 1, 0L, false);
                MontageBucketPreview montageBucketPreviewA01 = MontageBucketPreview.A0H.A01(montageCardA00, null, 1, false, true);
                c34210GCq = new C34210GCq();
                c34210GCq.A03 = userKey;
                c34210GCq.A01 = montageBucketInfo;
                c34210GCq.A02 = montageBucketPreviewA01;
                c34210GCq.A04 = true;
                c64n.A09(c34210GCq.A00());
            }
            C2N6.A07(immutableListM411of, str2);
            throw C0RU.createAndThrow();
        }
        ImmutableList immutableList = montageBucketInfoA04.A02;
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) montageCardA00);
        builder.addAll(immutableList);
        new HashSet();
        boolean z = montageBucketInfoA04.A05;
        long j = montageBucketInfoA04.A01;
        int i = montageBucketInfoA04.A00;
        ImmutableList immutableList2 = montageBucketInfoA04.A03;
        HashSet hashSetA0y = C18N.A0y(montageBucketInfoA04.A04);
        immutableListM411of = builder.build();
        str2 = "cards";
        if (immutableListM411of != null) {
            MontageBucketInfo montageBucketInfo2 = new MontageBucketInfo(immutableListM411of, immutableList2, hashSetA0y, i, j, z);
            C32746Faj c32746FajA05 = c64n.A05(montageBucketInfo2.A01);
            if (c32746FajA05 != null) {
                c34210GCq = new C34210GCq();
                c34210GCq.A01(c32746FajA05);
                c34210GCq.A01 = montageBucketInfo2;
                c64n.A09(c34210GCq.A00());
            }
        }
        C2N6.A07(immutableListM411of, str2);
        throw C0RU.createAndThrow();
        ((C5QQ) C1C7.A04(fbUserSession, 49653)).A0O(c5qv, message, navigationTrigger, str);
    }
}
