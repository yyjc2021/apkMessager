package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Y5, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6Y5 {
    public static final C2YN A00(final FbUserSession fbUserSession, C6Y4 c6y4, final MigColorScheme migColorScheme, final ThreadThemeInfo threadThemeInfo) {
        C24750yX.A0G(c6y4, 3);
        C112945Re c112945Re = new C112945Re();
        C112955Rf c112955Rf = new C112955Rf();
        c112955Rf.A00(new C2YB(fbUserSession) { // from class: X.6Y7
            public final FbUserSession A00;

            {
                this.A00 = fbUserSession;
            }

            @Override // p000X.C2YB
            public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                C6Y6 c6y6 = (C6Y6) obj;
                C24750yX.A0I(c41681s6, c6y6);
                C38389IJm c38389IJmA05 = C38678IUt.A05(c41681s6);
                c38389IJmA05.A2P(this.A00);
                c38389IJmA05.A2Q(c6y6.A00);
                c38389IJmA05.A2T(c6y6.A03);
                c38389IJmA05.A2S(new O8Q(c6y6));
                c38389IJmA05.A2R(c6y6.A02);
                C38678IUt c38678IUtA2N = c38389IJmA05.A2N();
                C24750yX.A0C(c38678IUtA2N);
                return c38678IUtA2N;
            }
        }, C6Y6.class, new C2YB[0]);
        c112955Rf.A00(new C2YB(migColorScheme) { // from class: X.6Y9
            public final MigColorScheme A00;

            {
                this.A00 = migColorScheme;
            }

            @Override // p000X.C2YB
            public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                C6Y8 c6y8 = (C6Y8) obj;
                boolean zA0Q = C24750yX.A0Q(0, c41681s6, c6y8);
                FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
                BZQ bzqA06 = C25494BxW.A06(c41681s6);
                bzqA06.A2P(fbUserSessionA09);
                bzqA06.A2Q(this.A00);
                String str = c6y8.A08;
                C25494BxW c25494BxW = bzqA06.A01;
                c25494BxW.A08 = str;
                c25494BxW.A06 = c6y8.A06;
                c25494BxW.A03 = new DSN(c6y8);
                Boolean boolValueOf = Boolean.valueOf(zA0Q);
                c25494BxW.A0A = zA0Q;
                c25494BxW.A00 = null;
                c25494BxW.A0B = false;
                boolean zAreEqual = C24750yX.areEqual(c6y8.A05, boolValueOf);
                C25494BxW c25494BxW2 = bzqA06.A01;
                c25494BxW2.A0D = zAreEqual;
                String str2 = c6y8.A07;
                if (str2 != null) {
                    c25494BxW2.A07 = str2;
                    if (C24750yX.areEqual(c6y8.A04, boolValueOf)) {
                        bzqA06.A01.A0C = zA0Q;
                    }
                }
                C27294Cs9 c27294Cs9 = c6y8.A02;
                if (c27294Cs9 != null) {
                    C25494BxW c25494BxW3 = bzqA06.A01;
                    List listA0t = c25494BxW3.A09;
                    if (listA0t == Collections.EMPTY_LIST) {
                        listA0t = AnonymousClass001.A0t();
                        c25494BxW3.A09 = listA0t;
                    }
                    listA0t.add(c27294Cs9);
                }
                C27294Cs9 c27294Cs92 = c6y8.A03;
                if (c27294Cs92 != null) {
                    C25494BxW c25494BxW4 = bzqA06.A01;
                    List listA0t2 = c25494BxW4.A09;
                    if (listA0t2 == Collections.EMPTY_LIST) {
                        listA0t2 = AnonymousClass001.A0t();
                        c25494BxW4.A09 = listA0t2;
                    }
                    listA0t2.add(c27294Cs92);
                }
                C25494BxW c25494BxWA2O = bzqA06.A2O();
                C24750yX.A0C(c25494BxWA2O);
                return c25494BxWA2O;
            }
        }, C6Y8.class, new C2YB[0]);
        c112955Rf.A00(new C6YB(c6y4, migColorScheme), C6YA.class, new C2YB[0]);
        c112955Rf.A00(new C6YD(c6y4, migColorScheme), C6YC.class, new C2YB[0]);
        c112955Rf.A00(new C2YB(migColorScheme, threadThemeInfo) { // from class: X.6YF
            public final MigColorScheme A00;
            public final ThreadThemeInfo A01;

            {
                this.A01 = threadThemeInfo;
                this.A00 = migColorScheme;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.C2YB
            public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                C25009Bp0 c25009Bp0;
                View.OnClickListener onClickListener;
                C6YE c6ye = (C6YE) obj;
                boolean zA0V = C24750yX.A0V(c41681s6, c6ye);
                FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
                CharSequence charSequence = c6ye.A02;
                if (charSequence == null || (onClickListener = c6ye.A00) == null) {
                    ThreadThemeInfo threadThemeInfo2 = this.A01;
                    MigColorScheme migColorScheme2 = this.A00;
                    CharSequence charSequence2 = c6ye.A03;
                    C24750yX.A0C(charSequence2);
                    C29V c29v = c6ye.A01;
                    C24750yX.A0G(fbUserSessionA09, zA0V ? 1 : 0);
                    C25009Bp0 c25009Bp02 = new C25009Bp0();
                    c25009Bp02.A00 = fbUserSessionA09;
                    c25009Bp02.A03 = threadThemeInfo2;
                    c25009Bp02.A02 = migColorScheme2;
                    c25009Bp02.A04 = charSequence2;
                    c25009Bp02.A01 = c29v;
                    c25009Bp0 = c25009Bp02;
                } else {
                    ThreadThemeInfo threadThemeInfo3 = this.A01;
                    MigColorScheme migColorScheme3 = this.A00;
                    CharSequence charSequence3 = c6ye.A03;
                    C24750yX.A0C(charSequence3);
                    C29V c29v2 = c6ye.A01;
                    C24750yX.A0G(fbUserSessionA09, zA0V ? 1 : 0);
                    C25061Bpq c25061Bpq = new C25061Bpq();
                    c25061Bpq.A01 = fbUserSessionA09;
                    c25061Bpq.A04 = threadThemeInfo3;
                    c25061Bpq.A03 = migColorScheme3;
                    c25061Bpq.A06 = charSequence3;
                    c25061Bpq.A05 = charSequence;
                    c25061Bpq.A00 = onClickListener;
                    c25061Bpq.A02 = c29v2;
                    c25009Bp0 = c25061Bpq;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c25009Bp0;
            }
        }, C6YE.class, new C2YB[0]);
        c112955Rf.A00(new C2YB(fbUserSession, migColorScheme) { // from class: X.6YH
            public final FbUserSession A00;
            public final MigColorScheme A01;

            {
                this.A00 = fbUserSession;
                this.A01 = migColorScheme;
            }

            @Override // p000X.C2YB
            public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                C6YG c6yg = (C6YG) obj;
                C24750yX.A0G(c6yg, 1);
                FbUserSession fbUserSession2 = this.A00;
                MigColorScheme migColorScheme2 = this.A01;
                String str = c6yg.A05;
                String str2 = c6yg.A02;
                String str3 = c6yg.A04;
                String str4 = c6yg.A03;
                View.OnClickListener onClickListener = c6yg.A01;
                View.OnClickListener onClickListener2 = c6yg.A00;
                C196339Nc c196339Nc = new C196339Nc();
                c196339Nc.A02 = fbUserSession2;
                c196339Nc.A03 = migColorScheme2;
                c196339Nc.A07 = str;
                c196339Nc.A04 = str2;
                c196339Nc.A06 = str3;
                c196339Nc.A05 = str4;
                c196339Nc.A01 = onClickListener;
                c196339Nc.A00 = onClickListener2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c196339Nc;
            }
        }, C6YG.class, new C2YB[0]);
        c112955Rf.A00 = new C112965Rg();
        c112945Re.A01 = new C112975Rh(c112955Rf);
        InterfaceC88934Cs interfaceC88934Cs = C2YL.A00;
        C24750yX.A0G(interfaceC88934Cs, 0);
        c112945Re.A00 = interfaceC88934Cs;
        return new C2YN(c112945Re);
    }
}
