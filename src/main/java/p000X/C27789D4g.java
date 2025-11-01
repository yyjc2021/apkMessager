package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.D4g, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27789D4g {
    public long A00;
    public View.OnClickListener A01;
    public InterfaceC90634Ku A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;
    public String A06 = "";
    public boolean A07 = true;

    public C27789D4g() {
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
        C24750yX.A0D(interfaceC90634Ku);
        this.A02 = interfaceC90634Ku;
    }

    public static void A00(C27789D4g c27789D4g, C49D c49d, int i) {
        c27789D4g.A06 = AbstractC480029j.A08(c49d, i);
    }

    public final C1086258j A01() {
        long j = this.A00;
        String str = this.A06;
        String str2 = this.A04;
        boolean z = this.A07;
        View.OnClickListener onClickListener = this.A01;
        MigColorScheme migColorScheme = this.A03;
        if (migColorScheme == null) {
            throw AnonymousClass001.A0O();
        }
        return new C1086258j(onClickListener, null, this.A02, null, migColorScheme, str, str2, this.A05, null, 1, j, z);
    }
}
