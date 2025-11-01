package p000X;

import java.util.HashSet;

/* renamed from: X.2Sx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC52182Sx {
    public static final HashSet A03;
    public String A00 = "";
    public final HashSet A01 = AnonymousClass001.A0x();
    public final HashSet A02 = AnonymousClass001.A0x();

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add("_changeset");
        hashSetA0x.add("_firstlayout");
        A03 = hashSetA0x;
    }

    public static final String A00(String str, String str2, String str3) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass000.A00(74));
        if (A03.contains(str)) {
            sbA0k.append(AbstractC42311tU.A01() ? "_ui" : "_bg");
        }
        if (str2.length() > 0) {
            sbA0k.append('_');
            sbA0k.append(str2);
        }
        return C18P.A0n(str, str3, sbA0k);
    }

    public final void A01(String str, String str2, String str3) {
        C24750yX.A0G(str3, 2);
        if (str2.equals("_start")) {
            this.A02.add(A00(str, str3, ""));
        } else if (str2.equals("_end") && !this.A02.remove(A00(str, str3, ""))) {
            return;
        }
        String strA00 = A00(str, str3, str2);
        HashSet hashSet = this.A01;
        if (hashSet.contains(strA00)) {
            return;
        }
        C24750yX.A0G(strA00, 0);
        C4D5 c4d5 = ((IRT) this).A01.A01;
        if (c4d5 != null) {
            c4d5.markerPoint(strA00);
        }
        hashSet.add(strA00);
    }
}
