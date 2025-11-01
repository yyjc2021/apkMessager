package p000X;

import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.contacts.ranking.logging.ScoreLoggingItem;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.EEs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30244EEs {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final EFJ A04;
    public final RankingLoggingItem A05;
    public final DataSourceIdentifier A06;
    public final C51b A07;
    public final InterfaceC36423HSd A08;
    public final EnumC32531FOh A09;
    public final EnumC32528FOe A0A;
    public final ImmutableList A0B;
    public final Integer A0C;
    public final Integer A0D;
    public final Long A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final List A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;

    public C30244EEs(EFJ efj, RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, EnumC32531FOh enumC32531FOh, EnumC32528FOe enumC32528FOe, ImmutableList immutableList, Integer num, Integer num2, Long l, String str, String str2, String str3, String str4, String str5, String str6, List list, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A0I = str;
        this.A0E = l;
        this.A07 = c51b;
        this.A08 = interfaceC36423HSd;
        this.A06 = dataSourceIdentifier;
        this.A04 = efj;
        this.A03 = i;
        this.A02 = i2;
        this.A0A = enumC32528FOe;
        this.A09 = enumC32531FOh;
        this.A01 = i3;
        this.A0J = str2;
        this.A05 = rankingLoggingItem;
        this.A0L = dataSourceIdentifier == null ? null : dataSourceIdentifier.BJC();
        this.A0N = z;
        if (immutableList == null) {
            immutableList = ImmutableList.m410of();
            C24750yX.A0C(immutableList);
        }
        this.A0B = immutableList;
        this.A0P = z2;
        this.A0Q = z3;
        this.A0O = z4;
        this.A00 = i4;
        this.A0F = str3;
        this.A0G = str4;
        this.A0K = str5;
        this.A0D = num;
        this.A0C = num2;
        this.A0H = str6;
        this.A0M = list;
    }

    public static void A00(C30604EVu c30604EVu, Iterator it) {
        C30244EEs c30244EEs = (C30244EEs) it.next();
        c30604EVu.A0S.put(AbstractC10760Rg.A0V(c30244EEs.A0I, c30244EEs.A02), c30244EEs);
    }

    public String toString() throws JSONException {
        String str;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("result_fbid", this.A0I);
            jSONObjectA15.put("community_group_id", this.A0E);
            jSONObjectA15.put("result_type", this.A07.loggingName);
            InterfaceC36423HSd interfaceC36423HSd = this.A08;
            if (interfaceC36423HSd != null) {
                jSONObjectA15.put("rank_section", interfaceC36423HSd.AxF());
            }
            DataSourceIdentifier dataSourceIdentifier = this.A06;
            if (dataSourceIdentifier != null) {
                jSONObjectA15.put(AbstractC93724aA.A00(142), ImmutableList.m411of((Object) dataSourceIdentifier.AxF()).toString());
            }
            if (!this.A0N && (str = this.A0L) != null) {
                jSONObjectA15.put("thread_type", str);
            }
            RankingLoggingItem rankingLoggingItem = this.A05;
            if (rankingLoggingItem != null) {
                jSONObjectA15.put(AbstractC36434HSp.A00(119), rankingLoggingItem.A03);
                jSONObjectA15.put("final_ranking_score", Float.valueOf(rankingLoggingItem.A00));
                jSONObjectA15.put("value_model_feature_values", rankingLoggingItem.A02);
                ImmutableList immutableList = rankingLoggingItem.A01;
                if (immutableList != null) {
                    C4GG c4ggA0e = C18N.A0e(immutableList);
                    while (c4ggA0e.hasNext()) {
                        ScoreLoggingItem scoreLoggingItem = (ScoreLoggingItem) c4ggA0e.next();
                        String str2 = scoreLoggingItem.A02;
                        jSONObjectA15.put(AbstractC10760Rg.A0Z(str2, "_score"), Float.valueOf(scoreLoggingItem.A00));
                        jSONObjectA15.put(AbstractC10760Rg.A0Z(str2, "_index"), scoreLoggingItem.A01);
                    }
                }
            }
            EFJ efj = this.A04;
            if (efj != null) {
                jSONObjectA15.put("is_online", efj.A01);
                Long l = efj.A00;
                if (l != null) {
                    jSONObjectA15.put("last_active_time", l);
                }
            }
            int i = this.A03;
            if (i != -1) {
                jSONObjectA15.put("result_index", i);
            }
            int i2 = this.A02;
            if (i2 != -1) {
                jSONObjectA15.put("rank_section_index", i2);
            }
            EnumC32528FOe enumC32528FOe = this.A0A;
            if (enumC32528FOe != null) {
                jSONObjectA15.put("experience_type", enumC32528FOe.loggingName);
            }
            EnumC32531FOh enumC32531FOh = this.A09;
            if (enumC32531FOh != null) {
                jSONObjectA15.put("cell_type", enumC32531FOh.loggingName);
            }
            int i3 = this.A01;
            if (i3 > 0) {
                jSONObjectA15.put("message_count", i3);
            }
            String str3 = this.A0J;
            if (str3 != null) {
                jSONObjectA15.put("message_id", str3);
            }
            jSONObjectA15.put("recipient_ids", new JSONArray((Collection) this.A0B));
            jSONObjectA15.put("is_disabled_or_blocked", this.A0P);
            jSONObjectA15.put(AbstractC93724aA.A00(1713), this.A0Q);
            jSONObjectA15.put("ai_prompt_type", this.A00);
            jSONObjectA15.put("isClickable", this.A0O);
            String str4 = this.A0F;
            if (str4 != null) {
                jSONObjectA15.put("ai_prompt_id", str4);
            }
            String str5 = this.A0G;
            if (str5 != null) {
                jSONObjectA15.put(C18M.A00(1052), str5);
            }
            String str6 = this.A0K;
            if (str6 != null) {
                jSONObjectA15.put("referred_session_id", str6);
            }
            Integer num = this.A0D;
            if (num != null) {
                jSONObjectA15.put("friendshipStatusButton", num.intValue());
            }
            Integer num2 = this.A0C;
            if (num2 != null) {
                jSONObjectA15.put("contextLineType", num2.intValue());
            }
            String str7 = this.A0H;
            if (str7 != null) {
                jSONObjectA15.put("contextLineTypes", str7);
            }
            List list = this.A0M;
            if (list != null) {
                jSONObjectA15.put("nonContactSubFilters", new JSONArray((Collection) list));
            }
            return C24750yX.A03(jSONObjectA15);
        } catch (JSONException unused) {
            return "{}";
        }
    }
}
