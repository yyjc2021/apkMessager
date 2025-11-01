package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableSet;
import java.util.BitSet;

/* renamed from: X.Ewx */
/* loaded from: classes7.dex */
public final class C31993Ewx extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MessengerAccountSwitchUiInfo A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C31993Ewx() {
        super("LoadingScreen");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0118  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int iAtr;
        Uri uriA04;
        C51332Ox c51332OxA0E;
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A03;
        MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo = this.A02;
        C0X0 c0x0 = this.A00;
        C45501zI c45501zI = (C45501zI) AbstractC272018e.A05(65908);
        C1080755n c1080755n = (C1080755n) C272118f.A01(49616);
        C36571hz c36571hz = (C36571hz) C1C7.A04(fbUserSession, 16670);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C45491zH c45491zH = new C45491zH(c41681s6, new C45431zB());
        C45431zB c45431zB = c45491zH.A01;
        c45431zB.A01 = fbUserSession;
        BitSet bitSet = c45491zH.A02;
        bitSet.set(3);
        AnonymousClass207 anonymousClass207A05 = AnonymousClass206.A05(c41681s6);
        anonymousClass207A05.A2P(fbUserSession);
        anonymousClass207A05.A2R(migColorScheme);
        Context context = c41681s6.A0C;
        anonymousClass207A05.A2S(context.getString(2132023824));
        anonymousClass207A05.A2Q(new C35234Gnt());
        c45431zB.A02 = anonymousClass207A05.A2N().makeShallowCopy();
        c45431zB.A00 = c0x0;
        bitSet.set(4);
        EnumC32451FKt enumC32451FKtA00 = messengerAccountSwitchUiInfo.A00();
        EnumC32451FKt enumC32451FKt = EnumC32451FKt.A03;
        c45431zB.A09 = enumC32451FKtA00 == enumC32451FKt ? ImmutableList.m410of() : c45501zI.A00(C45531zL.A00(context, c0x0, fbUserSession, null, null, null, migColorScheme, C33901cz.A01, C18M.A00(776)), RegularImmutableSet.A05, "");
        bitSet.set(0);
        String str = messengerAccountSwitchUiInfo.A04;
        boolean zA1W = C18O.A1W(enumC32451FKtA00, enumC32451FKt);
        if (C1080755n.A01(c1080755n)) {
            C4GG it = C1080755n.A00(c1080755n).values().iterator();
            int iA08 = 0;
            while (it.hasNext()) {
                iA08 += C18P.A08(it);
            }
            C0M4 c0m4 = c1080755n.A04;
            iAtr = (iA08 + C18N.A0Q(c0m4).Atr(C30721Ph.A0G, 0)) - C18N.A0Q(c0m4).Atr(AbstractC1083156q.A00(str, !zA1W), 0);
            c1080755n.A02 = true;
            c1080755n.A00 = iAtr;
        } else {
            iAtr = 0;
        }
        c45431zB.A04 = new C42271tO(iAtr, "RED_WITH_TEXT");
        c45431zB.A07 = migColorScheme;
        bitSet.set(2);
        String str2 = messengerAccountSwitchUiInfo.A03;
        if (str2 != null) {
            try {
                uriA04 = C0C4.A04(str2);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c51332OxA0E = uriA04 != null ? c36571hz.A0E(uriA04, EnumC51172Oe.A0T) : c36571hz.A0L(C18N.A0a(messengerAccountSwitchUiInfo.A04), EnumC51172Oe.A0T);
        }
        c45431zB.A08 = c51332OxA0E;
        c45431zB.A06 = new C35231Gnq();
        bitSet.set(1);
        c45431zB.A0C = false;
        bitSet.set(5);
        c26uA01.A2P(c45491zH.A2N());
        C480129k c480129kA05 = C29h.A05(c41681s6);
        c480129kA05.A2P(fbUserSession);
        c480129kA05.A2Q(new C35286GpT());
        C24750yX.A0G(migColorScheme, 0);
        AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
        c26uA01.A2P(c480129kA05.A2N());
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0G();
        c26uA012.A2V();
        c26uA012.A0K();
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0a(20.0f);
        AbstractC165607oQ.A1K(c26uA012, anonymousClass273A01);
        C22876At8 c22876At8A05 = C22877At9.A05(c41681s6);
        c22876At8A05.A2P(48.0f);
        c22876At8A05.A2Q(migColorScheme);
        c26uA012.A2P(c22876At8A05.A2N());
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o.A2p(migColorScheme);
        String str3 = messengerAccountSwitchUiInfo.A02;
        boolean zA0A = AbstractC29281Ij.A0A(str3);
        Resources resources = context.getResources();
        AbstractC22358AkJ.A1P(c2heA0o, zA0A ? resources.getString(2132029813) : AbstractC93744aC.A0l(resources, str3, 2132029812));
        c2heA0o.A2Q();
        c2heA0o.A0y(20.0f);
        c2heA0o.A0a(80.0f);
        AbstractC165607oQ.A1L(c26uA012, c2heA0o);
        c26uA012.A0e(254.0f);
        c26uA01.A2P(c26uA012.A00);
        c26uA01.A0x(56.0f);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A01, this.A00};
    }
}
