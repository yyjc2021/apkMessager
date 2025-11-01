package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.stickers.model.Sticker;
import redex.C$StoreFenceHelper;

/* renamed from: X.AlM */
/* loaded from: classes6.dex */
public abstract class AbstractC22422AlM implements InterfaceC163967lM {
    public final C273418w A02;
    public final C146246sF A03;
    public final C146266sH A04;
    public final C273418w A01 = C273318u.A00(69266);
    public final C273418w A00 = C273318u.A00(101274);

    public AbstractC22422AlM(int i) {
        C271918d.A00(148124).get();
        this.A03 = new C146246sF((C139276fd) C273418w.A0D(this.A01), i);
        this.A02 = C273318u.A00(69152);
        C273418w.A0G(this.A00);
        this.A04 = new C146266sH(i);
    }

    public boolean A00() {
        AbstractC22360AkL.A1B(this.A02, C1BN.A02());
        return C18N.A1X(C1CO.A08(), 36320725946155766L);
    }

    public boolean A01() {
        AbstractC22360AkL.A1B(this.A02, C1BN.A02());
        return C18N.A1X(C1CO.A08(), 36320725946745594L);
    }

    public boolean A02(FbUserSession fbUserSession, CKJ ckj) {
        return true;
    }

    @Override // p000X.InterfaceC163967lM
    public C1GB AKa(Drawable drawable, Uri uri, CallerContext callerContext, C41681s6 c41681s6, C89744Gn c89744Gn, C89744Gn c89744Gn2, C89744Gn c89744Gn3, C89744Gn c89744Gn4, Sticker sticker, CKJ ckj, CharSequence charSequence, int i, int i2, boolean z) {
        C24750yX.A0G(callerContext, 8);
        C2CD c2cdA00 = C2CD.A00(uri);
        InterfaceC162197iL interfaceC162197iLA01 = c2cdA00 != null ? C5LL.A01(c2cdA00.A05, null) : null;
        Uri uriA06 = ((C139276fd) C273418w.A0D(this.A01)).A06(sticker);
        boolean zA1P = C18P.A1P(98528);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        if (interfaceC162197iLA01 != null || uriA06 == null || !zA1P || !A02(fbUserSessionA09, ckj)) {
            return this.A04.AKa(drawable, uri, callerContext, c41681s6, c89744Gn, c89744Gn2, c89744Gn3, c89744Gn4, sticker, ckj, charSequence, i, i2, z);
        }
        C25259BtF c25259BtF = new C25259BtF();
        c25259BtF.A02 = drawable;
        c25259BtF.A03 = uriA06;
        c25259BtF.A08 = charSequence;
        c25259BtF.A01 = i;
        c25259BtF.A00 = i2;
        c25259BtF.A04 = c89744Gn;
        c25259BtF.A06 = c89744Gn2;
        c25259BtF.A07 = c89744Gn3;
        c25259BtF.A05 = c89744Gn4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25259BtF;
    }

    @Override // p000X.InterfaceC163967lM
    public InterfaceC164747mh B74(Sticker sticker, boolean z) {
        return (((C139276fd) C273418w.A0D(this.A01)).A06(sticker) == null || ((!A00() || z) && !(A01() && z))) ? this.A04.A00 : this.A03;
    }
}
