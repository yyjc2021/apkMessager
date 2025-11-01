package p000X;

import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* renamed from: X.Erf */
/* loaded from: classes7.dex */
public final class C31740Erf extends C0JW {
    public long A00;
    public GIFMetadata A01;
    public NoteTypeEnum A02;
    public NotePresentation A03;
    public Capabilities A04;
    public Boolean A05;
    public Integer A06;
    public Long A07;
    public Long A08;
    public Long A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public List A0G;
    public List A0H;
    public boolean A0I;

    public final Long A00() {
        C1DG c1dg = Capabilities.A01;
        Capabilities capabilities = this.A04;
        C24750yX.A0G(capabilities, 0);
        long[] longArray = capabilities.A00.toLongArray();
        C24750yX.A0C(longArray);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((CharSequence) "");
        int i = 0;
        for (long j : longArray) {
            i++;
            if (i > 1) {
                sbA0k.append((CharSequence) ", ");
            }
            sbA0k.append((CharSequence) String.valueOf(j));
        }
        sbA0k.append((CharSequence) "");
        return AbstractC18180ln.A0g(sbA0k.toString());
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31740Erf) {
                C31740Erf c31740Erf = (C31740Erf) obj;
                if (!C24750yX.areEqual(this.A0F, c31740Erf.A0F) || this.A00 != c31740Erf.A00 || this.A02 != c31740Erf.A02 || !C24750yX.areEqual(this.A07, c31740Erf.A07) || !C24750yX.areEqual(this.A0A, c31740Erf.A0A) || !C24750yX.areEqual(this.A05, c31740Erf.A05) || !C24750yX.areEqual(this.A0E, c31740Erf.A0E) || !C24750yX.areEqual(this.A0C, c31740Erf.A0C) || !C24750yX.areEqual(this.A0D, c31740Erf.A0D) || !C24750yX.areEqual(this.A09, c31740Erf.A09) || !C24750yX.areEqual(this.A0B, c31740Erf.A0B) || !C24750yX.areEqual(this.A06, c31740Erf.A06) || this.A0I != c31740Erf.A0I || !C24750yX.areEqual(this.A0H, c31740Erf.A0H) || !C24750yX.areEqual(this.A01, c31740Erf.A01) || !C24750yX.areEqual(this.A08, c31740Erf.A08) || !C24750yX.areEqual(this.A03, c31740Erf.A03) || !C24750yX.areEqual(this.A0G, c31740Erf.A0G) || !C24750yX.areEqual(this.A04, c31740Erf.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, (((((((((AbstractC56782gY.A01((((((((((((((((((AnonymousClass002.A03(this.A02, AbstractC22364AkP.A00(this.A00, C18P.A05(this.A0F) * 31)) + AnonymousClass001.A00(this.A07)) * 31) + C18P.A05(this.A0A)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0D)) * 31) + AnonymousClass001.A00(this.A09)) * 31) + C18P.A05(this.A0B)) * 31) + AnonymousClass001.A00(this.A06)) * 31, this.A0I) + AnonymousClass001.A00(this.A0H)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A0G)) * 31);
    }
}
