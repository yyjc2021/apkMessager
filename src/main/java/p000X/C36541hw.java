package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotePromptsMetadata;
import com.facebook.messaging.tray.model.metadata.ranklogging.TrayListItemRankLoggingMetadata;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.1hw */
/* loaded from: classes2.dex */
public final class C36541hw {
    public static final StaticUnitConfig A0B = new StaticUnitConfig(C0RG.A0Y, "128950834329188", AbstractC35771gZ.A00("128950834329188"), true);
    public Context A00;
    public FbUserSession A01;
    public C36611i3 A02;
    public C36571hz A03;
    public C36551hx A04;
    public C36481hq A05;
    public final C273418w A08 = C273318u.A00(68418);
    public final C273418w A06 = C273518x.A00(67977);
    public final C273418w A09 = C273518x.A00(65608);
    public final C273418w A0A = C273518x.A00(83206);
    public final C273418w A07 = C273518x.A00(68262);

    public static final C78483kl A00(C36541hw c36541hw, C56462fd c56462fd) {
        HeterogeneousMap heterogeneousMapA00 = c56462fd.A00();
        TrayListItemNotePromptsMetadata trayListItemNotePromptsMetadata = (TrayListItemNotePromptsMetadata) heterogeneousMapA00.A00(TrayListItemNotePromptsMetadata.A01);
        NotePrompt notePrompt = trayListItemNotePromptsMetadata != null ? trayListItemNotePromptsMetadata.A00 : null;
        if (notePrompt != null) {
            C273418w.A0G(c36541hw.A08);
            FbUserSession fbUserSession = c36541hw.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            if (C35791gc.A03(fbUserSession)) {
                StaticUnitConfig staticUnitConfig = A0B;
                TrayListItemRankLoggingMetadata trayListItemRankLoggingMetadata = (TrayListItemRankLoggingMetadata) heterogeneousMapA00.A00(TrayListItemRankLoggingMetadata.A01);
                RankingLoggingItem rankingLoggingItem = trayListItemRankLoggingMetadata != null ? trayListItemRankLoggingMetadata.A00 : null;
                C24750yX.A0G(staticUnitConfig, 0);
                C78483kl c78483kl = new C78483kl(null, staticUnitConfig);
                c78483kl.A01 = notePrompt;
                c78483kl.A00 = rankingLoggingItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c78483kl;
            }
        }
        return null;
    }
}
