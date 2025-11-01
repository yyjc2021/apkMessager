package com.facebook.messaging.aibot.nux;

import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22361AkM;
import p000X.C0DX;
import p000X.C143036mS;
import p000X.C24750yX;
import p000X.C29217Dp2;
import p000X.C29218Dp3;
import p000X.Dp4;

/* loaded from: classes6.dex */
public final class WriteWithAiComposerNuxFragment extends MigBottomSheetDialogFragment {
    public C143036mS A00;
    public MigColorScheme A01;
    public boolean A05;
    public Function0 A04 = Dp4.A00;
    public Function0 A03 = C29218Dp3.A00;
    public Function0 A02 = C29217Dp2.A00;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(2059166378);
        super.onCreate(bundle);
        this.A01 = AbstractC22361AkM.A0V(this);
        this.A00 = AbstractC22361AkM.A0S(this);
        C0DX.A08(2055433636, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        this.A04.invoke();
    }
}
