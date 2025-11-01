package p000X;

/* renamed from: X.3EE, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3EE {
    public static final String A00(EnumC57382hd enumC57382hd) {
        C24750yX.A0G(enumC57382hd, 0);
        switch (enumC57382hd.ordinal()) {
            case 1:
                return "GROUPS";
            case 2:
                return "ONE_TO_ONE";
            case 3:
                return "UNREAD";
            case 4:
                return "PINNED_THREADS";
            case 5:
                return "READ_BUT_UNRESPONDED";
            case 6:
                return "BUSINESS_INBOX_FOLLOW_UP";
            case 7:
                return "FAVORITED_THREADS";
            case 8:
                return "DRAFTS";
            case 9:
                return "FROM_ADS";
            default:
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(enumC57382hd, "Unsupported Virtual Folder", AnonymousClass001.A0k()));
        }
    }
}
