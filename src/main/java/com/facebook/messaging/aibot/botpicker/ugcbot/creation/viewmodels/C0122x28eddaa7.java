package com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.AnonymousClass001;
import p000X.BT8;
import p000X.BTD;
import p000X.BTM;
import p000X.C08Q;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C22456Alw;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel$aiBotEnhancedCreationDescriptionScreenViewState$1", m489f = "AiBotCreationViewModel.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel$aiBotEnhancedCreationDescriptionScreenViewState$1 */
/* loaded from: classes6.dex */
public final class C0122x28eddaa7 extends C0NU implements C08Q {
    public /* synthetic */ int I$0;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public C0122x28eddaa7(InterfaceC09350Kg interfaceC09350Kg) {
        super(4, interfaceC09350Kg);
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iA01 = AnonymousClass001.A01(obj2);
        C0122x28eddaa7 c0122x28eddaa7 = new C0122x28eddaa7((InterfaceC09350Kg) obj4);
        c0122x28eddaa7.L$0 = obj;
        c0122x28eddaa7.I$0 = iA01;
        c0122x28eddaa7.L$1 = obj3;
        return c0122x28eddaa7.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        BTM btm;
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        BTD btd = (BTD) this.L$0;
        int i = this.I$0;
        C22456Alw c22456Alw = (C22456Alw) this.L$1;
        return new BT8(btd, (c22456Alw == null || (btm = c22456Alw.A05) == null) ? null : btm.A03, i);
    }
}
