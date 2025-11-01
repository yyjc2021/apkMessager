package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.9I5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9I5 extends C0JW implements InterfaceC21880Abz {
    public Integer A00;
    public String A01;
    public String A02;
    public boolean A03;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "REDIAL";
            case 2:
                return "VOICEMAIL";
            case 3:
                return "MESSAGE";
            default:
                return "NONE";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9I5) {
                C9I5 c9i5 = (C9I5) obj;
                if (!C24750yX.areEqual(this.A02, c9i5.A02) || !C24750yX.areEqual(this.A01, c9i5.A01) || this.A03 != c9i5.A03 || this.A00 != c9i5.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01(AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02)), this.A03);
        Integer num = this.A00;
        return iA01 + C18Q.A03(num, A00(num));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RedialViewState(redialMessage=");
        sbA0k.append(this.A02);
        sbA0k.append(", redialButtonText=");
        sbA0k.append(this.A01);
        sbA0k.append(", isVideoCall=");
        sbA0k.append(this.A03);
        sbA0k.append(", secondButtonType=");
        Integer num = this.A00;
        sbA0k.append(num != null ? A00(num) : StrictModeDI.empty);
        return C18P.A0o(sbA0k);
    }
}
