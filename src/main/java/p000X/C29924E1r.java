package p000X;

import com.facebook.presence.api.model.NotePromptResponse;
import kotlin.jvm.functions.Function1;

/* renamed from: X.E1r, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29924E1r extends C0RQ implements Function1 {
    public static final C29924E1r A00 = new C29924E1r();

    public C29924E1r() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        NotePromptResponse notePromptResponse = (NotePromptResponse) obj;
        C24750yX.A0G(notePromptResponse, 0);
        return Long.valueOf(notePromptResponse.A01);
    }
}
