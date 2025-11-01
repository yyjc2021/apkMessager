package com.facebook.presence.note.p096ui.creation;

import android.content.Context;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC165627oS;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1BN;
import p000X.C22416AlG;
import p000X.C22689App;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29052DmE;
import p000X.C31740Erf;
import p000X.C32310FAm;
import p000X.C32311FAn;
import p000X.C62R;
import p000X.C81443qI;
import p000X.EB7;
import p000X.EnumC81683qh;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.presence.note.ui.creation.NotesCreationFragment$createNote$2", m489f = "NotesCreationFragment.kt", i = {0}, m490l = {1027}, m491m = "invokeSuspend", n = {"activity"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class NotesCreationFragment$createNote$2 extends C0NU implements Function2 {
    public final /* synthetic */ NotesAudienceControlType $audienceControlType;
    public final /* synthetic */ List $mentions;
    public final /* synthetic */ C31740Erf $noteMutatorModel;
    public final /* synthetic */ String $noteTextForMentionMessage;
    public final /* synthetic */ NoteTypeEnum $noteType;
    public final /* synthetic */ String $sessionId;
    public Object L$0;
    public int label;
    public final /* synthetic */ NotesCreationFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesCreationFragment$createNote$2(NoteTypeEnum noteTypeEnum, C31740Erf c31740Erf, NotesAudienceControlType notesAudienceControlType, NotesCreationFragment notesCreationFragment, String str, String str2, List list, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = notesCreationFragment;
        this.$noteMutatorModel = c31740Erf;
        this.$sessionId = str;
        this.$audienceControlType = notesAudienceControlType;
        this.$mentions = list;
        this.$noteTextForMentionMessage = str2;
        this.$noteType = noteTypeEnum;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        NotesCreationFragment notesCreationFragment = this.this$0;
        C31740Erf c31740Erf = this.$noteMutatorModel;
        String str = this.$sessionId;
        NotesAudienceControlType notesAudienceControlType = this.$audienceControlType;
        List list = this.$mentions;
        return new NotesCreationFragment$createNote$2(this.$noteType, c31740Erf, notesAudienceControlType, notesCreationFragment, str, this.$noteTextForMentionMessage, list, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((NotesCreationFragment$createNote$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Object activity;
        String str;
        Object objD1o = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(objD1o);
            NotesCreationFragment notesCreationFragment = this.this$0;
            activity = notesCreationFragment.getActivity();
            EB7 eb7 = (EB7) notesCreationFragment.A0c.getValue();
            C31740Erf c31740Erf = this.$noteMutatorModel;
            String str2 = this.$sessionId;
            NotesAudienceControlType notesAudienceControlType = this.$audienceControlType;
            EnumC81683qh enumC81683qh = this.this$0.A04;
            if (enumC81683qh == null) {
                str = "entrypoint";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            this.L$0 = activity;
            this.label = 1;
            objD1o = eb7.D1o(enumC81683qh, c31740Erf, notesAudienceControlType, str2, this);
            if (objD1o == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            activity = this.L$0;
            C0AX.A01(objD1o);
        }
        if (!(objD1o instanceof C32310FAm)) {
            if (!(objD1o instanceof C32311FAn)) {
                throw C18N.A16();
            }
            C62R c62r = (C62R) C273418w.A0D(this.this$0.A0S);
            if (this.this$0.A05 == null) {
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            C273418w.A0C(c62r.A04).markerEnd(913375233, (short) 3);
            C81443qI.A00(AbstractC22355AkG.A0a(this.this$0)).A08();
            C22416AlG.A0D(activity, objD1o, AbstractC43061un.A01(AbstractC43031uk.A00()), 8);
            return C0Es.A00;
        }
        NotesCreationFragment notesCreationFragment2 = this.this$0;
        NotesMentionsController notesMentionsController = notesCreationFragment2.A0B;
        if (notesMentionsController == null) {
            str = "mentionsController";
        } else {
            Context context = notesCreationFragment2.A00;
            if (context != null) {
                List list = this.$mentions;
                String str3 = this.$noteTextForMentionMessage;
                if (str3 == null) {
                    str3 = "";
                }
                NoteTypeEnum noteTypeEnum = this.$noteType;
                int iA0A = AbstractC165627oS.A0A(list, noteTypeEnum, 1);
                AbstractC42681u7.A02(null, null, new C29052DmE(notesMentionsController, noteTypeEnum, list, context, str3, (InterfaceC09350Kg) null, 4), AbstractC93754aD.A10(), iA0A);
                C62R c62r2 = (C62R) C273418w.A0D(this.this$0.A0S);
                c62r2.A01 = true;
                C273418w.A0C(c62r2.A04).markerPoint(913375233, "creation_task_completed");
                C1BN.A09();
                C62R.A00(c62r2);
                C22689App.A01(this.this$0, AbstractC43061un.A01(AbstractC43031uk.A00()), 18);
                return C0Es.A00;
            }
            str = "context";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
