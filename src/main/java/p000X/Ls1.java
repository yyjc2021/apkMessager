package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Ls1 extends C1H4 {
    public final FbUserSession A00;
    public final C29X A01;
    public final C46796MQh A02;
    public final MVj A03;
    public final C48036MsW A04;
    public final MFO A05;
    public final MigColorScheme A06;
    public final boolean A07;
    public final boolean A08;

    public Ls1(FbUserSession fbUserSession, C29X c29x, C46796MQh c46796MQh, MVj mVj, C48036MsW c48036MsW, MFO mfo, MigColorScheme migColorScheme, boolean z, boolean z2) {
        C18P.A1J(fbUserSession, migColorScheme);
        this.A00 = fbUserSession;
        this.A03 = mVj;
        this.A06 = migColorScheme;
        this.A07 = z;
        this.A02 = c46796MQh;
        this.A05 = mfo;
        this.A08 = z2;
        this.A04 = c48036MsW;
        this.A01 = c29x;
    }

    public static final void A05(View view, C46796MQh c46796MQh, MVj mVj, C48036MsW c48036MsW) {
        if (c48036MsW != null) {
            c48036MsW.A01.A01(EnumC46617MHz.A02, c48036MsW.A02._promotionId);
        }
        NM5 nm5 = mVj.A01;
        if (nm5 != null) {
            nm5.A06(c46796MQh != null ? c46796MQh.A00 : null);
            View.OnClickListener onClickListener = mVj.A00;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public static final void A06(View view, C46796MQh c46796MQh, MVj mVj, C48036MsW c48036MsW) {
        if (c48036MsW != null) {
            c48036MsW.A01.A01(EnumC46617MHz.A03, c48036MsW.A02._promotionId);
        }
        NM5 nm5 = mVj.A01;
        if (nm5 != null) {
            nm5.A04(c46796MQh != null ? c46796MQh.A00 : null);
            View.OnClickListener onClickListener = mVj.A00;
            if (onClickListener == null || !AbstractC33474FqD.A00(nm5.A0B.primaryAction)) {
                return;
            }
            onClickListener.onClick(view);
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MVj mVj = this.A03;
        if (mVj == null) {
            throw C18N.A0k();
        }
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A07;
        boolean z2 = this.A08;
        MigColorScheme migColorScheme = this.A06;
        C46796MQh c46796MQh = this.A02;
        MFO mfo = this.A05;
        C48036MsW c48036MsW = this.A04;
        C29X c29x = this.A01;
        if (!z2) {
            return new C25134Br1(fbUserSession, null, c29x, mfo, new C49626Nrm(fbUserSession, c46796MQh, this, mVj, c48036MsW), migColorScheme, null, mVj.A03, mVj.A06, mVj.A02, mVj.A04, mVj.A05, mVj.A07, z);
        }
        C27311CsR c27311CsR = new C27311CsR(fbUserSession, c46796MQh, this, mVj, c48036MsW);
        C18P.A1J(fbUserSession, migColorScheme);
        C24750yX.A0G(c29x, 5);
        C25008Boz c25008Boz = new C25008Boz();
        c25008Boz.A00 = fbUserSession;
        c25008Boz.A03 = mVj;
        c25008Boz.A04 = migColorScheme;
        c25008Boz.A02 = c27311CsR;
        c25008Boz.A01 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25008Boz;
    }
}
