package p000X;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.cutouts.stylepicker.stylegenerator.CutoutStyleGenerationManager;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23170AyM extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public FbUserSession A01;
    public KDA A02;
    public InterfaceC30078E7p A03;
    public Integer A04;
    public boolean A05;
    public boolean A06;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d0  */
    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewModel create(Class cls) {
        C22379Akf c22379Akf;
        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel;
        C22381Akh c22381Akh;
        C24750yX.A0G(cls, 0);
        if (cls.isAssignableFrom(C23104AxB.class)) {
            Application application = this.A00;
            FbUserSession fbUserSession = this.A01;
            C18P.A1I(application, fbUserSession);
            C23104AxB c23104AxB = new C23104AxB(application);
            c23104AxB.A00 = fbUserSession;
            c23104AxB.A06 = AbstractC29061Hl.A02(fbUserSession, 82877);
            c23104AxB.A03 = AbstractC29061Hl.A02(fbUserSession, 82876);
            c23104AxB.A07 = AbstractC29061Hl.A02(fbUserSession, 82878);
            C273418w c273418wA00 = C273318u.A00(82879);
            c23104AxB.A05 = c273418wA00;
            c23104AxB.A02 = C273318u.A00(82887);
            c23104AxB.A08 = C273318u.A00(82888);
            c23104AxB.A04 = C273518x.A00(83182);
            c23104AxB.A01 = C273318u.A00(69344);
            c23104AxB.A09 = ((C27456CvP) C273418w.A0D(c273418wA00)).A00(EnumC25943CKp.A03);
            c23104AxB.A0C = C18N.A1X(C273418w.A09(c23104AxB.A04), 36322645796867316L);
            BQ2 bq2A00 = C27784D4a.A00(c23104AxB.A06);
            BTR btr = bq2A00 != null ? bq2A00.A01 : null;
            List list = c23104AxB.A09;
            boolean z = c23104AxB.A0C;
            C23958BSv c23958BSv = new C23958BSv(btr, z ? C0RG.A00 : C0RG.A01, list, 2132031812, 50);
            BTP btp = (BTP) C27790D4i.A00(c23104AxB.A07);
            List list2 = (List) ((C27364CtT) C273418w.A0D(c23104AxB.A03)).A07.getValue();
            if (btp == null || list2.isEmpty()) {
                c22381Akh = new C22381Akh(null, btr, c23958BSv, C0RG.A00, 486);
            } else {
                Integer num = C0RG.A0C;
                Integer num2 = C0RG.A01;
                if (!list.isEmpty()) {
                    boolean z2 = z ? false : true;
                    c22381Akh = new C22381Akh(new C22685Apl(btp, num, num2, list2, list, z2), null, c23958BSv, num, 430);
                }
            }
            C0VW c0vwA10 = AbstractC22352AkD.A10(c22381Akh);
            c23104AxB.A0A = c0vwA10;
            c23104AxB.A0B = c0vwA10;
            magicModBackdropFragmentViewModel = c23104AxB;
        } else {
            if (!cls.isAssignableFrom(MagicModBackdropFragmentViewModel.class)) {
                throw AbstractC22363AkO.A0h(cls);
            }
            Application application2 = this.A00;
            FbUserSession fbUserSession2 = this.A01;
            Integer num3 = this.A04;
            boolean z3 = this.A05;
            boolean z4 = this.A06;
            KDA kda = this.A02;
            C29674DwT c29674DwT = new C29674DwT(this, 41);
            C24750yX.A0G(application2, 1);
            C18O.A1L(fbUserSession2, 2, num3);
            MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel2 = new MagicModBackdropFragmentViewModel(application2);
            magicModBackdropFragmentViewModel2.A00 = application2;
            magicModBackdropFragmentViewModel2.A01 = fbUserSession2;
            magicModBackdropFragmentViewModel2.A0I = num3;
            magicModBackdropFragmentViewModel2.A0O = z3;
            magicModBackdropFragmentViewModel2.A0P = z4;
            magicModBackdropFragmentViewModel2.A0G = kda;
            magicModBackdropFragmentViewModel2.A0K = c29674DwT;
            magicModBackdropFragmentViewModel2.A0B = AbstractC29061Hl.A02(fbUserSession2, 82877);
            magicModBackdropFragmentViewModel2.A07 = AbstractC29061Hl.A02(fbUserSession2, 82876);
            magicModBackdropFragmentViewModel2.A0C = AbstractC29061Hl.A02(fbUserSession2, 82878);
            magicModBackdropFragmentViewModel2.A0E = AbstractC29061Hl.A02(fbUserSession2, 114893);
            magicModBackdropFragmentViewModel2.A05 = AbstractC29061Hl.A02(fbUserSession2, 131279);
            magicModBackdropFragmentViewModel2.A06 = C273318u.A00(82887);
            magicModBackdropFragmentViewModel2.A0D = C273318u.A00(82888);
            C273418w c273418wA002 = C273318u.A00(82879);
            magicModBackdropFragmentViewModel2.A0A = c273418wA002;
            magicModBackdropFragmentViewModel2.A03 = C273318u.A00(82889);
            magicModBackdropFragmentViewModel2.A09 = C273518x.A00(83182);
            magicModBackdropFragmentViewModel2.A02 = C273318u.A00(69344);
            magicModBackdropFragmentViewModel2.A04 = C273518x.A00(68199);
            magicModBackdropFragmentViewModel2.A08 = C273518x.A00(82880);
            Integer num4 = C0RG.A01;
            magicModBackdropFragmentViewModel2.A0J = num3 == num4 ? C17700kr.A00 : ((C27456CvP) C273418w.A0D(c273418wA002)).A00(EnumC25943CKp.A02);
            magicModBackdropFragmentViewModel2.A0N = C18N.A1X(C273418w.A09(magicModBackdropFragmentViewModel2.A09), 36322645796867316L);
            BQ2 bq2A002 = C27784D4a.A00(magicModBackdropFragmentViewModel2.A0B);
            BTR btr2 = bq2A002 != null ? bq2A002.A01 : null;
            List list3 = magicModBackdropFragmentViewModel2.A0J;
            boolean z5 = magicModBackdropFragmentViewModel2.A0N;
            C23958BSv c23958BSv2 = new C23958BSv(null, z5 ? C0RG.A00 : num4, list3, 2132019049, 51);
            BTP btp2 = (BTP) C27790D4i.A00(magicModBackdropFragmentViewModel2.A0C);
            BTR btr3 = (BTR) ((C27790D4i) C273418w.A0D(magicModBackdropFragmentViewModel2.A0C)).A06.getValue();
            Set set = (Set) ((C27790D4i) C273418w.A0D(magicModBackdropFragmentViewModel2.A0C)).A08.getValue();
            BTS bts = (BTS) ((C27790D4i) C273418w.A0D(magicModBackdropFragmentViewModel2.A0C)).A07.getValue();
            List list4 = (List) ((C27364CtT) C273418w.A0D(magicModBackdropFragmentViewModel2.A07)).A07.getValue();
            if (btp2 == null || btr3 == null || set.isEmpty() || bts == null || list4.isEmpty()) {
                Integer num5 = C0RG.A00;
                BSY bsy = new BSY(null, null, null, AbstractC165607oQ.A1B(), true, false, false, false, false);
                C23958BSv c23958BSvA00 = C23958BSv.A00(btr2, c23958BSv2, null, null, 126, false);
                c22379Akf = new C22379Akf();
                c22379Akf.A06 = num5;
                c22379Akf.A07 = null;
                c22379Akf.A02 = btr2;
                c22379Akf.A00 = null;
                c22379Akf.A05 = bsy;
                c22379Akf.A04 = c23958BSvA00;
                c22379Akf.A03 = null;
                c22379Akf.A01 = null;
                c22379Akf.A0A = false;
                c22379Akf.A08 = null;
                c22379Akf.A09 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                Integer num6 = C0RG.A0N;
                boolean z6 = false;
                BSY bsy2 = new BSY(bts, null, null, AbstractC12100Xa.A0w(set), false, false, false, false, false);
                C23958BSv c23958BSvA002 = C23958BSv.A00(btr3, c23958BSv2, null, null, 126, false);
                Integer num7 = C0RG.A0C;
                if (!list3.isEmpty() && !z5) {
                    z6 = true;
                }
                C22685Apl c22685Apl = new C22685Apl(btp2, num7, num4, list4, list3, z6);
                c22379Akf = new C22379Akf();
                c22379Akf.A06 = num6;
                c22379Akf.A07 = null;
                c22379Akf.A02 = btr2;
                c22379Akf.A00 = null;
                c22379Akf.A05 = bsy2;
                c22379Akf.A04 = c23958BSvA002;
                c22379Akf.A03 = null;
                c22379Akf.A01 = c22685Apl;
                c22379Akf.A0A = false;
                c22379Akf.A08 = null;
                c22379Akf.A09 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            C0VW c0vwA102 = AbstractC22352AkD.A10(c22379Akf);
            magicModBackdropFragmentViewModel2.A0L = c0vwA102;
            boolean zA1X = C18N.A1X(MagicModBackdropFragmentViewModel.A00(magicModBackdropFragmentViewModel2), 36324170510521698L);
            CutoutStyleGenerationManager cutoutStyleGenerationManager = new CutoutStyleGenerationManager();
            cutoutStyleGenerationManager.A03 = zA1X;
            cutoutStyleGenerationManager.A01 = C273318u.A00(82889);
            cutoutStyleGenerationManager.A02 = C18N.A10();
            cutoutStyleGenerationManager.A00 = CallerContext.A06(CutoutStyleGenerationManager.class);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            magicModBackdropFragmentViewModel2.A0F = cutoutStyleGenerationManager;
            magicModBackdropFragmentViewModel2.A0M = c0vwA102;
            BQ2 bq2A003 = C27784D4a.A00(magicModBackdropFragmentViewModel2.A0B);
            BTR btr4 = bq2A003 != null ? bq2A003.A01 : null;
            Object value = ((C27784D4a) C273418w.A0D(magicModBackdropFragmentViewModel2.A0B)).A05.getValue();
            magicModBackdropFragmentViewModel = magicModBackdropFragmentViewModel2;
            if (btr4 != null) {
                EnumC25919CJr enumC25919CJr = EnumC25919CJr.A02;
                Uri uri = (Uri) btr4.A00;
                C24750yX.A0G(uri, 1);
                cutoutStyleGenerationManager.A02.put(enumC25919CJr, new BTS(uri, enumC25919CJr));
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C29049DmB(value, (InterfaceC09350Kg) null, magicModBackdropFragmentViewModel2, btr4, 0), ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel2), 2);
                magicModBackdropFragmentViewModel = magicModBackdropFragmentViewModel2;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return magicModBackdropFragmentViewModel;
    }
}
