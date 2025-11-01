package p000X;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes7.dex */
public final class FKB {
    public static final FKB A00;
    public static final FKB A01;
    public static final FKB A02;
    public final C061204t mAppSignatureHash;
    public final String mContentProviderUri;
    public final String mPackageName;

    static {
        C061204t c061204t = AbstractC061304u.A0j;
        A01 = new FKB(c061204t, "FACEBOOK_RELEASE", "content://com.facebook.katana.provider.FirstPartyUserValuesProvider/user_values", "com.facebook.katana", 0);
        A00 = new FKB(c061204t, "FACEBOOK_DEBUG", "content://com.facebook.wakizashi.provider.FirstPartyUserValuesProvider/user_values", "com.facebook.wakizashi", 1);
        new FKB(AbstractC061304u.A13, "INSTAGRAM", "content://com.instagram.contentprovider.FamilyAppsUserValuesProvider", "com.instagram.android", 2);
        A02 = new FKB(c061204t, "MESSENGER", "content://com.facebook.orca.provider.FamilyAppsUserValuesProvider", "com.facebook.orca", 3);
        new FKB(AbstractC061304u.A1H, "TWILIGHT", "content://com.oculus.twilight.contentprovider.FamilyAppsUserValuesProvider/user_values", "com.oculus.twilight", 4);
        new FKB(AbstractC061304u.A26, "MWA", "content://com.facebook.stella.access.contentprovider.FamilyAppsUserValuesProvider/user_values", "com.facebook.stella", 5);
    }

    public FKB(C061204t c061204t, String str, String str2, String str3, int i) {
        this.mContentProviderUri = str2;
        this.mAppSignatureHash = c061204t;
        this.mPackageName = str3;
    }
}
