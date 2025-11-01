package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.6EL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6EL extends AbstractC187088rA {
    public final long A00;
    public final Photo A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;
    public final InterfaceC21902AcM A0B;

    public C6EL(C7AN c7an) {
        super(c7an);
        this.A0B = C5W3.A0P;
        String str = c7an.A08;
        if (str == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        this.A08 = str;
        this.A09 = c7an.A09;
        this.A03 = c7an.A03;
        String str2 = c7an.A07;
        if (str2 == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        this.A07 = str2;
        this.A01 = c7an.A01;
        this.A00 = c7an.A00;
        this.A0A = c7an.A0A;
        this.A04 = c7an.A04;
        this.A02 = c7an.A02;
        this.A05 = c7an.A05;
        this.A06 = c7an.A06;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        C7AN c7an = new C7AN(this);
        c7an.A02 = C0RG.A00;
        c7an.A08 = this.A08;
        c7an.A09 = this.A09;
        c7an.A03 = this.A03;
        c7an.A07 = this.A07;
        c7an.A01 = this.A01;
        c7an.A00 = this.A00;
        c7an.A0A = this.A0A;
        c7an.A04 = this.A04;
        c7an.A02 = this.A02;
        c7an.A05 = this.A05;
        c7an.A06 = this.A06;
        return c7an;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C6EL;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A0B;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C6EL) {
                C6EL c6el = (C6EL) obj;
                if (!C24750yX.areEqual(this.A08, c6el.A08) || !C24750yX.areEqual(this.A09, c6el.A09) || !C24750yX.areEqual(this.A07, c6el.A07) || !C24750yX.areEqual(this.A03, c6el.A03) || !C24750yX.areEqual(this.A01, c6el.A01) || this.A00 != c6el.A00 || this.A0A != c6el.A0A || !C24750yX.areEqual(this.A04, c6el.A04) || this.A02 != c6el.A02 || !C24750yX.areEqual(this.A05, c6el.A05) || !C24750yX.areEqual(this.A06, c6el.A06) || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        String str;
        int iHashCode = ((super.hashCode() * 31) + this.A08.hashCode()) * 31;
        String str2 = this.A09;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.A03;
        int iHashCode3 = (((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.A07.hashCode()) * 31;
        Photo photo = this.A01;
        int iHashCode4 = photo != null ? photo.hashCode() : 0;
        long j = this.A00;
        int iA02 = (((((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + AbstractC56782gY.A02(this.A0A)) * 31;
        String str4 = this.A04;
        int iHashCode5 = (iA02 + (str4 != null ? str4.hashCode() : 0)) * 31;
        int iIntValue = this.A02.intValue();
        switch (iIntValue) {
            case 1:
                str = "INSTAGRAM";
                break;
            case 2:
                str = "FACEBOOK";
                break;
            default:
                str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                break;
        }
        int iHashCode6 = (iHashCode5 + str.hashCode() + iIntValue) * 31;
        String str5 = this.A05;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.A06;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[StoryReplyMessage snippetText=");
        sbA0k.append(this.A07);
        sbA0k.append(", previewPhoto=%");
        sbA0k.append(this.A01);
        sbA0k.append(C18M.A00(644));
        sbA0k.append(this.A00);
        sbA0k.append(", isMontageShare=");
        sbA0k.append(this.A0A);
        sbA0k.append(", super=");
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
