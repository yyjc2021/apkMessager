package p000X;

import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;

/* loaded from: classes6.dex */
public final class CZ8 {
    public C4CT A00;
    public MetaAiVoiceState A01;
    public boolean A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZ8) {
                CZ8 cz8 = (CZ8) obj;
                if (!C24750yX.areEqual(this.A00, cz8.A00) || !C24750yX.areEqual(this.A01, cz8.A01) || this.A03 != cz8.A03 || this.A02 != cz8.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((C18N.A06(this.A00) + AnonymousClass001.A00(this.A01)) * 31, this.A03), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("StatusUpdate(connectionState=");
        sbA0k.append(this.A00);
        sbA0k.append(", metaAiVoiceState=");
        sbA0k.append(this.A01);
        sbA0k.append(", micState=");
        sbA0k.append(this.A03);
        sbA0k.append(", botAudioState=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
