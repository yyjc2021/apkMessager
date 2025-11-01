package com.facebook.messaging.quickpromotion.interstitial;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.bottomsheet.QPBottomSheet;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C273418w;
import p000X.C41681s6;
import p000X.C4D0;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.quickpromotion.interstitial.MessengerQuickPromotionInterstitialManager$launchBloksInterstitialBottomSheetAsync$1", m489f = "MessengerQuickPromotionInterstitialManager.kt", i = {}, m490l = {247}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.messaging.quickpromotion.interstitial.MessengerQuickPromotionInterstitialManager$launchBloksInterstitialBottomSheetAsync$1 */
/* loaded from: classes4.dex */
public final class C0172x9a52eb6f extends C0NU implements Function2 {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C273418w $qpBottomSheetApi$delegate;
    public final /* synthetic */ C4D0 $scope;
    public final /* synthetic */ InterstitialTrigger $trigger;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0172x9a52eb6f(Activity activity, Context context, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, C273418w c273418w, InterfaceC09350Kg interfaceC09350Kg, C4D0 c4d0) {
        super(2, interfaceC09350Kg);
        this.$fbUserSession = fbUserSession;
        this.$activity = activity;
        this.$context = context;
        this.$scope = c4d0;
        this.$trigger = interstitialTrigger;
        this.$qpBottomSheetApi$delegate = c273418w;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        FbUserSession fbUserSession = this.$fbUserSession;
        return new C0172x9a52eb6f(this.$activity, this.$context, fbUserSession, this.$trigger, this.$qpBottomSheetApi$delegate, interfaceC09350Kg, this.$scope);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0172x9a52eb6f) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            QPBottomSheet qPBottomSheet = (QPBottomSheet) this.$qpBottomSheetApi$delegate.A00.get();
            FbUserSession fbUserSession = this.$fbUserSession;
            Activity activity = this.$activity;
            C41681s6 c41681s6 = new C41681s6(this.$context);
            C4D0 c4d0 = this.$scope;
            InterstitialTrigger interstitialTrigger = this.$trigger;
            this.label = 1;
            if (qPBottomSheet.A02(activity, null, fbUserSession, null, interstitialTrigger, c41681s6, null, this, c4d0) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
        }
        return C0Es.A00;
    }
}
