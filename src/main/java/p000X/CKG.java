package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKG[] A01;
    public static final CKG A02;
    public static final CKG A03;
    public static final CKG A04;
    public static final CKG A05;
    public static final CKG A06;
    public static final CKG A07;

    static {
        CKG ckg = new CKG("Gdrive", 0);
        A04 = ckg;
        CKG ckg2 = new CKG("Pin", 1);
        A05 = ckg2;
        CKG ckg3 = new CKG("StoreLocally", 2);
        A07 = ckg3;
        CKG ckg4 = new CKG("FortyDigitCode", 3);
        A03 = ckg4;
        CKG ckg5 = new CKG("RemindMeLater", 4);
        A06 = ckg5;
        CKG ckg6 = new CKG("Back", 5);
        A02 = ckg6;
        CKG[] ckgArr = {ckg, ckg2, ckg3, ckg4, ckg5, ckg6};
        A01 = ckgArr;
        A00 = AbstractC269016z.A00(ckgArr);
    }

    public CKG(String str, int i) {
    }

    public static CKG valueOf(String str) {
        return (CKG) Enum.valueOf(CKG.class, str);
    }

    public static CKG[] values() {
        return (CKG[]) A01.clone();
    }
}
