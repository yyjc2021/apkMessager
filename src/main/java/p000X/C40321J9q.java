package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.J9q */
/* loaded from: classes8.dex */
public final class C40321J9q {
    public long A00;
    public J9W A01;
    public Integer A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40321J9q) {
                C40321J9q c40321J9q = (C40321J9q) obj;
                if (this.A02 != c40321J9q.A02 || !C24750yX.areEqual(this.A01, c40321J9q.A01) || this.A00 != c40321J9q.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A02;
        return AnonymousClass002.A03(this.A01, ((C18Q.A03(num, JHK.A00(num)) * 31) + AbstractC56782gY.A00()) * 31) + C18O.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIPromptSheetParams(metaAiPromptSheetAppSurface=");
        Integer num = this.A02;
        sbA0k.append(num != null ? JHK.A00(num) : StrictModeDI.empty);
        AbstractC165647oU.A1K(sbA0k, ", isDarkModeForced=");
        sbA0k.append(", metaAIPromptSheetLoggingParams=");
        sbA0k.append(this.A01);
        sbA0k.append(", cacheTtlSeconds=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
