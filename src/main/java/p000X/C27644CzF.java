package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.customization.theme.creation.CustomThemeCreationFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.CzF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27644CzF {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public ThreadKey A08;
    public D5Q A09;
    public C93784aG A0A;
    public MigColorScheme A0B;
    public InterfaceC30105E8r A0C;
    public ThreadThemeInfo A0D;
    public String A0E;
    public String A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    public static final void A00(C27644CzF c27644CzF) {
        c27644CzF.A0C.C1D();
        C56772gW c56772gW = new C56772gW();
        C56762gV c56762gV = InterfaceC56752gU.A00;
        MigColorScheme migColorScheme = c27644CzF.A0B;
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        c33291beA0Z.A01 = C18N.A0g();
        boolean zA1Z = AbstractC22362AkN.A1Z(c33291beA0Z, migColorScheme);
        ThreadThemeInfo threadThemeInfo = C56762gV.A00;
        c56772gW.A0T = zA1Z ? 1311083613590042L : 1445431836365195L;
        c56772gW.A0S = 1445431836365195L;
        ThreadThemeInfo threadThemeInfo2 = new ThreadThemeInfo(c56772gW);
        CXQ cxq = (CXQ) C273418w.A0D(c27644CzF.A07);
        Context context = c27644CzF.A00;
        FbUserSession fbUserSession = c27644CzF.A02;
        C0X0 c0x0 = c27644CzF.A01;
        if (c0x0 == null) {
            throw AnonymousClass001.A0O();
        }
        cxq.A00(context, c0x0, fbUserSession, c27644CzF.A08, threadThemeInfo2, c27644CzF.A0E, "remove_theme_dialog", c27644CzF.A0I);
    }

    public void A01() {
        ThreadKey threadKey = this.A08;
        if (threadKey != null) {
            C27431Cuy c27431Cuy = (C27431Cuy) C273418w.A0D(this.A06);
            FbUserSession fbUserSession = this.A02;
            c27431Cuy.A00(threadKey);
            Context context = this.A00;
            C273418w c273418wA01 = C273318u.A01(context, 82658);
            C22382Aki c22382Aki = new C22382Aki(this, 36);
            C0X0 c0x0 = this.A01;
            if (c0x0 != null) {
                ((C143036mS) C273418w.A0D(c273418wA01)).A0K(context, c0x0, C2ON.A0r, fbUserSession, EnumC25928CKa.A0J, threadKey, c22382Aki, C29973E3o.A00(c22382Aki, 47));
            }
        }
    }

    public void A02() {
        ThreadKey threadKey = this.A08;
        if (threadKey != null) {
            if (threadKey.A15()) {
                C273418w.A0G(this.A03);
                FbUserSession fbUserSession = this.A02;
                C24750yX.A0G(fbUserSession, 0);
                if (threadKey.A15()) {
                    AbstractC22359AkK.A0r(fbUserSession).A01(C22463Am3.A00(fbUserSession, threadKey, 40), threadKey.A01);
                }
            } else {
                C273418w.A0G(this.A05);
                GSY.A02(threadKey);
            }
        }
        Context context = this.A00;
        String strA0t = C18N.A0t(context, 2132021258);
        String strA0t2 = C18N.A0t(context, 2132021255);
        String strA0t3 = C18N.A0t(context, 2132021257);
        C23061AwO c23061AwOA04 = this.A0A.A04(context);
        c23061AwOA04.A0P(strA0t);
        c23061AwOA04.A0J(strA0t2);
        DDF.A01(c23061AwOA04, strA0t3, this, 107);
        c23061AwOA04.A0E(DialogInterfaceOnClickListenerC27909DCx.A00, context.getString(2132021256));
        c23061AwOA04.A03();
    }

    public void A03(CXl cXl) {
        ThreadKey threadKey;
        FbUserSession fbUserSession;
        C24750yX.A0G(cXl, 0);
        C0X0 c0x0 = this.A01;
        if (c0x0 == null || (threadKey = this.A08) == null) {
            return;
        }
        if (threadKey.A15()) {
            C273418w.A0G(this.A03);
            fbUserSession = this.A02;
            C24750yX.A0G(fbUserSession, 0);
            AbstractC22359AkK.A0r(fbUserSession).A01(C22463Am3.A00(fbUserSession, threadKey, 39), threadKey.A01);
        } else {
            C273418w.A0G(this.A05);
            fbUserSession = this.A02;
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_customthreads_click_upload");
            if (c62112rgA0A.isSampled()) {
                AbstractC22354AkF.A19(c62112rgA0A);
                c62112rgA0A.A7f("picker_location", "chat_theme_preview");
                AbstractC22358AkJ.A18(c62112rgA0A, threadKey);
                AbstractC22361AkM.A18(c62112rgA0A, threadKey);
                c62112rgA0A.Beo();
            }
        }
        C26952CmG c26952CmG = (C26952CmG) C273418w.A0D(this.A04);
        Context context = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, context, fbUserSession);
        CHG chg = MigBottomSheetDialogFragment.A00;
        C27309CsP c27309CsP = new C27309CsP(context, fbUserSession, threadKey, cXl, c26952CmG);
        CustomThemeCreationFragment customThemeCreationFragment = new CustomThemeCreationFragment();
        customThemeCreationFragment.A00 = c27309CsP;
        customThemeCreationFragment.A1H(c0x0, "CustomThemeCreationFragment", zA0Q);
    }

    public void A04(CXl cXl, ThreadThemeInfo threadThemeInfo, Integer num, boolean z) {
        C28213DQl c28213DQl = new C28213DQl(this, cXl, threadThemeInfo, num, z);
        C0X0 c0x0 = this.A01;
        if (c0x0 == null) {
            throw AnonymousClass001.A0O();
        }
        C32799FcA c32799FcA = new C32799FcA();
        c32799FcA.A01 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MigColorScheme migColorScheme = this.A0B;
        C24750yX.A0G(migColorScheme, 0);
        c32799FcA.A04 = migColorScheme;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (!z) {
            builder.add((Object) new C28205DQd(EnumC34131dQ.A30, this, C18N.A0t(this.A00, 2132023175), R.id._name_removed__res_0x7f0b094f));
        }
        Context context = this.A00;
        builder.add((Object) new C28205DQd(EnumC34131dQ.A1h, this, C18N.A0t(context, 2132023177), R.id._name_removed__res_0x7f0b0951));
        if (z) {
            builder.add((Object) new C28205DQd(EnumC34131dQ.A16, this, C18N.A0t(context, 2132023176), R.id._name_removed__res_0x7f0b0950));
        }
        D5Q d5qA00 = D5Q.A00(c32799FcA, c28213DQl, C1C4.A01(builder));
        this.A09 = d5qA00;
        d5qA00.A03();
    }
}
