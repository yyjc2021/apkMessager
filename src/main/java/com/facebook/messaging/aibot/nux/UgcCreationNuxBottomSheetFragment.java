package com.facebook.messaging.aibot.nux;

import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22363AkO;
import p000X.AbstractC26274Caj;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C143036mS;
import p000X.C24750yX;
import p000X.C2ON;
import p000X.C34781ei;
import p000X.C62112rg;
import p000X.DA3;

/* loaded from: classes6.dex */
public final class UgcCreationNuxBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public LithoView A00;
    public DA3 A01;
    public C34781ei A02;
    public C143036mS A03;
    public Integer A04 = C0RG.A00;
    public String A05;
    public Function0 A06;
    public Function0 A07;
    public boolean A08;

    public static final C2ON A06(UgcCreationNuxBottomSheetFragment ugcCreationNuxBottomSheetFragment) {
        Bundle bundle = ugcCreationNuxBottomSheetFragment.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("UgcCreationNuxBottomSheetFragment.entry_point") : null;
        if (serializable instanceof C2ON) {
            return (C2ON) serializable;
        }
        return null;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        Function0 function0;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        if (this.A08 || !AbstractC26274Caj.A00(this.A04)) {
            function0 = this.A06;
        } else {
            if (!AbstractC26274Caj.A00(this.A04)) {
                return;
            }
            DA3 da3 = this.A01;
            if (da3 == null) {
                C24750yX.A0O("logger");
                throw C0RU.createAndThrow();
            }
            C2ON c2onA06 = A06(this);
            String str = this.A05;
            C62112rg c62112rgA02 = DA3.A02(da3);
            if (c62112rgA02.isSampled()) {
                AbstractC22356AkH.A17(c2onA06, c62112rgA02, "event", "creation_nux_dismissed");
                AbstractC22363AkO.A1G(c62112rgA02, "thread_experience", str);
            }
            function0 = this.A07;
        }
        if (function0 != null) {
            function0.invoke();
        }
    }
}
