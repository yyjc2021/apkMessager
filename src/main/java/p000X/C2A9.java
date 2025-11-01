package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2A9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2A9 {
    public static final ImmutableMap A00;
    public static final /* synthetic */ C2A9[] A01;
    public static final C2A9 A02;
    public static final C2A9 A03;
    public static final C2A9 A04;
    public static final C2A9 A05;
    public static final C2A9 A06;
    public static final C2A9 A07;
    public static final C2A9 A08;
    public static final C2A9 A09;
    public static final C2A9 A0A;
    public static final C2A9 A0B;
    public static final C2A9 A0C;
    public static final C2A9 A0D;
    public static final C2A9 A0E;
    public static final C2A9 A0F;
    public static final C2A9 A0G;
    public static final C2A9 A0H;
    public static final C2A9 A0I;
    public static final C2A9 A0J;
    public static final C2A9 A0K;
    public static final C2A9 A0L;
    public static final C2A9 A0M;
    public static final C2A9 A0N;
    public static final C2A9 A0O;
    public static final C2A9 A0P;
    public static final C2A9 A0Q;
    public static final C2A9 A0R;
    public static final C2A9 A0S;
    public static final C2A9 A0T;
    public static final C2A9 A0U;
    public static final C2A9 A0V;
    public static final C2A9 A0W;
    public final int dbKeyValue;

    static {
        C2A9 c2a9 = new C2A9("BEFORE_FIRST_SENTINEL", 0, -1);
        A05 = c2a9;
        C2A9 c2a92 = new C2A9("REGULAR", 1, 0);
        A0N = c2a92;
        C2A9 c2a93 = new C2A9("ADD_MEMBERS", 2, 1);
        A03 = c2a93;
        C2A9 c2a94 = new C2A9("REMOVE_MEMBERS", 3, 2);
        A0P = c2a94;
        C2A9 c2a95 = new C2A9("SET_NAME", 4, 3);
        A0R = c2a95;
        C2A9 c2a96 = new C2A9("SET_IMAGE", 5, 4);
        A0Q = c2a96;
        C2A9 c2a97 = new C2A9("VIDEO_CALL", 6, 5);
        A0W = c2a97;
        C2A9 c2a98 = new C2A9("MISSED_VIDEO_CALL", 7, 6);
        A0E = c2a98;
        C2A9 c2a99 = new C2A9("REMOVED_IMAGE", 8, 7);
        A0O = c2a99;
        C2A9 c2a910 = new C2A9("ADMIN", 9, 8);
        A04 = c2a910;
        C2A9 c2a911 = new C2A9("CALL_LOG", 10, 9);
        A07 = c2a911;
        C2A9 c2a912 = new C2A9("P2P_PAYMENT", 11, 50);
        A0J = c2a912;
        C2A9 c2a913 = new C2A9("P2P_PAYMENT_CANCELED", 12, 51);
        A0K = c2a913;
        C2A9 c2a914 = new C2A9("P2P_PAYMENT_GROUP", 13, 52);
        A0L = c2a914;
        C2A9 c2a915 = new C2A9("INCOMING_CALL", 14, 100);
        A0C = c2a915;
        C2A9 c2a916 = new C2A9("MISSED_CALL", 15, 101);
        A0D = c2a916;
        C2A9 c2a917 = new C2A9("OUTGOING_CALL", 16, 102);
        A0I = c2a917;
        C2A9 c2a918 = new C2A9("COMMERCE_LINK", 17, MapboxConstants.ANIMATION_DURATION_SHORT);
        A08 = c2a918;
        C2A9 c2a919 = new C2A9("COMMERCE_UNLINK", 18, 151);
        A09 = c2a919;
        C2A9 c2a920 = new C2A9("ACTIVITY_REPLY", 19, 152);
        A02 = c2a920;
        C2A9 c2a921 = new C2A9("TELEPHONE_CALL_LOG", 20, 200);
        A0U = c2a921;
        C2A9 c2a922 = new C2A9("SMS_LOG", 21, 201);
        A0S = c2a922;
        C2A9 c2a923 = new C2A9("SMS_MATCH", 22, 202);
        A0T = c2a923;
        C2A9 c2a924 = new C2A9("GROUP_CALL_LOG", 23, 203);
        A0B = c2a924;
        C2A9 c2a925 = new C2A9("BLOCKED", 24, MapboxConstants.ANIMATION_DURATION);
        A06 = c2a925;
        C2A9 c2a926 = new C2A9("MSYS_TYPING", 25, 400);
        A0H = c2a926;
        C2A9 c2a927 = new C2A9("MSYS_LOAD_MORE_BEFORE", 26, 401);
        A0G = c2a927;
        C2A9 c2a928 = new C2A9("MSYS_LOAD_MORE_AFTER", 27, 402);
        A0F = c2a928;
        C2A9 c2a929 = new C2A9("PENDING_SEND", 28, 900);
        A0M = c2a929;
        C2A9 c2a930 = new C2A9("FAILED_SEND", 29, 901);
        A0A = c2a930;
        C2A9 c2a931 = new C2A9(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 30, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        A0V = c2a931;
        C2A9[] c2a9Arr = new C2A9[31];
        System.arraycopy(new C2A9[]{c2a9, c2a92, c2a93, c2a94, c2a95, c2a96, c2a97, c2a98, c2a99, c2a910, c2a911, c2a912, c2a913, c2a914, c2a915, c2a916, c2a917, c2a918, c2a919, c2a920, c2a921, c2a922, c2a923, c2a924, c2a925, c2a926, c2a927}, 0, c2a9Arr, 0, 27);
        System.arraycopy(new C2A9[]{c2a928, c2a929, c2a930, c2a931}, 0, c2a9Arr, 27, 4);
        A01 = c2a9Arr;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        for (C2A9 c2a932 : values()) {
            builder.put(Integer.valueOf(c2a932.dbKeyValue), c2a932);
        }
        A00 = builder.build();
    }

    public C2A9(String str, int i, int i2) {
        this.dbKeyValue = i2;
    }

    public static C2A9 A00(int i) {
        ImmutableMap immutableMap = A00;
        Integer numValueOf = Integer.valueOf(i);
        Object obj = immutableMap.get(numValueOf);
        if (obj != null) {
            return (C2A9) obj;
        }
        throw AnonymousClass001.A0R(Strings.lenientFormat("Unknown db key value %s", numValueOf));
    }

    public static C2A9 valueOf(String str) {
        return (C2A9) Enum.valueOf(C2A9.class, str);
    }

    public static C2A9[] values() {
        return (C2A9[]) A01.clone();
    }
}
