package p000X;

/* renamed from: X.26g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public enum EnumC473326g {
    A07(1, null, null),
    A06(1, "sort_name_key", "sort_name_key"),
    A03(2, "communication_rank", "communication_rank"),
    A09(2, "with_tagging_rank", "with_tagging_rank"),
    A08(2, "communication_rank", "phat_rank"),
    A01(2, "added_time_ms", "added_time_ms"),
    A04(2, "communication_rank", "contact_search_rank"),
    A05(1, "_id", "_id"),
    A02(2, "communication_rank", "communication_rank");

    public final String mLegacyIndexColumnName;
    public final String mOmnistoreIndexColumnName;
    public final int mSortTypeCast;

    EnumC473326g(int i, String str, String str2) {
        this.mLegacyIndexColumnName = str;
        this.mOmnistoreIndexColumnName = str2;
        this.mSortTypeCast = i;
    }
}
