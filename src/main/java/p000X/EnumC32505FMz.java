package p000X;

/* renamed from: X.FMz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32505FMz {
    MASK_EFFECT("mask_effect"),
    STICKER("sticker"),
    FULL_BAKE("full_bake"),
    HALF_BAKE("half_bake"),
    FALLBACK("fallback"),
    UNSET("");

    public final String name;

    EnumC32505FMz(String str) {
        this.name = str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static EnumC32505FMz A00(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case 1138613641:
                    if (str.equals("FULL_BAKE")) {
                        return FULL_BAKE;
                    }
                    break;
                case 1150428773:
                    if (str.equals("HALF_BAKE")) {
                        return HALF_BAKE;
                    }
                    break;
                case 1543870178:
                    if (str.equals("FALLBACK")) {
                        return FALLBACK;
                    }
                    break;
            }
        }
        return UNSET;
    }
}
