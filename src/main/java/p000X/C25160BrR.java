package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;

/* renamed from: X.BrR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25160BrR extends C1H4 {
    public final MigColorScheme A00;
    public final NotePrompt A01;
    public final FbUserSession A02;
    public final boolean A03;

    public C25160BrR(FbUserSession fbUserSession, MigColorScheme migColorScheme, NotePrompt notePrompt, boolean z) {
        C18Q.A0W(fbUserSession, migColorScheme, notePrompt);
        this.A02 = fbUserSession;
        this.A00 = migColorScheme;
        this.A01 = notePrompt;
        this.A03 = z;
    }

    private final String A05(InterfaceC881248q interfaceC881248q, boolean z) {
        C78543ks c78543ksA0O = AbstractC22358AkJ.A0O();
        Integer num = C0RG.A0z;
        NotePrompt notePrompt = this.A01;
        String strA0y = AbstractC22354AkF.A0y(c78543ksA0O, num, notePrompt.A01 * 1000);
        return z ? AbstractC480029j.A09(interfaceC881248q, strA0y, 2132029247) : AbstractC22356AkH.A0t(interfaceC881248q, AbstractC22353AkE.A0z(notePrompt.A06), strA0y, 2132029246);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA0A = AbstractC22357AkI.A0A();
        C29X c29xA00 = C61672qw.A00(AbstractC22360AkL.A0T(C61682qx.A00(null, C0RG.A08, zA1b ? 1 : 0, jA0A), zA1b ? 1 : 0, jA0A), C0RG.A0C, 0.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A00;
        String str = this.A01.A08;
        C29T c29t = C29T.A0D;
        C29V c29v = C29V.A09;
        C29W c29w = C29W.A02;
        String strA0l = AbstractC93744aC.A0l(AbstractC22358AkJ.A0E(c2h4A0V.A00), str, 2132029217);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, strA0l, 1.0f, Float.MAX_VALUE, 2, true, zA1b, true, zA1b, zA1b, zA1b, true));
        boolean z = this.A03;
        String strA05 = A05(c2h4A0V, z);
        return AbstractC165607oQ.A0Z(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme, null, strA05, null, A05(c2h4A0V, z), 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, true), c41681s6, c2h4A0V, c29xA00);
    }
}
