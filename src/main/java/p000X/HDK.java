package p000X;

import android.content.Context;
import com.facebook.presence.note.loader.NotePromptsLoader;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class HDK implements Runnable {
    public static final String __redex_internal_original_name = "NotePromptsLoader$start$criticalPathTask$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ NotePromptsLoader A01;

    @NeverInline
    public HDK(Context context, NotePromptsLoader notePromptsLoader) {
        this.A01 = notePromptsLoader;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotePromptsLoader notePromptsLoader = this.A01;
        NotePromptsLoader.A01(notePromptsLoader.A01, notePromptsLoader);
        FYI fyi = (FYI) C273418w.A0D(notePromptsLoader.A04);
        C29977E3s c29977E3s = new C29977E3s(notePromptsLoader, 33);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C85253y2(C31537EoO.class, "NotePromptDeletionSubscription", "xfb_msgr_note_prompt_deletion_subscribe", 951829604, 3337968257L, 3337968257L));
        LAK lak = (LAK) C273418w.A0D(fyi.A02);
        C24750yX.A0F(c84793wtA0F);
        fyi.A00 = lak.A01(c84793wtA0F, null, new H8D(c29977E3s, 6), C273418w.A0E(fyi.A01));
    }
}
