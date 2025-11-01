package p000X;

import java.util.List;

/* renamed from: X.J9l, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40316J9l {
    public String A00;
    public List A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40316J9l) {
                C40316J9l c40316J9l = (C40316J9l) obj;
                if (!C24750yX.areEqual(this.A00, c40316J9l.A00) || !C24750yX.areEqual(this.A01, c40316J9l.A01) || this.A02 != c40316J9l.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A00)), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIVoicePsiData(userPrompt=");
        sbA0k.append(this.A00);
        sbA0k.append(", conversations=");
        sbA0k.append(this.A01);
        sbA0k.append(", hasSeenPsiNux=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
