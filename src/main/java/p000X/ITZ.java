package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITZ extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Uri A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Message A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C203449kp A05;

    public ITZ() {
        super("MigXmaAudioPlaybackButton");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        int iA0J = AbstractC36435HSq.A0J(AbstractC165607oQ.A09(c41681s6), C01882._name_removed__res_0x7f19000b);
        AbstractC53732aN.A05(c44301x5, i, i2, iA0J, iA0J);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C39194Iih c39194Iih = (C39194Iih) obj;
        FbUserSession fbUserSession = this.A03;
        Uri uri = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        Message message = this.A04;
        C39194Iih.A00(c39194Iih, i);
        c39194Iih.A00 = i2;
        Context context = c41681s6.A0C;
        C40896JWz c40896JWz = new C40896JWz(fbUserSession, c39194Iih);
        A7t a7t = new A7t(5, fbUserSession, context, message);
        KEJ kej = c40896JWz.A04;
        if (kej.A00 == null) {
            kej.A00 = (C42113Jvg) C272118f.A01(114900);
        }
        J3V j3v = c40896JWz.A00;
        C40859JVl c40859JVl = c40896JWz.A03;
        if (j3v != null) {
            kej.A01.remove(j3v.A01, c40859JVl);
        }
        C24750yX.A0G(uri, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        J3V j3v2 = new J3V();
        j3v2.A01 = uri;
        Uri uri2 = Uri.EMPTY;
        C24750yX.A0D(uri2);
        j3v2.A00 = uri2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c40896JWz.A00 = j3v2;
        kej.A00(c40859JVl, j3v2);
        C39194Iih c39194Iih2 = c40896JWz.A02;
        c39194Iih2.A0A.setOnClickListener(new K0A(a7t, c40896JWz, 52));
        if (C18N.A1X(C1CO.A03(), 72339756209736507L)) {
            c39194Iih2.A02 = new JO2(c40896JWz);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C39194Iih c39194Iih = (C39194Iih) obj;
        FbUserSession fbUserSession = this.A03;
        Uri uri = this.A02;
        AbstractC36439HSu.A1A(c39194Iih);
        C39194Iih.A01(c39194Iih, (short) 4);
        C40896JWz c40896JWz = new C40896JWz(fbUserSession, c39194Iih);
        if (C18N.A1X(C1CO.A03(), 72339756209802044L)) {
            J3V j3v = c40896JWz.A00;
            if (j3v == null) {
                C24750yX.A0G(uri, 1);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                j3v = new J3V();
                j3v.A01 = uri;
                Uri uri2 = Uri.EMPTY;
                C24750yX.A0D(uri2);
                j3v.A00 = uri2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c40896JWz.A00 = j3v;
            }
            KEJ kej = c40896JWz.A04;
            kej.A01(j3v);
            c40896JWz.A00(kej);
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                ITZ itz = (ITZ) c1gb;
                C203449kp c203449kp = this.A05;
                C203449kp c203449kp2 = itz.A05;
                if (c203449kp != null) {
                    if (c203449kp.equals(c203449kp2)) {
                    }
                } else if (c203449kp2 != null) {
                    return false;
                }
                Uri uri = this.A02;
                Uri uri2 = itz.A02;
                if (uri != null) {
                    if (!uri.equals(uri2)) {
                        return false;
                    }
                } else if (uri2 != null) {
                    return false;
                }
                if (this.A00 == itz.A00) {
                    FbUserSession fbUserSession = this.A03;
                    FbUserSession fbUserSession2 = itz.A03;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    Message message = this.A04;
                    Message message2 = itz.A04;
                    if (message != null) {
                        if (!message.equals(message2)) {
                            return false;
                        }
                    } else if (message2 != null) {
                        return false;
                    }
                    if (this.A01 != itz.A01) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new C39194Iih(context);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        ITZ itz = (ITZ) c1gb;
        ITZ itz2 = (ITZ) c1gb2;
        return (AbstractC57752iI.A00(itz == null ? null : itz.A02, itz2 == null ? null : itz2.A02) && AbstractC57752iI.A00(itz == null ? null : Integer.valueOf(itz.A01), itz2 == null ? null : Integer.valueOf(itz2.A01)) && AbstractC57752iI.A00(itz == null ? null : itz.A04, itz2 != null ? itz2.A04 : null)) ? false : true;
    }
}
