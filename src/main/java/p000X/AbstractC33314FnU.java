package p000X;

/* renamed from: X.FnU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33314FnU {
    public static final Integer A00(String str) {
        C24750yX.A0G(str, 0);
        if (str.length() != 0) {
            if (AbstractC18130li.A0V(str, "message", false)) {
                return C0RG.A00;
            }
            if (AbstractC18130li.A0V(str, "community", false)) {
                return C0RG.A0C;
            }
            if (AbstractC18130li.A0V(str, "phone_contacts", false)) {
                return C0RG.A15;
            }
            if (AbstractC18130li.A0V(str, "contact", false)) {
                return C0RG.A0N;
            }
            if (AbstractC18130li.A0V(str, "page", false)) {
                return C0RG.A01;
            }
            if (AbstractC18130li.A0V(str, "ai", false)) {
                return C0RG.A0Y;
            }
            if (AbstractC18130li.A0V(str, "unjoined_communities", false)) {
                return C0RG.A0j;
            }
            if (AbstractC18130li.A0V(str, "media", false)) {
                return C0RG.A0u;
            }
        }
        return C0RG.A1G;
    }
}
