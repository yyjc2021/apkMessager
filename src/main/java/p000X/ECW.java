package p000X;

import android.R;
import android.location.Address;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadUpdate;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.messaging.service.model.FetchMessagesContextResult;
import com.facebook.messaging.service.model.FetchMoreMessagesResult;
import com.facebook.messaging.service.model.FetchMoreRecentMessagesResult;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.thread.MsysThreadTypeMetadata;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ECW implements Function {

    /* renamed from: $t */
    public final int f1599$t;
    public final Object A00;

    public ECW(Object obj, int i) {
        this.f1599$t = i;
        this.A00 = obj;
    }

    public static ECW A00(Object obj, int i) {
        return new ECW(obj, i);
    }

    public static ECW A01(Function1 function1, int i) {
        return new ECW(function1, i);
    }

    public static Object A02(int i, Object obj, Object obj2) {
        FN3 fn3;
        switch (i) {
            case 27:
                Go2 go2 = (Go2) ((ECW) obj).A00;
                C1BN.A0G(AbstractC272018e.A09(go2.A03, 65552));
                return ((C32906FeW) go2.A02.get()).A00(EnumC32537FOn.A0P, (User) obj2, false);
            case 28:
                return A03(obj2);
            case 29:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 45:
            case 46:
            case 47:
            case 51:
            case 52:
            case 53:
            case 54:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            default:
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return A09(obj2, obj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                TreeJNI treeJNI = (TreeJNI) obj2;
                return new MessageSearchMatchRangesModel(ECG.A01(treeJNI), ECG.A02(treeJNI));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                TreeJNI treeJNI2 = (TreeJNI) obj2;
                if (treeJNI2 != null) {
                    return new MessageSearchMatchRangesModel(ECG.A01(treeJNI2), ECG.A02(treeJNI2));
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return ((C58462jc) obj2).A18();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                User user = (User) obj2;
                C51b c51bA0t = ECF.A0t(user);
                ((C35359Gqg) ((ECW) obj).A00).A03.get();
                return C30246EEu.A03(null, ClientDataSourceIdentifier.A0j, c51bA0t, user);
            case 44:
                ECW ecw = (ECW) obj;
                C34181GBe c34181GBe = (C34181GBe) obj2;
                if (c34181GBe.A07 == EnumC32503FMv.A09) {
                    return ((GRd) ((C35361Gqi) ecw.A00).A03.get()).A03(c34181GBe);
                }
                return null;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return ((FetchThreadResult) ((OperationResult) obj2).A09()).A05;
            case 49:
                return ((ThreadUpdate) ((OperationResult) obj2).A09()).A02;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return AbstractC165617oR.A0j((ThreadKey) obj2);
            case 55:
                return A0A(obj2, obj);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                if (obj2 != null) {
                    return GSH.success(obj2);
                }
                C18960nH.A02(C32182F4h.class, "Failed to fetch call history");
                return GSH.error(FN3.A0X);
            case 57:
                Boolean bool = (Boolean) obj2;
                if (bool == null) {
                    fn3 = FN3.A0X;
                } else {
                    if (bool.booleanValue()) {
                        return GSH.success(null);
                    }
                    fn3 = FN3.A0T;
                }
                return GSH.error(fn3);
            case 58:
                OperationResult operationResult = (OperationResult) obj2;
                if (operationResult != null) {
                    return operationResult.A09();
                }
                return null;
            case 59:
                ThreadSummary threadSummary = (ThreadSummary) obj2;
                if (threadSummary != null) {
                    return threadSummary.A0i;
                }
                return null;
            case 60:
                return A05(obj2);
            case 61:
                return A04(obj2);
            case 62:
                OperationResult operationResult2 = (OperationResult) obj2;
                Preconditions.checkNotNull(operationResult2);
                FetchMoreRecentMessagesResult fetchMoreRecentMessagesResult = (FetchMoreRecentMessagesResult) operationResult2.A09();
                return OperationResult.A05(new FetchMoreMessagesResult(fetchMoreRecentMessagesResult.A01, fetchMoreRecentMessagesResult.A02, fetchMoreRecentMessagesResult.A00));
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                ECW ecw2 = (ECW) obj;
                FetchMessagesContextResult fetchMessagesContextResult = (FetchMessagesContextResult) obj2;
                if (fetchMessagesContextResult == null) {
                    throw AnonymousClass001.A0O();
                }
                FetchThreadResult fetchThreadResult = (FetchThreadResult) ecw2.A00;
                FetchThreadResult fetchThreadResult2 = FetchThreadResult.A0C;
                C113095Sc c113095Sc = new C113095Sc(fetchThreadResult);
                c113095Sc.A02 = fetchMessagesContextResult.A02;
                return OperationResult.A01(c113095Sc.A00());
            case 69:
                return ((Message) obj2).A1f;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0208  */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.EL0] */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.EL0] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [X.HSd] */
    /* JADX WARN: Type inference failed for: r13v4, types: [X.ELV] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.EL0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(Object obj) {
        C35000Gis c35000Gis;
        EFJ efj;
        ?? elv;
        C51b c51b;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        C51802Rf c51802Rf = (C51802Rf) obj;
        ClientDataSourceIdentifier clientDataSourceIdentifier = null;
        if (c51802Rf == null || (c35000Gis = (C35000Gis) c51802Rf.A05) == null) {
            return null;
        }
        ImmutableMap immutableMap = c35000Gis.A04;
        String strA1A = AbstractC165607oQ.A1A(immutableMap, "result_type");
        String strA1A2 = AbstractC165607oQ.A1A(immutableMap, "rank_section");
        String strA1A3 = AbstractC165607oQ.A1A(immutableMap, C18M.A00(175));
        String strA1A4 = AbstractC165607oQ.A1A(immutableMap, "is_online");
        String strA1A5 = AbstractC165607oQ.A1A(immutableMap, "last_active_time");
        if (strA1A4 != null) {
            boolean z = Boolean.parseBoolean(strA1A4);
            efj = strA1A5 != null ? new EFJ(C18O.A0c(strA1A5), z) : new EFJ(null, z);
        } else {
            efj = null;
        }
        if (!AbstractC29281Ij.A0A(strA1A2)) {
            ?? r3 = EL0.A00;
            int length = r3.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    C18960nH.A0E("RankSectionIdentifier", "Unknown client rank section type!");
                    elv = EL0.A11;
                    break;
                }
                elv = r3[i];
                if (C24750yX.areEqual(strA1A2, elv._loggingName)) {
                    break;
                }
                i++;
            }
        } else {
            elv = 0;
        }
        if (strA1A2 != null && elv == EL0.A11) {
            elv = new ELV(strA1A2);
        }
        String str6 = c35000Gis.A06;
        Long l = c35000Gis.A05;
        if (AbstractC29281Ij.A0A(strA1A)) {
            c51b = C51b.A0T;
        } else {
            c51b = null;
            if (strA1A != null) {
                switch (strA1A.hashCode()) {
                    case -2120072016:
                        if (!strA1A.equals("discover_communities_unjoined")) {
                            c51b = C51b.A0T;
                            break;
                        } else {
                            c51b = C51b.A0C;
                            break;
                        }
                    case -2018252047:
                        if (strA1A.equals("discover_communities")) {
                            c51b = C51b.A0B;
                            break;
                        }
                        break;
                    case -1817789524:
                        str = "user_contact";
                        if (strA1A.equals(str)) {
                            c51b = C51b.A07;
                            break;
                        }
                        break;
                    case -1779518618:
                        if (strA1A.equals("discover_channels")) {
                            c51b = C51b.A09;
                            break;
                        }
                        break;
                    case -1728425981:
                        if (strA1A.equals("meta_ai_snippet_prompt")) {
                            c51b = C51b.A0O;
                            break;
                        }
                        break;
                    case -1463653205:
                        if (strA1A.equals("unjoined_community_chat")) {
                            c51b = C51b.A0e;
                            break;
                        }
                        break;
                    case -1266283874:
                        str = "friend";
                        if (strA1A.equals(str)) {
                        }
                        break;
                    case -1140752695:
                        str2 = "coworkers";
                        if (!strA1A.equals(str2)) {
                            c51b = C51b.A08;
                            break;
                        }
                        break;
                    case -1080577170:
                        if (strA1A.equals("public_chat")) {
                            c51b = C51b.A0W;
                            break;
                        }
                        break;
                    case -1038831475:
                        if (strA1A.equals("user_generated_character_bot")) {
                            c51b = C51b.A0f;
                            break;
                        }
                        break;
                    case -1032028725:
                        if (strA1A.equals("broadcast_flow_chat")) {
                            c51b = C51b.A04;
                            break;
                        }
                        break;
                    case -710147335:
                        if (strA1A.equals("search_cta")) {
                            c51b = C51b.A0Y;
                            break;
                        }
                        break;
                    case -644805617:
                        if (strA1A.equals("joined_broadcast_channel")) {
                            c51b = C51b.A0G;
                            break;
                        }
                        break;
                    case -627494949:
                        if (strA1A.equals("discover_channels_unjoined")) {
                            c51b = C51b.A0A;
                            break;
                        }
                        break;
                    case -377659457:
                        if (strA1A.equals("unconnected_ai_bot")) {
                            c51b = C51b.A0b;
                            break;
                        }
                        break;
                    case -335790659:
                        if (strA1A.equals("matched_message_thread")) {
                            c51b = C51b.A0K;
                            break;
                        }
                        break;
                    case -313893142:
                        str2 = "coworker";
                        if (!strA1A.equals(str2)) {
                        }
                        break;
                    case -29382029:
                        if (strA1A.equals("joined_community")) {
                            c51b = C51b.A0H;
                            break;
                        }
                        break;
                    case 97735:
                        str3 = "bot";
                        if (!strA1A.equals(str3)) {
                            c51b = C51b.A0U;
                            break;
                        }
                        break;
                    case 3433103:
                        str3 = "page";
                        if (!strA1A.equals(str3)) {
                        }
                        break;
                    case 3496474:
                        if (strA1A.equals("reel")) {
                            c51b = C51b.A0X;
                            break;
                        }
                        break;
                    case 3599307:
                        if (!strA1A.equals("user")) {
                        }
                        break;
                    case 63719994:
                        str4 = "user_non_contact";
                        if (strA1A.equals(str4)) {
                            c51b = C51b.A0R;
                            break;
                        }
                        break;
                    case 98629247:
                        if (strA1A.equals("group")) {
                            c51b = C51b.A0F;
                            break;
                        }
                        break;
                    case 103772132:
                        if (strA1A.equals("media")) {
                            c51b = C51b.A0L;
                            break;
                        }
                        break;
                    case 178271487:
                        str5 = "user_soft_contact";
                        if (!strA1A.equals(str5)) {
                            c51b = C51b.A0Z;
                            break;
                        }
                        break;
                    case 252491392:
                        if (strA1A.equals("meta_ai_snippet")) {
                            c51b = C51b.A0N;
                            break;
                        }
                        break;
                    case 595233003:
                        if (strA1A.equals("notification")) {
                            c51b = C51b.A0S;
                            break;
                        }
                        break;
                    case 752332709:
                        if (strA1A.equals("discover_people")) {
                            c51b = C51b.A0D;
                            break;
                        }
                        break;
                    case 841131502:
                        if (strA1A.equals("community_chat")) {
                            c51b = C51b.A05;
                            break;
                        }
                        break;
                    case 951526432:
                        str = "contact";
                        if (strA1A.equals(str)) {
                        }
                        break;
                    case 972164176:
                        str4 = "non_friend";
                        if (strA1A.equals(str4)) {
                        }
                        break;
                    case 1300428043:
                        str5 = "soft_contact";
                        if (!strA1A.equals(str5)) {
                        }
                        break;
                    case 1531552597:
                        if (strA1A.equals(AbstractC93724aA.A00(93))) {
                            c51b = C51b.A0P;
                            break;
                        }
                        break;
                    case 1623939246:
                        str4 = "non_contact";
                        if (strA1A.equals(str4)) {
                        }
                        break;
                    case 1710029799:
                        if (strA1A.equals("suggested_channel")) {
                            c51b = C51b.A0a;
                            break;
                        }
                        break;
                    case 1775477542:
                        if (strA1A.equals("connected_ai_bot")) {
                            c51b = C51b.A06;
                            break;
                        }
                        break;
                    case 2015948031:
                        if (strA1A.equals("follower_contact")) {
                            c51b = C51b.A0E;
                            break;
                        }
                        break;
                    case 2112448268:
                        if (strA1A.equals("unjoined_community")) {
                            c51b = C51b.A0d;
                            break;
                        }
                        break;
                    case 2124750760:
                        if (strA1A.equals("unjoined_broadcast_channel")) {
                            c51b = C51b.A0c;
                            break;
                        }
                        break;
                }
            }
            C06D.A02(c51b);
        }
        if (!AbstractC29281Ij.A0A(strA1A3)) {
            ClientDataSourceIdentifier[] clientDataSourceIdentifierArr = ClientDataSourceIdentifier.A00;
            int length2 = clientDataSourceIdentifierArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length2) {
                    clientDataSourceIdentifier = clientDataSourceIdentifierArr[i2];
                    if (!C24750yX.areEqual(strA1A3, clientDataSourceIdentifier._loggingName)) {
                        i2++;
                    }
                } else {
                    C18960nH.A0E("DataSourceIdentifier", "Unknown data source type!");
                    clientDataSourceIdentifier = ClientDataSourceIdentifier.A10;
                }
            }
        }
        RankingLoggingItem rankingLoggingItem = new RankingLoggingItem(ImmutableList.m410of(), c35000Gis.A07, 0.0f);
        int i3 = c35000Gis.A00;
        int i4 = c35000Gis.A01;
        boolean z2 = c35000Gis.A09;
        ImmutableList immutableList = c35000Gis.A03;
        boolean z3 = c35000Gis.A0A;
        C18O.A1L(str6, 1, c51b);
        C24750yX.A0G(immutableList, 11);
        return new C30244EEs(efj, rankingLoggingItem, clientDataSourceIdentifier, c51b, elv, null, null, immutableList, null, null, l, str6, null, null, null, null, null, null, i3, i4, -1, 0, z2, z3, false, true);
    }

    public static Object A04(Object obj) {
        ImmutableList immutableListM410of;
        C58462jc c58462jcA0K;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null) {
            return null;
        }
        HT4 ht4 = (HT4) abstractC1519679d.A03;
        if (ht4 == null) {
            immutableListM410of = null;
        } else {
            HT4 ht4A0F = AbstractC165607oQ.A0F(ht4, C58462jc.class, 1583331334);
            immutableListM410of = (ht4A0F == null || (c58462jcA0K = C18N.A0K(ht4A0F, 1754948465, 634873822)) == null) ? ImmutableList.m410of() : GIH.A00(c58462jcA0K.A1J(1517090099));
        }
        return new GraphQLResult(null, abstractC1519679d.A01, null, immutableListM410of, null, null, null, null, null, null, abstractC1519679d.A00, -1L, -1L, true);
    }

    public static Object A05(Object obj) {
        ImmutableList immutableListM410of;
        C58462jc c58462jcA0K;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null) {
            return null;
        }
        HT4 ht4 = (HT4) abstractC1519679d.A03;
        if (ht4 == null) {
            immutableListM410of = null;
        } else {
            HT4 ht4A0F = AbstractC165607oQ.A0F(ht4, C58462jc.class, -188902646);
            immutableListM410of = (ht4A0F == null || (c58462jcA0K = C18N.A0K(ht4A0F, 1754948465, 198257603)) == null) ? ImmutableList.m410of() : GIH.A00(c58462jcA0K.A1J(1517090099));
        }
        return new GraphQLResult(null, abstractC1519679d.A01, null, immutableListM410of, null, null, null, null, null, null, abstractC1519679d.A00, -1L, -1L, true);
    }

    public static Object A06(Object obj) {
        Object obj2;
        String strA0m;
        String strA0m2;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null) {
            return Collections.emptyMap();
        }
        C31674Eqb c31674Eqb = (C31674Eqb) obj2;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (c31674Eqb == null) {
            return mapA0w;
        }
        if (c31674Eqb.A0w() != null) {
            mapA0w.put("can_other_user_be_invited_to_messenger_kids_in_thread", Boolean.toString(c31674Eqb.A0w().getBooleanValue(-1663931050)));
        }
        if (c31674Eqb.A0x() == null || c31674Eqb.A0x().A0w() == null || c31674Eqb.A0x().A0w().A0w() == null) {
            return mapA0w;
        }
        C24750yX.A0C(c31674Eqb.A0x().A0w().A0w().A0b(1522321908, C30962Eep.class));
        if (c31674Eqb.A0w() == null || c31674Eqb.A0w().A0w() == null) {
            return mapA0w;
        }
        C24750yX.A0C(c31674Eqb.A0w().A0w().A0b(-1193229484, C30965Ees.class));
        C4GG it = AbstractC22354AkF.A0q(c31674Eqb.A0x().A0w().A0w(), C30962Eep.class, 1522321908).iterator();
        int i = 0;
        C31673Eqa c31673Eqa = null;
        C31673Eqa c31673Eqa2 = null;
        while (true) {
            if (!it.hasNext()) {
                c31673Eqa = c31673Eqa2;
                break;
            }
            C31673Eqa c31673Eqa3 = (C31673Eqa) AbstractC93734aB.A0V(it).A0T(C31673Eqa.class, 1333687178);
            if (c31673Eqa3 != null && c31673Eqa3.getBooleanValue(-1106713348)) {
                i++;
                if (i > 1) {
                    break;
                }
                c31673Eqa2 = c31673Eqa3;
            }
        }
        if (AbstractC22354AkF.A0q(c31674Eqb.A0x().A0w().A0w(), C30962Eep.class, 1522321908).isEmpty()) {
            return mapA0w;
        }
        if (AbstractC22354AkF.A0q(c31674Eqb.A0w().A0w(), C30965Ees.class, -1193229484).size() != 1 || c31673Eqa == null) {
            return mapA0w;
        }
        C4GG it2 = AbstractC22354AkF.A0q(c31674Eqb.A0w().A0w(), C30965Ees.class, -1193229484).iterator();
        while (it2.hasNext()) {
            HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it2), C30964Eer.class, 385816993);
            if (ht4A0N == null) {
                return mapA0w;
            }
            mapA0w.put("other_user_only_kid_id", ht4A0N.A0m());
            mapA0w.put("other_user_only_kid_short_name", ht4A0N.A0t(1565793390));
        }
        Object obj3 = mapA0w.get("other_user_only_kid_id");
        if (obj3 != null && c31673Eqa.A0x() != null) {
            c31673Eqa.A0x().A0M(1363708294, C30969Eew.class, 2128256637);
            C24750yX.A0C(AbstractC165647oU.A0K(c31673Eqa.A0x(), C30969Eew.class, 1363708294, 2128256637).A0b(-783955663, C30968Eev.class));
            C4GG it3 = AbstractC22354AkF.A0q(AbstractC165647oU.A0K(c31673Eqa.A0x(), C30969Eew.class, 1363708294, 2128256637), C30968Eev.class, -783955663).iterator();
            while (it3.hasNext()) {
                HT4 ht4A0N2 = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it3), C30967Eeu.class, -1948126647);
                if (ht4A0N2 != null && (strA0m2 = ht4A0N2.A0m()) != null && strA0m2.equals(obj3)) {
                    return mapA0w;
                }
            }
        }
        Object obj4 = mapA0w.get("other_user_only_kid_id");
        if (obj4 != null && c31673Eqa.A0w() != null) {
            c31673Eqa.A0w().A0M(-1326749846, C30972Eez.class, -1435160773);
            C24750yX.A0C(AbstractC165647oU.A0K(c31673Eqa.A0w(), C30972Eez.class, -1326749846, -1435160773).A0b(-776761138, C30971Eey.class));
            C4GG it4 = AbstractC22354AkF.A0q(AbstractC165647oU.A0K(c31673Eqa.A0w(), C30972Eez.class, -1326749846, -1435160773), C30971Eey.class, -776761138).iterator();
            while (it4.hasNext()) {
                HT4 ht4A0N3 = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it4), C30970Eex.class, 2002595020);
                if (ht4A0N3 != null && (strA0m = ht4A0N3.A0m()) != null && strA0m.equals(obj4)) {
                    return mapA0w;
                }
            }
        }
        mapA0w.put("viewer_only_activated_kid_id", c31673Eqa.A0m());
        mapA0w.put("viewer_only_activated_kid_short_name", c31673Eqa.A0t(1565793390));
        String strValueOf = String.valueOf(mapA0w.size() == 4);
        mapA0w.put("can_viewer_only_activated_kid_account_connect_to_other_user_only_kid_account", strValueOf);
        mapA0w.put("allow_incrementing_count_per_context_id", strValueOf);
        return mapA0w;
    }

    public static Object A07(Object obj) {
        Object obj2;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
            HT4 ht4 = (HT4) obj2;
            if (ht4.A0O(C30880EdV.class, -1038947243) != null && AbstractC165607oQ.A0F(ht4, C30880EdV.class, -1038947243).A0L(1013199177, C30879EdU.class, -1424685432) != null) {
                C24750yX.A0C(C18N.A0J(AbstractC165607oQ.A0F(ht4, C30880EdV.class, -1038947243), C30879EdU.class, 1013199177, -1424685432).A0c(548784569, C30878EdT.class, -569253981));
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0h = AbstractC93754aD.A0h(C18N.A0J(AbstractC165607oQ.A0F(ht4, C30880EdV.class, -1038947243), C30879EdU.class, 1013199177, -1424685432), C30878EdT.class, 548784569, -569253981);
                while (c4ggA0h.hasNext()) {
                    TreeJNI treeJNI = (TreeJNI) c4ggA0h.next();
                    C32736FaT c32736FaT = new C32736FaT();
                    c32736FaT.A01 = treeJNI.getDoubleValue(109264530);
                    c32736FaT.A03 = treeJNI.getIntValue(747804969);
                    c32736FaT.A00 = treeJNI.getDoubleValue(831183356);
                    c32736FaT.A02 = treeJNI.getIntValue(-975922443);
                    c32736FaT.A04 = treeJNI.getIntValue(55126294);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) c32736FaT);
                }
                return builderA0x.build();
            }
        }
        return ImmutableList.m410of();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A08(Object obj) {
        boolean z;
        HT4 ht4 = (HT4) ((AbstractC1519679d) obj).A03;
        if (ht4 == null || ht4.A0T(C31053EgI.class, 2052581942) == null || AbstractC22353AkE.A0N(ht4, C31053EgI.class, 2052581942).A0X(C31052EgH.class, "XFBMessagingGenerativeAIBot", -1946350386, -1079200867) == null) {
            z = false;
        } else {
            z = true;
            if (((HT4) AbstractC22353AkE.A0N(ht4, C31053EgI.class, 2052581942).A0X(C31052EgH.class, "XFBMessagingGenerativeAIBot", -1946350386, -1079200867)).A0m() == null) {
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:439:0x01fd A[PHI: r9
      0x01fd: PHI (r9v12 X.G60) = (r9v10 X.G60), (r9v13 X.G60) binds: [B:444:0x022b, B:438:0x01fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x034a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:633:0x023a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:649:0x004a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:659:0x004a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A09(Object obj, Object obj2) throws NumberFormatException {
        C58462jc c58462jcA0K;
        String strA0t;
        String strA0t2;
        String strA0t3;
        String strA0t4;
        String str;
        String strA0t5;
        String strA0t6;
        String strA0t7;
        G48 g48;
        HT4 ht4A0J;
        C58462jc c58462jcA0K2;
        HT4 ht4A0J2;
        C58462jc c58462jcA0K3;
        String strA0l;
        Object messageSearchMessageModel;
        C58462jc c58462jcA0K4;
        int intValue;
        G60 g60;
        C51b c51bA01;
        String str2;
        HT4 ht4A0J3;
        Uri uriA04;
        C2MQ c2mqA0U;
        String strA0n;
        String strA0m;
        ThreadKey threadKeyA07;
        Uri uriA042;
        boolean z;
        String strA0n2;
        HT4 ht4 = (HT4) obj;
        Preconditions.checkNotNull(ht4);
        GB3 gb3 = (GB3) ((ECW) obj2).A00;
        HT4 ht4A0J4 = C18N.A0J(ht4, C58462jc.class, 269348155, -61678789);
        if (ht4A0J4 == null || (c58462jcA0K = C18N.A0K(ht4A0J4, 1252597855, -1725173366)) == null) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableListA1K = c58462jcA0K.A1K(96356950, 426380630);
        GS4 gs4 = (GS4) C1C7.A02(gb3.A00, gb3.A01, 99278);
        C4GG it = immutableListA1K.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            C31687Eqo c31687Eqo = (C31687Eqo) ht4A0V.A0T(C31687Eqo.class, -216695744);
            Uri uriA043 = null;
            if (c31687Eqo != null) {
                String typeName = c31687Eqo.getTypeName();
                if (typeName != null) {
                    HT4 ht4A0J5 = C18N.A0J(ht4A0V, C58462jc.class, -1221270899, -1173476631);
                    if (ht4A0J5 != null) {
                        strA0t5 = ht4A0J5.A0t(1491282739);
                        strA0t6 = ht4A0J5.A0t(-214699517);
                        strA0t7 = ht4A0J5.A0t(1977845086);
                    } else {
                        strA0t5 = null;
                        strA0t6 = null;
                        strA0t7 = null;
                    }
                    switch (typeName.hashCode()) {
                        case -1376195993:
                            if (!typeName.equals("XFBMessengerGlobalGroupDiscoverablePublicChatV2Thread")) {
                                break;
                            } else {
                                strA0m = c31687Eqo.A0m();
                                Uri uriA044 = null;
                                if (strA0m == null || strA0m.isEmpty()) {
                                    break;
                                } else {
                                    long j = Long.parseLong(strA0m);
                                    C2TI c2ti = C2TI.A0W;
                                    Enum enumA0h = c31687Eqo.A0h(c2ti, 680327224);
                                    C2TI c2ti2 = C2TI.A0D;
                                    if (enumA0h == c2ti2 || enumA0h == C2TI.A0E) {
                                        threadKeyA07 = ThreadKey.A07(j);
                                    } else {
                                        Enum enumA0h2 = c31687Eqo.A0h(c2ti, 680327224);
                                        threadKeyA07 = (enumA0h2 == C2TI.A0F || enumA0h2 == C2TI.A0H || enumA0h2 == C2TI.A0G || enumA0h2 == C2TI.A0I) ? ThreadKey.A08(j) : ThreadKey.A0A(j);
                                    }
                                    HT4 ht4A0J6 = C18N.A0J(c31687Eqo, C58462jc.class, 223606866, -1175031597);
                                    if (ht4A0J6 == null || (strA0n2 = ht4A0J6.A0n()) == null) {
                                        uriA042 = null;
                                    } else {
                                        try {
                                            uriA042 = C0C4.A04(strA0n2);
                                        } catch (SecurityException | UnsupportedOperationException unused) {
                                            uriA042 = null;
                                        }
                                    }
                                    String strA0t8 = c31687Eqo.A0t(831481052);
                                    if (strA0t8 != null) {
                                        try {
                                            uriA044 = C0C4.A04(strA0t8);
                                        } catch (SecurityException | UnsupportedOperationException unused2) {
                                            uriA044 = null;
                                        }
                                    }
                                    ImmutableList.Builder builderA03 = GS4.A03(c31687Eqo);
                                    c2mqA0U = new C2MQ();
                                    c2mqA0U.A0i = threadKeyA07;
                                    c2mqA0U.A1s = c31687Eqo.A0t(1930845088);
                                    c2mqA0U.A29 = c31687Eqo.getBooleanValue(-186618228);
                                    c2mqA0U.A0U = (EnumC52332Tp) c31687Eqo.A0h(EnumC52332Tp.A0E, -369360379);
                                    c2mqA0U.A0c = EnumC28011By.A0M;
                                    c2mqA0U.A0S = uriA042;
                                    c2mqA0U.A0D(builderA03.build());
                                    c2mqA0U.A1k = c31687Eqo.A0t(999087547);
                                    Enum enumA0h3 = c31687Eqo.A0h(c2ti, 680327224);
                                    if (enumA0h3 == c2ti2 || enumA0h3 == C2TI.A0F) {
                                        z = true;
                                        c2mqA0U.A2W = z;
                                        c2mqA0U.A0R = uriA044;
                                        g48 = new G48(ECF.A0q(c2mqA0U), strA0t5, strA0t6, strA0t7);
                                        builder.add((Object) g48);
                                        break;
                                    } else {
                                        z = false;
                                        if (enumA0h3 == C2TI.A0H) {
                                        }
                                        c2mqA0U.A2W = z;
                                        c2mqA0U.A0R = uriA044;
                                        g48 = new G48(ECF.A0q(c2mqA0U), strA0t5, strA0t6, strA0t7);
                                        builder.add((Object) g48);
                                    }
                                }
                            }
                            break;
                        case -1072845520:
                            str2 = "Application";
                            if (!typeName.equals(str2) && c31687Eqo.A0L(-1058180099, C58462jc.class, 470032341) == null) {
                                PlatformSearchUserData platformSearchUserDataA00 = GEW.A00(c31687Eqo);
                                c31687Eqo.getTypeName();
                                g48 = new G48(platformSearchUserDataA00, strA0t5, strA0t6, strA0t7);
                                builder.add((Object) g48);
                                break;
                            } else {
                                break;
                            }
                        case -740570927:
                            if (!typeName.equals(AbstractC93724aA.A00(60))) {
                                break;
                            } else {
                                ht4A0J3 = C18N.A0J(c31687Eqo, C58462jc.class, -1184643414, -1950293233);
                                if (ht4A0J3 != null || !c31687Eqo.getBooleanValue(-914085697)) {
                                    break;
                                } else {
                                    ImmutableList.Builder builderA032 = GS4.A03(c31687Eqo);
                                    String strA0t9 = ht4A0J3.A0t(1930607596);
                                    if (strA0t9 == null) {
                                        break;
                                    } else {
                                        ThreadKey threadKeyA0M = ECH.A0M(strA0t9);
                                        C2TI c2ti3 = C2TI.A0W;
                                        Enum enumA0h4 = c31687Eqo.A0h(c2ti3, 1931046991);
                                        C2TI c2ti4 = C2TI.A08;
                                        if (enumA0h4 == c2ti4 || enumA0h4 == C2TI.A09 || enumA0h4 == C2TI.A0A || enumA0h4 == C2TI.A0B || enumA0h4 == C2TI.A04 || enumA0h4 == C2TI.A05) {
                                            threadKeyA0M = ThreadKey.A05(Long.parseLong(strA0t9));
                                        } else if (enumA0h4 == C2TI.A0F || enumA0h4 == C2TI.A0G || enumA0h4 == C2TI.A0H || enumA0h4 == C2TI.A0I) {
                                            threadKeyA0M = ThreadKey.A08(Long.parseLong(strA0t9));
                                        } else if (enumA0h4 == C2TI.A0D || enumA0h4 == C2TI.A0E) {
                                            threadKeyA0M = ThreadKey.A07(Long.parseLong(strA0t9));
                                        }
                                        HT4 ht4A0J7 = C18N.A0J(c31687Eqo, C58462jc.class, 223606866, -1175031597);
                                        if (ht4A0J7 == null || (strA0n = ht4A0J7.A0n()) == null) {
                                            uriA04 = null;
                                        } else {
                                            try {
                                                uriA04 = C0C4.A04(strA0n);
                                            } catch (SecurityException | UnsupportedOperationException unused3) {
                                                uriA04 = null;
                                            }
                                        }
                                        String strA0t10 = c31687Eqo.A0t(826309251);
                                        if (strA0t10 != null) {
                                            try {
                                                uriA043 = C0C4.A04(strA0t10);
                                            } catch (SecurityException | UnsupportedOperationException unused4) {
                                            }
                                        }
                                        String strA0t11 = c31687Eqo.A0t(-1679569615);
                                        ThreadKey threadKeyA05 = strA0t11 != null ? ThreadKey.A05(Long.parseLong(strA0t11)) : null;
                                        if (!c31687Eqo.getBooleanValue(-245399544)) {
                                            boolean z2 = c31687Eqo.getBooleanValue(491123569);
                                            c2mqA0U = ECG.A0U(threadKeyA0M);
                                            c2mqA0U.A1s = c31687Eqo.A0t(1930845088);
                                            c2mqA0U.A0U = (EnumC52332Tp) c31687Eqo.A0h(EnumC52332Tp.A0E, -369360379);
                                            c2mqA0U.A0c = EnumC28011By.A0M;
                                            c2mqA0U.A0S = uriA04;
                                            c2mqA0U.A0Q = uriA043;
                                            c2mqA0U.A0D(builderA032.build());
                                            c2mqA0U.A2W = C18O.A1W(enumA0h4, c2ti4);
                                            c2mqA0U.A0g = threadKeyA05;
                                            String strA0t12 = c31687Eqo.A0t(999087547);
                                            c2mqA0U.A1j = strA0t12;
                                            c2mqA0U.A04 = ECF.A07(c31687Eqo, 1101160621);
                                            Integer numA00 = AbstractC52322To.A00((C2TI) c31687Eqo.A0h(c2ti3, 1931046991));
                                            C35821gg c35821ggA01 = C35811gf.A01(ECF.A12());
                                            c35821ggA01.A02(MsysThreadTypeMetadata.A01, numA00 != null ? new MsysThreadTypeMetadata(numA00.intValue()) : null);
                                            c2mqA0U.A0B(c35821ggA01.A00());
                                            c2mqA0U.A2L = z2;
                                            if (enumA0h4 == C2TI.A0F || enumA0h4 == C2TI.A0H || enumA0h4 == C2TI.A0D || enumA0h4 == C2TI.A04) {
                                                c2mqA0U.A1k = strA0t12;
                                                c2mqA0U.A2W = true;
                                                c2mqA0U.A1T = Integer.valueOf(c31687Eqo.A0h(FMT.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 159157584) == FMT.TAKEN_DOWN ? C2TG.A05.takedownState : 0);
                                            } else {
                                                c2mqA0U.A29 = c31687Eqo.getBooleanValue(-186618228);
                                                c2mqA0U.A2W = enumA0h4 == c2ti4;
                                                c2mqA0U.A0g = threadKeyA05;
                                                c2mqA0U.A1j = strA0t12;
                                            }
                                            String strA0t13 = c31687Eqo.A0t(-87019778);
                                            if (strA0t13 != null) {
                                                c2mqA0U.A06 = Long.parseLong(strA0t13);
                                            }
                                            if (threadKeyA0M.A1E()) {
                                                c2mqA0U.A1Y = AbstractC165607oQ.A12(threadKeyA0M);
                                            }
                                            g48 = new G48(ECF.A0q(c2mqA0U), strA0t5, strA0t6, strA0t7);
                                            builder.add((Object) g48);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case -17464603:
                            if (!typeName.equals("MessengerGlobalFBGroupChat")) {
                                break;
                            } else {
                                ht4A0J3 = C18N.A0J(c31687Eqo, C58462jc.class, -1184643414, -1950293233);
                                if (ht4A0J3 != null) {
                                    break;
                                }
                            }
                        case 2479791:
                            str2 = "Page";
                            if (!typeName.equals(str2)) {
                                break;
                            }
                        case 2645995:
                            if (!typeName.equals("User")) {
                                break;
                            } else {
                                g48 = new G48(gs4.A05(c31687Eqo), strA0t5, strA0t6, strA0t7);
                                builder.add((Object) g48);
                                break;
                            }
                        case 129863610:
                            if (!typeName.equals("XFBMessengerGlobalGroupDiscoverablePublicBroadcastChatThread")) {
                                break;
                            } else {
                                strA0m = c31687Eqo.A0m();
                                Uri uriA0442 = null;
                                if (strA0m == null) {
                                    break;
                                }
                            }
                        case 253986156:
                            if (!typeName.equals("MessageSearchResult")) {
                                break;
                            } else {
                                HT4 ht4A0J8 = C18N.A0J(c31687Eqo, C58462jc.class, 1026442562, -1368661765);
                                if (ht4A0J8 == null || (c58462jcA0K4 = C18N.A0K(ht4A0J8, -874443254, -1082076157)) == null || (intValue = ht4A0J8.getIntValue(1934276778)) <= 1) {
                                    ht4A0J = C18N.A0J(c31687Eqo, C58462jc.class, 1026442562, -1368661765);
                                    String strA0t14 = null;
                                    if (ht4A0J == null || (c58462jcA0K2 = C18N.A0K(ht4A0J, -874443254, -1082076157)) == null || ht4A0J.getIntValue(1934276778) != 1 || (ht4A0J2 = C18N.A0J(c31687Eqo, C58462jc.class, 1923075052, 1349817609)) == null || (c58462jcA0K3 = C18N.A0K(ht4A0J2, 954925063, -6253768)) == null) {
                                        break;
                                    } else {
                                        C58462jc c58462jcA0K5 = C18N.A0K(ht4A0J2, -494781692, -813499886);
                                        ThreadSummary threadSummaryA01 = GS4.A01(c58462jcA0K2, gs4);
                                        C51b c51bA02 = GS4.A02(c58462jcA0K2, threadSummaryA01);
                                        if (threadSummaryA01 == null || c51bA02 == null) {
                                            break;
                                        } else {
                                            C31686Eqn c31686EqnA17 = c58462jcA0K3.A17();
                                            Boolean bool = Boolean.FALSE;
                                            String strA0y = ECG.A0y(c58462jcA0K3);
                                            C2N6.A07(strA0y, "message");
                                            String strA0z = ECG.A0z(c58462jcA0K3);
                                            C2N6.A07(strA0z, "messageId");
                                            ImmutableList immutableListCopyOf = c58462jcA0K5 == null ? null : ImmutableList.copyOf((Collection) AbstractC29301Ir.A04(A00(gs4, 41), c58462jcA0K5.A1K(1443265168, 1861910286)));
                                            String strA0m2 = c31686EqnA17 != null ? c31686EqnA17.A0m() : null;
                                            String strA0t15 = c31687Eqo.A0t(-1562235024);
                                            C2N6.A07(strA0t15, "threadKey");
                                            long timeValue = c58462jcA0K3.getTimeValue(55126294);
                                            if (c31686EqnA17 != null) {
                                                strA0l = c31686EqnA17.A0l();
                                                C31370ElV c31370ElVA0w = c31686EqnA17.A0w();
                                                if (c31370ElVA0w != null) {
                                                    strA0t14 = c31370ElVA0w.A0t(1565793390);
                                                    if (c31370ElVA0w.getBooleanValue(-2024077166) || c31370ElVA0w.getBooleanValue(-351255718)) {
                                                        GLG glg = (GLG) gs4.A02.get();
                                                        if (GLG.A00(glg, false)) {
                                                            boolean z3 = C18N.A1V(C1DO.A0A, AbstractC93744aC.A0L(glg.A00), 36319179758779482L);
                                                            messageSearchMessageModel = new MessageSearchMessageModel(threadSummaryA01, c51bA02, immutableListCopyOf, bool, null, null, null, strA0y, strA0z, null, null, strA0m2, strA0l, strA0t14, strA0t15, timeValue, z3);
                                                            g48 = new G48(messageSearchMessageModel, strA0t5, strA0t6, strA0t7);
                                                            builder.add((Object) g48);
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                strA0l = null;
                                            }
                                            messageSearchMessageModel = new MessageSearchMessageModel(threadSummaryA01, c51bA02, immutableListCopyOf, bool, null, null, null, strA0y, strA0z, null, null, strA0m2, strA0l, strA0t14, strA0t15, timeValue, z3);
                                            g48 = new G48(messageSearchMessageModel, strA0t5, strA0t6, strA0t7);
                                            builder.add((Object) g48);
                                        }
                                    }
                                } else {
                                    TreeJNI treeJNIA0L = c58462jcA0K4.A0L(241987690, C58462jc.class, 1710897872);
                                    ThreadSummary threadSummaryA012 = GS4.A01(c58462jcA0K4, gs4);
                                    if (treeJNIA0L == null) {
                                        c51bA01 = GS4.A02(c58462jcA0K4, threadSummaryA012);
                                        if (threadSummaryA012 != null && c51bA01 != null) {
                                            g60 = new G60();
                                            g60.A00 = intValue;
                                            if (ECF.A0u(gs4.A03).A0F(gs4.A00)) {
                                                c51bA01 = C51b.A0K;
                                            }
                                            g60.A03 = c51bA01;
                                            C2N6.A07(c51bA01, "resultType");
                                            g60.A02 = threadSummaryA012;
                                            g60.A05 = null;
                                            messageSearchMessageModel = new MessageSearchThreadModel(g60);
                                            g48 = new G48(messageSearchMessageModel, strA0t5, strA0t6, strA0t7);
                                            builder.add((Object) g48);
                                        }
                                        ht4A0J = C18N.A0J(c31687Eqo, C58462jc.class, 1026442562, -1368661765);
                                        String strA0t142 = null;
                                        if (ht4A0J == null) {
                                        }
                                    } else {
                                        if (threadSummaryA012 != null) {
                                            g60 = new G60();
                                            g60.A00 = intValue;
                                            if (!ECF.A0u(gs4.A03).A0F(gs4.A00)) {
                                                c51bA01 = C1070551c.A01(threadSummaryA012);
                                            }
                                            g60.A03 = c51bA01;
                                            C2N6.A07(c51bA01, "resultType");
                                            g60.A02 = threadSummaryA012;
                                            g60.A05 = null;
                                            messageSearchMessageModel = new MessageSearchThreadModel(g60);
                                            g48 = new G48(messageSearchMessageModel, strA0t5, strA0t6, strA0t7);
                                            builder.add((Object) g48);
                                        }
                                        ht4A0J = C18N.A0J(c31687Eqo, C58462jc.class, 1026442562, -1368661765);
                                        String strA0t1422 = null;
                                        if (ht4A0J == null) {
                                        }
                                    }
                                }
                            }
                            break;
                        case 939555083:
                            if (!typeName.equals("XFBMessengerGlobalGroupDiscoverablePublicChatThread")) {
                                break;
                            } else {
                                strA0m = c31687Eqo.A0m();
                                Uri uriA04422 = null;
                                if (strA0m == null) {
                                }
                            }
                            break;
                        case 1768396113:
                            if (typeName.equals("SearchClickToAction") && c31687Eqo.A0k() != null) {
                                String strA0t16 = c31687Eqo.A0t(3575610);
                                C24750yX.A0G(strA0t16, 0);
                                C32577FQb c32577FQb = new C32577FQb();
                                if (!strA0t16.equals(A0F(C0RG.A00)) && !strA0t16.equals(A0F(C0RG.A01)) && !strA0t16.equals(A0F(C0RG.A0C)) && !strA0t16.equals(A0F(C0RG.A0N)) && !strA0t16.equals(A0F(C0RG.A0Y)) && !strA0t16.equals(A0F(C0RG.A0j)) && !strA0t16.equals(A0F(C0RG.A0u))) {
                                    A0F(C0RG.A15);
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                g48 = new G48(c32577FQb, strA0t5, strA0t6, strA0t7);
                                builder.add((Object) g48);
                                break;
                            } else {
                                break;
                            }
                            break;
                    }
                } else {
                    str = "node.getTypeName() returned null";
                }
            } else {
                str = "edge.getNode() returned null";
            }
            C18960nH.A0E("SearchFetcherHelper", str);
        }
        HT4 ht4A0J9 = C18N.A0J(ht4A0J4, C58462jc.class, 69151746, 1736141370);
        if (ht4A0J9 != null && (strA0t = ht4A0J9.A0t(1583504483)) != null && (strA0t2 = ht4A0J9.A0t(1253013930)) != null && (strA0t3 = ht4A0J9.A0t(-1773366604)) != null && (strA0t4 = ht4A0J9.A0t(1583739286)) != null) {
            G48 g482 = new G48(null, null, null, null);
            g482.A00 = ImmutableList.m414of((Object) strA0t3, (Object) strA0t2, (Object) strA0t4, (Object) strA0t);
            builder.add((Object) g482);
        }
        return builder.build();
    }

    public static Object A0A(Object obj, Object obj2) {
        Object objA0g;
        NicknamesMap nicknamesMap;
        C34639Gcp c34639Gcp = (C34639Gcp) ((ECW) obj2).A00;
        List list = (List) obj;
        HashMap map = (HashMap) list.get(1);
        List list2 = (List) list.get(2);
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(it);
            ThreadCustomization threadCustomizationBIp = threadSummaryA0M.BIp();
            if (threadCustomizationBIp != null && (nicknamesMap = threadCustomizationBIp.A00) != null) {
                mapA0w.put(C18O.A0g(threadSummaryA0M.A0i), nicknamesMap);
            }
        }
        List list3 = (List) list2.stream().filter(new HGX(c34639Gcp.A00(), 0)).map(new HGU(1)).collect(Collectors.toList());
        HashMap mapA0w2 = AnonymousClass001.A0w();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator it2 = list3.iterator();
        int i = 0;
        while (it2.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(it2);
            if (threadKeyA0m.A12()) {
                objA0g = map.get(Long.toString(threadKeyA0m.A01));
                threadKeyA0m.toString();
            } else if (threadKeyA0m.A1F()) {
                objA0g = C18O.A0g(threadKeyA0m);
            }
            if (objA0g != null && !hashSetA0x.contains(objA0g)) {
                hashSetA0x.add(objA0g);
                AnonymousClass001.A1E(objA0g, mapA0w2, i);
                i++;
            }
        }
        new JSONObject(mapA0w2).toString();
        return new GJ6(new Pair(mapA0w, mapA0w2), c34639Gcp, map, list);
    }

    public static Object A0B(Object obj, Object obj2) {
        Object obj3;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        TreeJNI treeJNIA0L;
        String strA0t;
        ECW ecw = (ECW) obj;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
        if (abstractC1519679d != null && (obj3 = abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J((HT4) obj3, C58462jc.class, -422531696, -925088992)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 323846074, -1572841720)) != null) {
            ImmutableList immutableListA0b = ht4A0J2.A0b(-626628455, C58462jc.class);
            if (!immutableListA0b.isEmpty()) {
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it = immutableListA0b.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it), C58462jc.class, -1026914649);
                    if (ht4A0N != null && (treeJNIA0L = ht4A0N.A0L(1901043637, C58462jc.class, -649525423)) != null) {
                        Address address = new Address(((C34001Fzm) ecw.A00).A01);
                        Bundle bundleA0G = C18N.A0G();
                        HT4 ht4A0J3 = C18N.A0J(ht4A0N, C58462jc.class, 3053931, -1447584723);
                        if (ht4A0J3 != null) {
                            bundleA0G.putString("city_id", ht4A0J3.A0m());
                            HT4 ht4A0J4 = C18N.A0J(ht4A0J3, C58462jc.class, -1147692044, 1631831322);
                            if (ht4A0J4 != null && (strA0t = ht4A0J4.A0t(957831062)) != null) {
                                address.setCountryCode(strA0t);
                            }
                        }
                        address.setAddressLine(0, ht4A0N.A0q());
                        address.setAddressLine(1, ht4A0N.A0t(87218496));
                        address.setThoroughfare(ht4A0N.A0t(-1921392712));
                        address.setLocality(ht4A0N.A0t(-1106393889));
                        address.setExtras(bundleA0G);
                        address.setAdminArea(ht4A0N.A0t(-227761799));
                        address.setPostalCode(ht4A0N.A0t(-2053263135));
                        address.setCountryName(ht4A0N.A0t(1481386388));
                        address.setLatitude(treeJNIA0L.getDoubleValue(-1439978388));
                        address.setLongitude(treeJNIA0L.getDoubleValue(137365935));
                        HT4 ht4A0J5 = C18N.A0J(ht4A0N, C58462jc.class, 341399802, 2074211721);
                        if (ht4A0J5 != null) {
                            address.setUrl(ht4A0J5.A0n());
                        }
                        HT4 ht4A0P = ECF.A0P(ht4A0N, C58462jc.class, -1298686549);
                        if (ht4A0P != null) {
                            address.setFeatureName(ht4A0P.A0m());
                        }
                        builder.add((Object) address);
                    }
                }
                return builder.build();
            }
        }
        return ImmutableList.m410of();
    }

    public static Object A0C(Object obj, Object obj2) {
        Object objA03;
        HMN hmn;
        C34794GfR c34794GfR;
        ECW ecw = (ECW) obj;
        C34181GBe c34181GBe = (C34181GBe) obj2;
        EnumC32503FMv enumC32503FMv = c34181GBe.A07;
        int iOrdinal = enumC32503FMv.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 4) {
            EY3 ey3 = (EY3) ecw.A00;
            return ((FFw) ey3).A00.AJL(enumC32503FMv == EnumC32503FMv.A06 ? AbstractC33636Fsv.A00 : AbstractC33636Fsv.A03, ((GRd) AbstractC165617oR.A0o(ey3.A04)).A04(c34181GBe));
        }
        if (iOrdinal == 3) {
            EY3 ey32 = (EY3) ecw.A00;
            objA03 = ((GRd) AbstractC165617oR.A0o(ey32.A04)).A03(c34181GBe);
            if (objA03 != null) {
                hmn = ((FFw) ey32).A00;
                c34794GfR = AbstractC33636Fsv.A01;
                return hmn.AJL(c34794GfR, objA03);
            }
            return null;
        }
        if (iOrdinal != 5) {
            C18960nH.A0N("ContactPickerLocalBlendedSearchFilter", "SearchCacheItemType %s is not supported!", enumC32503FMv.loggingName);
            return null;
        }
        EY3 ey33 = (EY3) ecw.A00;
        hmn = ((FFw) ey33).A00;
        objA03 = ((GRd) AbstractC165617oR.A0o(ey33.A04)).A02(c34181GBe);
        c34794GfR = AbstractC33636Fsv.A02;
        return hmn.AJL(c34794GfR, objA03);
    }

    public static Object A0D(Object obj, Object obj2) {
        Object obj3;
        HT4 ht4A0J;
        ECW ecw = (ECW) obj;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
        if (abstractC1519679d == null || (obj3 = abstractC1519679d.A03) == null) {
            return Collections.emptyMap();
        }
        C48143Mub c48143Mub = (C48143Mub) ecw.A00;
        HT4 ht4 = (HT4) obj3;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C30974Ef1.class, -1213953288, 1969349069)) != null) {
            mapA0w.put("mk_other_inviter_invite_days_since", String.valueOf(TimeUnit.MILLISECONDS.toDays(C18P.A0D(c48143Mub.A02) - TimeUnit.SECONDS.toMillis(ECF.A07(ht4A0J, 1932333101)))));
            HT4 ht4A0J2 = C18N.A0J(ht4A0J, C30973Ef0.class, 2051162494, -1310123995);
            if (ht4A0J2 != null) {
                mapA0w.put("mk_other_inviter_kid_id", ht4A0J2.A0m());
                mapA0w.put("mk_other_inviter_kid_name", ht4A0J2.A0l());
                mapA0w.put("mk_other_inviter_kid_short_name", ht4A0J2.A0t(1565793390));
            }
        }
        return mapA0w;
    }

    public static Object A0E(Object obj, Object obj2) {
        HT4 ht4A0J;
        HT4 ht4A0O;
        HT4 ht4A0J2;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
        C273418w.A0C(((C34330GIm) ((ECW) obj).A00).A03).markerPoint(R.attr.handwritingBoundsOffsetTop, "fetch_complete");
        C24750yX.A0F(abstractC1519679d);
        HT4 ht4 = (HT4) abstractC1519679d.A03;
        return C34330GIm.A00((ht4 == null || (ht4A0J = C18N.A0J(ht4, C31548EoZ.class, 116079, 1621336486)) == null || (ht4A0O = AbstractC22353AkE.A0O(ht4A0J, C31547EoY.class, -516091237, 1978605940, -1638299353)) == null || (ht4A0J2 = C18N.A0J(ht4A0O, C31546EoX.class, 947624312, -231684070)) == null) ? null : (C38022I4p) AbstractC165607oQ.A0H(ht4A0J2, C38022I4p.class, 607352102, 2015130118));
    }

    public static String A0F(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "messages";
            case 1:
                return "discover_cap";
            case 2:
                return "channels_cap";
            case 3:
                return "people_cap";
            case 4:
                return "ai_bots_cap";
            case 5:
                return "suggested_communities_cap";
            case 6:
                return "media_qs_cap";
            default:
                return "see_all_phone_contacts_qs";
        }
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        C38022I4p c38022I4p;
        HT4 ht4A0J;
        HT4 ht4A0N;
        HT4 ht4A0J2;
        String strA0m;
        int i = this.f1599$t;
        switch (i) {
            case 0:
                return A0B(this, obj);
            case 1:
                return ((C44n) obj).A00();
            case 2:
            case 3:
            case 4:
            case 5:
            case 9:
            case 12:
            case 13:
            case 16:
            case 20:
            case 29:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 46:
            case 51:
            case 52:
            case 53:
            case 54:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 70:
            case 71:
                return ((Function1) this.A00).invoke(obj);
            case 6:
                return AbstractC165607oQ.A0H((HT4) obj, C121885oW.class, -1412567742, 423528630);
            case 7:
                Object obj2 = this.A00;
                int i2 = C56319S0n.A1m;
                return obj2;
            case 8:
                return A0C(this, obj);
            case 10:
                return A07(obj);
            case 11:
                return obj.toString();
            case 14:
                ImmutableList immutableList = (ImmutableList) obj;
                if (immutableList == null || immutableList.isEmpty()) {
                    throw AnonymousClass001.A0T("Failed to load user");
                }
                return immutableList.get(0);
            case 15:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
                return ((ECX) ((Function1) this.A00)).invoke(obj);
            case 17:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C273418w.A0C(((C34330GIm) this.A00).A03).markerPoint(R.attr.handwritingBoundsOffsetTop, "fetch_complete");
                C24750yX.A0F(abstractC1519679d);
                HT4 ht4 = (HT4) abstractC1519679d.A03;
                if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C31544EoV.class, 215867483, 1244439288)) != null) {
                    c38022I4p = (C38022I4p) AbstractC165607oQ.A0H(ht4A0J, C38022I4p.class, 607352102, 2015130118);
                    break;
                } else {
                    c38022I4p = null;
                    break;
                }
                break;
            case 18:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                C273418w.A0C(((C34330GIm) this.A00).A03).markerPoint(R.attr.handwritingBoundsOffsetTop, "fetch_complete");
                C24750yX.A0F(abstractC1519679d2);
                HT4 ht42 = (HT4) abstractC1519679d2.A03;
                if (ht42 == null || (ht4A0N = AbstractC22353AkE.A0N(ht42, C58462jc.class, -1963895472)) == null || (c38022I4p = (C38022I4p) ht4A0N.A0L(947624312, C38022I4p.class, -1341192667)) == null) {
                    return null;
                }
                break;
            case 19:
                return A0E(this, obj);
            case 21:
                HT4 ht43 = (HT4) obj;
                if (ht43 == null || (ht4A0J2 = C18N.A0J(ht43, C58462jc.class, -265713450, 1043048946)) == null || (strA0m = ht4A0J2.A0m()) == null || ht4A0J2.getTypeName() == null) {
                    return null;
                }
                return new C82663sU(strA0m, Boolean.valueOf("Page".equals(ht4A0J2.getTypeName())));
            case 22:
                return A08(obj);
            case 23:
                FetchThreadResult fetchThreadResult = (FetchThreadResult) obj;
                if (fetchThreadResult != null) {
                    return fetchThreadResult.A05;
                }
                return null;
            case 24:
                return A06(obj);
            case 25:
                return A0D(this, obj);
            case 26:
                Go1 go1 = (Go1) this.A00;
                C1BN.A0G(AbstractC272018e.A09(go1.A03, 65552));
                return ((C32906FeW) go1.A02.get()).A00(EnumC32537FOn.A0U, (User) obj, false);
            case 27:
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 55:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 69:
            default:
                return A02(i, this, obj);
            case 45:
                return C30231EEc.A00((InterfaceC163557ke) obj, (C30231EEc) this.A00);
            case 47:
                EFT eft = (EFT) ((C51802Rf) obj).A05;
                if (eft == null) {
                    Preconditions.checkNotNull(eft);
                    throw C0RU.createAndThrow();
                }
                String strValueOf = String.valueOf(eft.A0C);
                Long l = eft.A0A;
                C51b c51b = eft.A06;
                InterfaceC36423HSd interfaceC36423HSd = eft.A07;
                DataSourceIdentifier dataSourceIdentifier = eft.A05;
                RankingLoggingItem rankingLoggingItem = eft.A04;
                EFJ efj = eft.A03;
                int i3 = eft.A02;
                int i4 = eft.A01;
                boolean z = eft.A0D;
                ImmutableList immutableList2 = eft.A08;
                boolean z2 = eft.A0E;
                int i5 = eft.A00;
                String str = eft.A0B;
                Integer num = eft.A09;
                C24750yX.A0G(strValueOf, 1);
                return new C30244EEs(efj, rankingLoggingItem, dataSourceIdentifier, c51b, interfaceC36423HSd, null, null, immutableList2, num, null, l, strValueOf, null, str, null, null, null, null, i3, i4, -1, i5, z, false, z2, true);
        }
        return C34330GIm.A00(c38022I4p);
    }

    public ECW(Function1 function1, int i) {
        this.f1599$t = i;
        this.A00 = function1;
    }
}
