package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.ixt.enrollmenttrigger.IXTEnrollmentActivity;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NyX implements InterfaceC55701Rn2 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterstitialTrigger A02;
    public final /* synthetic */ MXy A03;
    public final /* synthetic */ C45202LWy A04;
    public final /* synthetic */ EnumC46596MHe A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public NyX(Context context, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, MXy mXy, C45202LWy c45202LWy, EnumC46596MHe enumC46596MHe, String str, String str2) {
        this.A03 = mXy;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A05 = enumC46596MHe;
        this.A02 = interstitialTrigger;
        this.A06 = str;
        this.A04 = c45202LWy;
        this.A07 = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55701Rn2
    public final void BuM(QuickPromotionDefinition quickPromotionDefinition) {
        MXy mXy;
        C49530Nq6 c49530Nq6;
        C49530Nq6 c49530Nq62;
        if (quickPromotionDefinition == null) {
            this.A03.A00();
            return;
        }
        HTL htlA0X = AbstractC44812L6r.A0X();
        Context context = this.A00;
        FbUserSession fbUserSession = this.A01;
        String str = this.A05.nuxId;
        NM5 nm5A1H = htlA0X.A1H(context, fbUserSession, this.A02, quickPromotionDefinition.A05(), quickPromotionDefinition, str);
        String str2 = this.A06;
        C45202LWy c45202LWy = this.A04;
        if (C24750yX.areEqual(str2, "nt")) {
            C58462jc c58462jcA03 = quickPromotionDefinition.A03();
            mXy = this.A03;
            if (c58462jcA03 != null) {
                C49531Nq7 c49531Nq7 = new C49531Nq7();
                c49531Nq7.A00 = c58462jcA03;
                c49530Nq62 = c49531Nq7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49530Nq6 = c49530Nq62;
            }
            c49530Nq6 = null;
        } else {
            if (!C24750yX.areEqual(str2, "bloks")) {
                return;
            }
            JT1 jt1A00 = AbstractC36921HfV.A00(quickPromotionDefinition.A00(), (C104284ub) C273418w.A0D(c45202LWy.A04));
            mXy = this.A03;
            if (jt1A00 != null) {
                C49530Nq6 c49530Nq63 = new C49530Nq6();
                c49530Nq63.A00 = jt1A00;
                c49530Nq62 = c49530Nq63;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49530Nq6 = c49530Nq62;
            }
            c49530Nq6 = null;
        }
        mXy.A00 = c49530Nq6;
        AbstractC44814L6t.A10(C18N.A0E(context, IXTEnrollmentActivity.class), context);
        NM5.A02(nm5A1H, this.A07, null);
    }
}
