package p000X;

import android.app.Activity;
import android.content.Intent;

/* renamed from: X.O5v */
/* loaded from: classes9.dex */
public final class C49958O5v implements InterfaceC44492KxZ {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ MI8 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C49958O5v(Activity activity, MI8 mi8, String str, String str2, String str3, String str4) {
        this.A02 = str;
        this.A05 = str2;
        this.A03 = str3;
        this.A04 = str4;
        this.A00 = activity;
        this.A01 = mi8;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
        C48735NOn.A03(this.A01, this.A05, this.A03, this.A04, false);
    }

    @Override // p000X.InterfaceC44492KxZ
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C40182J3w c40182J3w = (C40182J3w) obj;
        C24750yX.A0G(c40182J3w, 0);
        if (c40182J3w.A01) {
            try {
                Intent intentA00 = C48735NOn.A00(this.A02, this.A05, this.A03, this.A04, c40182J3w.A00);
                if (intentA00 != null) {
                    ((C10E) AbstractC22359AkK.A0q().A04.get()).A0B(this.A00, intentA00);
                }
            } catch (Exception unused) {
            }
        }
    }
}
