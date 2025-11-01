package p000X;

import com.facebook.presence.note.settings.p095ui.NotesSettingsCreationController;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.presence.note.settings.ui.NotesSettingsCreationController", m489f = "NotesSettingsCreationController.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, m490l = {179, 190}, m491m = "getCustomAudienceNoteSettings", n = {"this", "context", "expirationHours", "enableFbNotesPopulation", "this", "context", "expirationHours", "enableFbNotesPopulation"}, s = {"L$0", "L$1", "I$0", "Z$0", "L$0", "L$1", "I$0", "Z$0"})
/* renamed from: X.Dkd */
/* loaded from: classes6.dex */
public final class C28987Dkd extends C0M7 {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NotesSettingsCreationController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28987Dkd(NotesSettingsCreationController notesSettingsCreationController, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = notesSettingsCreationController;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return NotesSettingsCreationController.A00(null, this.this$0, this, 0, false);
    }
}
