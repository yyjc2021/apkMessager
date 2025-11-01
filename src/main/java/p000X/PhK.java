package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PhK {
    public static final /* synthetic */ PhK[] A00;
    public static final PhK A01;
    public static final PhK A02;
    public static final PhK A03;
    public static final PhK A04;
    public static final PhK A05;
    public static final PhK A06;
    public static final PhK A07;
    public static final PhK A08;
    public static final PhK A09;
    public static final PhK A0A;
    public static final PhK A0B;
    public static final PhK A0C;
    public static final PhK A0D;
    public static final PhK A0E;
    public static final PhK A0F;
    public static final PhK A0G;
    public static final PhK A0H;
    public static final PhK A0I;
    public static final PhK A0J;
    public static final PhK A0K;
    public static final PhK A0L;
    public static final PhK A0M;
    public static final PhK A0N;
    public static final PhK A0O;
    public static final PhK A0P;
    public static final PhK A0Q;
    public static final PhK A0R;
    public static final PhK A0S;
    public static final PhK A0T;
    public static final PhK A0U;
    public final String serverValue;

    static {
        PhK phK = new PhK("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0, "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
        A0U = phK;
        PhK phK2 = new PhK("CONTINUE_CONVERSATION", 1, "CONTINUE_CONVERSATION");
        A01 = phK2;
        PhK phK3 = new PhK("EVERGREEN", 2, "EVERGREEN");
        A02 = phK3;
        PhK phK4 = new PhK("FOR_YOU", 3, "FOR_YOU");
        A03 = phK4;
        PhK phK5 = new PhK("GAMES", 4, "GAMES");
        A04 = phK5;
        PhK phK6 = new PhK("GENERATED_RANKED", 5, "GENERATED_RANKED");
        A05 = phK6;
        PhK phK7 = new PhK("GENERATED_RANKED_LEARN", 6, "GENERATED_RANKED_LEARN");
        A06 = phK7;
        PhK phK8 = new PhK("GENERATED_RANKED_LEARN_AND_TRENDS", 7, "GENERATED_RANKED_LEARN_AND_TRENDS");
        A07 = phK8;
        PhK phK9 = new PhK("GENERATED_RANKED_LEARN_V2", 8, "GENERATED_RANKED_LEARN_V2");
        A08 = phK9;
        PhK phK10 = new PhK("GENERATED_RANKED_LOCATION", 9, "GENERATED_RANKED_LOCATION");
        A09 = phK10;
        PhK phK11 = new PhK("GENERATED_RANKED_SUPPORT", 10, "GENERATED_RANKED_SUPPORT");
        A0A = phK11;
        PhK phK12 = new PhK("GENERATED_RANKED_TENDS", 11, "GENERATED_RANKED_TENDS");
        A0B = phK12;
        PhK phK13 = new PhK("GENERATED_RANKED_TOP", 12, "GENERATED_RANKED_TOP");
        A0C = phK13;
        PhK phK14 = new PhK("GENERATED_RANKED_V2", 13, "GENERATED_RANKED_V2");
        A0D = phK14;
        PhK phK15 = new PhK("HEALTH_AND_WELLNESS", 14, "HEALTH_AND_WELLNESS");
        A0E = phK15;
        PhK phK16 = new PhK("HOMEWORK_HELP", 15, "HOMEWORK_HELP");
        A0F = phK16;
        PhK phK17 = new PhK("HUMOR", 16, "HUMOR");
        A0G = phK17;
        PhK phK18 = new PhK("HUMOR_AND_ROLEPLAY", 17, "HUMOR_AND_ROLEPLAY");
        A0H = phK18;
        PhK phK19 = new PhK("INFO_GATHERING", 18, "INFO_GATHERING");
        A0I = phK19;
        PhK phK20 = new PhK("INJECTED_PROMPTS", 19, "INJECTED_PROMPTS");
        A0J = phK20;
        PhK phK21 = new PhK("LATEST_NEWS", 20, "LATEST_NEWS");
        A0K = phK21;
        PhK phK22 = new PhK("LEARN", 21, "LEARN");
        A0L = phK22;
        PhK phK23 = new PhK("MEDIA_GRID", 22, "MEDIA_GRID");
        A0M = phK23;
        PhK phK24 = new PhK("PLAN", 23, "PLAN");
        A0N = phK24;
        PhK phK25 = new PhK("ROLEPLAY", 24, "ROLEPLAY");
        A0O = phK25;
        PhK phK26 = new PhK("STATIC_AND_GENERATED_MIXED", 25, "STATIC_AND_GENERATED_MIXED");
        A0P = phK26;
        PhK phK27 = new PhK("SUPPORT_AND_ADVICE", 26, "SUPPORT_AND_ADVICE");
        A0Q = phK27;
        PhK phK28 = new PhK("SYSTEM_PROMPT_MODES", 27, "SYSTEM_PROMPT_MODES");
        A0R = phK28;
        PhK phK29 = new PhK("TEST", 28, "TEST");
        A0S = phK29;
        PhK phK30 = new PhK(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 29, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        A0T = phK30;
        PhK[] phKArr = new PhK[31];
        System.arraycopy(new PhK[]{phK28, phK29, phK30, new PhK("VIDEO_REMIX", 30, "VIDEO_REMIX")}, C18O.A1X(new PhK[]{phK, phK2, phK3, phK4, phK5, phK6, phK7, phK8, phK9, phK10, phK11, phK12, phK13, phK14, phK15, phK16, phK17, phK18, phK19, phK20, phK21, phK22, phK23, phK24, phK25, phK26, phK27}, phKArr) ? 1 : 0, phKArr, 27, 4);
        A00 = phKArr;
    }

    public PhK(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static PhK valueOf(String str) {
        return (PhK) Enum.valueOf(PhK.class, str);
    }

    public static PhK[] values() {
        return (PhK[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
