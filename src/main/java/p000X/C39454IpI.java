package p000X;

/* renamed from: X.IpI */
/* loaded from: classes8.dex */
public final class C39454IpI extends JSK {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39454IpI) {
                C39454IpI c39454IpI = (C39454IpI) obj;
                if (!C24750yX.areEqual(this.A03, c39454IpI.A03) || !C24750yX.areEqual(this.A00, c39454IpI.A00) || !C24750yX.areEqual(this.A02, c39454IpI.A02) || !C24750yX.areEqual(this.A04, c39454IpI.A04) || !C24750yX.areEqual(this.A01, c39454IpI.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.A02, (AbstractC93734aB.A03(this.A03) + C18P.A05(this.A00)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiHomeRecentChatItem(personaId=");
        sbA0k.append(this.A03);
        sbA0k.append(", botId=");
        AbstractC36440HSv.A1G(sbA0k, this.A00);
        sbA0k.append(this.A02);
        sbA0k.append(", profileImageUrl=");
        sbA0k.append(this.A04);
        sbA0k.append(", lastMessageText=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
