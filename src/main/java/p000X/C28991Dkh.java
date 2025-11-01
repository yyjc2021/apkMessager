package p000X;

import com.facebook.presence.note.p096ui.nux.controller.NotesNuxController;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.presence.note.ui.nux.controller.NotesNuxController", m489f = "NotesNuxController.kt", i = {0, 0, 0, 0, 0, 0, 1}, m490l = {75, 98}, m491m = "showNux", n = {"this", "fragment", "entryPoint", "onUnhandledNuxType", "context", "nuxStatusManager", "showedNux"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"})
/* renamed from: X.Dkh */
/* loaded from: classes6.dex */
public final class C28991Dkh extends C0M7 {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NotesNuxController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28991Dkh(NotesNuxController notesNuxController, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = notesNuxController;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A01(null, null, null, this, null);
    }
}
