package com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.BQF;
import p000X.BSa;
import p000X.BTM;
import p000X.C08S;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C22456Alw;
import p000X.C23960BSx;
import p000X.C24750yX;
import p000X.C28052DJx;
import p000X.E66;
import p000X.EnumC25885CIf;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel$aiBotCreationDetailsViewState$1", m489f = "AiBotCreationViewModel.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AiBotCreationViewModel$aiBotCreationDetailsViewState$1 extends C0NU implements C08S {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ Object L$2;
    public /* synthetic */ Object L$3;
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ AiBotCreationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiBotCreationViewModel$aiBotCreationDetailsViewState$1(AiBotCreationViewModel aiBotCreationViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        super(6, interfaceC09350Kg);
        this.this$0 = aiBotCreationViewModel;
    }

    @Override // p000X.C08S
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zA1U = AnonymousClass001.A1U(obj5);
        AiBotCreationViewModel$aiBotCreationDetailsViewState$1 aiBotCreationViewModel$aiBotCreationDetailsViewState$1 = new AiBotCreationViewModel$aiBotCreationDetailsViewState$1(this.this$0, (InterfaceC09350Kg) obj6);
        aiBotCreationViewModel$aiBotCreationDetailsViewState$1.L$0 = obj;
        aiBotCreationViewModel$aiBotCreationDetailsViewState$1.L$1 = obj2;
        aiBotCreationViewModel$aiBotCreationDetailsViewState$1.L$2 = obj3;
        aiBotCreationViewModel$aiBotCreationDetailsViewState$1.L$3 = obj4;
        aiBotCreationViewModel$aiBotCreationDetailsViewState$1.Z$0 = zA1U;
        return aiBotCreationViewModel$aiBotCreationDetailsViewState$1.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        String str;
        BTM btm;
        String str2;
        String str3;
        String str4;
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        C22456Alw c22456Alw = (C22456Alw) this.L$0;
        BSa bSa = (BSa) this.L$1;
        C23960BSx c23960BSx = (C23960BSx) this.L$2;
        E66 e66 = (E66) this.L$3;
        boolean z = this.Z$0;
        String str5 = c22456Alw != null ? c22456Alw.A0A : null;
        EnumC25885CIf enumC25885CIf = this.this$0.A09;
        boolean z2 = true;
        if (!C24750yX.areEqual(e66, C28052DJx.A00) && (str5 == null || c22456Alw == null || (str = c22456Alw.A0B) == null || !AbstractC22353AkE.A1Z(str) || (btm = c22456Alw.A05) == null || (str2 = btm.A03) == null || !AbstractC22353AkE.A1Z(str2) || (str3 = c22456Alw.A0J) == null || !AbstractC22353AkE.A1Z(str3) || bSa == null || (str4 = bSa.A07) == null || !AbstractC22353AkE.A1Z(str4) || z)) {
            z2 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        C24750yX.A0G(enumC25885CIf, 5);
        BQF bqf = new BQF();
        bqf.A06 = str5;
        bqf.A00 = c22456Alw;
        bqf.A01 = bSa;
        bqf.A02 = c23960BSx;
        bqf.A03 = enumC25885CIf;
        bqf.A05 = boolValueOf;
        bqf.A04 = e66;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bqf;
    }
}
