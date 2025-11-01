package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.MFs */
/* loaded from: classes9.dex */
public final class EnumC46565MFs extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46565MFs[] A01;
    public static final EnumC46565MFs A02;
    public static final EnumC46565MFs A03;

    static {
        EnumC46565MFs enumC46565MFs = new EnumC46565MFs("DEFAULT_KEY_FALLBACK", 0);
        A02 = enumC46565MFs;
        EnumC46565MFs enumC46565MFs2 = new EnumC46565MFs("RAW_PASSWORD_FALLBACK", 1);
        A03 = enumC46565MFs2;
        EnumC46565MFs[] enumC46565MFsArr = {enumC46565MFs, enumC46565MFs2};
        A01 = enumC46565MFsArr;
        A00 = AbstractC269016z.A00(enumC46565MFsArr);
    }

    public EnumC46565MFs(String str, int i) {
        super(str, i);
    }

    public static EnumC46565MFs valueOf(String str) {
        return (EnumC46565MFs) Enum.valueOf(EnumC46565MFs.class, str);
    }

    public static EnumC46565MFs[] values() {
        return (EnumC46565MFs[]) A01.clone();
    }
}
