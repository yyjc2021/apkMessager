package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.presence.unifiedpresence.UnifiedPresenceViewLoggerItem;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.3Li */
/* loaded from: classes2.dex */
public abstract class AbstractC70513Li {
    public static final String A00(FbUserSession fbUserSession, C78453ki c78453ki) {
        int i;
        Long l;
        NoteTypeEnum noteTypeEnum;
        String str;
        Long lValueOf;
        Capabilities capabilities;
        Double dValueOf;
        String str2;
        C24750yX.A0I(fbUserSession, c78453ki);
        RankingLoggingItem rankingLoggingItem = c78453ki.A02;
        String str3 = rankingLoggingItem != null ? rankingLoggingItem.A03 : null;
        String str4 = ((C48U) c78453ki).A00.A03;
        C24750yX.A0C(str4);
        Integer numValueOf = Integer.valueOf(c78453ki.AxD().A02);
        Integer numValueOf2 = Integer.valueOf(c78453ki.AxD().A00);
        Note noteA03 = c78453ki.A03();
        boolean z = false;
        boolean zA1S = AnonymousClass001.A1S(noteA03);
        MontageBucketPreview montageBucketPreview = c78453ki.A06;
        boolean zA1S2 = AnonymousClass001.A1S(montageBucketPreview);
        if (zA1S) {
            i = 14;
            if (zA1S2) {
                i = 17;
            }
        } else {
            i = 9;
            if (zA1S2) {
                i = 2;
            }
        }
        Integer numValueOf3 = Integer.valueOf(i);
        boolean z2 = c78453ki.A09;
        String str5 = z2 ? "active_now" : c78453ki.A0A ? "recently_active" : "none";
        if (z2) {
            l = -1L;
        } else {
            UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem = c78453ki.A07;
            l = unifiedPresenceViewLoggerItem != null ? unifiedPresenceViewLoggerItem.A02 : null;
        }
        Long lValueOf2 = Long.valueOf(noteA03 != null ? noteA03.A05 : -1L);
        Long lValueOf3 = Long.valueOf(montageBucketPreview != null ? montageBucketPreview.A04.A03 : -1L);
        if (noteA03 != null) {
            noteTypeEnum = noteA03.A0C;
            str = noteA03.A0M;
            List list = noteA03.A0N;
            if (list != null) {
                z = !list.isEmpty();
            }
        } else {
            noteTypeEnum = null;
            str = null;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (noteA03 != null) {
            lValueOf = Long.valueOf(noteA03.A07);
            capabilities = noteA03.A0F;
        } else {
            lValueOf = null;
            capabilities = null;
        }
        if (rankingLoggingItem != null) {
            dValueOf = Double.valueOf(rankingLoggingItem.A00);
            str2 = rankingLoggingItem.A02;
        } else {
            dValueOf = null;
            str2 = null;
        }
        return A02(fbUserSession, noteTypeEnum, capabilities, boolValueOf, dValueOf, numValueOf, numValueOf2, numValueOf3, l, lValueOf2, lValueOf3, lValueOf, str3, str4, str5, str, str2);
    }

    public static final String A01(FbUserSession fbUserSession, C56512ft c56512ft) {
        int i;
        NoteTypeEnum noteTypeEnum;
        String str;
        Long lValueOf;
        Capabilities capabilities;
        C24750yX.A0I(fbUserSession, c56512ft);
        String str2 = ((C48U) c56512ft).A00.A03;
        C24750yX.A0C(str2);
        Integer numValueOf = Integer.valueOf(c56512ft.AxD().A02);
        Integer numValueOf2 = Integer.valueOf(c56512ft.AxD().A00);
        Note note = c56512ft.A02;
        boolean z = false;
        boolean zA1S = AnonymousClass001.A1S(note);
        MontageBucketPreview montageBucketPreview = c56512ft.A01;
        boolean zA1S2 = AnonymousClass001.A1S(montageBucketPreview);
        if (zA1S) {
            i = 14;
            if (zA1S2) {
                i = 17;
            }
        } else {
            i = 9;
            if (zA1S2) {
                i = 2;
            }
        }
        Integer numValueOf3 = Integer.valueOf(i);
        Long lValueOf2 = Long.valueOf(note != null ? note.A05 : -1L);
        Long lValueOf3 = Long.valueOf(montageBucketPreview != null ? montageBucketPreview.A04.A03 : -1L);
        if (note != null) {
            noteTypeEnum = note.A0C;
            str = note.A0M;
            List list = note.A0N;
            if (list != null) {
                z = !list.isEmpty();
            }
        } else {
            noteTypeEnum = null;
            str = null;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (note != null) {
            lValueOf = Long.valueOf(note.A07);
            capabilities = note.A0F;
        } else {
            lValueOf = null;
            capabilities = null;
        }
        return A02(fbUserSession, noteTypeEnum, capabilities, boolValueOf, null, numValueOf, numValueOf2, numValueOf3, -1L, lValueOf2, lValueOf3, lValueOf, "", str2, "none", str, null);
    }

    public static final String A02(FbUserSession fbUserSession, NoteTypeEnum noteTypeEnum, Capabilities capabilities, Boolean bool, Double d, Integer num, Integer num2, Integer num3, Long l, Long l2, Long l3, Long l4, String str, String str2, String str3, String str4, String str5) throws JSONException {
        String str6 = str;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        if (str == null) {
            str6 = "";
        }
        JSONObject jSONObjectPut = jSONObjectA15.put("r", str6).put("u", str2).put("rp", num).put("anrp", num2).put("ut", 24).put("tt", num3 != null ? num3.intValue() : -1).put("item_presence", str3).put(AbstractC76793hO.A00(178), l).put("note_id", l2).put("note_music_id", l4 != null ? l4.longValue() : -1L).put("story_id", l3);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (capabilities == null) {
            capabilities = Capabilities.A02;
        }
        Collection collectionA00 = AbstractC82943sz.A00(fbUserSession, noteTypeEnum, capabilities, str4, zBooleanValue);
        if (collectionA00 == null) {
            collectionA00 = C17700kr.A00;
        }
        return C24750yX.A03(jSONObjectPut.put("note_content_types", new JSONArray(collectionA00)).put("rs", d != null ? d.doubleValue() : 0.0d).put("rfv", str5 != null ? str5 : ""));
    }
}
