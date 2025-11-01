package p000X;

import android.view.View;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.AEa, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21245AEa implements S2B {
    public final /* synthetic */ C2ON A00;
    public final /* synthetic */ C207859tg A01;
    public final /* synthetic */ Capabilities A02;
    public final /* synthetic */ EA0 A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C21245AEa(C2ON c2on, C207859tg c207859tg, Capabilities capabilities, EA0 ea0, String str, String str2) {
        this.A01 = c207859tg;
        this.A04 = str;
        this.A00 = c2on;
        this.A02 = capabilities;
        this.A03 = ea0;
        this.A05 = str2;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        C24750yX.A0G(view, 0);
        D9J d9j = (D9J) C273418w.A0D(this.A01.A03);
        String str = this.A04;
        d9j.A04(this.A02.A00(243) ? CNE.UGC : CNE.FIRST_PARTY, this.A00, str);
        this.A03.BsJ(view, this.A05, 35);
    }
}
