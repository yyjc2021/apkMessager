package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.user.model.UserKey;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bhn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24562Bhn extends C1H4 {
    public FbUserSession A00;
    public InterfaceC881948z A01;
    public C78483kl A02;
    public C2QP A03;
    public MigColorScheme A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        ?? A1R;
        Object obj;
        Object obj2;
        Object obj3;
        C1GB c64792wc;
        String strA0r;
        C24750yX.A0G(c479229a, 0);
        C35791gc c35791gc = (C35791gc) AbstractC272018e.A05(68418);
        NotePrompt notePrompt = this.A02.A01;
        C24750yX.A0G(notePrompt, 1);
        DWC dwc = new DWC();
        dwc.A00 = notePrompt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List list = notePrompt.A09;
        if (list != null) {
            A1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                A1R.add(((NotePromptResponse) it.next()).A03.A0n);
            }
        } else {
            A1R = C17700kr.A00;
        }
        int size = A1R.size();
        if (size == 1) {
            obj = A1R.get(0);
            obj2 = null;
            obj3 = null;
        } else if (size == 2) {
            obj = A1R.get(0);
            obj3 = A1R.get(1);
            obj2 = null;
        } else if (size != 3) {
            obj2 = null;
            obj3 = null;
            obj = null;
        } else {
            obj2 = A1R.get(0);
            obj = A1R.get(1);
            obj3 = A1R.get(2);
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA0d = AbstractC22362AkN.A0d(C61692qy.A01(AbstractC22360AkL.A0W(AbstractC22360AkL.A0U(null, num, 1), C29976E3r.A01(this, 5), 2), C0RG.A03, C29976E3r.A01(this, 6), 2), c479229a, 2132029304, 0);
        C29976E3r c29976E3rA01 = C29976E3r.A01(this, 7);
        Integer num2 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA0d, num2, c29976E3rA01);
        C28u c28u = C28u.FLEX_END;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA0F = AbstractC165627oS.A0F();
        Integer num3 = C0RG.A0A;
        C29X c29xA00 = C61682qx.A00(null, num3, 0, jA0F);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C29X c29xA0U = AbstractC22360AkL.A0U(C61672qw.A00(AbstractC165637oT.A0O(c29xA00, num2, AbstractC480629q.A00(C41681s6.A00(c41681s62), fbUserSession, c35791gc), 0), C0RG.A01, 1.0f, 1), num, 1);
        C28u c28u2 = C28u.CENTER;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        Context contextA00 = C41681s6.A00(c41681s63);
        C29X c29xA0O = AbstractC165637oT.A0O(null, num3, 8.0f + AbstractC480629q.A01(contextA00, fbUserSession, c35791gc), 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        UserKey userKey = this.A02.A01.A06.A0n;
        C24750yX.A0C(userKey);
        MigColorScheme migColorScheme = this.A04;
        FbUserSession fbUserSession2 = this.A00;
        C53292Zf c53292Zf = AbstractC81493qN.A03;
        C28u c28u3 = C28u.FLEX_START;
        C29X c29xA01 = C61692qy.A01(null, num2, c28u3, 1);
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        EnumC53392Zp enumC53392Zp = EnumC53392Zp.A04;
        c2h4A0V4.A00(new C64792wc(fbUserSession2, c29xA01, c53292Zf, null, enumC53342Zk, enumC53342Zk, enumC53392Zp, migColorScheme, userKey, null, 0));
        UserKey userKey2 = (UserKey) obj3;
        UserKey userKey3 = userKey2 == null ? this.A02.A01.A06.A0n : userKey2;
        C24750yX.A0F(userKey3);
        MigColorScheme migColorScheme2 = this.A04;
        FbUserSession fbUserSession3 = this.A00;
        C53292Zf c53292Zf2 = AbstractC81493qN.A01;
        C29X c29xA012 = C61692qy.A01(null, num2, c28u3, 1);
        Integer num4 = C0RG.A09;
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA012, num4, 0, jA0F), num3, 0, jA0F);
        int i = userKey2 == null ? 4 : 0;
        Integer num5 = C0RG.A0u;
        AbstractC22359AkK.A1H(new C64792wc(fbUserSession3, AbstractC165627oS.A0Y(c29xA002, num5, new C70173Jq(i)), c53292Zf2, null, enumC53342Zk, enumC53342Zk, enumC53392Zp, migColorScheme2, userKey3, dwc, 0), c41681s64, c2h4A0V4, c2h4A0V3);
        MigColorScheme migColorScheme3 = this.A04;
        UserKey userKey4 = (UserKey) obj2;
        UserKey userKey5 = userKey4 == null ? this.A02.A01.A06.A0n : userKey4;
        C24750yX.A0F(userKey5);
        c2h4A0V3.A00(new C64792wc(this.A00, AbstractC165627oS.A0Y(C61682qx.A00(AbstractC165637oT.A0O(C61692qy.A01(null, num2, c28u3, 1), num4, 14.0d, 0), num3, 0, jA0F), num5, new C70173Jq(userKey4 == null ? 4 : 0)), AbstractC81493qN.A00, null, enumC53342Zk, enumC53342Zk, enumC53392Zp, this.A04, userKey5, dwc, 0));
        UserKey userKey6 = (UserKey) obj;
        C29X c29xA013 = C61692qy.A01(null, num2, c28u3, 1);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num6 = C0RG.A0Y;
        C29X c29xA003 = C61682qx.A00(AbstractC165637oT.A0O(C61692qy.A01(c29xA013, num6, c2gd, 1), num6, 6.0d, 1), C0RG.A0j, 1, jA0F);
        if (userKey6 == null) {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            Context contextA002 = AbstractC480329m.A00(c2h4A0V3);
            MigColorScheme migColorScheme4 = this.A04;
            C29X c29xA0N = AbstractC22361AkM.A0N(AbstractC22361AkM.A0N(C61692qy.A01(c29xA003, num2, new C82483sA(contextA002, migColorScheme4, contextA002.getResources().getDimension(C01882._name_removed__res_0x7f190047), migColorScheme4.Az7(), false), 2), c2h4A0V3, num2, C01882._name_removed__res_0x7f19009a, 0), c2h4A0V3, num, C01882._name_removed__res_0x7f19009a, 0);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
            C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V5, 0);
            AbstractC22353AkE.A1D(EnumC34131dQ.A5n, c45761zkA0O, c49312FhA0V, migColorScheme4.B7P());
            c49312FhA0V.A1A(C01882._name_removed__res_0x7f190014);
            c49312FhA0V.A1K(C01882._name_removed__res_0x7f190014);
            c49312FhA0V.A1o(c28u2);
            AbstractC165607oQ.A1Q(c2h4A0V5, c49312FhA0V);
            c64792wc = C2H5.A0B(c41681s64, c2h4A0V5, c29xA0N);
        } else {
            c64792wc = new C64792wc(this.A00, c29xA003, AbstractC81493qN.A02, null, enumC53342Zk, enumC53342Zk, enumC53392Zp, this.A04, userKey6, dwc, 0);
        }
        AbstractC165627oS.A1I(c64792wc, c41681s63, c2h4A0V3, c2h4A0V2, c29xA0O);
        c2h4A0V2.A00(new C81543qS(this.A00, null, null, migColorScheme3, null, this.A02.A01, null, null));
        int i2 = this.A02.A01.A00;
        if (i2 == 0) {
            strA0r = AbstractC480029j.A08(c2h4A0V2, 2132029237);
        } else {
            strA0r = AbstractC22360AkL.A0r(contextA00.getResources(), i2, R.plurals._name_removed__res_0x7f1200c4);
            C24750yX.A0C(strA0r);
        }
        C29T c29t = C29T.A0A;
        c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC165637oT.A0O(AbstractC165637oT.A0O(C61692qy.A01(null, num2, c28u2, 1), num2, AbstractC81563qU.A00(num2), 0), num3, 2.0d, 0), C29W.A02, EnumC49722Gy.A04, C29V.A09, null, c29t, migColorScheme3, null, strA0r, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        return AbstractC22354AkF.A0c(C2H5.A0J(c41681s62, c2h4A0V2, c29xA0U, c28u2, c28u2), c41681s6, c2h4A0V, c29xA0Y, c28u);
    }
}
