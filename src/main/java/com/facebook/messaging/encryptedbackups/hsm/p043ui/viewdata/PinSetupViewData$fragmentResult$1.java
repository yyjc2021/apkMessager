package com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C1z;
import p000X.C24750yX;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "com.facebook.messaging.encryptedbackups.hsm.ui.viewdata.PinSetupViewData$fragmentResult$1", m489f = "PinSetupViewData.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PinSetupViewData$fragmentResult$1 extends C0NU implements Function3 {
    public /* synthetic */ int I$0;
    public /* synthetic */ Object L$0;
    public int label;

    public PinSetupViewData$fragmentResult$1(InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        int iA01 = AnonymousClass001.A01(obj2);
        PinSetupViewData$fragmentResult$1 pinSetupViewData$fragmentResult$1 = new PinSetupViewData$fragmentResult$1((InterfaceC09350Kg) obj3);
        pinSetupViewData$fragmentResult$1.L$0 = obj;
        pinSetupViewData$fragmentResult$1.I$0 = iA01;
        return pinSetupViewData$fragmentResult$1.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        Object obj2 = this.L$0;
        int i = this.I$0;
        boolean zAreEqual = C24750yX.areEqual(obj2, C1z.A00);
        PinSetupViewData$FragmentResult pinSetupViewData$FragmentResult = new PinSetupViewData$FragmentResult();
        pinSetupViewData$FragmentResult.A00 = i;
        pinSetupViewData$FragmentResult.A01 = zAreEqual;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pinSetupViewData$FragmentResult;
    }
}
