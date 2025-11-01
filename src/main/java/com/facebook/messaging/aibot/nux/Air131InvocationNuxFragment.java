package com.facebook.messaging.aibot.nux;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93724aA;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C143036mS;
import p000X.C18O;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C27216Cql;
import p000X.C2J8;
import p000X.C2J9;
import p000X.C2ON;
import p000X.C45401z8;

/* loaded from: classes6.dex */
public final class Air131InvocationNuxFragment extends MigBottomSheetDialogFragment {
    public C27216Cql A00;
    public C143036mS A01;
    public MigColorScheme A02;
    public C2J8 A03;

    public static final C2ON A06(Air131InvocationNuxFragment air131InvocationNuxFragment) {
        Bundle bundle = air131InvocationNuxFragment.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable(AbstractC93724aA.A00(584)) : null;
        if (serializable instanceof C2ON) {
            return (C2ON) serializable;
        }
        return null;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1992065875);
        super.onCreate(bundle);
        if (!requireArguments().getBoolean(AbstractC93724aA.A00(585), false)) {
            this.A03 = AbstractC165627oS.A10();
        }
        this.A02 = AbstractC22361AkM.A0V(this);
        this.A01 = AbstractC22361AkM.A0S(this);
        C0DX.A08(2008830885, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        ThreadKey threadKeyA0a;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isFinishing()) {
            C2J8 c2j8 = this.A03;
            if (c2j8 != null) {
                C2ON c2onA06 = A06(this);
                Bundle bundle = this.mArguments;
                if (bundle == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle, "Air131InvocationNuxFragment.thread_key")) == null) {
                    threadKeyA0a = null;
                }
                C2J8.A07(c2onA06, C2J9.A00(threadKeyA0a), c2j8, AbstractC165647oU.A0W(threadKeyA0a), "cancel");
            }
            C27216Cql c27216Cql = this.A00;
            if (c27216Cql == null) {
                C24750yX.A0O("listener");
                throw C0RU.createAndThrow();
            }
            C45401z8 c45401z8A04 = C143036mS.A04(c27216Cql.A01);
            AbstractC22359AkK.A1Q(C45401z8.A02(c45401z8A04), C45401z8.A05(c45401z8A04).A00(C18O.A0l(C1CO.A08(), AbstractC93724aA.A00(938), 36884002333787649L)));
            c27216Cql.A02.invoke();
        }
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ThreadKey threadKeyA0a;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C2J8 c2j8 = this.A03;
        if (c2j8 != null) {
            C2ON c2onA06 = A06(this);
            Bundle bundle2 = this.mArguments;
            if (bundle2 == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle2, "Air131InvocationNuxFragment.thread_key")) == null) {
                threadKeyA0a = null;
            }
            C2J8.A09(c2onA06, C2J9.A00(threadKeyA0a), c2j8, AbstractC165647oU.A0W(threadKeyA0a), null, 1);
        }
    }
}
