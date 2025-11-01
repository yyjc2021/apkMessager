package com.facebook.messaging.aibot.launcher.activity;

import android.app.ComponentCaller;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Map;
import p000X.AbstractC069208n;
import p000X.AbstractC069908w;
import p000X.AbstractC136606an;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26253CaO;
import p000X.AbstractC26272Cah;
import p000X.AbstractC29061Hl;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.B6C;
import p000X.C08O;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0X0;
import p000X.C11670Vf;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2ON;
import p000X.C33331bj;
import p000X.C4CF;
import p000X.C81093pf;
import p000X.EnumC28021Bz;
import p000X.InterfaceC83863v3;
import p000X.NBQ;

/* loaded from: classes6.dex */
public final class AiBotImmersiveThreadActivity extends FbFragmentActivity implements InterfaceC83863v3, C4CF {
    public ThreadKey A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        C2ON c2onA0G;
        super.A31(bundle);
        if (BH4().A0X(R.id._name_removed__res_0x7f0b02b7) == null) {
            Bundle bundleA0B = AbstractC22356AkH.A0B(this);
            if (bundleA0B == null) {
                throw AnonymousClass001.A0P("AiBotImmersiveThreadActivity should be started with arguments");
            }
            Object objA01 = AbstractC069908w.A01(bundleA0B, ThreadKey.class, "AiBotImmersiveThreadActivity.thread_key");
            if (objA01 == null) {
                throw AnonymousClass001.A0O();
            }
            ThreadKey threadKey = (ThreadKey) objA01;
            this.A00 = threadKey;
            String string = bundleA0B.getString("AiBotImmersiveThreadActivity.thread_view_source");
            String string2 = bundleA0B.getString("AiBotImmersiveThreadActivity.entry_point");
            if (string2 == null || (c2onA0G = C2ON.valueOf(string2)) == null) {
                c2onA0G = AbstractC22356AkH.A0G(EnumC28021Bz.A2l, string);
            }
            boolean z = bundleA0B.getBoolean("AiBotImmersiveThreadActivity.force_open_in_voice_mode");
            long j = bundleA0B.getLong("AiBotImmersiveThreadActivity.activity_id");
            if (threadKey.A13()) {
                FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
                ((C81093pf) AbstractC29061Hl.A06(fbUserSessionA0B, 82613)).A0I(c2onA0G.toString(), AbstractC93734aB.A15(threadKey), AbstractC22359AkK.A0U().A1I(fbUserSessionA0B, threadKey), z);
            }
            if (C18O.A0G() != null) {
                C0X0 c0x0BH4 = BH4();
                Long lValueOf = Long.valueOf(j);
                AbstractC93754aD.A1L(c0x0BH4, c2onA0G);
                B6C b6cA00 = AbstractC26253CaO.A00(c2onA0G, threadKey, AbstractC136606an.A01(EnumC28021Bz.A1r, string), lValueOf, z);
                C0A7 c0a7 = new C0A7(c0x0BH4);
                Class<?> cls = b6cA00.getClass();
                Map map = C08O.A03;
                C24750yX.A0G(cls, 1);
                c0a7.A0T(b6cA00, AbstractC069208n.A01(cls), R.id._name_removed__res_0x7f0b02b7);
                c0a7.A0G = true;
                c0a7.A07();
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        NBQ.A00(this);
    }

    @Override // p000X.C4CF
    public boolean ADe() {
        return false;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        ThreadKey threadKey = this.A00;
        return (threadKey == null || threadKey.A13()) ? "ugc_agent_thread" : "ugc_agent_group_activities_thread";
    }

    @Override // p000X.C4CF
    public ThreadKey Ai0() {
        return this.A00;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int iA00 = C0DX.A00(-128370210);
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
            C11670Vf c11670Vf = new C11670Vf(window.getDecorView(), window);
            c11670Vf.A02(false);
            c11670Vf.A01(false);
        }
        setContentView(C01932._name_removed__res_0x7f1e005e);
        C0DX.A07(822215762, iA00);
    }

    public void onNewIntent(Intent intent, ComponentCaller componentCaller) {
        C24750yX.A0I(intent, componentCaller);
        super.onNewIntent(intent, componentCaller);
        String stringExtra = intent.getStringExtra(AbstractC76793hO.A00(258));
        Long lA0c = stringExtra != null ? C18O.A0c(stringExtra) : null;
        String stringExtra2 = intent.getStringExtra(AbstractC76793hO.A00(257));
        if (stringExtra2 != null) {
            ThreadKey threadKey = this.A00;
            if (C24750yX.areEqual(lA0c, threadKey != null ? Long.valueOf(threadKey.A02) : null)) {
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                AbstractC26272Cah.A00(BH4(), stringExtra2);
            }
        }
    }
}
