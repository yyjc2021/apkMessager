package com.facebook.messaging.wellbeing.selfremediation.restrict.nux.blocknux;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import p000X.AbstractC165607oQ;
import p000X.AbstractC26051CPu;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C1GB;
import p000X.C22961AuY;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C30462EOk;
import p000X.C31761EsB;
import p000X.C31928Evu;
import p000X.C41681s6;
import p000X.G55;
import p000X.HIs;
import p000X.ViewOnClickListenerC34509Gah;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class NotReadyToBlockRestrictNuxFragment extends MigBottomSheetDialogFragment {
    public C31761EsB A00;
    public C30462EOk A01;
    public User A02;
    public G55 A03;
    public final C273418w A04 = C273318u.A00(148074);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C22961AuY(90);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        G55 g55 = this.A03;
        if (g55 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        MigColorScheme migColorSchemeA1U = A1U();
        C24750yX.A0G(migColorSchemeA1U, 0);
        FbUserSession fbUserSession = g55.A01;
        User user = g55.A06;
        ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA00 = ViewOnClickListenerC34509Gah.A00(g55, 23);
        ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA002 = ViewOnClickListenerC34509Gah.A00(g55, 24);
        C18P.A1J(fbUserSession, user);
        C31928Evu c31928Evu = new C31928Evu();
        c31928Evu.A02 = fbUserSession;
        c31928Evu.A03 = migColorSchemeA1U;
        c31928Evu.A04 = user;
        c31928Evu.A01 = viewOnClickListenerC34509GahA00;
        c31928Evu.A00 = viewOnClickListenerC34509GahA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31928Evu;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        C30462EOk c30462EOk;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-2041708517);
        super.onCreate(bundle);
        C30462EOk c30462EOk2 = (C30462EOk) new ViewModelProvider(this).get(C30462EOk.class);
        this.A01 = c30462EOk2;
        String str = "viewModel";
        if (bundle == null) {
            if (c30462EOk2 != null) {
                C31761EsB c31761EsB = this.A00;
                if (c31761EsB == null) {
                    str = "initialRestrictParams";
                } else {
                    c30462EOk2.A00 = c31761EsB;
                    User user = this.A02;
                    if (user == null) {
                        str = "initialUser";
                    } else {
                        c30462EOk2.A01 = user;
                        C273418w.A0G(this.A04);
                        Context contextRequireContext = requireContext();
                        FbUserSession fbUserSession = this.fbUserSession;
                        c30462EOk = this.A01;
                        if (c30462EOk != null) {
                            C31761EsB c31761EsB2 = c30462EOk.A00;
                            if (c31761EsB2 != null) {
                                User user2 = c30462EOk.A01;
                                if (user2 != null) {
                                    C24750yX.A0G(fbUserSession, 2);
                                    G55 g55 = new G55();
                                    g55.A00 = contextRequireContext;
                                    g55.A01 = fbUserSession;
                                    g55.A04 = c31761EsB2;
                                    g55.A06 = user2;
                                    g55.A02 = C273318u.A01(contextRequireContext, 100606);
                                    g55.A03 = AbstractC29061Hl.A00(contextRequireContext, fbUserSession, 100639);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A03 = g55;
                                    g55.A05 = this;
                                    G55.A00(g55, new HIs(C273418w.A0D(g55.A02), 4));
                                    C0DX.A08(2050667390, iA02);
                                    return;
                                }
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                i = 962593572;
                            } else {
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                i = 476449170;
                            }
                            C0DX.A08(i, iA02);
                            throw illegalStateExceptionA0P;
                        }
                    }
                }
            }
        } else if (c30462EOk2 != null) {
            if (c30462EOk2.A00 == null) {
                A0z();
            }
            C30462EOk c30462EOk3 = this.A01;
            if (c30462EOk3 != null) {
                if (c30462EOk3.A01 == null) {
                    A0z();
                }
                C273418w.A0G(this.A04);
                Context contextRequireContext2 = requireContext();
                FbUserSession fbUserSession2 = this.fbUserSession;
                c30462EOk = this.A01;
                if (c30462EOk != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1243962528);
        super.onDestroyView();
        G55 g55 = this.A03;
        if (g55 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        g55.A05 = null;
        C0DX.A08(1800973558, iA02);
    }
}
