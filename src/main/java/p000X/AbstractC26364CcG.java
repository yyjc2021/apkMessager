package p000X;

/* renamed from: X.CcG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26364CcG {
    public static final EnumC26012CNm A00(String str) {
        switch (str.hashCode()) {
            case -786382386:
                if (str.equals("THIRD_PARTY")) {
                    return EnumC26012CNm.THIRD_PARTY;
                }
                return null;
            case 79789481:
                if (str.equals("THEME")) {
                    return EnumC26012CNm.THEME;
                }
                return null;
            case 422802377:
                if (str.equals("MSGR_CUSTOM_THEME")) {
                    return EnumC26012CNm.MSGR_CUSTOM_THEME;
                }
                return null;
            case 1008568514:
                if (str.equals("AI_GENERATED_THEME")) {
                    return EnumC26012CNm.AI_GENERATED_THEME;
                }
                return null;
            case 1806982316:
                if (str.equals("COLOR_GRADIENT")) {
                    return EnumC26012CNm.COLOR_GRADIENT;
                }
                return null;
            default:
                return null;
        }
    }
}
