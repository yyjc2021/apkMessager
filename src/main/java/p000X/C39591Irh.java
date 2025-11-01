package p000X;

import com.meta.metaai.psi.model.MetaAIPsiConversationModel;

/* renamed from: X.Irh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39591Irh extends J1A {
    public MetaAIPsiConversationModel A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39591Irh) {
                C39591Irh c39591Irh = (C39591Irh) obj;
                if (!C24750yX.areEqual(this.A01, c39591Irh.A01) || !C24750yX.areEqual(this.A00, c39591Irh.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OpenThreadViewUiEffect(userPrompt=");
        sbA0k.append(this.A01);
        sbA0k.append(", conversation=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
