package com.facebook.messaging.wellbeing.common.safetyinterventions.bottomsheet;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC43451vZ;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0X0;
import p000X.C142566lf;
import p000X.C34396GPh;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC22212Ahp;
import p000X.InterfaceC880948m;

@DebugMetadata(m488c = "com.facebook.messaging.wellbeing.common.safetyinterventions.bottomsheet.SafetyInterventionBottomSheetLauncher$showDelayedBottomSheet$1", m489f = "SafetyInterventionBottomSheetLauncher.kt", i = {}, m490l = {305}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SafetyInterventionBottomSheetLauncher$showDelayedBottomSheet$1 extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC22212Ahp $bannerActionHandler;
    public final /* synthetic */ C142566lf $clientBannerModel;
    public final /* synthetic */ long $delayShowDurationInMs;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ Fragment $fragment;
    public final /* synthetic */ C0X0 $fragmentManager;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ ThreadSummary $threadSummary;
    public int label;
    public final /* synthetic */ C34396GPh this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafetyInterventionBottomSheetLauncher$showDelayedBottomSheet$1(Fragment fragment, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC22212Ahp interfaceC22212Ahp, C34396GPh c34396GPh, C142566lf c142566lf, InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.$delayShowDurationInMs = j;
        this.$fragment = fragment;
        this.this$0 = c34396GPh;
        this.$fbUserSession = fbUserSession;
        this.$threadKey = threadKey;
        this.$clientBannerModel = c142566lf;
        this.$bannerActionHandler = interfaceC22212Ahp;
        this.$fragmentManager = c0x0;
        this.$threadSummary = threadSummary;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        long j = this.$delayShowDurationInMs;
        Fragment fragment = this.$fragment;
        C34396GPh c34396GPh = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        ThreadKey threadKey = this.$threadKey;
        C142566lf c142566lf = this.$clientBannerModel;
        return new SafetyInterventionBottomSheetLauncher$showDelayedBottomSheet$1(fragment, this.$fragmentManager, fbUserSession, threadKey, this.$threadSummary, this.$bannerActionHandler, c34396GPh, c142566lf, interfaceC09350Kg, j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((SafetyInterventionBottomSheetLauncher$showDelayedBottomSheet$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            if (!C34396GPh.A04) {
                C34396GPh.A04 = true;
                long j = this.$delayShowDurationInMs;
                this.label = 1;
                if (AbstractC43451vZ.A01(this, j) == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        if (this.$fragment.isHidden()) {
            InterfaceC880948m interfaceC880948m = this.this$0.A01;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
        } else {
            FbUserSession fbUserSession = this.$fbUserSession;
            C142566lf c142566lf = this.$clientBannerModel;
            C34396GPh.A01(this.$fragmentManager, fbUserSession, this.$threadSummary, this.$bannerActionHandler, c142566lf, null);
        }
        return C0Es.A00;
    }
}
