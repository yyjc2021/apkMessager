package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.39M, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C39M implements C4BU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C39M[] A01;
    public static final C39M A02;
    public static final C39M A03;
    public static final C39M A04;
    public static final C39M A05;
    public static final C39M A06;
    public final String _loggingName;

    static {
        C39M c39m = new C39M("MSNGR_SEARCH_IN_CONVERSATION_IMP_SHOWN", 0, "msngr_search_in_conversation_imp_shown");
        A04 = c39m;
        C39M c39m2 = new C39M("MSNGR_SEARCH_IN_CONVERSATION_IMP_HIDDEN_SCROLL_DOWN", 1, "msngr_search_in_conversation_imp_hidden_scroll_down");
        A03 = c39m2;
        C39M c39m3 = new C39M("MSNGR_SEARCH_IN_CONVERSATION_BAR_CLICKED", 2, "msngr_search_in_conversation_bar_clicked");
        A02 = c39m3;
        C39M c39m4 = new C39M("MSNGR_SEARCH_IN_CONVERSATION_SEARCH_CLICKED", 3, "msngr_search_in_conversation_search_clicked");
        A06 = c39m4;
        C39M c39m5 = new C39M("MSNGR_SEARCH_IN_CONVERSATION_SEARCH_BACK_CLICKED", 4, "msngr_search_in_conversation_search_back_clicked");
        A05 = c39m5;
        C39M[] c39mArr = {c39m, c39m2, c39m3, c39m4, c39m5};
        A01 = c39mArr;
        A00 = AbstractC269016z.A00(c39mArr);
    }

    public C39M(String str, int i, String str2) {
        this._loggingName = str2;
    }

    public static C39M valueOf(String str) {
        return (C39M) Enum.valueOf(C39M.class, str);
    }

    public static C39M[] values() {
        return (C39M[]) A01.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        return this._loggingName;
    }
}
