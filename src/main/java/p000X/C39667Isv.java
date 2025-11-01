package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Isv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39667Isv extends KL1 {
    public AnonymousClass473 A00;
    public Integer A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39667Isv) {
                C39667Isv c39667Isv = (C39667Isv) obj;
                if (!C24750yX.areEqual(this.A00, c39667Isv.A00) || this.A01 != c39667Isv.A01 || !C24750yX.areEqual(this.A02, c39667Isv.A02) || !C24750yX.areEqual(this.A03, c39667Isv.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A00);
        Integer num = this.A01;
        return AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A02, AbstractC36440HSv.A0A(num, JHK.A00(num), iA06))) + AbstractC56782gY.A00();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadPromptSheetArgs(foaUserSession=");
        sbA0k.append(this.A00);
        sbA0k.append(", metaAiPromptSheetAppSurface=");
        Integer num = this.A01;
        sbA0k.append(num != null ? JHK.A00(num) : StrictModeDI.empty);
        sbA0k.append(", threadId=");
        sbA0k.append(this.A02);
        sbA0k.append(", threadType=");
        sbA0k.append(this.A03);
        sbA0k.append(", isDarkModeForced=");
        return AbstractC36440HSv.A0i(sbA0k, false);
    }
}
