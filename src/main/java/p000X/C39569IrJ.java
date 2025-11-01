package p000X;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IrJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39569IrJ extends AbstractC39634IsO {
    public static C39569IrJ A02 = null;
    public static final String __redex_internal_original_name = "CanvasCameraRollLauncherFragment";
    public Function1 A00;
    public final C0K4 A01 = C43749KkX.A00(C0RG.A0C, new C43749KkX(this, 28), 29);

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1356347287);
        super.onPause();
        if (C24750yX.areEqual(A02, this)) {
            A02 = null;
        }
        C0DX.A08(1020739915, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1888856110);
        super.onResume();
        A02 = this;
        C0DX.A08(1843809978, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39618Is8.class);
    }
}
