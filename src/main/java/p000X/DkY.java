package p000X;

import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel", m489f = "EbOneTimeCodeRestoreViewModel.kt", i = {0, 1, 1, 2, 2, 3}, m490l = {244, 247, 256, 261}, m491m = "listenToIsCodeGenerated", n = {"this", "this", "oldValue", "this", "newValue", "this"}, s = {"L$0", "L$0", "Z$0", "L$0", "I$0", "L$0"})
/* loaded from: classes6.dex */
public final class DkY extends C0M7 {
    public int I$0;
    public Object L$0;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ EbOneTimeCodeRestoreViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DkY(EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = ebOneTimeCodeRestoreViewModel;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A03(this);
    }
}
