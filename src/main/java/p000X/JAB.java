package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;

/* loaded from: classes8.dex */
public final class JAB {
    public Integer A00;
    public String A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAB) {
                JAB jab = (JAB) obj;
                if (!C24750yX.areEqual(this.A01, jab.A01) || !C24750yX.areEqual(this.A02, jab.A02) || this.A00 != jab.A00 || !C24750yX.areEqual(this.A03, jab.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01)) + 87020 + this.A00.intValue()) * 31) + AnonymousClass001.A00(this.A03)) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIArtifactParams(creationSessionId=");
        sbA0k.append(this.A01);
        sbA0k.append(", fragmentSessionId=");
        sbA0k.append(this.A02);
        sbA0k.append(", entryPoint=");
        sbA0k.append(this.A00 != null ? "XMA" : StrictModeDI.empty);
        sbA0k.append(", artifactSections=");
        sbA0k.append(this.A03);
        sbA0k.append(", metaAiThreadId=");
        return AbstractC22360AkL.A0t(null, sbA0k);
    }
}
