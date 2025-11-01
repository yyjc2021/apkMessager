package p000X;

/* renamed from: X.Fmf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33265Fmf {
    public static final String A00(String str) {
        try {
            return C24750yX.A03(C0C4.A05(str).buildUpon().clearQuery());
        } catch (Exception e) {
            C18960nH.A0J("VideoChatLinkUtils", "can't parse URI", e);
            return str;
        }
    }
}
