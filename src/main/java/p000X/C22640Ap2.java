package p000X;

import android.graphics.Color;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01925;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Ap2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22640Ap2 extends C1H4 {
    public final MigColorScheme A00;
    public final int A01;
    public final FbUserSession A02;
    public final MontageAttributionData A03;

    @NeverInline
    public C22640Ap2(FbUserSession fbUserSession, MontageAttributionData montageAttributionData, MigColorScheme migColorScheme, int i) {
        AbstractC22360AkL.A1O(fbUserSession, migColorScheme);
        this.A01 = i;
        this.A03 = montageAttributionData;
        this.A02 = fbUserSession;
        this.A00 = migColorScheme;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(100836);
        int i = this.A01;
        int iAlpha = Color.alpha(i);
        FbUserSession fbUserSession = this.A02;
        C4A5 c4a5A03 = C1CO.A03();
        MontageAttributionData montageAttributionData = this.A03;
        C24750yX.A0G(montageAttributionData, 0);
        if ("assets_DO_NOT_HARDCODE/facebook_icons/music_filled_12_fds-white".equals(C30341EIy.A00(montageAttributionData))) {
            AbstractC272018e.A05(147880);
            if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341731894435409L)) {
                return C2H5.A00(c479229a.A06);
            }
            C29Y c29y = C29X.A02;
            C29X c29xA0J = AbstractC165637oT.A0J(C61682qx.A00(null, C0RG.A00, 0, AbstractC165617oR.A05()), 14.0d, 0);
            long jA0H = AbstractC165627oS.A0H();
            C29X c29xA00 = AbstractC120875mq.A00(AbstractC165637oT.A0M(c29xA0J, AbstractC22354AkF.A0o(0, jA0H), 0, jA0H), iAlpha / 255.0f);
            C41681s6 c41681s6 = c479229a.A06;
            return AbstractC165607oQ.A0Y(new C5LK(null, null, AbstractC22362AkN.A0K(null, 4.0d, 0), Integer.valueOf(C01925.messenger_notes_soundwave), Integer.valueOf(i), null, null, 0.5f, -1, true), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA00);
        }
        if ("assets_DO_NOT_HARDCODE/facebook_icons/reshare_filled_12_fds-white".equals(C30341EIy.A00(montageAttributionData))) {
            long jA06 = AbstractC165617oR.A06();
            C29Y c29y2 = C29X.A02;
            C29X c29xA002 = AbstractC120875mq.A00(AbstractC165647oU.A0P(null, C0RG.A00, 0, jA06), iAlpha / 255.0f);
            C41681s6 c41681s62 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
            MigColorScheme migColorScheme = this.A00;
            return AbstractC165607oQ.A0Y(new C4A4(ImageView.ScaleType.CENTER_INSIDE, EnumC34131dQ.A6K, EnumC45771zl.SIZE_32, AbstractC22362AkN.A0K(null, 2.0d, 0), EnumC45781zm.A04, migColorScheme, C0RG.A01), c41681s62, c2h4A0V, c29xA002);
        }
        if (!"assets_DO_NOT_HARDCODE/facebook_icons/smart-glasses_filled_12_fds-white".equals(C30341EIy.A00(montageAttributionData)) || !C18N.A1X(c4a5A03, 72343050449331659L)) {
            return C2H5.A00(c479229a.A06);
        }
        C03G c03gA0x = AbstractC22352AkD.A0x();
        C23878BPf c23878BPf = new C23878BPf(c03gA0x, 1);
        long jA062 = AbstractC165617oR.A06();
        C29Y c29y3 = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC120875mq.A00(AbstractC165647oU.A0P(null, C0RG.A00, 0, jA062), iAlpha / 255.0f), C0RG.A0Y, new C29959E3a(c03gA0x, 12));
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        C24085Ba6 c24085Ba6 = new C24085Ba6();
        c24085Ba6.A00 = c23878BPf;
        return AbstractC22358AkJ.A0S(c24085Ba6, c41681s63, c2h4A0V2, c29xA0Y);
    }
}
