package p000X;

import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;

/* renamed from: X.BRx */
/* loaded from: classes6.dex */
public final class C23946BRx extends C0JW {

    /* renamed from: $t */
    public final int f1068$t = 0;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C23946BRx(NotesAudienceControlType notesAudienceControlType, NotesAudienceListType notesAudienceListType, String str, long j) {
        this.A03 = str;
        this.A00 = j;
        this.A01 = notesAudienceControlType;
        this.A02 = notesAudienceListType;
    }

    public boolean equals(Object obj) {
        if (this.f1068$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C23946BRx)) {
                return false;
            }
            C23946BRx c23946BRx = (C23946BRx) obj;
            return c23946BRx.f1068$t == 1 && C24750yX.areEqual(this.A03, c23946BRx.A03) && C24750yX.areEqual(this.A02, c23946BRx.A02) && C24750yX.areEqual(this.A01, c23946BRx.A01) && this.A00 == c23946BRx.A00;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23946BRx)) {
            return false;
        }
        C23946BRx c23946BRx2 = (C23946BRx) obj;
        return c23946BRx2.f1068$t == 0 && C24750yX.areEqual(this.A03, c23946BRx2.A03) && this.A00 == c23946BRx2.A00 && this.A01 == c23946BRx2.A01 && this.A02 == c23946BRx2.A02;
    }

    public int hashCode() {
        int iA03;
        int iA00;
        int i = this.f1068$t;
        String str = this.A03;
        if (i != 0) {
            iA03 = ((((C18P.A05(str) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A01)) * 31;
            iA00 = C18O.A00(this.A00);
        } else {
            iA03 = AnonymousClass002.A03(this.A01, AbstractC22364AkP.A00(this.A00, AbstractC93734aB.A03(str)));
            iA00 = AnonymousClass001.A00(this.A02);
        }
        return iA03 + iA00;
    }

    public String toString() {
        if (1 - this.f1068$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MerlinManagedNavChainRequest(moduleName=");
        sbA0k.append(this.A03);
        sbA0k.append(", visibleTs=");
        sbA0k.append(this.A02);
        sbA0k.append(", invisibleTs=");
        sbA0k.append(this.A01);
        sbA0k.append(", retrievalTs=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    public C23946BRx(Long l, Long l2, String str, long j) {
        this.A03 = str;
        this.A02 = l;
        this.A01 = l2;
        this.A00 = j;
    }
}
