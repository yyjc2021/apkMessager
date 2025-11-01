package com.facebook.presence.note.p096ui.creation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.settings.p095ui.NotesSettingsCreationController;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.BSc;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1CO;
import p000X.C23943BRu;
import p000X.C24750yX;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.ui.creation.NotesCreationFragment$getNoteSettingsAndUpdateComponent$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0223x16684b93 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ NotesCreationFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0223x16684b93(C27r c27r, NotesCreationFragment notesCreationFragment) {
        super(c27r);
        this.this$0 = notesCreationFragment;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        String str;
        C18960nH.A0H("NotesCreationFragment", "Failed getting note settings", th);
        NotesCreationFragment notesCreationFragment = this.this$0;
        NotesSettingsCreationController notesSettingsCreationController = notesCreationFragment.A0G;
        if (notesSettingsCreationController == null) {
            str = "notesSettingsCreationController";
        } else {
            Context context = notesCreationFragment.A00;
            if (context == null) {
                str = "context";
            } else {
                notesCreationFragment.A0a.getValue();
                FbUserSession fbUserSession = this.this$0.A05;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    C23943BRu c23943BRuA01 = notesSettingsCreationController.A01(context, C18N.A1X(C1CO.A0A(fbUserSession), 36320077410680829L));
                    NotesCreationFragment notesCreationFragment2 = this.this$0;
                    BSc bSc = notesCreationFragment2.A0C;
                    if (bSc != null) {
                        NotesCreationFragment.A06(BSc.A00(c23943BRuA01, bSc, null, 2046, false, false, false, false), notesCreationFragment2);
                        return;
                    }
                    str = "viewDataModel";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
