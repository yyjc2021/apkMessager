package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.contacts.ranking.logging.ScoreLoggingItem;
import com.facebook.messaging.inbox.units.InboxLoggingExtra;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.inbox2.activenow.model.Entity;
import com.facebook.messaging.inbox2.activenow.model.GroupPresenceInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.presence.unifiedpresence.UnifiedPresenceViewLoggerItem;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.3ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78453ki extends C48U {
    public final int A00;
    public final FbUserSession A01;
    public final RankingLoggingItem A02;
    public final Entity A03;
    public final ThreadKey A04;
    public final EnumC50882Mq A05;
    public final MontageBucketPreview A06;
    public final UnifiedPresenceViewLoggerItem A07;
    public final InterfaceC78183kB A08;
    public final boolean A09;
    public final boolean A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C78453ki(FbUserSession fbUserSession, RankingLoggingItem rankingLoggingItem, StaticUnitConfig staticUnitConfig, Entity entity, ThreadKey threadKey, EnumC50882Mq enumC50882Mq, MontageBucketPreview montageBucketPreview, UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem, InterfaceC78183kB interfaceC78183kB, int i, boolean z, boolean z2) {
        super(null, staticUnitConfig);
        C24750yX.A0G(staticUnitConfig, 2);
        this.A01 = fbUserSession;
        this.A03 = entity;
        this.A08 = interfaceC78183kB;
        this.A06 = montageBucketPreview;
        this.A09 = z;
        this.A0A = z2;
        this.A02 = rankingLoggingItem;
        this.A07 = unifiedPresenceViewLoggerItem;
        this.A00 = i;
        this.A05 = enumC50882Mq;
        this.A04 = threadKey;
    }

    @Override // p000X.C48U, p000X.AbstractC877946x
    public long A00() {
        Entity entity = this.A03;
        GroupPresenceInfo groupPresenceInfo = entity.A01;
        if (groupPresenceInfo != null) {
            return groupPresenceInfo.A00.A0i.A04;
        }
        User user = entity.A02;
        if (user == null) {
            return 0L;
        }
        String str = user.A17;
        C24750yX.A0C(str);
        return Long.parseLong(str);
    }

    @Override // p000X.C48U, p000X.AbstractC877946x
    public String A01() {
        StringBuilder sb = new StringBuilder();
        String str = ((C48U) this).A00.A03;
        C24750yX.A0C(str);
        sb.append(str);
        sb.append(':');
        sb.append(A00());
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    @Override // p000X.C48U, p000X.AbstractC877946x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C29I c29i) {
        String str;
        MontageBucketPreview montageBucketPreview;
        Note note;
        ArrayList arrayListA00;
        C2L6 c2l6;
        super.A02(c29i);
        RankingLoggingItem rankingLoggingItem = this.A02;
        UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem = this.A07;
        c29i.A02 = new InboxLoggingExtra(rankingLoggingItem, unifiedPresenceViewLoggerItem != null ? unifiedPresenceViewLoggerItem : null);
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        boolean z = this.A09;
        builder.put("item_presence", z ? "active_now" : this.A0A ? "recently_active" : "none");
        Note note2 = null;
        if (unifiedPresenceViewLoggerItem != null) {
            Long l = unifiedPresenceViewLoggerItem.A02;
            if (l != null) {
                builder.put("last_active_time", String.valueOf(l));
            }
            note2 = unifiedPresenceViewLoggerItem.A00;
        }
        if (note2 != null && this.A06 != null) {
            str = "38";
        } else if (unifiedPresenceViewLoggerItem != null && unifiedPresenceViewLoggerItem.A00 != null) {
            str = "26";
        } else {
            if (this.A06 == null) {
                if (z) {
                    str = ConstantsKt.CAMERA_ID_FRONT;
                }
                if (unifiedPresenceViewLoggerItem != null && (note = unifiedPresenceViewLoggerItem.A00) != null) {
                    arrayListA00 = AbstractC82943sz.A00(this.A01, note.A0C, note.A0F, note.A0M, !note.A0N.isEmpty());
                    c2l6 = new C2L6(C38941mF.A00);
                    c2l6.A0o("note_id", note.A05);
                    if (arrayListA00 != null && !arrayListA00.isEmpty()) {
                        c2l6.A0i(C0FA.A0A(arrayListA00), "note_content_types");
                    }
                    builder.put("note", c2l6.toString());
                }
                montageBucketPreview = this.A06;
                if (montageBucketPreview != null) {
                    builder.put("mt", montageBucketPreview.A0B ? "unseen" : "seen");
                    builder.put("story_id", String.valueOf(montageBucketPreview.A04.A03));
                }
                if (rankingLoggingItem != null) {
                    String str2 = rankingLoggingItem.A03;
                    if (str2 != null && str2.length() != 0) {
                        builder.put("md", str2);
                    }
                    builder.put("final_ranking_score", String.valueOf(rankingLoggingItem.A00));
                    ImmutableList immutableList = rankingLoggingItem.A01;
                    if (immutableList != null) {
                        C4GG it = immutableList.iterator();
                        C24750yX.A0C(it);
                        while (it.hasNext()) {
                            ScoreLoggingItem scoreLoggingItem = (ScoreLoggingItem) it.next();
                            String str3 = scoreLoggingItem.A02;
                            builder.put(AbstractC10760Rg.A0Z(str3, "_score"), String.valueOf(scoreLoggingItem.A00));
                            builder.put(AbstractC10760Rg.A0Z(str3, "_index"), String.valueOf(scoreLoggingItem.A01));
                        }
                    }
                }
                c29i.A03 = builder.build();
            }
            str = "9";
        }
        builder.put("item_type", str);
        if (unifiedPresenceViewLoggerItem != null) {
            arrayListA00 = AbstractC82943sz.A00(this.A01, note.A0C, note.A0F, note.A0M, !note.A0N.isEmpty());
            c2l6 = new C2L6(C38941mF.A00);
            c2l6.A0o("note_id", note.A05);
            if (arrayListA00 != null) {
                c2l6.A0i(C0FA.A0A(arrayListA00), "note_content_types");
            }
            builder.put("note", c2l6.toString());
        }
        montageBucketPreview = this.A06;
        if (montageBucketPreview != null) {
        }
        if (rankingLoggingItem != null) {
        }
        c29i.A03 = builder.build();
    }

    @NeverInline
    public final Note A03() {
        UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem = this.A07;
        if (unifiedPresenceViewLoggerItem != null) {
            return unifiedPresenceViewLoggerItem.A00;
        }
        return null;
    }

    @NeverInline
    public final User A04() {
        Entity entity = this.A03;
        if (entity.A00 == EnumC82923sw.USER) {
            return entity.A02;
        }
        return null;
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A0Z;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "HORIZONTAL_TILE_ITEM";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        GroupPresenceInfo groupPresenceInfo;
        GroupPresenceInfo groupPresenceInfo2;
        boolean zA01;
        User user;
        User user2;
        C24750yX.A0G(interfaceC877646s, 0);
        if (!C24750yX.areEqual(interfaceC877646s.getClass(), C78453ki.class)) {
            return false;
        }
        C78453ki c78453ki = (C78453ki) interfaceC877646s;
        Entity entity = this.A03;
        Entity entity2 = c78453ki.A03;
        if (entity != null) {
            if (entity2 == null) {
                return false;
            }
            EnumC82923sw enumC82923sw = entity.A00;
            EnumC82923sw enumC82923sw2 = EnumC82923sw.USER;
            EnumC82923sw enumC82923sw3 = entity2.A00;
            if (enumC82923sw == enumC82923sw2) {
                if (enumC82923sw3 != enumC82923sw2 || (user = entity.A02) == null || (user2 = entity2.A02) == null) {
                    return false;
                }
                zA01 = user.A0n.equals(user2.A0n);
            } else {
                if (enumC82923sw3 != EnumC82923sw.GROUP || (groupPresenceInfo = entity.A01) == null || (groupPresenceInfo2 = entity2.A01) == null) {
                    return false;
                }
                ThreadSummary threadSummary = groupPresenceInfo.A00;
                ThreadKey threadKey = threadSummary.A0i;
                ThreadSummary threadSummary2 = groupPresenceInfo2.A00;
                if (!threadKey.equals(threadSummary2.A0i)) {
                    return false;
                }
                ImmutableList immutableList = groupPresenceInfo.A01;
                if (!C0DB.A01(immutableList)) {
                    C4GG it = immutableList.iterator();
                    while (it.hasNext()) {
                        User user3 = (User) it.next();
                        C4GG it2 = groupPresenceInfo2.A01.iterator();
                        while (it2.hasNext()) {
                            if (user3.A0n.equals(((User) it2.next()).A0n)) {
                                break;
                            }
                        }
                        return false;
                    }
                    C4GG it3 = threadSummary.A1B.iterator();
                    while (it3.hasNext()) {
                        ThreadParticipant threadParticipant = (ThreadParticipant) it3.next();
                        C4GG it4 = threadSummary2.A1B.iterator();
                        while (it4.hasNext()) {
                            if (C2NN.A00(threadParticipant).equals(C2NN.A00((ThreadParticipant) it4.next()))) {
                                break;
                            }
                        }
                        return false;
                    }
                }
                zA01 = C0DB.A01(groupPresenceInfo2.A01);
            }
            if (!zA01) {
                return false;
            }
        } else if (entity != entity2) {
            return false;
        }
        if (this.A09 != c78453ki.A09) {
            return false;
        }
        UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem = this.A07;
        UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem2 = c78453ki.A07;
        return (unifiedPresenceViewLoggerItem == unifiedPresenceViewLoggerItem2 || (unifiedPresenceViewLoggerItem != null && unifiedPresenceViewLoggerItem2 != null && Objects.equal(Boolean.valueOf(unifiedPresenceViewLoggerItem.A05), Boolean.valueOf(unifiedPresenceViewLoggerItem2.A05)) && Objects.equal(unifiedPresenceViewLoggerItem.A03, unifiedPresenceViewLoggerItem2.A03) && Objects.equal(unifiedPresenceViewLoggerItem.A00, unifiedPresenceViewLoggerItem2.A00))) && AbstractC82813sk.A00(this.A08, c78453ki.A08);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        GroupPresenceInfo groupPresenceInfo;
        ThreadSummary threadSummary;
        Object obj;
        StringBuilder sb = new StringBuilder();
        Entity entity = this.A03;
        EnumC82923sw enumC82923sw = entity.A00;
        EnumC82923sw enumC82923sw2 = EnumC82923sw.USER;
        if (enumC82923sw == enumC82923sw2) {
            User userA04 = A04();
            obj = userA04 != null ? userA04.A0n : null;
        } else if (enumC82923sw == EnumC82923sw.GROUP && (groupPresenceInfo = entity.A01) != null && (threadSummary = groupPresenceInfo.A00) != null) {
            obj = threadSummary.A0i;
        }
        String strValueOf = String.valueOf(obj);
        if (strValueOf != null) {
            sb.append(enumC82923sw == enumC82923sw2 ? ", user = " : ", group = ");
            sb.append(strValueOf);
        }
        sb.append("]");
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }
}
