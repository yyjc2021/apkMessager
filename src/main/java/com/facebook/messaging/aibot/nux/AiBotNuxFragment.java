package com.facebook.messaging.aibot.nux;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.perf.events.events.AIBotNuxCreateViewEnd;
import com.facebook.messaging.analytics.perf.events.events.AIBotNuxCreateViewStart;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC44921yC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C143036mS;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C25014Bp5;
import p000X.C25W;
import p000X.C26D;
import p000X.C26u;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28261DSh;
import p000X.C29962E3d;
import p000X.C2J8;
import p000X.C2ON;
import p000X.C41681s6;
import p000X.C4AH;
import p000X.C93814aK;
import p000X.C93914aV;
import p000X.C93934aX;
import p000X.CJ9;
import p000X.CKV;
import p000X.D9J;
import p000X.InterfaceC875145m;
import p000X.RunnableC28577Dd5;

/* loaded from: classes6.dex */
public class AiBotNuxFragment extends SlidingSheetFullScreenDialogFragment implements C4AH {
    public FbUserSession A00;
    public C143036mS A01;
    public MigColorScheme A02;
    public C2J8 A03;
    public Function0 A04;
    public C93814aK A05;
    public LithoView A06;
    public final C273418w A07 = C273318u.A00(82349);

    @Override // p000X.C4C1
    public void A1A() {
        AnonymousClass001.A09().postDelayed(new RunnableC28577Dd5(this), 300L);
    }

    public final C2ON A1S() {
        Bundle bundle = this.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("AiBotNuxFragment.entry_point") : null;
        if (serializable instanceof C2ON) {
            return (C2ON) serializable;
        }
        return null;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        String str;
        C2J8 c2j8 = this.A03;
        if (c2j8 == null) {
            str = "interactionLoggingUtil";
        } else {
            FbUserSession fbUserSession = this.A00;
            str = "fbUserSession";
            if (fbUserSession != null) {
                c2j8.A0O(A1S(), fbUserSession);
                D9J d9j = (D9J) C273418w.A0D(this.A07);
                if (this.A00 != null) {
                    C2ON c2onA1S = A1S();
                    Bundle bundle = this.mArguments;
                    D9J.A01(c2onA1S, d9j, "nux_cancel_clicked", bundle != null ? bundle.getString("AiBotNuxFragment.nux_type") : null, null, null, "old_ai_chat_nux_accepted", true);
                    A0z();
                    if (A1S() != C2ON.A01) {
                        View view = this.mView;
                        if (view != null) {
                            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                            if (interfaceC875145mA00.Baj()) {
                                interfaceC875145mA00.Coh("AiBotNuxFragment");
                            }
                        }
                        Bundle bundle2 = this.mArguments;
                        if (bundle2 != null && bundle2.getBoolean("AiBotNuxFragment.finish_activity_on_picker_close")) {
                            AbstractC22359AkK.A1C(this);
                        }
                    }
                    Function0 function0 = this.A04;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    return true;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(257553336);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(603727579, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ThreadKey threadKeyA0a;
        int iA02 = C0DX.A02(1028344282);
        this.A02 = AbstractC22361AkM.A0V(this);
        C143036mS c143036mSA0S = AbstractC22361AkM.A0S(this);
        C24750yX.A0G(c143036mSA0S, 0);
        this.A01 = c143036mSA0S;
        this.A03 = AbstractC165627oS.A10();
        this.A06 = AbstractC22360AkL.A0Q(this);
        C93814aK c93814aKA00 = AbstractC22359AkK.A0K().A00(requireContext());
        this.A05 = c93814aKA00;
        c93814aKA00.A02();
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && (threadKeyA0a = AbstractC22352AkD.A0a(bundle2, "AiBotNuxFragment.thread_key")) != null) {
            C25W.A02(new AIBotNuxCreateViewStart(C18O.A03(threadKeyA0a)));
        }
        LithoView lithoView = this.A06;
        if (lithoView != null) {
            C0DX.A08(1275294976, iA02);
            return lithoView;
        }
        IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
        C0DX.A08(-1311800575, iA02);
        throw illegalStateExceptionA0O;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1821741662);
        super.onDestroyView();
        this.A06 = null;
        C93814aK c93814aK = this.A05;
        if (c93814aK == null) {
            C24750yX.A0O("viewOrientationLockHelper");
            throw C0RU.createAndThrow();
        }
        c93814aK.A05(-1);
        C0DX.A08(1192349138, iA02);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        ThreadKey threadKeyA0a;
        ThreadKey threadKeyA0a2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        View view2 = this.mView;
        if (view2 != null) {
            AbstractC22363AkO.A10(view2);
        }
        LithoView lithoView = this.A06;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            MigColorScheme migColorScheme = this.A02;
            String str = "colorScheme";
            String strA0r = null;
            if (migColorScheme != null) {
                C18P.A11(lithoView, migColorScheme);
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                C24750yX.A0F(c41681s6);
                C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
                MigColorScheme migColorScheme2 = this.A02;
                if (migColorScheme2 != null) {
                    c93934aXA05.A2T(migColorScheme2);
                    C28261DSh.A03(c93934aXA05, this, 31);
                    c93934aXA05.A2a(false);
                    AbstractC22355AkG.A1E(c26uA01, c93934aXA05);
                    MigColorScheme migColorScheme3 = this.A02;
                    if (migColorScheme3 != null) {
                        C143036mS c143036mS = this.A01;
                        if (c143036mS != null) {
                            FbUserSession fbUserSession = this.A00;
                            str = "fbUserSession";
                            if (fbUserSession != null) {
                                Bundle bundle2 = this.mArguments;
                                if (bundle2 == null || (serializable = bundle2.getSerializable("AiBotNuxFragment.query_surface")) == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                lithoView.A11(AbstractC165607oQ.A0X(c26uA01, new C25014Bp5(null, CJ9.A02, c143036mS.A0I(fbUserSession, c41681s6, (CKV) serializable, migColorScheme3, C0RG.A00, C29962E3d.A00(this, 44), C29962E3d.A00(this, 45)), null, migColorScheme3, false)));
                                C2J8 c2j8 = this.A03;
                                if (c2j8 == null) {
                                    str = "interactionLoggingUtil";
                                } else {
                                    FbUserSession fbUserSession2 = this.A00;
                                    if (fbUserSession2 != null) {
                                        C2ON c2onA1S = A1S();
                                        Bundle bundle3 = this.mArguments;
                                        if (bundle3 != null && (threadKeyA0a2 = AbstractC22352AkD.A0a(bundle3, "AiBotNuxFragment.thread_key")) != null) {
                                            strA0r = AbstractC165617oR.A0r(threadKeyA0a2.A02);
                                        }
                                        c2j8.A0Z(c2onA1S, fbUserSession2, strA0r);
                                        D9J d9j = (D9J) C273418w.A0D(this.A07);
                                        C2ON c2onA1S2 = A1S();
                                        Bundle bundle4 = this.mArguments;
                                        D9J.A01(c2onA1S2, d9j, "nux_impression", bundle4 != null ? bundle4.getString("AiBotNuxFragment.nux_type") : null, null, null, "old_ai_chat_nux_accepted", true);
                                        Bundle bundle5 = this.mArguments;
                                        if (bundle5 == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle5, "AiBotNuxFragment.thread_key")) == null) {
                                            return;
                                        }
                                        C25W.A02(new AIBotNuxCreateViewEnd(C18O.A03(threadKeyA0a)));
                                        return;
                                    }
                                }
                            }
                        } else {
                            str = "aiBotNuxUtils";
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
