package p000X;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class A81 implements View.OnClickListener {

    /* renamed from: $t */
    public final int f736$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;
    public final String A06;

    public A81(C186298pl c186298pl, BTP btp, C207219sU c207219sU, String str, String str2, String str3, int i, int i2) {
        this.f736$t = i2;
        this.A01 = btp;
        this.A03 = c207219sU;
        this.A04 = str;
        this.A06 = str2;
        this.A05 = str3;
        this.A02 = c186298pl;
        this.A00 = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        if (this.f736$t != 0) {
            iA05 = C0DX.A05(-1645434669);
            BTL btl = (BTL) ((BTP) this.A01).A00;
            ((Function0) btl.A02).invoke();
            C7s6 c7s6 = (C7s6) C273418w.A0D(((C207219sU) this.A03).A00);
            String str = this.A04;
            String str2 = this.A06;
            String str3 = this.A05;
            c7s6.A02(C9ZS.SECONDARY_CLICK, (C186298pl) this.A02, str, str2, str3, btl.A00, this.A00);
            i = 1878454098;
        } else {
            iA05 = C0DX.A05(2019809477);
            BTL btl2 = (BTL) ((BTP) this.A01).A00;
            ((Function0) btl2.A02).invoke();
            C7s6 c7s62 = (C7s6) C273418w.A0D(((C207219sU) this.A03).A00);
            String str4 = this.A04;
            String str5 = this.A06;
            String str6 = this.A05;
            c7s62.A02(C9ZS.PRIMARY_CLICK, (C186298pl) this.A02, str4, str5, str6, btl2.A00, this.A00);
            i = 560515880;
        }
        C0DX.A0B(i, iA05);
    }
}
