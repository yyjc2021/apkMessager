package p000X;

import android.view.ViewGroup;

/* loaded from: classes9.dex */
public final class NzQ implements OX2 {
    public final /* synthetic */ LT8 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public NzQ(LT8 lt8, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        this.A00 = lt8;
        this.A03 = str;
        this.A02 = str2;
        this.A01 = str3;
        this.A04 = str4;
        this.A06 = z;
        this.A05 = z2;
    }

    @Override // p000X.OX2
    public void BnF() {
        LT8 lt8 = this.A00;
        C45007LJn c45007LJn = lt8.A0R;
        if (c45007LJn != null) {
            String str = this.A03;
            String str2 = this.A02;
            String str3 = this.A01;
            String str4 = this.A04;
            boolean z = this.A06;
            boolean z2 = this.A05;
            ViewGroup viewGroup = lt8.A01;
            if (viewGroup != null) {
                viewGroup.removeView(c45007LJn);
            }
            C273418w.A07(lt8.A0j).A06(new M0A(lt8, str, str2, str3, str4, z, z2));
        }
    }

    @Override // p000X.OX2
    public void onDismiss() {
        LT8 lt8 = this.A00;
        C45007LJn c45007LJn = lt8.A0R;
        if (c45007LJn != null) {
            ViewGroup viewGroup = lt8.A01;
            if (viewGroup != null) {
                viewGroup.removeView(c45007LJn);
            }
            lt8.A1a(MI0.A04);
            String str = lt8.A0S;
            if (str != null) {
                InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
                if (interfaceC50565OYz != null) {
                    interfaceC50565OYz.Cmi(str, "The player dismissed the dialog", "USER_INPUT");
                }
                lt8.A0S = null;
            }
        }
    }
}
