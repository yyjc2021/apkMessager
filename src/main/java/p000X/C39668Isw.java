package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Isw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39668Isw extends KL1 {
    public AnonymousClass473 A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39668Isw) {
                C39668Isw c39668Isw = (C39668Isw) obj;
                if (!C24750yX.areEqual(this.A00, c39668Isw.A00) || !C24750yX.areEqual(this.A02, c39668Isw.A02) || !C24750yX.areEqual(this.A03, c39668Isw.A03) || this.A01 != c39668Isw.A01 || !C24750yX.areEqual(this.A04, c39668Isw.A04) || !C24750yX.areEqual(this.A05, c39668Isw.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A02, C18N.A06(this.A00)));
        Integer num = this.A01;
        return AbstractC93734aB.A05(this.A05, AnonymousClass001.A04(this.A04, AbstractC36440HSv.A0A(num, JHK.A00(num), iA04)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DeterministicThreadAskMetaAiArgs(foaUserSession=");
        sbA0k.append(this.A00);
        sbA0k.append(", label=");
        AbstractC36440HSv.A1I(sbA0k, this.A02);
        sbA0k.append(this.A03);
        sbA0k.append(", metaAiPromptSheetAppSurface=");
        Integer num = this.A01;
        sbA0k.append(num != null ? JHK.A00(num) : StrictModeDI.empty);
        sbA0k.append(", threadId=");
        sbA0k.append(this.A04);
        sbA0k.append(", threadType=");
        return AbstractC22360AkL.A0t(this.A05, sbA0k);
    }
}
