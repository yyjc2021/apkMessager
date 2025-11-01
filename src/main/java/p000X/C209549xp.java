package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.9xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209549xp {
    public Integer A00;
    public String A01;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "ANIMATED_AVATAR_STICKER_TEMPLATE";
            case 2:
                return "GENERIC_STICKER";
            case 3:
                return "IG_AVATAR_STICKER_TEMPLATE";
            case 4:
                return "IG_ANIMATED_AVATAR_STICKER_TEMPLATE";
            case 5:
                return "AVATAR_INSTANT_STICKER_TEMPLATE";
            case 6:
                return "GEN_AI_STICKER";
            case 7:
                return "INTENT";
            case 8:
                return "PHRASE";
            default:
                return "AVATAR_STICKER_TEMPLATE";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C209549xp) {
                C209549xp c209549xp = (C209549xp) obj;
                if (this.A00 != c209549xp.A00 || !C24750yX.areEqual(this.A01, c209549xp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        return AbstractC93734aB.A05(this.A01, C18Q.A03(num, A00(num)) * 31);
    }

    public String toString() {
        Integer num = this.A00;
        return AbstractC10760Rg.A0y("StickerID(idType=", num != null ? A00(num) : StrictModeDI.empty, ", rawTypeaheadId=", this.A01, ')');
    }
}
