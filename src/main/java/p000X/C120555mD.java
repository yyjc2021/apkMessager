package p000X;

import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quickpromotion.bottomsheet.QPBottomSheet;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.quickpromotion.bottomsheet.QPBottomSheet", m489f = "QPBottomSheet.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, m490l = {EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1}, m491m = "showBottomSheetAsync", n = {"this", "fbUserSession", "activity", "context", "trigger", "onShowListener", "dismissListener", "callback", "currentObjectSet"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
/* renamed from: X.5mD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120555mD extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ QPBottomSheet this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C120555mD(QPBottomSheet qPBottomSheet, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = qPBottomSheet;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A02(null, null, null, null, null, null, null, this, null);
    }
}
