package p000X;

import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29106DnF extends C0RQ implements Function0 {
    public final /* synthetic */ String $instruction;
    public final /* synthetic */ String $personaId;
    public final /* synthetic */ boolean $showMaxEditsError;
    public final /* synthetic */ C0C this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29106DnF(C0C c0c, String str, String str2, boolean z) {
        super(0);
        this.this$0 = c0c;
        this.$instruction = str;
        this.$personaId = str2;
        this.$showMaxEditsError = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        AiBotCreationViewModel aiBotCreationViewModel = this.this$0.A0A;
        if (aiBotCreationViewModel != null) {
            aiBotCreationViewModel.A0N(this.$instruction);
        }
        AiBotCreationViewModel aiBotCreationViewModel2 = this.this$0.A0A;
        if (aiBotCreationViewModel2 != null) {
            AiBotCreationViewModel.A0E(aiBotCreationViewModel2, this.$instruction, this.$personaId, null, null, null, null, this.$showMaxEditsError);
        }
        return C0Es.A00;
    }
}
