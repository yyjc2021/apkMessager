package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKE[] A01;
    public static final CKE A02;
    public static final CKE A03;
    public static final CKE A04;
    public static final CKE A05;
    public static final CKE A06;

    static {
        CKE cke = new CKE("NEW_META_AI_USER", 0);
        A04 = cke;
        CKE cke2 = new CKE("NEW_META_AI_VOICE_USER", 1);
        A05 = cke2;
        CKE cke3 = new CKE("EXISTING_META_AI_VOICE_USER", 2);
        A02 = cke3;
        CKE cke4 = new CKE("VOICE_SELECTOR_ONLY", 3);
        A06 = cke4;
        CKE cke5 = new CKE("EXISTING_META_AI_VOICE_USER_FOR_CONTEXTUAL", 4);
        A03 = cke5;
        CKE[] ckeArr = {cke, cke2, cke3, cke4, cke5, new CKE("NEW_VOICE_CONTEXTUAL_USER", 5)};
        A01 = ckeArr;
        A00 = AbstractC269016z.A00(ckeArr);
    }

    public CKE(String str, int i) {
    }

    public static CKE valueOf(String str) {
        return (CKE) Enum.valueOf(CKE.class, str);
    }

    public static CKE[] values() {
        return (CKE[]) A01.clone();
    }
}
