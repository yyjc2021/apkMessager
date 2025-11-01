package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKJ[] A01;
    public static final CKJ A02;
    public static final CKJ A03;
    public static final CKJ A04;
    public static final CKJ A05;
    public static final CKJ A06;
    public static final CKJ A07;
    public static final CKJ A08;

    static {
        CKJ ckj = new CKJ("STICKER_TAB", 0);
        A08 = ckj;
        CKJ ckj2 = new CKJ("GENERATED_STICKER_SEARCH_PAGE", 1);
        A04 = ckj2;
        CKJ ckj3 = new CKJ("STAR_TAB", 2);
        A06 = ckj3;
        CKJ ckj4 = new CKJ("STICKER_SEARCH_TAB", 3);
        A07 = ckj4;
        CKJ ckj5 = new CKJ("RECENT_TAB", 4);
        A05 = ckj5;
        CKJ ckj6 = new CKJ("FAVORITE_TAB", 5);
        A02 = ckj6;
        CKJ ckj7 = new CKJ("GENERATED_STICKER_COLLECTION_TAB", 6);
        A03 = ckj7;
        CKJ[] ckjArr = {ckj, ckj2, ckj3, ckj4, ckj5, ckj6, ckj7};
        A01 = ckjArr;
        A00 = AbstractC269016z.A00(ckjArr);
    }

    public CKJ(String str, int i) {
    }

    public static CKJ valueOf(String str) {
        return (CKJ) Enum.valueOf(CKJ.class, str);
    }

    public static CKJ[] values() {
        return (CKJ[]) A01.clone();
    }
}
