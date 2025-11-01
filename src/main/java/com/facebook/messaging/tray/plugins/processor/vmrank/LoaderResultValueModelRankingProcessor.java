package com.facebook.messaging.tray.plugins.processor.vmrank;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotePromptsMetadata;
import com.facebook.presence.api.model.NotePrompt;
import p000X.AbstractC29061Hl;
import p000X.AbstractC877746t;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes2.dex */
public final class LoaderResultValueModelRankingProcessor {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final AbstractC877746t A05;
    public final Context A06;

    public LoaderResultValueModelRankingProcessor(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A06 = context;
        this.A00 = fbUserSession;
        this.A04 = C273318u.A00(16761);
        this.A02 = C273518x.A00(68327);
        this.A01 = C273518x.A00(68262);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68268);
        this.A05 = new AbstractC877746t() { // from class: X.2fk
            @Override // p000X.AbstractC877746t
            public /* bridge */ /* synthetic */ String A01(Object obj) {
                NotePrompt notePrompt;
                String string;
                C56462fd c56462fd = (C56462fd) obj;
                C24750yX.A0G(c56462fd, 0);
                TrayListItemNotePromptsMetadata trayListItemNotePromptsMetadata = (TrayListItemNotePromptsMetadata) c56462fd.A00().A00(TrayListItemNotePromptsMetadata.A01);
                if (trayListItemNotePromptsMetadata != null && (notePrompt = trayListItemNotePromptsMetadata.A00) != null && (string = Long.valueOf(notePrompt.A03).toString()) != null) {
                    return string;
                }
                String str = c56462fd.A00.A17;
                C24750yX.A0C(str);
                return str;
            }
        };
    }
}
