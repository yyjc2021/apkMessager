package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes8.dex */
public abstract class I18 extends AbstractC37931I1b {
    public int A00;
    public int A01;
    public int A02;
    public Drawable A03;
    public Uri A04;
    public CallerContext A05;
    public C41673JlX A06;
    public EnumC39932IxF A07;
    public J33 A08;
    public JPJ A09;
    public C4ZN A0A;
    public C1GB A0B;
    public C89744Gn A0C;
    public CharSequence A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public I18(C41681s6 c41681s6) {
        super(c41681s6);
        this.A07 = EnumC39932IxF.A03;
        this.A01 = -1;
        this.A02 = EnumC39909Iws.A06.sizeDip;
        this.A09 = JPJ.A01;
    }

    public static final CharSequence A00(I18 i18) {
        InterfaceC44632Kzr interfaceC44632Kzr;
        CharSequence charSequence = i18.A0D;
        CharSequence charSequence2 = null;
        if (charSequence != null && charSequence.equals("FDS_PROFILE_PHOTO_AX_LABEL_FIX_ME")) {
            return null;
        }
        if (!C18N.A1X(C1CO.A03(), 72339257994707460L)) {
            return i18.A0D;
        }
        J33 j33 = i18.A08;
        if (j33 != null && (interfaceC44632Kzr = j33.A00) != null) {
            CharSequence contentDescription = interfaceC44632Kzr.getContentDescription();
            if (!C24750yX.areEqual(contentDescription, "FDS_BADGE_BUILDABLE_AX_LABEL_FIX_ME") && !C24750yX.areEqual(contentDescription, "FDS_ACTIVITY_BADGE_AX_LABEL_FIX_ME")) {
                charSequence2 = contentDescription;
            }
        }
        return AbstractC49542Gf.A02(i18.A0D, null, charSequence2).toString();
    }

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C41797Jnk c41797JnkA0d = AbstractC36438HSt.A0d(c40334JAd);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36436HSr.A0i(new KYY(c40334JAd, c41797JnkA0d, c41797JnkA0d, this, c03gA0x), "render_profile_photo_on_build", c03gA0x);
    }

    @Override // p000X.AbstractC37931I1b
    public void A0h(AnonymousClass277 anonymousClass277, int i) {
        int iA0D = AbstractC36436HSr.A0D(anonymousClass277, 0);
        if (iA0D == 5 || iA0D == 0) {
            this.A00 = i;
            return;
        }
        if (iA0D == 6) {
            this.A00 = i;
            super.A0h(AnonymousClass277.START, i);
        } else {
            if (iA0D != 8) {
                super.A0h(anonymousClass277, i);
                return;
            }
            this.A00 = i;
            super.A0h(AnonymousClass277.BOTTOM, i);
            super.A0h(AnonymousClass277.TOP, i);
            super.A0h(AnonymousClass277.START, i);
        }
    }

    @Override // p000X.AbstractC37931I1b
    public void A0k(CharSequence charSequence) {
        this.A0D = charSequence;
    }

    public void A0q(EnumC39909Iws enumC39909Iws) {
        if (enumC39909Iws == null) {
            ((AbstractC42040JuP) this).A00 = true;
        } else {
            this.A02 = enumC39909Iws.sizeDip;
        }
    }

    public void A0r(EnumC39932IxF enumC39932IxF) {
        C24750yX.A0G(enumC39932IxF, 0);
        this.A07 = enumC39932IxF;
    }

    public void A0s(String str) {
        if (str != null) {
            try {
                this.A04 = C0C4.A04(str);
            } catch (SecurityException unused) {
                throw AbstractC10760Rg.A04("Invalid uri: ", str);
            }
        }
    }
}
