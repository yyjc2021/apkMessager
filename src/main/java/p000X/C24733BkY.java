package p000X;

import android.graphics.Typeface;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.model.HighlightsMemberContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BkY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24733BkY extends C1H4 {
    public FbUserSession A00;
    public C45761zk A01;
    public C22485AmP A02;
    public C22711AqC A03;
    public HighlightsFeedContent A04;
    public C22487AmR A05;
    public C23916BQt A06;
    public MigColorScheme A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Uri uriA04;
        C51332Ox c51332OxA00;
        String str;
        C24750yX.A0G(c479229a, 0);
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190002);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA05);
        Integer num2 = C0RG.A0C;
        C29X c29xA0R = AbstractC165637oT.A0R(C61672qw.A00(c29xA00, num2, 0.0f, 1), num2, 2, false);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C46M c46m = (C46M) C272118f.A01(65608);
        FbUserSession fbUserSession = this.A00;
        C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A04(AbstractC480329m.A00(c2h4A0V2), fbUserSession, 16670);
        HighlightsFeedContent highlightsFeedContent = this.A04;
        String str2 = highlightsFeedContent.A0f;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        DB4 db4 = DB4.A00;
        String str4 = C18O.A1W(AbstractC27691D0a.A00(highlightsFeedContent), CLU.A0C) ? null : highlightsFeedContent.A0c;
        if (str2.length() == 0 && highlightsFeedContent.A01 == CLU.A0D.value) {
            User userA0Y = C18P.A0Y();
            List list = highlightsFeedContent.A0k;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                AbstractC22358AkJ.A1V(String.valueOf(((HighlightsMemberContent) obj).A00), userA0Y != null ? userA0Y.A17 : null, obj, arrayListA0t);
            }
            HighlightsMemberContent highlightsMemberContent = (HighlightsMemberContent) AbstractC12100Xa.A0a(arrayListA0t, 0);
            if (highlightsMemberContent != null && (str = highlightsMemberContent.A07) != null) {
                str3 = str;
            }
            HighlightsMemberContent highlightsMemberContent2 = (HighlightsMemberContent) AbstractC12100Xa.A0a(arrayListA0t, 1);
            str2 = str3;
            str4 = highlightsMemberContent2 != null ? highlightsMemberContent2.A07 : null;
        }
        HighlightsFeedContent highlightsFeedContent2 = this.A04;
        C24750yX.A0G(c46m, 0);
        C24750yX.A0G(highlightsFeedContent2, 1);
        EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
        if (str4 != null) {
            try {
                uriA04 = C0C4.A04(str4);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
            Uri uriA042 = null;
            try {
                uriA042 = C0C4.A04(str2);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            C51162Od c51162OdA03 = C36571hz.A03(c36571hz);
            c51162OdA03.A01(enumC51172Oe);
            ImmutableList immutableListM412of = ImmutableList.m412of((Object) uriA04, (Object) uriA042);
            C24750yX.A0G(immutableListM412of, 0);
            c51162OdA03.A06 = immutableListM412of;
            c51332OxA00 = c51162OdA03.A00();
        } else {
            Uri uriA043 = null;
            try {
                uriA043 = C0C4.A04(str2);
            } catch (SecurityException | UnsupportedOperationException unused3) {
            }
            UserKey.A00(highlightsFeedContent2.A0L);
            C24750yX.A0G(this.A05, 1);
            C51162Od c51162OdA032 = C36571hz.A03(c36571hz);
            c51162OdA032.A01 = uriA043;
            c51162OdA032.A01(enumC51172Oe);
            C24750yX.A0G(num, 0);
            c51162OdA032.A08 = num;
            c51332OxA00 = c51162OdA032.A00();
        }
        C53292Zf c53292Zf = AbstractC26692Ci0.A01;
        C53332Zj c53332ZjA05 = C53322Zi.A05(c2h4A0V2.A00);
        c53332ZjA05.A2P(fbUserSession);
        c53332ZjA05.A2Q(c53292Zf);
        MigColorScheme migColorScheme = this.A07;
        c53332ZjA05.A2R(migColorScheme);
        c53332ZjA05.A2S(c51332OxA00);
        EnumC53302Zg enumC53302Zg = this.A04.A01 == CLU.A0D.value ? EnumC53302Zg.CIRCULAR : EnumC53302Zg.ROUND_RECT;
        C53322Zi c53322Zi = c53332ZjA05.A01;
        c53322Zi.A07 = enumC53302Zg;
        int iIntValue = c51332OxA00.A07.intValue();
        c53322Zi.A00 = iIntValue != 1 ? iIntValue != 2 ? 0 : migColorScheme.BB9() : migColorScheme.BBA();
        DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) c46m;
        Long lAvK = defaultPresenceManager.AvK(UserKey.A00(highlightsFeedContent2.A0L));
        c53322Zi.A0C = lAvK != null ? defaultPresenceManager.AvL(lAvK) : null;
        AbstractC22355AkG.A1H(c53332ZjA05, C22383Akj.A0B(c2h4A0V2, this, 9));
        AbstractC165617oR.A1L(c53332ZjA05, new C22549AnT(10, enumC51172Oe, c2h4A0V2, this));
        AbstractC22359AkK.A1K(c53332ZjA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0R);
        AbstractC22363AkO.A1J(c2h4A0V, C01882._name_removed__res_0x7f19001b);
        C29X c29xA0I = AbstractC22361AkM.A0I(null);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession2 = this.A00;
        HighlightsFeedContent highlightsFeedContent3 = this.A04;
        MigColorScheme migColorScheme2 = this.A07;
        C22485AmP c22485AmP = this.A02;
        C22711AqC c22711AqC = this.A03;
        C23916BQt c23916BQt = this.A06;
        Typeface typeface = C25214BsR.A06;
        C24750yX.A0G(fbUserSession2, 1);
        C24750yX.A0G(highlightsFeedContent3, 2);
        AbstractC22363AkO.A0u(3, migColorScheme2, c22485AmP, c22711AqC, c23916BQt);
        C25214BsR c25214BsR = new C25214BsR();
        c25214BsR.A00 = fbUserSession2;
        c25214BsR.A03 = highlightsFeedContent3;
        c25214BsR.A05 = migColorScheme2;
        c25214BsR.A01 = c22485AmP;
        c25214BsR.A02 = c22711AqC;
        c25214BsR.A04 = c23916BQt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V3.A00(c25214BsR);
        C45761zk c45761zk = this.A01;
        long j = C25036BpR.A06;
        C24750yX.A0G(c45761zk, 5);
        C25036BpR c25036BpR = new C25036BpR();
        c25036BpR.A00 = fbUserSession2;
        c25036BpR.A04 = highlightsFeedContent3;
        c25036BpR.A05 = migColorScheme2;
        c25036BpR.A02 = c22485AmP;
        c25036BpR.A01 = c45761zk;
        c25036BpR.A03 = c22711AqC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22358AkJ.A1E(c25036BpR, c41681s62, c2h4A0V3, c2h4A0V, c29xA0I);
        return C2H5.A0T(c41681s6, c2h4A0V);
    }
}
