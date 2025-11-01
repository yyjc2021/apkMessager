package p000X;

import com.instagram.common.bloks.payload.BloksComponentQueryResources;

/* renamed from: X.HgF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36965HgF extends AbstractC36891Hf0 {
    public final BloksComponentQueryResources A00;
    public final boolean A01;
    public final C36884Het A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36965HgF(C36884Het c36884Het, BloksComponentQueryResources bloksComponentQueryResources, String str, boolean z) {
        super(c36884Het, str, z);
        C18P.A1J(str, c36884Het);
        this.A03 = str;
        this.A00 = bloksComponentQueryResources;
        this.A02 = c36884Het;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36965HgF) {
                C36965HgF c36965HgF = (C36965HgF) obj;
                if (!C24750yX.areEqual(this.A03, c36965HgF.A03) || !C24750yX.areEqual(this.A00, c36965HgF.A00) || !C24750yX.areEqual(this.A02, c36965HgF.A02) || this.A01 != c36965HgF.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A02, (AbstractC93734aB.A03(this.A03) + AnonymousClass001.A00(this.A00)) * 31), this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Resource(key=");
        sbA0k.append(this.A03);
        sbA0k.append(", resources=");
        sbA0k.append(this.A00);
        sbA0k.append(", summary=");
        sbA0k.append(this.A02);
        sbA0k.append(", isCompleteResponse=");
        return AbstractC36440HSv.A0i(sbA0k, this.A01);
    }
}
