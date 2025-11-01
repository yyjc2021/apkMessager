package p000X;

import java.util.Locale;

/* renamed from: X.8I3, reason: invalid class name */
/* loaded from: classes5.dex */
public enum C8I3 {
    REACTION,
    FILTERS,
    TOUCH_UP,
    EFFECT,
    INTERACTIVE,
    BACKGROUND,
    BLUR_BACKGROUND,
    AVATAR_EFFECT,
    AVATAR_BACKGROUND,
    AVATAR_SDK_PRESETS,
    AVATAR_IRL_PRESETS,
    COPLAY_EFFECT,
    EVENT,
    THIRD_PARTY,
    MULTIPEER,
    CASUAL_GAME,
    REACTION_WITH_AUDIO,
    END_TO_END_TESTING,
    SELFIE_STICKERS,
    SELFIE_STICKERS_LOW_END,
    RANDOM_SOLO,
    RANDOM_GROUP,
    UNKNOWN,
    NONE;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8I3 A00(String str) {
        String str2;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.US);
            switch (lowerCase.hashCode()) {
                case -1405959847:
                    if (lowerCase.equals("avatar")) {
                        return AVATAR_EFFECT;
                    }
                    break;
                case -1332194002:
                    if (lowerCase.equals("background")) {
                        return BACKGROUND;
                    }
                    break;
                case -1059174658:
                    if (lowerCase.equals("selfie_stickers_low_end")) {
                        return SELFIE_STICKERS_LOW_END;
                    }
                    break;
                case -1039745817:
                    if (lowerCase.equals("normal")) {
                        return EFFECT;
                    }
                    break;
                case -867509719:
                    if (lowerCase.equals("reaction")) {
                        return REACTION;
                    }
                    break;
                case -854547461:
                    if (lowerCase.equals("filters")) {
                        return FILTERS;
                    }
                    break;
                case -819538021:
                    if (lowerCase.equals("touch_up")) {
                        return TOUCH_UP;
                    }
                    break;
                case -699577637:
                    if (lowerCase.equals("random_solo")) {
                        return RANDOM_SOLO;
                    }
                    break;
                case -636863757:
                    if (lowerCase.equals("reaction_with_audio")) {
                        return REACTION_WITH_AUDIO;
                    }
                    break;
                case -223059965:
                    if (lowerCase.equals("random_group")) {
                        return RANDOM_GROUP;
                    }
                    break;
                case -40358963:
                    if (lowerCase.equals("selfie_stickers")) {
                        return SELFIE_STICKERS;
                    }
                    break;
                case 96891546:
                    if (lowerCase.equals("event")) {
                        return EVENT;
                    }
                    break;
                case 268698630:
                    if (lowerCase.equals("blur_background")) {
                        return BLUR_BACKGROUND;
                    }
                    break;
                case 439491086:
                    if (lowerCase.equals("third_party")) {
                        return THIRD_PARTY;
                    }
                    break;
                case 578393804:
                    if (lowerCase.equals("end_to_end_testing")) {
                        return END_TO_END_TESTING;
                    }
                    break;
                case 1093723273:
                    str2 = "avatar_sdk_presets";
                    if (lowerCase.equals(str2)) {
                        return AVATAR_SDK_PRESETS;
                    }
                    break;
                case 1619691442:
                    str2 = "avatar_irl_presets";
                    if (lowerCase.equals(str2)) {
                    }
                    break;
                case 1844104930:
                    if (lowerCase.equals("interactive")) {
                        return INTERACTIVE;
                    }
                    break;
            }
        }
        return UNKNOWN;
    }

    public static boolean A01(String str) {
        for (C8I3 c8i3 : values()) {
            if (super.toString().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public String A02() {
        return super.toString();
    }

    public String A03() {
        int iOrdinal = ordinal();
        return (iOrdinal == 9 || iOrdinal == 10) ? AVATAR_EFFECT.A03() : super.toString().toLowerCase(Locale.US);
    }

    @Override // java.lang.Enum
    public String toString() {
        return ordinal() != 3 ? super.toString().toLowerCase(Locale.US) : "normal";
    }
}
