package com.facebook.quickpromotion.bottomsheet;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.util.SparseArray;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import p000X.AbstractC120575mF;
import p000X.AbstractC121185nL;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC460220k;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C119195jf;
import p000X.C120555mD;
import p000X.C186498q8;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29044Dm6;
import p000X.C41109JcI;
import p000X.C41681s6;
import p000X.C43081up;
import p000X.C48283Mya;
import p000X.C48284Myb;
import p000X.C4D0;
import p000X.C58342jQ;
import p000X.EnumC39855Iw0;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC121615o3;
import p000X.InterfaceC121625o4;

/* loaded from: classes4.dex */
public final class QPBottomSheet {
    public final C273418w A00 = C273518x.A00(82885);
    public final C273418w A03 = C273518x.A00(131098);
    public final C273418w A01 = C273518x.A00(68777);
    public final C273418w A04 = C273518x.A00(131692);
    public final C273418w A02 = C273318u.A00(131683);

    public static final AbstractC120575mF A00(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, QPBottomSheet qPBottomSheet, String str) {
        qPBottomSheet.A01.A00.get();
        return (AbstractC120575mF) ((C58342jQ) qPBottomSheet.A03.A00.get()).A0V(fbUserSession, interstitialTrigger, "10896", str);
    }

    public static final void A01(DialogInterface.OnShowListener onShowListener, FbUserSession fbUserSession, InterfaceC121625o4 interfaceC121625o4, InterstitialTrigger interstitialTrigger, C41681s6 c41681s6, QPBottomSheet qPBottomSheet) {
        String str;
        C24750yX.A0G(fbUserSession, 0);
        ComponentCallbacks2 componentCallbacks2A00 = AbstractC460220k.A00(c41681s6.A0C);
        if (componentCallbacks2A00 == null) {
            str = "Cannot find activity from the given context";
        } else {
            if (componentCallbacks2A00 instanceof LifecycleOwner) {
                C43081up c43081upA00 = AbstractC43061un.A00((LifecycleOwner) componentCallbacks2A00, AbstractC43031uk.A01());
                AbstractC42681u7.A02(null, null, new C29044Dm6(qPBottomSheet, c41681s6, fbUserSession, interstitialTrigger, interfaceC121625o4, null, c43081upA00, onShowListener, componentCallbacks2A00, null, 3), c43081upA00, 3);
                return;
            }
            str = "Current activity does not implement LifecycleOwner";
        }
        C18960nH.A0E("QpBottomSheet", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(Activity activity, DialogInterface.OnShowListener onShowListener, FbUserSession fbUserSession, InterfaceC121625o4 interfaceC121625o4, InterstitialTrigger interstitialTrigger, C41681s6 c41681s6, InterfaceC121615o3 interfaceC121615o3, InterfaceC09350Kg interfaceC09350Kg, C4D0 c4d0) throws Throwable {
        C120555mD c120555mD;
        QPBottomSheet qPBottomSheet;
        FbUserSession fbUserSession2 = fbUserSession;
        Activity activity2 = activity;
        C41681s6 c41681s62 = c41681s6;
        InterstitialTrigger interstitialTrigger2 = interstitialTrigger;
        DialogInterface.OnShowListener onShowListener2 = onShowListener;
        InterfaceC121625o4 interfaceC121625o42 = interfaceC121625o4;
        InterfaceC121615o3 interfaceC121615o32 = interfaceC121615o3;
        SparseArray sparseArray = null;
        if (interfaceC09350Kg instanceof C120555mD) {
            c120555mD = (C120555mD) interfaceC09350Kg;
            int i = c120555mD.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c120555mD.label = i - Integer.MIN_VALUE;
            } else {
                c120555mD = new C120555mD(this, interfaceC09350Kg);
            }
        }
        Object objA00 = c120555mD.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c120555mD.label;
        if (i2 == 0) {
            if (objA00 instanceof C0AK) {
                C0AX.A01(objA00);
            }
            InterfaceC09530Lf interfaceC09530LfPlus = c4d0.getCoroutineContext().plus(AbstractC43031uk.A02(C0RG.A00));
            C186498q8 c186498q8 = new C186498q8(this, interstitialTrigger2, fbUserSession2, (InterfaceC09350Kg) null, 6);
            c120555mD.L$0 = this;
            c120555mD.L$1 = fbUserSession2;
            c120555mD.L$2 = activity2;
            c120555mD.L$3 = c41681s62;
            c120555mD.L$4 = interstitialTrigger2;
            c120555mD.L$5 = onShowListener2;
            c120555mD.L$6 = interfaceC121625o42;
            c120555mD.L$7 = interfaceC121615o32;
            c120555mD.L$8 = null;
            c120555mD.label = 1;
            objA00 = AbstractC42681u7.A00(c120555mD, interfaceC09530LfPlus, c186498q8);
            if (objA00 == c0ay) {
                return c0ay;
            }
            qPBottomSheet = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            sparseArray = (SparseArray) c120555mD.L$8;
            interfaceC121615o32 = (InterfaceC121615o3) c120555mD.L$7;
            interfaceC121625o42 = (InterfaceC121625o4) c120555mD.L$6;
            onShowListener2 = (DialogInterface.OnShowListener) c120555mD.L$5;
            interstitialTrigger2 = (InterstitialTrigger) c120555mD.L$4;
            c41681s62 = (C41681s6) c120555mD.L$3;
            activity2 = (Activity) c120555mD.L$2;
            fbUserSession2 = (FbUserSession) c120555mD.L$1;
            qPBottomSheet = (QPBottomSheet) c120555mD.L$0;
            if (objA00 instanceof C0AK) {
                C0AX.A01(objA00);
            }
        }
        C03R c03r = (C03R) objA00;
        if (c03r != null) {
            AbstractC120575mF abstractC120575mF = (AbstractC120575mF) c03r.first;
            C03R c03r2 = (C03R) c03r.second;
            String str = (String) c03r2.first;
            C119195jf c119195jf = (C119195jf) c03r2.second;
            if (((C48284Myb) C273418w.A0D(qPBottomSheet.A04)).A00(((C48283Mya) C273418w.A0D(qPBottomSheet.A02)).A00(), c119195jf, C273418w.A0B(abstractC120575mF.A00.A0G).Ac7(AbstractC121185nL.A00, false))) {
                QuickPromotionDefinition quickPromotionDefinition = c119195jf.A00;
                EnumC39855Iw0 enumC39855Iw0 = C24750yX.areEqual(quickPromotionDefinition.templateParameters.get("bottomsheet_background_color"), "deemphasized") ? EnumC39855Iw0.A02 : EnumC39855Iw0.A03;
                C273418w.A0G(qPBottomSheet.A00);
                SparseArray sparseArray2 = sparseArray;
                DialogInterface.OnShowListener onShowListener3 = onShowListener2;
                Activity activity3 = activity2;
                C41109JcI.A00(activity3, onShowListener3, sparseArray2, fbUserSession2, interfaceC121625o42, enumC39855Iw0, interstitialTrigger2, c41681s62, quickPromotionDefinition, str);
                if (interfaceC121615o32 != null) {
                    interfaceC121615o32.AUn(true);
                }
            }
            return C0Es.A00;
        }
        C18960nH.A0E("QpBottomSheet", "No valid QP");
        if (interfaceC121615o32 != null) {
            interfaceC121615o32.AUn(false);
        }
        return C0Es.A00;
    }
}
