package p000X;

import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel", m489f = "MagicModBackdropFragmentViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 2, 2, 2, 2}, m490l = {876, 901, 928, 933}, m491m = "loadSegmentsFromMaskBitmap", n = {"this", "segmentationMode", "loadingState", "imageBitmap", "canUndo", "canRedo", "skipMaskSelection", "this", "segmentationMode", "loadingState", "updatedSelectedBitmap", "canUndo", "canRedo", "skipMaskSelection"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2"})
/* renamed from: X.Dkg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28990Dkg extends C0M7 {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public boolean Z$1;
    public boolean Z$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MagicModBackdropFragmentViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28990Dkg(MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = magicModBackdropFragmentViewModel;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MagicModBackdropFragmentViewModel.A02(null, null, null, this.this$0, null, this, false, false, false);
    }
}
