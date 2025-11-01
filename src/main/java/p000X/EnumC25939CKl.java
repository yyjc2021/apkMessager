package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25939CKl {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25939CKl[] A01;
    public static final EnumC25939CKl A02;
    public static final EnumC25939CKl A03;
    public final int qplMarker;

    static {
        EnumC25939CKl enumC25939CKl = new EnumC25939CKl("OPEN_SUBTHREAD", 0, 1072836519);
        A02 = enumC25939CKl;
        EnumC25939CKl enumC25939CKl2 = new EnumC25939CKl("OPEN_SUBTHREAD_LIST", 1, 1072828251);
        A03 = enumC25939CKl2;
        EnumC25939CKl[] enumC25939CKlArr = {enumC25939CKl, enumC25939CKl2};
        A01 = enumC25939CKlArr;
        A00 = AbstractC269016z.A00(enumC25939CKlArr);
    }

    public EnumC25939CKl(String str, int i, int i2) {
        this.qplMarker = i2;
    }

    public static EnumC25939CKl valueOf(String str) {
        return (EnumC25939CKl) Enum.valueOf(EnumC25939CKl.class, str);
    }

    public static EnumC25939CKl[] values() {
        return (EnumC25939CKl[]) A01.clone();
    }
}
