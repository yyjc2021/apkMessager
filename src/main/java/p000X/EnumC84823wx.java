package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC84823wx {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC84823wx[] A01;
    public static final EnumC84823wx A02;
    public static final EnumC84823wx A03;
    public static final EnumC84823wx A04;
    public static final EnumC84823wx A05;
    public static final EnumC84823wx A06;
    public static final EnumC84823wx A07;
    public static final EnumC84823wx A08;
    public final String url;

    static {
        EnumC84823wx enumC84823wx = new EnumC84823wx("NONE", 0, "");
        A02 = enumC84823wx;
        EnumC84823wx enumC84823wx2 = new EnumC84823wx("X_GRAPH_FACEBOOK_GRAPHQL_URL", 1, "https://graph-www.facebook.com/graphql");
        A04 = enumC84823wx2;
        EnumC84823wx enumC84823wx3 = new EnumC84823wx("X_GRAPH_FACEBOOK_ZERO_RATING_BOOTSTRAP_URL", 2, "https://b-graph.facebook.com/graphql");
        A05 = enumC84823wx3;
        EnumC84823wx enumC84823wx4 = new EnumC84823wx("X_GRAPH_OCULUS_GRAPHQL_URL", 3, "https://graph.oculus.com/graphql");
        A07 = enumC84823wx4;
        EnumC84823wx enumC84823wx5 = new EnumC84823wx("X_GRAPH_PAYMENTS_GRAPHQL_URL", 4, "https://payments-graph.facebook.com/graphql");
        A08 = enumC84823wx5;
        EnumC84823wx enumC84823wx6 = new EnumC84823wx("X_GRAPH_FACEBOOK_GENAI_GRAPHQL_URL", 5, "https://genai-graph.facebook.com/graphql");
        A03 = enumC84823wx6;
        EnumC84823wx enumC84823wx7 = new EnumC84823wx("X_GRAPH_INSTAGRAM_GENAI_GRAPHQL_URL", 6, "https://genai-graph.instagram.com/graphql_www");
        A06 = enumC84823wx7;
        EnumC84823wx[] enumC84823wxArr = {enumC84823wx, enumC84823wx2, enumC84823wx3, enumC84823wx4, enumC84823wx5, enumC84823wx6, enumC84823wx7, new EnumC84823wx("X_GRAPH_INSTAGRAM_PAYMENTS_GRAPHQL_URL", 7, "https://payments-graph.instagram.com/graphql_www")};
        A01 = enumC84823wxArr;
        A00 = AbstractC269016z.A00(enumC84823wxArr);
    }

    public EnumC84823wx(String str, int i, String str2) {
        this.url = str2;
    }

    public static EnumC84823wx valueOf(String str) {
        return (EnumC84823wx) Enum.valueOf(EnumC84823wx.class, str);
    }

    public static EnumC84823wx[] values() {
        return (EnumC84823wx[]) A01.clone();
    }
}
