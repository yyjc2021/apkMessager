package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;

/* renamed from: X.IEc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38269IEc extends K9D implements InterfaceC162227iO {
    public final C273418w A01 = C273518x.A00(115427);
    public final C273418w A00 = C18N.A0L();

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "5131";
    }

    @Override // p000X.InterfaceC58382jU
    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
        return !C18N.A1X(AbstractC93744aC.A0L(((C40692JOj) C273418w.A0D(this.A01)).A00), 36310916241688294L) ? EnumC1288965i.A03 : EnumC1288965i.A02;
    }

    @Override // p000X.InterfaceC58382jU
    public ImmutableList BLB() {
        return AbstractC93734aB.A0y(new InterstitialTrigger(312, (String) null));
    }

    @Override // p000X.InterfaceC162227iO
    public void Cgx(Context context, InterstitialTrigger interstitialTrigger, Object obj) {
        C24750yX.A0G(context, 0);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        C40692JOj c40692JOj = (C40692JOj) C273418w.A0D(this.A01);
        String strA0l = AbstractC93744aC.A0l(context.getResources(), context.getString(2132022450), 2132035408);
        C24750yX.A0C(strA0l);
        String strA0l2 = C18O.A0l(AbstractC93744aC.A0L(c40692JOj.A00), strA0l, 36873866195042532L);
        C41915Jre c41915Jre = new C41915Jre(context);
        c41915Jre.A06(false);
        c41915Jre.A04(EnumC39933IxG.A02);
        c41915Jre.A00.A07 = strA0l2;
        c41915Jre.A05(C0RG.A0C);
        c41915Jre.A02(CallerContext.A0B(C38269IEc.class.toString())).A01((View) obj);
        C0M4 c0m4 = this.A00.A00;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        C28051Cd c28051Cd = AbstractC40577JJt.A02;
        if (fbSharedPreferences.Ac7(c28051Cd, false)) {
            return;
        }
        C18P.A14(c0m4, c28051Cd, true);
    }
}
