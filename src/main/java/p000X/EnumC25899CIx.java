package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25899CIx {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25899CIx[] A01;
    public static final EnumC25899CIx A02;
    public static final EnumC25899CIx A03;

    static {
        EnumC25899CIx enumC25899CIx = new EnumC25899CIx("GALLERY_OPEN", 0);
        A02 = enumC25899CIx;
        EnumC25899CIx enumC25899CIx2 = new EnumC25899CIx("HD_BUTTON_CLICK", 1);
        A03 = enumC25899CIx2;
        EnumC25899CIx[] enumC25899CIxArr = {enumC25899CIx, enumC25899CIx2, new EnumC25899CIx("CAMERA", 2)};
        A01 = enumC25899CIxArr;
        A00 = AbstractC269016z.A00(enumC25899CIxArr);
    }

    public EnumC25899CIx(String str, int i) {
    }

    public static EnumC25899CIx valueOf(String str) {
        return (EnumC25899CIx) Enum.valueOf(EnumC25899CIx.class, str);
    }

    public static EnumC25899CIx[] values() {
        return (EnumC25899CIx[]) A01.clone();
    }
}
