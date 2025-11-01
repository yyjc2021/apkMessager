package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bot, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25002Bot extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public C81443qI A02;
    public BSc A03;
    public EBA A04;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C79053lt A05(EnumC81693qi enumC81693qi, EnumC34141dR enumC34141dR, InterfaceC881248q interfaceC881248q, String str, String str2, Function0 function0, boolean z) {
        int i;
        boolean z2;
        if (!z) {
            return null;
        }
        C79063lu c79063luA05 = C79053lt.A05(interfaceC881248q.AgU());
        c79063luA05.A2R(this.A00);
        C29Y c29y = C29X.A02;
        List list = this.A03.A03;
        if (list != null) {
            i = list.isEmpty() ? 0 : 4;
        }
        AbstractC22360AkL.A1D(c79063luA05, AbstractC165627oS.A0Y(null, C0RG.A0u, new C70173Jq(i)), C0RG.A00, C29978E3t.A00(enumC81693qi, this, 42));
        List list2 = this.A03.A03;
        if (list2 != null) {
            z2 = list2.isEmpty();
        }
        c79063luA05.A2E(z2);
        c79063luA05.A2S(enumC34141dR);
        c79063luA05.A2P();
        c79063luA05.A2Y(this.A01);
        c79063luA05.A0G();
        AbstractC22356AkH.A1L(c79063luA05, C22663ApP.A01(function0, 44));
        c79063luA05.A2A(str2);
        c79063luA05.A2L(str);
        return c79063luA05.A2O();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C79053lt c79053ltA05;
        boolean zA1Z = AbstractC22360AkL.A1Z(c479229a);
        FbUserSession fbUserSession = this.A00;
        boolean zA02 = C35791gc.A02(fbUserSession);
        C79053lt c79053ltA052 = A05(EnumC81693qi.A09, EnumC34141dR.A2U, c479229a, AbstractC480029j.A08(c479229a, 2132028849), "music_notes_button", new C22464Am4(this, 8), zA02);
        C79053lt c79053ltA053 = A05(EnumC81693qi.A06, EnumC34141dR.A1l, c479229a, AbstractC480029j.A08(c479229a, 2132023239), "gif_notes_button", new C22464Am4(this, 5), true);
        boolean zA03 = C35791gc.A03(fbUserSession);
        C79053lt c79053ltA054 = A05(EnumC81693qi.A0A, EnumC34141dR.A2K, c479229a, AbstractC480029j.A08(c479229a, 2132029226), "notes_prompt_button", new C22464Am4(this, 9), zA03);
        if (this.A03.A0A) {
            MigColorScheme migColorScheme = this.A01;
            C22464Am4 c22464Am4 = new C22464Am4(this, 6);
            C24750yX.A0G(migColorScheme, 1);
            C24153BbC c24153BbC = new C24153BbC();
            c24153BbC.A00 = migColorScheme;
            c24153BbC.A01 = c22464Am4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c79053ltA05 = c24153BbC;
        } else {
            c79053ltA05 = A05(null, EnumC34141dR.A1S, c479229a, AbstractC480029j.A08(c479229a, 2132027016), "mood_notes_button", new C22464Am4(this, 7), C18N.A1X(AbstractC93734aB.A0o(fbUserSession, zA1Z ? 1 : 0), 72340576555111970L));
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1);
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0U = AbstractC22362AkN.A0U(c29xA01, AbstractC22353AkE.A0m(zA1Z ? 1 : 0, jA06), 1, jA06);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c79053ltA052, c41681s62);
        c2h4A0O.A00(c79053ltA053);
        c2h4A0O.A00(c79053ltA054);
        AbstractC165627oS.A1H(c79053ltA05, c41681s62, c2h4A0O, c2h4A0V, c29xA0U);
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
