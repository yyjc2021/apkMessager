package p000X;

import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2M9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2M9 {
    public static final /* synthetic */ C2M9[] A00;
    public static final C2M9 A01;
    public static final C2M9 A02;
    public static final C2M9 A03;
    public static final C2M9 A04;
    public static final C2M9 A05;

    @Deprecated
    public static final C2M9 A06;

    @Deprecated
    public static final C2M9 A07;
    public static final C2M9 A08;
    public static final C2M9 A09;
    public static final C2M9 A0A;

    @Deprecated
    public static final C2M9 A0B;
    public static final C2M9 A0C;
    public static final C2M9 A0D;
    public static final C2M9 A0E;
    public static final C2M9 A0F;
    public static final C2M9 A0G;
    public static final C2M9 A0H;
    public static final C2M9 A0I;
    public static final C2M9 A0J;
    public static final C2M9 A0K;
    public static final C2M9 A0L;
    public static final C2M9 A0M;
    public static final C2M9 A0N;
    public static final C2M9 A0O;
    public static final C2M9 A0P;
    public static final C2M9 A0Q;

    @Deprecated
    public static final C2M9 A0R;
    public static final C2M9 A0S;

    @Deprecated
    public static final C2M9 A0T;

    static {
        C2M9 c2m9 = new C2M9("ONE_TO_ONE", 0);
        A0M = c2m9;
        C2M9 c2m92 = new C2M9("GROUP", 1);
        A0D = c2m92;
        C2M9 c2m93 = new C2M9("FOLDER", 2);
        A0C = c2m93;
        C2M9 c2m94 = new C2M9("TINCAN_MULTI_ENDPOINT", 3);
        A0T = c2m94;
        C2M9 c2m95 = new C2M9("PENDING_THREAD", 4);
        A0P = c2m95;
        C2M9 c2m96 = new C2M9("PENDING_GENERAL_THREAD", 5);
        A0O = c2m96;
        C2M9 c2m97 = new C2M9("SMS", 6);
        A0R = c2m97;
        C2M9 c2m98 = new C2M9("OPTIMISTIC_GROUP_THREAD", 7);
        A0N = c2m98;
        C2M9 c2m99 = new C2M9("MONTAGE", 8);
        A0J = c2m99;
        C2M9 c2m910 = new C2M9("ENCRYPTED_ONE_TO_ONE_DISAPPEARING", 9);
        A0B = c2m910;
        C2M9 c2m911 = new C2M9("CARRIER_MESSAGING_ONE_TO_ONE", 10);
        A07 = c2m911;
        C2M9 c2m912 = new C2M9("CARRIER_MESSAGING_GROUP", 11);
        A06 = c2m912;
        C2M9 c2m913 = new C2M9("ADVANCED_CRYPTO_ONE_TO_ONE", 12);
        A02 = c2m913;
        C2M9 c2m914 = new C2M9("ADVANCED_CRYPTO_GROUP", 13);
        A01 = c2m914;
        C2M9 c2m915 = new C2M9("OCCAMADILLO_ONE_TO_ONE", 14);
        A0L = c2m915;
        C2M9 c2m916 = new C2M9("OCCAMADILLO_GROUP", 15);
        A0K = c2m916;
        C2M9 c2m917 = new C2M9("COMMUNITY_CHANNEL", 16);
        A09 = c2m917;
        C2M9 c2m918 = new C2M9("COMMUNITY_ANNOUNCEMENT_CHANNEL", 17);
        A08 = c2m918;
        C2M9 c2m919 = new C2M9("SOCIAL_CHANNEL", 18);
        A0S = c2m919;
        C2M9 c2m920 = new C2M9("BROADCAST_CHANNEL", 19);
        A05 = c2m920;
        C2M9 c2m921 = new C2M9("COMMUNITY_SUB_THREAD", 20);
        A0A = c2m921;
        C2M9 c2m922 = new C2M9("AI_BOT", 21);
        A03 = c2m922;
        C2M9 c2m923 = new C2M9("INTEROP_ONE_TO_ONE", 22);
        A0G = c2m923;
        C2M9 c2m924 = new C2M9("MARKETPLACE", 23);
        A0H = c2m924;
        C2M9 c2m925 = new C2M9("GROUP_WITH_AI_BOT", 24);
        A0E = c2m925;
        C2M9 c2m926 = new C2M9("BIZ_AI_AGENT", 25);
        A04 = c2m926;
        C2M9 c2m927 = new C2M9(PaymentDetailChangeTypes$Companion.PHONE_NUMBER, 26);
        A0Q = c2m927;
        C2M9 c2m928 = new C2M9("INTEROP_GROUP", 27);
        A0F = c2m928;
        C2M9 c2m929 = new C2M9("MK_PARENT_THREAD", 28);
        A0I = c2m929;
        C2M9[] c2m9Arr = new C2M9[29];
        System.arraycopy(new C2M9[]{c2m9, c2m92, c2m93, c2m94, c2m95, c2m96, c2m97, c2m98, c2m99, c2m910, c2m911, c2m912, c2m913, c2m914, c2m915, c2m916, c2m917, c2m918, c2m919, c2m920, c2m921, c2m922, c2m923, c2m924, c2m925, c2m926, c2m927}, 0, c2m9Arr, 0, 27);
        System.arraycopy(new C2M9[]{c2m928, c2m929}, 0, c2m9Arr, 27, 2);
        A00 = c2m9Arr;
    }

    public C2M9(String str, int i) {
    }

    public static C2M9 valueOf(String str) {
        return (C2M9) Enum.valueOf(C2M9.class, str);
    }

    public static C2M9[] values() {
        return (C2M9[]) A00.clone();
    }
}
