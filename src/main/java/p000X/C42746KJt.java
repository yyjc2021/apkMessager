package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.KJt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42746KJt implements InterfaceC44482KxO {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ K3J A01;
    public final /* synthetic */ InterfaceC50500OVr A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C40744JQn A04;
    public final /* synthetic */ L6X A05;
    public final /* synthetic */ HYA A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ C0BN A08;

    public C42746KJt(Context context, K3J k3j, InterfaceC50500OVr interfaceC50500OVr, FbUserSession fbUserSession, C40744JQn c40744JQn, L6X l6x, HYA hya, String str, C0BN c0bn) {
        this.A07 = str;
        this.A05 = l6x;
        this.A04 = c40744JQn;
        this.A03 = fbUserSession;
        this.A08 = c0bn;
        this.A01 = k3j;
        this.A00 = context;
        this.A06 = hya;
        this.A02 = interfaceC50500OVr;
    }

    @Override // p000X.InterfaceC44482KxO
    public void ATH(C39368Inp c39368Inp) {
        C24750yX.A0G(c39368Inp, 0);
        Object obj = this.A04.A01;
        C0BN c0bn = this.A08;
        synchronized (obj) {
            c0bn.element = false;
        }
        String str = this.A07;
        String string = c39368Inp.toString();
        C24750yX.A0G(string, 1);
        AbstractC41559Jjb.A00(EnumC40073Izn.A06, str, string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44482KxO
    public void DE2() {
        String str = this.A07;
        AbstractC41559Jjb.A00(EnumC40073Izn.A05, str, null);
        L6X l6x = this.A05;
        if (l6x != 0) {
            l6x.BiQ("dialog_bloks_prefetch_end");
        }
        Object obj = this.A04.A01;
        FbUserSession fbUserSession = this.A03;
        C0BN c0bn = this.A08;
        K3J k3j = this.A01;
        Context context = this.A00;
        HYA hya = this.A06;
        InterfaceC50500OVr interfaceC50500OVr = this.A02;
        synchronized (obj) {
            if (!c0bn.element) {
                c0bn.element = true;
                try {
                    C24750yX.A0H(hya, 1, interfaceC50500OVr);
                    k3j.A02.A01(context, interfaceC50500OVr, hya);
                    C24750yX.A0G(fbUserSession, 0);
                    AbstractC41559Jjb.A00(EnumC40073Izn.A04, str, null);
                    if (!str.equals("zero_fup_interstitial")) {
                        C273418w.A0G(AbstractC41559Jjb.A02);
                    }
                    if (l6x != 0) {
                        l6x.ARE(l6x.AuE());
                    }
                } catch (Exception e) {
                    String string = e.toString();
                    C24750yX.A0G(string, 2);
                    AbstractC41559Jjb.A00(EnumC40073Izn.A03, str, string);
                    if (l6x != 0) {
                        ((KIL) l6x).ATB("fup_interstitial_bloks_failure", null);
                    }
                }
            }
        }
    }
}
