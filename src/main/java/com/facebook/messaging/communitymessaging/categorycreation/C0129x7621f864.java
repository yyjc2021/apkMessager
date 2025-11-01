package com.facebook.messaging.communitymessaging.categorycreation;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22359AkK;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C28959Djb;
import p000X.C4D0;
import p000X.CWP;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;

@DebugMetadata(m488c = "com.facebook.messaging.communitymessaging.categorycreation.CreateOrRenameCategoryDialogFragment$logWhenCategoryActionSyncs$1", m489f = "CreateOrRenameCategoryDialogFragment.kt", i = {}, m490l = {261}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.messaging.communitymessaging.categorycreation.CreateOrRenameCategoryDialogFragment$logWhenCategoryActionSyncs$1 */
/* loaded from: classes6.dex */
public final class C0129x7621f864 extends C0NU implements Function2 {
    public final /* synthetic */ String $categoryName;
    public final /* synthetic */ long $communityId;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ int $markerId;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0129x7621f864(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.$fbUserSession = fbUserSession;
        this.$communityId = j;
        this.$markerId = i;
        this.$categoryName = str;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        FbUserSession fbUserSession = this.$fbUserSession;
        long j = this.$communityId;
        C0129x7621f864 c0129x7621f864 = new C0129x7621f864(fbUserSession, this.$categoryName, interfaceC09350Kg, this.$markerId, j);
        c0129x7621f864.L$0 = obj;
        return c0129x7621f864;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0129x7621f864) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            C4D0 c4d0 = (C4D0) this.L$0;
            CWP cwp = (CWP) AbstractC29061Hl.A06(this.$fbUserSession, 82579);
            QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
            InterfaceC17500kW interfaceC17500kWA15 = AbstractC22359AkK.A15(cwp.A00(this.$communityId));
            C28959Djb c28959Djb = new C28959Djb(quickPerformanceLoggerA0m, this.$categoryName, c4d0, this.$markerId);
            this.label = 1;
            if (interfaceC17500kWA15.collect(c28959Djb, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
