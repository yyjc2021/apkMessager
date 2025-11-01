package p000X;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* renamed from: X.6xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C149526xr implements InterfaceC164507mI {
    public static final String[] A01 = {"application/pdf", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.mspowerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"};
    public final Fragment A00;

    public C149526xr(Fragment fragment) {
        C24750yX.A0G(fragment, 1);
        this.A00 = fragment;
    }

    private final void A00() {
        Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(197));
        intentA08.setType("*/*");
        intentA08.addCategory(AbstractC165597oP.A00(75));
        intentA08.putExtra(AbstractC165597oP.A00(418), true);
        intentA08.putExtra(AnonymousClass000.A00(57), A01);
        try {
            C09a.A00().A09().A0D(Intent.createChooser(intentA08, "Open file"), this.A00, 81761);
        } catch (ActivityNotFoundException unused) {
        }
    }

    @Override // p000X.InterfaceC164507mI
    public int BAI() {
        return 81761;
    }

    @Override // p000X.InterfaceC164507mI
    public void BdM(C137236bs c137236bs) {
        AbstractC93754aD.A14(c137236bs.A00);
        A00();
    }

    @Override // p000X.InterfaceC164507mI
    public void BdN(Bundle bundle, C137236bs c137236bs) {
        AbstractC93754aD.A14(c137236bs.A00);
        A00();
    }

    @Override // p000X.InterfaceC164507mI
    public void C6l(Fragment fragment, C137236bs c137236bs) {
    }
}
