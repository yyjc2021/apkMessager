package p000X;

import android.view.MenuItem;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DEg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: $t */
    public final int f1174$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public DEg(Object obj, Object obj2, int i) {
        this.f1174$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        C27606CyT c27606CyTA00;
        String str;
        switch (this.f1174$t) {
            case 0:
                Gk0 gk0 = (Gk0) this.A00;
                ((C134906Um) ((C32777FbY) gk0.A00).A02.get()).A00.A04((FbUserSession) gk0.A02, (User) this.A01, "view_people");
                return true;
            case 1:
                B0O b0o = new B0O();
                AbstractC22352AkD.A1A(EnumC81693qi.A1e, b0o);
                GS7.A02(b0o);
                AbstractC35411fv.A03(AbstractC22359AkK.A09(this.A00), true);
                return true;
            case 2:
                Object obj = this.A00;
                if (obj == CKC.A04) {
                    ((C24640Bj3) this.A01).A03.A02();
                    return true;
                }
                CKC ckc = CKC.A06;
                if (obj != ckc) {
                    return true;
                }
                D9E d9e = ((C24640Bj3) this.A01).A03.A00.A02;
                if (d9e == null) {
                    AbstractC22352AkD.A11();
                    throw C0RU.createAndThrow();
                }
                if (d9e.A05.getValue() != ckc) {
                    return true;
                }
                boolean zA05 = d9e.A05();
                C22G c22gA0G = AbstractC22357AkI.A0G(d9e.A07);
                MutableLiveData mutableLiveData = d9e.A04;
                if (zA05) {
                    c22gA0G.A00(mutableLiveData, AnonymousClass001.A0t());
                    c27606CyTA00 = D9E.A00(d9e);
                    str = "MEDIA_MANAGER_DESELECT_ALL_CLICK";
                } else {
                    Collection collection = (Collection) d9e.A03.getValue();
                    c22gA0G.A00(mutableLiveData, collection != null ? AnonymousClass001.A0v(collection) : AnonymousClass001.A0t());
                    c27606CyTA00 = D9E.A00(d9e);
                    str = "MEDIA_MANAGER_SELECT_ALL_CLICK";
                }
                c27606CyTA00.A00(str);
                return true;
            default:
                C27019CnV c27019CnV = ((CV9) this.A01).A02;
                boolean zA1Y = C18O.A1Y(Boolean.valueOf(((BSN) this.A00).A01), true);
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet = c27019CnV.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                if (zA1Y) {
                    C0K4 c0k4 = metaAiThreadSummaryBottomSheet.A05;
                    C23139Axq c23139Axq = (C23139Axq) c0k4.getValue();
                    if (!c23139Axq.A04.A15()) {
                        long j = ((C23917BQu) c23139Axq.A0F.getValue()).A00;
                        if (j > 0) {
                            ((DAw) ((MetaAiThreadSummaryRepository) c23139Axq.A09.getValue()).A09.getValue()).A06(new C28502Dbs(), String.valueOf(j), null, false);
                        }
                    }
                    C23139Axq c23139Axq2 = (C23139Axq) c0k4.getValue();
                    AbstractC22356AkH.A0g(c23139Axq2).A00.A01(C0RG.A00, 7L, 6L, c23139Axq2.A07, null, 10L, 22L);
                    c23139Axq2.A0A.invoke();
                    return true;
                }
                LithoView lithoViewA1d = metaAiThreadSummaryBottomSheet.A1d();
                C1GB c1gb = metaAiThreadSummaryBottomSheet.A00;
                C1GB c1gb2 = c1gb;
                if (c1gb == null) {
                    FbUserSession fbUserSession = metaAiThreadSummaryBottomSheet.fbUserSession;
                    MigColorScheme migColorSchemeA1U = metaAiThreadSummaryBottomSheet.A1U();
                    C27018CnU c27018CnU = new C27018CnU(metaAiThreadSummaryBottomSheet);
                    C24750yX.A0H(fbUserSession, 1, migColorSchemeA1U);
                    C24927Bng c24927Bng = new C24927Bng();
                    c24927Bng.A00 = fbUserSession;
                    c24927Bng.A02 = migColorSchemeA1U;
                    c24927Bng.A01 = c27018CnU;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    DPP dpp = new DPP(metaAiThreadSummaryBottomSheet);
                    C24115Baa c24115Baa = new C24115Baa();
                    c24115Baa.A00 = c24927Bng;
                    c24115Baa.A01 = dpp;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1gb2 = c24115Baa;
                }
                metaAiThreadSummaryBottomSheet.A00 = c1gb2;
                lithoViewA1d.A11(c1gb2);
                C23139Axq c23139AxqA0U = AbstractC22355AkG.A0U(metaAiThreadSummaryBottomSheet);
                AbstractC22356AkH.A0g(c23139AxqA0U).A00.A01(C0RG.A00, 7L, 5L, c23139AxqA0U.A07, null, 10L, 22L);
                return true;
        }
    }
}
