package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonController;
import com.facebook.messaging.livelocation.bindings.usernotice.LocationSharingUserNoticeBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.translation.nux.bottomsheetnux.TranslationNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DSZ implements InterfaceC36401HRb {

    /* renamed from: $t */
    public final int f1319$t;
    public final Object A00;
    public final Object A01;

    public DSZ(Object obj, Object obj2, int i) {
        this.f1319$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00fa  */
    @Override // p000X.InterfaceC36401HRb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CcD() {
        InterfaceC875145m interfaceC875145m;
        String str;
        String strA0Z;
        switch (this.f1319$t) {
            case 0:
                BR1 br1 = ((C44970LEv) this.A01).A00;
                HTZ htz = br1.A00;
                InterfaceC44543KyP interfaceC44543KyP = br1.A01;
                C36443HSz c36443HSz = new C36443HSz();
                C118825ig c118825ig = (C118825ig) this.A00;
                c36443HSz.A02(c118825ig);
                AbstractC22353AkE.A1S(htz, c118825ig, c36443HSz, interfaceC44543KyP);
                return;
            case 1:
                BT6 bt6 = (BT6) this.A01;
                HTZ htz2 = (HTZ) bt6.A01;
                InterfaceC44543KyP interfaceC44543KyP2 = (InterfaceC44543KyP) bt6.A02;
                C36443HSz c36443HSz2 = new C36443HSz();
                C118825ig c118825ig2 = (C118825ig) this.A00;
                c36443HSz2.A02(c118825ig2);
                AbstractC22353AkE.A1S(htz2, c118825ig2, c36443HSz2, interfaceC44543KyP2);
                return;
            case 2:
                ((C24779BlI) this.A01).A03.A0L(AbstractC165627oS.A1Y((C2JG) this.A00), false);
                return;
            case 3:
                ((C24802Blf) this.A01).A04.A0L(AbstractC165627oS.A1Y((C2JG) this.A00), false);
                return;
            case 4:
                C23338B4i c23338B4i = (C23338B4i) this.A01;
                int i = c23338B4i.A00;
                AbstractList abstractList = (AbstractList) this.A00;
                if (i < abstractList.size()) {
                    C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(c23338B4i.A0W);
                    if (c23338B4i.A02 == null) {
                        str = "fbUserSession";
                    } else {
                        List listSubList = abstractList.subList(c23338B4i.A00, abstractList.size());
                        C24750yX.A0C(listSubList);
                        ArrayList arrayListA1R = AnonymousClass177.A1R(listSubList);
                        Iterator it = listSubList.iterator();
                        while (it.hasNext()) {
                            AbstractC22364AkP.A1C(arrayListA1R, it);
                        }
                        c34441GSb.A09(arrayListA1R, c23338B4i.A00);
                        interfaceC875145m = c23338B4i.A03;
                        str = "contentViewManager";
                        if (interfaceC875145m != null) {
                            if (!interfaceC875145m.Baj()) {
                                return;
                            }
                            Parcelable parcelable = c23338B4i.requireArguments().getParcelable("member_list_source");
                            InterfaceC875145m interfaceC875145m2 = c23338B4i.A03;
                            if (parcelable != null) {
                                if (interfaceC875145m2 != null) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append('_');
                                    strA0Z = AbstractC10760Rg.A0Z(C23338B4i.__redex_internal_original_name, AnonymousClass001.A0b(parcelable, sbA0k));
                                    interfaceC875145m2.Coh(strA0Z);
                                    return;
                                }
                            } else if (interfaceC875145m2 != null) {
                                strA0Z = C23338B4i.__redex_internal_original_name;
                                interfaceC875145m2.Coh(strA0Z);
                                return;
                            }
                        }
                    }
                } else {
                    interfaceC875145m = c23338B4i.A03;
                    str = "contentViewManager";
                    if (interfaceC875145m != null) {
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 5:
                C25035BpQ c25035BpQ = (C25035BpQ) this.A01;
                PauseReasonController pauseReasonController = c25035BpQ.A01;
                Object objA0n = AbstractC22352AkD.A0n(this.A00);
                C24750yX.A0G(objA0n, 0);
                Function1 function1 = pauseReasonController.A00;
                if (function1 != null) {
                    function1.invoke(objA0n);
                }
                c25035BpQ.A04.invoke();
                return;
            case 6:
                LocationSharingUserNoticeBottomSheetFragment locationSharingUserNoticeBottomSheetFragment = (LocationSharingUserNoticeBottomSheetFragment) this.A01;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C27572Cxq c27572Cxq = locationSharingUserNoticeBottomSheetFragment.A00;
                AbstractC165607oQ.A1O((C41681s6) this.A00);
                c27572Cxq.A00();
                return;
            default:
                TranslationNuxFragment translationNuxFragment = (TranslationNuxFragment) this.A01;
                translationNuxFragment.A0z();
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                ThreadKey threadKey = translationNuxFragment.A00;
                if (threadKey != null) {
                    FbUserSession fbUserSession = translationNuxFragment.fbUserSession;
                    C24750yX.A0G(fbUserSession, 0);
                    A2F.A00(fbUserSession, threadKey, C0RG.A03);
                    return;
                }
                return;
        }
    }
}
