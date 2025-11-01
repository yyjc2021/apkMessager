package p000X;

import android.net.Uri;
import android.view.View;

/* renamed from: X.QxY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class ViewOnClickListenerC54168QxY implements View.OnClickListener {

    /* renamed from: $t */
    public final int f3144$t;
    public final Object A00;
    public final String A01;

    public ViewOnClickListenerC54168QxY(C51749P0g c51749P0g, String str, int i) {
        this.f3144$t = i;
        this.A00 = c51749P0g;
        this.A01 = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05;
        int i;
        Uri uriA04;
        InterfaceC15950gF interfaceC15950gF;
        if (this.f3144$t != 0) {
            iA05 = C0DX.A05(2091936506);
            String str = this.A01;
            boolean zStartsWith = str.startsWith("sms:");
            C51749P0g c51749P0g = (C51749P0g) this.A00;
            InterfaceC15950gF interfaceC15950gF2 = C51749P0g.A04;
            QP1 qp1 = c51749P0g.A02;
            if (zStartsWith) {
                qp1.A00(QWb.A0E);
                uriA04 = C0C4.A04(str);
                interfaceC15950gF = C51749P0g.A04;
            } else {
                qp1.A00(QWb.A0G);
                uriA04 = C0C4.A04(AbstractC10760Rg.A0Z("tel:", Uri.encode(str)));
                interfaceC15950gF = C51749P0g.A05;
            }
            interfaceC15950gF.Bd4(((QZQ) c51749P0g).A01.getContext(), uriA04);
            i = -764608219;
        } else {
            iA05 = C0DX.A05(1403476152);
            C51749P0g c51749P0g2 = (C51749P0g) this.A00;
            InterfaceC15950gF interfaceC15950gF3 = C51749P0g.A04;
            c51749P0g2.A02.A00(QWb.A0A);
            new C14530dk().Bd4(((QZQ) c51749P0g2).A01.getContext(), C0C4.A04(this.A01));
            i = -581640881;
        }
        C0DX.A0B(i, iA05);
    }
}
