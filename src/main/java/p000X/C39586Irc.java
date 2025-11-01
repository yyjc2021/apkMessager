package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Irc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39586Irc extends J19 {
    public J9V A00;
    public Integer A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39586Irc) {
                C39586Irc c39586Irc = (C39586Irc) obj;
                if (!C24750yX.areEqual(this.A00, c39586Irc.A00) || !C24750yX.areEqual(this.A02, c39586Irc.A02) || !C24750yX.areEqual(this.A03, c39586Irc.A03) || this.A01 != c39586Irc.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A02, C18N.A06(this.A00)));
        Integer num = this.A01;
        return iA04 + C18Q.A03(num, AbstractC57729Su7.A00(num));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Poll(pollMetadata=");
        sbA0k.append(this.A00);
        sbA0k.append(", label=");
        AbstractC36440HSv.A1I(sbA0k, this.A02);
        sbA0k.append(this.A03);
        sbA0k.append(", action=");
        Integer num = this.A01;
        return AbstractC22360AkL.A0t(num != null ? AbstractC57729Su7.A00(num) : StrictModeDI.empty, sbA0k);
    }
}
