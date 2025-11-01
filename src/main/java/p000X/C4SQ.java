package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4SQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4SQ implements C4BU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C4SQ[] A01;
    public static final C4SQ A02;
    public static final C4SQ A03;
    public static final C4SQ A04;
    public static final C4SQ A05;
    public static final C4SQ A06;
    public static final C4SQ A07;
    public static final C4SQ A08;
    public static final C4SQ A09;
    public static final C4SQ A0A;
    public static final C4SQ A0B;
    public static final C4SQ A0C;
    public final String _loggingName;

    static {
        C4SQ c4sq = new C4SQ("ABANDON", 0, "abandon");
        A02 = c4sq;
        C4SQ c4sq2 = new C4SQ("SEND", 1, "send");
        A0B = c4sq2;
        C4SQ c4sq3 = new C4SQ("DWELL", 2, "dwell");
        A09 = c4sq3;
        C4SQ c4sq4 = new C4SQ("CALL", 3, "call");
        A04 = c4sq4;
        C4SQ c4sq5 = new C4SQ("CREATE_GROUP", 4, "create_group");
        A06 = c4sq5;
        C4SQ c4sq6 = new C4SQ("ADD_GROUP_MEMBER", 5, "add_group_member");
        A03 = c4sq6;
        C4SQ c4sq7 = new C4SQ("SELECT_RESULT", 6, "select_result");
        A0A = c4sq7;
        C4SQ c4sq8 = new C4SQ("CREATE_GROUP_FROM_ADDING_GROUP_MEMBER", 7, "create_group_from_adding_group_member");
        A07 = c4sq8;
        C4SQ c4sq9 = new C4SQ("CREATE_PUBLIC_FLOW_CHAT", 8, "create_public_flow_chat");
        A08 = c4sq9;
        C4SQ c4sq10 = new C4SQ("CREATE_BROADCAST_FLOW_CHAT", 9, "create_broadcast_flow_chat");
        A05 = c4sq10;
        C4SQ c4sq11 = new C4SQ("SUCCESS", 10, "success");
        A0C = c4sq11;
        C4SQ[] c4sqArr = {c4sq, c4sq2, c4sq3, c4sq4, c4sq5, c4sq6, c4sq7, c4sq8, c4sq9, c4sq10, c4sq11, new C4SQ("CREATE_AI", 11, "create_ai")};
        A01 = c4sqArr;
        A00 = AbstractC269016z.A00(c4sqArr);
    }

    public C4SQ(String str, int i, String str2) {
        this._loggingName = str2;
    }

    public static C4SQ valueOf(String str) {
        return (C4SQ) Enum.valueOf(C4SQ.class, str);
    }

    public static C4SQ[] values() {
        return (C4SQ[]) A01.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        throw C0RU.createAndThrow();
    }
}
