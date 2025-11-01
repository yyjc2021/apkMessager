package p000X;

/* loaded from: classes5.dex */
public final class AAS implements C4GI {
    public Integer A00;

    @Override // p000X.C4GI
    public int AVp() {
        return 36;
    }

    public boolean equals(Object obj) {
        return (obj instanceof AAS) && this.A00 == ((AAS) obj).A00;
    }

    public int hashCode() {
        String str;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                str = "AVATAR_HOT_LIKE_OPT_IN_WITHOUT_AVATAR_NUX_FIRST_IMPRESSION";
                break;
            case 2:
                str = "TAP_TO_CREATE_AVATAR_NUX_FIRST_IMPRESSION";
                break;
            case 3:
                str = "AVATAR_HOT_LIKE_OPT_IN_WITH_AVATAR_NUX_CLICKED";
                break;
            case 4:
                str = "AVATAR_HOT_LIKE_OPT_IN_WITHOUT_AVATAR_NUX_CLICKED";
                break;
            case 5:
                str = "TAP_TO_CREATE_AVATAR_NUX_CLICKED";
                break;
            case 6:
                str = "TAP_TO_TRY_AVATAR_NUX_CLICKED";
                break;
            case 7:
                str = "TAP_TO_TRY_AVATAR_NUX_FIRST_IMPRESSION";
                break;
            case 8:
                str = "AVATAR_AUDIO_MESSAGE_MIMICRY_IMPRESSION";
                break;
            case 9:
                str = "AVATAR_AUDIO_MESSAGE_MIMICRY_CLICKED";
                break;
            default:
                str = "AVATAR_HOT_LIKE_OPT_IN_WITH_AVATAR_NUX_FIRST_IMPRESSION";
                break;
        }
        return str.hashCode() + iIntValue;
    }
}
