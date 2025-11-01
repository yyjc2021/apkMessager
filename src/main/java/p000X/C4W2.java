package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;

/* renamed from: X.4W2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4W2 implements C4GK {
    public C35441fy A00;
    public EnumC28011By A01;
    public C0K4 A02;

    public static C35441fy A00(C4W2 c4w2, Object obj) {
        C24750yX.A0G(obj, 0);
        return c4w2.A00;
    }

    @Override // p000X.C4GK
    public void Bo3(Intent intent, Fragment fragment, int i, int i2) {
        A00(this, fragment).Bo3(intent, fragment, i, i2);
    }

    @Override // p000X.C4GK
    public void BoR(Bundle bundle, Fragment fragment) {
        A00(this, fragment).BoR(bundle, fragment);
    }

    @Override // p000X.C4GK
    public void BoT(Context context, Fragment fragment) {
        C24750yX.A0I(fragment, context);
        this.A00.BoT(context, fragment);
    }

    @Override // p000X.C4GK
    public void BoU(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
    }

    @Override // p000X.C4GK
    public void Boc(Bundle bundle, Fragment fragment) {
        A00(this, fragment).Boc(bundle, fragment);
    }

    @Override // p000X.C4GK
    public void Bod(Fragment fragment, boolean z) {
        A00(this, fragment).Bod(fragment, z);
    }

    @Override // p000X.C4GK
    public void Bom(Bundle bundle, View view, Fragment fragment) {
        C24750yX.A0I(fragment, view);
        this.A00.Bom(bundle, view, fragment);
    }

    @Override // p000X.C4GK, p000X.C4HL
    public void Bon(Fragment fragment) {
        A00(this, fragment).Bon(fragment);
    }

    @Override // p000X.C4GK
    public void Bpi(Fragment fragment, Fragment fragment2) {
        C24750yX.A0I(fragment, fragment2);
        this.A00.Bpi(fragment, fragment2);
    }

    @Override // p000X.C4GK
    public void BrK(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
    }

    @Override // p000X.C4GK
    public void BrS(Fragment fragment) {
        A00(this, fragment).BrS(fragment);
    }

    @Override // p000X.C4GK
    public void BrU(Bundle bundle) {
        this.A00.BrU(bundle);
    }

    @Override // p000X.C4GK
    public void BxA(Configuration configuration, Fragment fragment) {
        C24750yX.A0I(fragment, configuration);
    }

    @Override // p000X.C4GK, p000X.C4HL
    public void C05(Fragment fragment) {
        A00(this, fragment).C05(fragment);
    }

    @Override // p000X.C4GK
    public void CJL(Fragment fragment) {
        A00(this, fragment).CJL(fragment);
    }

    @Override // p000X.C4GK
    public void CQa(Fragment fragment) {
        A00(this, fragment).CQa(fragment);
    }

    @Override // p000X.C4GK
    public void CRM(Bundle bundle, Fragment fragment) {
        C24750yX.A0I(fragment, bundle);
        this.A00.CRM(bundle, fragment);
    }

    @Override // p000X.C4GK, p000X.C4HL
    public void CU0(Fragment fragment, boolean z, boolean z2) {
        A00(this, fragment).CU0(fragment, z, z2);
    }

    @Override // p000X.C4GK, p000X.C4HL
    public void CVk(Fragment fragment) {
        A00(this, fragment).CVk(fragment);
    }

    @Override // p000X.C4GK, p000X.C4HL
    public void CWv(Fragment fragment) {
        A00(this, fragment).CWv(fragment);
    }
}
