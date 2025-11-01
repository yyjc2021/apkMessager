package p000X;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.KHm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42694KHm implements InterfaceC22127AgD {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C273418w A05;
    public C273418w A06;
    public ThreadKey A07;
    public MigColorScheme A08;
    public C4H5 A09;
    public InterfaceC44593KzD A0A;
    public boolean A0B;
    public boolean A0C;

    /* JADX WARN: Code restructure failed: missing block: B:17:0x009a, code lost:
    
        if (r8.Ac4(72340851426727950L) != false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x007a  */
    @Override // p000X.InterfaceC22127AgD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        int i;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, c6ba, interfaceC21908AcS);
        C24750yX.A0G(c209489xe, 3);
        C4H5 c4h5 = this.A09;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        c4h5.ARf(AbstractC26593CgI.A00(C9ZB.A0Q, interfaceC164647mX));
        ((C82503sC) C272118f.A01(148438)).A05();
        C272118f.A01(68559);
        FbUserSession fbUserSession = this.A02;
        ThreadKey threadKey = this.A07;
        C24750yX.A0G(fbUserSession, 0);
        C4A5 c4a5A0o = AbstractC93734aB.A0o(threadKey, zA1a ? 1 : 0);
        if (threadKey.A15()) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A0o;
            if (!mobileConfigUnsafeContext.Ac4(72340851426138120L) || !mobileConfigUnsafeContext.Ac4(72340851426072583L)) {
                C4A5 c4a5A03 = C1CO.A03();
                if (threadKey.A1R()) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) c4a5A03;
                    if (mobileConfigUnsafeContext2.Ac4(72340851426465805L)) {
                    }
                }
                C272118f.A01(148152);
                boolean zA00 = C143016mQ.A00(fbUserSession, threadKey);
                boolean z = this.A0C && AbstractC204209mf.A00(interfaceC164647mX);
                this.A04.get();
                Context context = c41681s6.A0C;
                InterfaceC44593KzD interfaceC44593KzD = this.A0A;
                int i2 = this.A00;
                C24750yX.A0G(context, 2);
                C18O.A1M(interfaceC164647mX, 3, interfaceC44593KzD);
                J7j j7j = new J7j();
                j7j.A02 = fbUserSession;
                j7j.A01 = context;
                j7j.A08 = interfaceC164647mX;
                j7j.A07 = interfaceC44593KzD;
                j7j.A05 = threadKey;
                j7j.A09 = zA00;
                j7j.A00 = i2;
                j7j.A06 = c4h5;
                j7j.A03 = C273318u.A00(68401);
                j7j.A04 = C27791Ba.A00(context, 49494);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (!z) {
                    j7j.A00();
                    return;
                }
                C41606JkM c41606JkM = (C41606JkM) this.A03.get();
                boolean z2 = this.A0B;
                MigColorScheme migColorScheme = this.A08;
                boolean zA1X = C18N.A1X(C1CO.A03(), 72343458471225299L);
                C24750yX.A0G(migColorScheme, 7);
                C37903Hzt c37903Hzt = new C37903Hzt(new ContextThemeWrapper(context, migColorScheme.Ajy()));
                c37903Hzt.A0S(zA00 ? 2132021524 : 2132021525);
                c37903Hzt.A06 = zA1a;
                c37903Hzt.A05 = false;
                c37903Hzt.A02 = migColorScheme.BCT();
                c37903Hzt.A00 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000b);
                int i3 = zA00 ? 2132021538 : 2132034939;
                C0M4 c0m4 = c41606JkM.A02.A00;
                C45761zk c45761zk = (C45761zk) c0m4.get();
                EnumC34141dR enumC34141dR = EnumC34141dR.A3f;
                C2JK c2jk = C2JK.SIZE_32;
                C41606JkM.A00(c45761zk.A08(enumC34141dR, c2jk, migColorScheme.B7P()), new MenuItemOnMenuItemClickListenerC42178Jyx(fbUserSession, j7j, 3), c41606JkM, migColorScheme, c37903Hzt, i3);
                if (z2) {
                    if (zA1X) {
                        i = 2132021540;
                    } else {
                        i = 2132021520;
                        if (zA00) {
                            i = 2132021539;
                        }
                    }
                    C41606JkM.A00(((C45761zk) c0m4.get()).A08(enumC34141dR, c2jk, migColorScheme.B7P()), new MenuItemOnMenuItemClickListenerC42178Jyx(fbUserSession, j7j, 2), c41606JkM, migColorScheme, c37903Hzt, i);
                }
                DialogC37892Hzi dialogC37892Hzi = new DialogC37892Hzi(context, migColorScheme.AcM());
                DialogC37892Hzi.A00(context, dialogC37892Hzi, c37903Hzt);
                dialogC37892Hzi.show();
                dialogC37892Hzi.A06 = new C42372K5a(j7j, 2);
                c41606JkM.A00 = dialogC37892Hzi;
                return;
            }
        }
        ((C167247rx) C273418w.A0D(this.A06)).A00(threadKey, c4h5, interfaceC164647mX, zA1a);
        C146766t7.A00((C146766t7) C273418w.A0D(this.A05), threadKey, "enter_multi_select_view", null, 0L);
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
