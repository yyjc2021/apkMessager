package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25943CKp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25943CKp[] A01;
    public static final EnumC25943CKp A02;
    public static final EnumC25943CKp A03;
    public final String value;

    static {
        EnumC25943CKp enumC25943CKp = new EnumC25943CKp("RESTYLE", 0, "restyle");
        A03 = enumC25943CKp;
        EnumC25943CKp enumC25943CKp2 = new EnumC25943CKp("BACKDROP", 1, "backdrop");
        A02 = enumC25943CKp2;
        EnumC25943CKp[] enumC25943CKpArr = {enumC25943CKp, enumC25943CKp2};
        A01 = enumC25943CKpArr;
        A00 = AbstractC269016z.A00(enumC25943CKpArr);
    }

    public EnumC25943CKp(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC25943CKp valueOf(String str) {
        return (EnumC25943CKp) Enum.valueOf(EnumC25943CKp.class, str);
    }

    public static EnumC25943CKp[] values() {
        return (EnumC25943CKp[]) A01.clone();
    }
}
