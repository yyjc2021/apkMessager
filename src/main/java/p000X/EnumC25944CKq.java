package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25944CKq {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25944CKq[] A01;
    public static final EnumC25944CKq A02;
    public static final EnumC25944CKq A03;
    public final String value;

    static {
        EnumC25944CKq enumC25944CKq = new EnumC25944CKq("QUICKSNAP_MEDIA_UPLOAD", 0, "QUICKSNAP_MEDIA_UPLOAD");
        A03 = enumC25944CKq;
        EnumC25944CKq enumC25944CKq2 = new EnumC25944CKq("QUICKSNAP_GRAPHQL", 1, "QUICKSNAP_GRAPHQL");
        A02 = enumC25944CKq2;
        EnumC25944CKq[] enumC25944CKqArr = {enumC25944CKq, enumC25944CKq2};
        A01 = enumC25944CKqArr;
        A00 = AbstractC269016z.A00(enumC25944CKqArr);
    }

    public EnumC25944CKq(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC25944CKq valueOf(String str) {
        return (EnumC25944CKq) Enum.valueOf(EnumC25944CKq.class, str);
    }

    public static EnumC25944CKq[] values() {
        return (EnumC25944CKq[]) A01.clone();
    }
}
