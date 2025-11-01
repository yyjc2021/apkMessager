package p000X;

import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.23N, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C23N {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C23N[] A01;
    public static final C23N A02;
    public static final C23N A03;
    public static final C23N A04;
    public static final C23N A05;
    public static final C23N A06;
    public static final C23N A07;
    public static final C23N A08;

    static {
        C23N c23n = new C23N(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A08 = c23n;
        C23N c23n2 = new C23N(MessageAvailabilityResponseId$Companion.NOT_AVAILABLE, 1);
        A07 = c23n2;
        C23N c23n3 = new C23N("FB_NETWORK_MANAGER_API", 2);
        A06 = c23n3;
        C23N c23n4 = new C23N("FB_CONNECTIVITY_CHANGE_BROADCAST", 3);
        A05 = c23n4;
        C23N c23n5 = new C23N("AIRPLANE_MODE_CHANGE_BROADCAST", 4);
        A02 = c23n5;
        C23N c23n6 = new C23N("APP_NETCHECKER", 5);
        A03 = c23n6;
        C23N c23n7 = new C23N("CHANNEL_TRACKER_API", 6);
        A04 = c23n7;
        C23N[] c23nArr = {c23n, c23n2, c23n3, c23n4, c23n5, c23n6, c23n7};
        A01 = c23nArr;
        A00 = AbstractC269016z.A00(c23nArr);
    }

    public C23N(String str, int i) {
    }

    public static C23N valueOf(String str) {
        return (C23N) Enum.valueOf(C23N.class, str);
    }

    public static C23N[] values() {
        return (C23N[]) A01.clone();
    }
}
