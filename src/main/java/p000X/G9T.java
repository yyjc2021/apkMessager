package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.contacts.ranking.logging.ScoreLoggingItem;
import com.facebook.messaging.inbox.units.InboxLoggingExtra;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.presence.unifiedpresence.UnifiedPresenceViewLoggerItem;
import com.facebook.presence.api.model.Note;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes7.dex */
public final class G9T {
    public FbUserSession A00;
    public C273418w A01;

    public static final C2w4 A00(InboxTrackableItem inboxTrackableItem) {
        String strA1A = AbstractC165607oQ.A1A(inboxTrackableItem.A08, "item_presence");
        if (strA1A != null) {
            int iHashCode = strA1A.hashCode();
            if (iHashCode != 74462717) {
                if (iHashCode == 2044290589 && strA1A.equals("active_now")) {
                    return C2w4.ACTIVE_NOW;
                }
            } else if (strA1A.equals(C18M.A00(111))) {
                return C2w4.RECENTLY_ACTIVE;
            }
        }
        return C2w4.NONE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(InboxTrackableItem inboxTrackableItem) {
        FOR r0;
        C24750yX.A0G(inboxTrackableItem, 0);
        C273418w.A0G(this.A01);
        if (C18N.A1X(C1CO.A0B(this.A00, 0), 36319789643218592L)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "ls_inbox2_click");
            if (c62112rgA0A.isSampled()) {
                EQN eqn = new EQN();
                eqn.A06("id", C18O.A0c("128950834329188"));
                eqn.A06("rank", C18O.A0Z());
                AbstractC165607oQ.A1I(eqn, "type", 24);
                AbstractC165607oQ.A1I(eqn, Property.SYMBOL_Z_ORDER_SOURCE, 8);
                AbstractC165607oQ.A1I(eqn, "service_type", 0);
                EQM eqm = new EQM();
                eqm.A06("absolute_position", C18N.A0l(inboxTrackableItem.A03));
                eqm.A07("id", String.valueOf(inboxTrackableItem.A04));
                eqm.A06("relative_position", C18N.A0l(inboxTrackableItem.A02));
                String strA1A = AbstractC165607oQ.A1A(inboxTrackableItem.A08, "item_type");
                if (strA1A == null) {
                    r0 = FOR.A03;
                } else {
                    int iHashCode = strA1A.hashCode();
                    if (iHashCode != 1576) {
                        if (iHashCode != 1603) {
                            if (iHashCode == 1604 && strA1A.equals("26")) {
                                r0 = FOR.A05;
                            }
                        } else if (strA1A.equals("25")) {
                            r0 = FOR.A04;
                        }
                    } else if (strA1A.equals("19")) {
                        r0 = FOR.A02;
                    }
                }
                eqm.A01(r0, "type");
                eqm.A01(A00(inboxTrackableItem), "item_presence");
                EQO eqo = new EQO();
                eqo.A03("active_now", Boolean.valueOf(C18O.A1W(A00(inboxTrackableItem), C2w4.ACTIVE_NOW)));
                InboxLoggingExtra inboxLoggingExtra = inboxTrackableItem.A07;
                if (inboxLoggingExtra != null) {
                    UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem = inboxLoggingExtra.A01;
                    if (unifiedPresenceViewLoggerItem != null) {
                        Note note = unifiedPresenceViewLoggerItem.A00;
                        if (note != null) {
                            C30595ETw c30595ETw = new C30595ETw();
                            c30595ETw.A06("status_id", Long.valueOf(note.A05));
                            c30595ETw.A07(AbstractC50862Ofx.A00(290), note.A0E.A00());
                            c30595ETw.A07("status_string", note.A0M);
                            eqo.A02(c30595ETw, "custom_status");
                        }
                        Long l = unifiedPresenceViewLoggerItem.A03;
                        if (l != null) {
                            eqo.A06("last_active_time", l);
                        }
                    }
                    RankingLoggingItem rankingLoggingItem = inboxLoggingExtra.A00;
                    if (rankingLoggingItem != null) {
                        C30598ETz c30598ETz = new C30598ETz();
                        String str = rankingLoggingItem.A03;
                        if (str == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c30598ETz.A07(TraceFieldType.RequestID, str);
                        c30598ETz.A04("final_score", Double.valueOf(rankingLoggingItem.A00));
                        ImmutableList immutableList = rankingLoggingItem.A01;
                        if (!AbstractC165607oQ.A1a(immutableList)) {
                            ScoreLoggingItem scoreLoggingItem = (ScoreLoggingItem) immutableList.get(0);
                            c30598ETz.A04("raw_score", Double.valueOf(scoreLoggingItem.A00));
                            c30598ETz.A07("raw_score_index", String.valueOf(scoreLoggingItem.A01));
                        }
                        eqo.A02(c30598ETz, "rank_info");
                    }
                }
                c62112rgA0A.A7h(eqn, "unit");
                c62112rgA0A.A7h(eqm, "item");
                c62112rgA0A.A7h(eqo, "user");
                c62112rgA0A.Beo();
            }
        }
    }
}
