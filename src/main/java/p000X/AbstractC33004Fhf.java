package p000X;

/* renamed from: X.Fhf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33004Fhf {
    /* JADX WARN: Removed duplicated region for block: B:12:0x001d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(String str, String str2) {
        String str3;
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -1072845520) {
                if (iHashCode != 1434631203) {
                    str3 = iHashCode == 2022810596 ? "FolderBookmark" : "settings";
                    return str2;
                }
                if (!str2.equals(str3)) {
                    return str2;
                }
            } else if (str2.equals("Application")) {
            }
        }
        return str;
    }
}
