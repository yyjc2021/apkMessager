package com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel;

import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.BottomSheetState;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.Lce;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.AnonymousClass001;
import p000X.C08R;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel$_bottomSheetState$1", m489f = "EbOneTimeCodeRestoreViewModel.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class EbOneTimeCodeRestoreViewModel$_bottomSheetState$1 extends C0NU implements C08R {
    public /* synthetic */ Object L$0;
    public /* synthetic */ boolean Z$0;
    public /* synthetic */ boolean Z$1;
    public /* synthetic */ boolean Z$2;
    public int label;

    public EbOneTimeCodeRestoreViewModel$_bottomSheetState$1(InterfaceC09350Kg interfaceC09350Kg) {
        super(5, interfaceC09350Kg);
    }

    @Override // p000X.C08R
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zA1U = AnonymousClass001.A1U(obj);
        boolean zA1U2 = AnonymousClass001.A1U(obj3);
        boolean zA1U3 = AnonymousClass001.A1U(obj4);
        EbOneTimeCodeRestoreViewModel$_bottomSheetState$1 ebOneTimeCodeRestoreViewModel$_bottomSheetState$1 = new EbOneTimeCodeRestoreViewModel$_bottomSheetState$1((InterfaceC09350Kg) obj5);
        ebOneTimeCodeRestoreViewModel$_bottomSheetState$1.Z$0 = zA1U;
        ebOneTimeCodeRestoreViewModel$_bottomSheetState$1.L$0 = obj2;
        ebOneTimeCodeRestoreViewModel$_bottomSheetState$1.Z$1 = zA1U2;
        ebOneTimeCodeRestoreViewModel$_bottomSheetState$1.Z$2 = zA1U3;
        return ebOneTimeCodeRestoreViewModel$_bottomSheetState$1.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        boolean z = this.Z$0;
        Lce lce = (Lce) this.L$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        if (!z) {
            return BottomSheetState.Hidden.A00;
        }
        if (C24750yX.areEqual(lce, Lce.Loading.A00) || lce == null) {
            return BottomSheetState.LoadingDeviceList.A00;
        }
        if (lce instanceof Lce.Failure) {
            BottomSheetState.Error error = new BottomSheetState.Error();
            error.A00 = 2132029558;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return error;
        }
        if (!(lce instanceof Lce.Content)) {
            throw C18N.A16();
        }
        List list = (List) ((Lce.Content) lce).A00;
        C24750yX.A0G(list, 1);
        BottomSheetState.Visible visible = new BottomSheetState.Visible();
        visible.A00 = list;
        visible.A02 = z2;
        visible.A01 = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return visible;
    }
}
