package p000X;

import com.google.common.collect.ImmutableList;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.26W, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C26W {
    public static final ImmutableList A00;
    public static final ImmutableList A01;
    public static final ImmutableList A02;
    public static final ImmutableList A03;
    public static final ImmutableList A04;
    public static final ImmutableList A05;
    public static final /* synthetic */ EnumEntries A06;
    public static final /* synthetic */ C26W[] A07;
    public static final C26W A08;
    public static final C26W A09;
    public static final C26W A0A;
    public static final C26W A0B;
    public static final C26W A0C;
    public static final C26W A0D;
    public static final C26W A0E;
    public static final C26W A0F;
    public static final C26W A0G;
    public static final C26W A0H;
    public static final C26W A0I;
    public final int dbValue;
    public final String graphQlParamValue;

    static {
        C26W c26w = new C26W(0, 1, "USER", "user");
        A0I = c26w;
        C26W c26w2 = new C26W(1, 2, "UNMATCHED", "unmatched");
        A0H = c26w2;
        C26W c26w3 = new C26W(2, 3, "PAGE", "page");
        A0C = c26w3;
        C26W c26w4 = new C26W(3, 4, "UNAVAILABLE_MESSAGING_ACTOR", "UnavailableMessagingActor");
        A0G = c26w4;
        C26W c26w5 = new C26W(4, 5, "REDUCED_MESSAGING_ACTOR", "ReducedMessagingActor");
        A0F = c26w5;
        C26W c26w6 = new C26W(5, 6, "PARENT_APPROVED_USER", "NeoApprovedUser");
        A0D = c26w6;
        C26W c26w7 = new C26W(6, 7, "INSTAGRAM_USER", "InstagramMessagingUser");
        A09 = c26w7;
        C26W c26w8 = new C26W(7, 8, "PROXY_OCULUS_USER", "ProxyOculusUser");
        A0E = c26w8;
        C26W c26w9 = new C26W(8, 9, "GENERATIVE_AI_BOT", "AiBot");
        A08 = c26w9;
        C26W c26w10 = new C26W(9, 10, "META_MANAGED_GENERATIVE_AI_BOT", "XFBMSGRMetaManagedGenerativeAIBot");
        A0A = c26w10;
        C26W c26w11 = new C26W(10, 11, "MSGR_MESSAGING_USER_CREATED_GEN_AI_BOT", "XFBMSGRMessagingUserCreatedGenAIBot");
        A0B = c26w11;
        C26W[] c26wArr = {c26w, c26w2, c26w3, c26w4, c26w5, c26w6, c26w7, c26w8, c26w9, c26w10, c26w11};
        A07 = c26wArr;
        A06 = AbstractC269016z.A00(c26wArr);
        ImmutableList immutableListM418of = ImmutableList.m418of((Object) c26w, (Object) c26w2, (Object) c26w3, (Object) c26w4, (Object) c26w5, (Object) c26w6, (Object) c26w7, (Object) c26w9);
        C24750yX.A0C(immutableListM418of);
        A00 = immutableListM418of;
        ImmutableList immutableListM417of = ImmutableList.m417of((Object) c26w, (Object) c26w2, (Object) c26w4, (Object) c26w5, (Object) c26w6, (Object) c26w7, (Object) c26w9);
        C24750yX.A0C(immutableListM417of);
        A01 = immutableListM417of;
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) c26w, (Object) c26w2);
        C24750yX.A0C(immutableListM412of);
        A05 = immutableListM412of;
        ImmutableList immutableListM414of = ImmutableList.m414of((Object) c26w, (Object) c26w2, (Object) c26w7, (Object) c26w9);
        C24750yX.A0C(immutableListM414of);
        A04 = immutableListM414of;
        ImmutableList immutableListM414of2 = ImmutableList.m414of((Object) c26w, (Object) c26w4, (Object) c26w5, (Object) c26w6);
        C24750yX.A0C(immutableListM414of2);
        A03 = immutableListM414of2;
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) c26w, (Object) c26w4, (Object) c26w5);
        C24750yX.A0C(immutableListM413of);
        A02 = immutableListM413of;
    }

    public C26W(int i, int i2, String str, String str2) {
        this.graphQlParamValue = str2;
        this.dbValue = i2;
    }

    public static C26W valueOf(String str) {
        return (C26W) Enum.valueOf(C26W.class, str);
    }

    public static C26W[] values() {
        return (C26W[]) A07.clone();
    }
}
