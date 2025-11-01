package p000X;

import com.facebook.graphql.model.GraphQLEntity;
import com.facebook.graphql.model.GraphQLFeedback;
import com.facebook.graphql.model.GraphQLPage;
import com.facebook.graphql.modelutil.BaseModel;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Objects;
import java.util.Arrays;

/* renamed from: X.SCg */
/* loaded from: classes11.dex */
public final class C56524SCg extends BaseModelWithTree implements InterfaceC39431ne {
    public C56524SCg(int i, int[] iArr) {
        super(i, iArr);
    }

    public static SCP A00(TreeJNI treeJNI, int i) {
        SCP scp = new SCP(treeJNI, i);
        scp.A1U();
        return scp;
    }

    public static C56524SCg A01(C56524SCg c56524SCg, TreeJNI treeJNI) {
        if (treeJNI.isValidGraphServicesJNIModel()) {
            return c56524SCg;
        }
        return null;
    }

    public static final String A02(String str) {
        int length = str.length();
        int iA05 = AbstractC18130li.A05(str, '_', length - 1);
        if (iA05 == -1 || iA05 >= length) {
            return str;
        }
        String strSubstring = str.substring(iA05 + 1);
        C24750yX.A0C(strSubstring);
        return strSubstring;
    }

    @Override // com.facebook.graphql.modelutil.BaseModelWithTree
    public /* bridge */ /* synthetic */ BaseModelWithTree A0H() {
        TWK twkA0Y;
        Class<C56524SCg> cls;
        int i;
        String str;
        SCP scpA0m;
        String strA0o;
        Class<C56524SCg> cls2;
        int i2;
        int i3;
        SCP scpA00;
        Class<C56524SCg> cls3;
        String str2;
        Tree treeA1T;
        switch (this.mTypeTag) {
            case -2092494384:
                i3 = -2092494384;
                scpA00 = A00(A01(this, this), -2092494384);
                cls3 = C56524SCg.class;
                str2 = "CopyrightAttributionIntegrityContextTrigger";
                treeA1T = scpA00.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case -2022935311:
                twkA0Y = SCP.A0W(this);
                cls = C56524SCg.class;
                i = -2022935311;
                str = "FeedProductData";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1973568040:
                twkA0Y = SCP.A0N(this);
                cls = C56524SCg.class;
                i = -1973568040;
                str = "DigitalStoreObject";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1964582365:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1964582365);
                TWK.A0x(twkA0Y, this, -1542001370);
                cls = C56524SCg.class;
                i = -1964582365;
                str = "EventDiscoverCategoryFormatData";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1936805586:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, -1936805586);
                TWK.A0x(scpA0m, this, 3355);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = -1936805586;
                treeA1T = scpA0m.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -1904160431:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1904160431);
                TWK.A19(twkA0Y, this, C56522SCd.class, 104993457, -1510224035);
                cls = C56524SCg.class;
                i = -1904160431;
                str = "CommentPlaceInfoToPlaceListItemsConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1876226731:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1876226731);
                TWK.A14(twkA0Y, this, 3059181);
                TWK.A11(twkA0Y, this, -1724546052);
                TWK.A0x(twkA0Y, this, -1857640538);
                cls = C56524SCg.class;
                i = -1876226731;
                str = "Error";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1760022620:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1760022620);
                TWK.A13(twkA0Y, this, 3560141);
                twkA0Y.A1U();
                cls = C56524SCg.class;
                i = -1760022620;
                str = "BackdatedTime";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1759677061:
                scpA0m = SCP.A0F(this);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = -1759677061;
                treeA1T = scpA0m.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -1647873320:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1647873320);
                TWK.A0x(twkA0Y, this, 3355);
                cls = C56524SCg.class;
                i = -1647873320;
                str = "Crisis";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1610614711:
                twkA0Y = SCP.A04(this);
                cls = C56524SCg.class;
                i = -1610614711;
                str = "AggregatedEntitiesAtRange";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1567452104:
                twkA0Y = SCP.A0I(this);
                cls = C56524SCg.class;
                i = -1567452104;
                str = "CopyrightBlockInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1535420939:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1535420939);
                TWK.A18(twkA0Y, this, -1385596165);
                cls = C56524SCg.class;
                i = -1535420939;
                str = "ExternalUrl";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1527972752:
                twkA0Y = SCP.A0S(this);
                cls = C56524SCg.class;
                i = -1527972752;
                str = "Event";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1516556106:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1516556106);
                TWK.A14(twkA0Y, this, 94851343);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, 482887193);
                cls = C56524SCg.class;
                i = -1516556106;
                str = "EventConnectedUsersConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1483096376:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1483096376);
                TWK.A14(twkA0Y, this, 94851343);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, -1527972752);
                cls = C56524SCg.class;
                i = -1483096376;
                str = "EventToSiblingEventsConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1407940443:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0k(this), -1407940443);
                TWK.A14(twkA0Y, this, 94851343);
                TWK.A19(twkA0Y, this, C56524SCg.class, 96356950, 1555395239);
                cls = C56524SCg.class;
                i = -1407940443;
                str = "FeedbackFriendActionsConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1405413791:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1405413791);
                cls = C56524SCg.class;
                TWK.A1A(twkA0Y, this, cls, 627988058, 1876003472);
                TWK.A1B(twkA0Y, this, cls, -78192837, 1876003472);
                i = -1405413791;
                str = "ClickToMessageOnFeedInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1364356904:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1364356904);
                TWK.A1B(twkA0Y, this, C56524SCg.class, -1377881982, 2070882041);
                cls = C56524SCg.class;
                i = -1364356904;
                str = "BloksAction";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1350144367:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, -1350144367);
                TWK.A15(scpA0m, this, 128883435);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = -1350144367;
                treeA1T = scpA0m.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -1341787646:
                twkA0Y = SCP.A0Q(this);
                cls = C56524SCg.class;
                i = -1341787646;
                str = "DisplayTimeBlockAppealInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1315010290:
                twkA0Y = SCP.A0T(this);
                cls = C56524SCg.class;
                i = -1315010290;
                str = "FBStoryColorInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1259693044:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1259693044);
                TWK.A11(twkA0Y, this, 575402001);
                TWK.A0x(twkA0Y, this, 1776758148);
                cls = C56524SCg.class;
                i = -1259693044;
                str = "CurrencyQuantity";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1192965181:
                i3 = -1192965181;
                scpA00 = A00(A01(this, this), -1192965181);
                cls3 = C56524SCg.class;
                str2 = "CrisisListing";
                treeA1T = scpA00.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case -1178617923:
                twkA0Y = SCP.A0M(this);
                cls = C56524SCg.class;
                i = -1178617923;
                str = "DesiredUIPosition";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1127571216:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1127571216);
                TWK.A14(twkA0Y, this, 102102);
                TWK.A0x(twkA0Y, this, 3575610);
                cls = C56524SCg.class;
                i = -1127571216;
                str = "AdEgoGapHints";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1109976308:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1109976308);
                TWK.A11(twkA0Y, this, 94842723);
                TWK.A12(twkA0Y, this, 109250890);
                TWK.A12(twkA0Y, this, 109264530);
                TWK.A15(twkA0Y, this, 71759954);
                cls = C56524SCg.class;
                i = -1109976308;
                str = "ConsiderationAggregatedScoreInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1089971936:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1089971936);
                TWK.A0x(twkA0Y, this, 3355);
                cls = C56524SCg.class;
                i = -1089971936;
                str = "Ad";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1076423635:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1076423635);
                TWK.A0s(twkA0Y, this, -539919476);
                TWK.A0s(twkA0Y, this, -1615241875);
                TWK.A0s(twkA0Y, this, -1019517672);
                twkA0Y.A1U();
                cls = C56524SCg.class;
                i = -1076423635;
                str = "FBStoryCTAColorInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -996994743:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -996994743);
                TWK.A16(twkA0Y, this, -1408207997);
                TWK.A11(twkA0Y, this, 831542510);
                TWK.A0x(twkA0Y, this, -180214992);
                cls = C56524SCg.class;
                i = -996994743;
                str = "FBStoryAdsShowreelInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -990365378:
                twkA0Y = SCP.A05(this);
                cls = C56524SCg.class;
                i = -990365378;
                str = "Album";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -956272513:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -956272513);
                TWK.A19(twkA0Y, this, C56524SCg.class, 885064421, 1591574522);
                cls = C56524SCg.class;
                i = -956272513;
                str = "FeedTopicContent";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -944034738:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -944034738);
                TWK.A1B(twkA0Y, this, C56524SCg.class, 48140377, 1537265041);
                cls = C56524SCg.class;
                i = -944034738;
                str = "BoostedComponentWrapper";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -902203767:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, -902203767);
                cls2 = C56524SCg.class;
                TWK.A1B(scpA0m, this, cls2, 48140377, 1537265041);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                i2 = -902203767;
                treeA1T = scpA0m.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -810537851:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -810537851);
                TWK.A1B(twkA0Y, this, C56521SCc.class, -1071752347, 1670815897);
                cls = C56524SCg.class;
                i = -810537851;
                str = "AvatarStoryTextFormatNotification";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -790181227:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -790181227);
                twkA0Y.A1t((SVE) A0P(SVE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -892481550), -892481550);
                twkA0Y.A1U();
                cls = C56524SCg.class;
                i = -790181227;
                str = "ConversationGuideSuggestionDetails";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -729579838:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -729579838);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, 1306304894);
                cls = C56524SCg.class;
                i = -729579838;
                str = "DirectInboxBroadcastBucketConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -685391969:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, -685391969);
                TWK.A0p(scpA0m, this);
                TWK.A0q(scpA0m, this);
                SCP.A0a(scpA0m, this, 915832975);
                SCP.A0a(scpA0m, this, 1782764648);
                scpA0m.A1U();
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = -685391969;
                treeA1T = scpA0m.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -569523757:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, -569523757);
                TWK.A0p(scpA0m, this);
                TWK.A1A(scpA0m, this, GraphQLPage.class, 3433103, 423427227);
                TWK.A0x(scpA0m, this, 178023924);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = -569523757;
                treeA1T = scpA0m.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -504588144:
                twkA0Y = SCP.A0C(this);
                cls = C56524SCg.class;
                i = -504588144;
                str = "BoostedComponentMessage";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -494121474:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -494121474);
                TWK.A16(twkA0Y, this, 859024475);
                twkA0Y.A1U();
                cls = C56524SCg.class;
                i = -494121474;
                str = "AvatarNewStickersNotification";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -459770721:
                twkA0Y = SCP.A07(this);
                cls = C56524SCg.class;
                i = -459770721;
                str = "Application";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -444128572:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -444128572);
                TWK.A0v(twkA0Y, this, 36548994);
                TWK.A0u(twkA0Y, this, -189273714);
                cls = C56524SCg.class;
                i = -444128572;
                str = "ClientCachePolicy";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -425141331:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -425141331);
                TWK.A1B(twkA0Y, this, C56524SCg.class, 3386882, 482887193);
                cls = C56524SCg.class;
                i = -425141331;
                str = "EventHostsEdge";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -383319730:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -383319730);
                TWK.A12(twkA0Y, this, 273184065);
                TWK.A0u(twkA0Y, this, 747804969);
                cls = C56524SCg.class;
                i = -383319730;
                str = "AdPositionDiscount";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -290780365:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -290780365);
                TWK.A1A(twkA0Y, this, C56521SCc.class, -446003354, -827838883);
                TWK.A1B(twkA0Y, this, C56521SCc.class, -116184238, -827838883);
                cls = C56524SCg.class;
                i = -290780365;
                str = "FaceBox";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -269321458:
                twkA0Y = SCP.A0K(this);
                cls = C56524SCg.class;
                i = -269321458;
                str = "DelightAtRange";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -266244264:
                i3 = -266244264;
                scpA00 = A00(A01(this, this), -266244264);
                cls3 = C56524SCg.class;
                str2 = "AssociatedAdgroupsEdge";
                treeA1T = scpA00.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case -218251728:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -218251728);
                BaseModel.A05(twkA0Y, this);
                cls = C56524SCg.class;
                i = -218251728;
                str = "EditHistoryConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -177132365:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, -177132365);
                TWK.A0x(scpA0m, this, 3355);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = -177132365;
                treeA1T = scpA0m.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -135014883:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -135014883);
                BaseModel.A05(twkA0Y, this);
                cls = C56524SCg.class;
                i = -135014883;
                str = "EligiblePagesToJoinGroupConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -34638537:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -34638537);
                TWK.A11(twkA0Y, this, 106079);
                TWK.A19(twkA0Y, this, C56524SCg.class, -1002886428, -383319730);
                cls = C56524SCg.class;
                i = -34638537;
                str = "AdPDCurveSet";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -10147892:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -10147892);
                TWK.A14(twkA0Y, this, 94851343);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, -1527972752);
                cls = C56524SCg.class;
                i = -10147892;
                str = "EventToChildEventsConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 57527406:
                i3 = 57527406;
                scpA00 = A00(A01(this, this), 57527406);
                cls3 = C56524SCg.class;
                str2 = "FBBloksRootComponent";
                treeA1T = scpA00.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case 71081503:
                twkA0Y = SCP.A08(this);
                cls = C56524SCg.class;
                i = 71081503;
                str = "Asset3DEncoding";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 115014596:
                twkA0Y = SCP.A0V(this);
                cls = C56524SCg.class;
                i = 115014596;
                str = "FeedBackendData";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 143832812:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 143832812);
                TWK.A17(twkA0Y, this, -387566431);
                SCP.A0a(twkA0Y, this, 3226745);
                TWK.A0x(twkA0Y, this, -2060497896);
                cls = C56524SCg.class;
                i = 143832812;
                str = "AboutContextItem";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 146748266:
                twkA0Y = SCP.A06(this);
                cls = C56524SCg.class;
                i = 146748266;
                str = "AlbumsConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 199770217:
                twkA0Y = SCP.A0E(this);
                cls = C56524SCg.class;
                i = 199770217;
                str = "Comment";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 233203638:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 233203638);
                twkA0Y.A1Z(A0W(), -1298275357);
                TWK.A14(twkA0Y, this, -1106363674);
                TWK.A0u(twkA0Y, this, -1019779949);
                cls = C56524SCg.class;
                i = 233203638;
                str = "ComposedEntityAtRange";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 244213951:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 244213951);
                TWK.A11(twkA0Y, this, -2060497896);
                TWK.A0x(twkA0Y, this, 110371416);
                cls = C56524SCg.class;
                i = 244213951;
                str = "CustomStickerNuxContent";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 300819792:
                i3 = 300819792;
                scpA00 = A00(A01(this, this), 300819792);
                cls3 = C56524SCg.class;
                str2 = "AppStoreApplication";
                treeA1T = scpA00.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case 316518410:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 316518410);
                TWK.A0v(twkA0Y, this, 1842499411);
                TWK.A15(twkA0Y, this, -350060784);
                cls = C56524SCg.class;
                i = 316518410;
                str = "CollectionDesignConfig";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 330632207:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 330632207);
                TWK.A15(twkA0Y, this, -944669532);
                cls = C56524SCg.class;
                i = 330632207;
                str = "EntGKCheck";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 419573620:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 419573620);
                TWK.A11(twkA0Y, this, 106079);
                TWK.A0t(twkA0Y, this, 111972721);
                cls = C56524SCg.class;
                i = 419573620;
                str = "AttachmentProperty";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 440488121:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 440488121);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, 1575959993);
                cls = C56524SCg.class;
                i = 440488121;
                str = "ContextualCommentRelevantContextualRepliesConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 468792574:
                twkA0Y = SCP.A09(this);
                cls = C56524SCg.class;
                i = 468792574;
                str = "AudioAsset";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 482887193:
                scpA0m = SCP.A03(this);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = 482887193;
                treeA1T = scpA0m.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 485016088:
                twkA0Y = SCP.A0A(this);
                cls = C56524SCg.class;
                i = 485016088;
                str = "BoostedComponent";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 503361237:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 503361237);
                TWK.A0p(twkA0Y, this);
                TWK.A19(twkA0Y, this, C56524SCg.class, 3560248, 1275358346);
                cls = C56524SCg.class;
                i = 503361237;
                str = "AYMTChannel";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 593159411:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 593159411);
                TWK.A1B(twkA0Y, this, C56524SCg.class, -1422950858, -1364356904);
                cls = C56524SCg.class;
                i = 593159411;
                str = "BloksRootAction";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 595577145:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 595577145);
                TWK.A19(twkA0Y, this, C56524SCg.class, 96356950, -266244264);
                cls = C56524SCg.class;
                i = 595577145;
                str = "AssociatedAdgroupsConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 625736892:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 625736892);
                TWK.A15(twkA0Y, this, 111603192);
                cls = C56524SCg.class;
                i = 625736892;
                str = "DirectMessageThreadBucketToThreadsConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 798010489:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 798010489);
                TWK.A19(twkA0Y, this, C56521SCc.class, 104993457, -857105319);
                cls = C56524SCg.class;
                i = 798010489;
                str = "BroadcastScheduleFacepileUsersConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 880474975:
                i3 = 880474975;
                scpA00 = A00(A01(this, this), 880474975);
                cls3 = C56524SCg.class;
                str2 = "BrandedContentIntegrityContextTrigger";
                treeA1T = scpA00.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case 998639053:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 998639053);
                TWK.A0x(twkA0Y, this, 1814466875);
                cls = C56524SCg.class;
                i = 998639053;
                str = "CurrencyAmount";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1048000913:
                twkA0Y = SCP.A0R(this);
                cls = C56524SCg.class;
                i = 1048000913;
                str = "EntityAtRange";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1144390673:
                twkA0Y = SCP.A0D(this);
                cls = C56524SCg.class;
                i = 1144390673;
                str = "ClickToCallInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1148491538:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1148491538);
                TWK.A14(twkA0Y, this, 99228);
                TWK.A14(twkA0Y, this, 104080000);
                TWK.A0u(twkA0Y, this, 3704893);
                cls = C56524SCg.class;
                i = 1148491538;
                str = "Date";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1187412608:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1187412608);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, 1306304894);
                cls = C56524SCg.class;
                i = 1187412608;
                str = "ConversationStarterOwnerBucketEdgeViewConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1250120425:
                twkA0Y = SCP.A0X(this);
                cls = C56524SCg.class;
                i = 1250120425;
                str = "FeedbackContext";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1275358346:
                twkA0Y = SCP.A02(this);
                cls = C56524SCg.class;
                i = 1275358346;
                str = "AYMTTip";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1306304894:
                twkA0Y = SCP.A0O(this);
                cls = C56524SCg.class;
                i = 1306304894;
                str = "DirectMessageThreadBucket";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1355704389:
                twkA0Y = SCP.A0J(this);
                cls = C56524SCg.class;
                i = 1355704389;
                str = "CustomFeedBackTargetFormat";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1413379967:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, 1413379967);
                TWK.A0p(scpA0m, this);
                SCP.A0a(scpA0m, this, 100313435);
                SCP.A0a(scpA0m, this, 734993873);
                scpA0m.A1U();
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = 1413379967;
                treeA1T = scpA0m.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 1520334619:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1520334619);
                TWK.A15(twkA0Y, this, -883413170);
                cls = C56524SCg.class;
                i = 1520334619;
                str = "EligibilityContextForBackgroundPlayback";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1537265041:
                scpA0m = SCP.A0B(this);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = 1537265041;
                treeA1T = scpA0m.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 1555395239:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0k(this), 1555395239);
                TWK.A1B(twkA0Y, this, C56520SCa.class, 3386882, -787600294);
                cls = C56524SCg.class;
                i = 1555395239;
                str = "FeedbackFriendActionsEdge";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1575959993:
                twkA0Y = SCP.A0G(this);
                cls = C56524SCg.class;
                i = 1575959993;
                str = "ContextualComment";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1591574522:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1591574522);
                TWK.A0p(twkA0Y, this);
                TWK.A0q(twkA0Y, this);
                TWK.A0t(twkA0Y, this, 517203800);
                cls = C56524SCg.class;
                i = 1591574522;
                str = "ExploreFeed";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1596057184:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, 1596057184);
                TWK.A17(scpA0m, this, 1615269514);
                TWK.A18(scpA0m, this, 116076);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = 1596057184;
                treeA1T = scpA0m.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 1621018943:
                scpA0m = SCP.A0H(this);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = 1621018943;
                treeA1T = scpA0m.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 1622331472:
                twkA0Y = SCP.A0P(this);
                cls = C56524SCg.class;
                i = 1622331472;
                str = "DisplayTimeBlockAppealButton";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1841460787:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1841460787);
                TWK.A19(twkA0Y, this, C56524SCg.class, 96356950, -425141331);
                cls = C56524SCg.class;
                i = 1841460787;
                str = "EventHostsConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1876003472:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1876003472);
                TWK.A11(twkA0Y, this, 688108573);
                TWK.A0y(twkA0Y, this, 253607422);
                TWK.A0x(twkA0Y, this, -214699517);
                cls = C56524SCg.class;
                i = 1876003472;
                str = "ClickToMessageOnFeedDestinationSpecificInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1914502665:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1914502665);
                TWK.A17(twkA0Y, this, 951530617);
                TWK.A18(twkA0Y, this, -737588055);
                cls = C56524SCg.class;
                i = 1914502665;
                str = "DisplayTimeBlockAppealWarning";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1925564361:
                twkA0Y = SCP.A0U(this);
                cls = C56524SCg.class;
                i = 1925564361;
                str = "FBStoryPortalInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 2018285585:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 2018285585);
                TWK.A11(twkA0Y, this, 1637756785);
                TWK.A0z(twkA0Y, this, 3226745);
                TWK.A0z(twkA0Y, this, -801074910);
                TWK.A0x(twkA0Y, this, -33822595);
                cls = C56524SCg.class;
                i = 2018285585;
                str = "CopyrightBannerInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 2070882041:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 2070882041);
                TWK.A0x(twkA0Y, this, 1502950793);
                cls = C56524SCg.class;
                i = 2070882041;
                str = "BloksBundle";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 2111995455:
                twkA0Y = SCP.A0L(this);
                cls = C56524SCg.class;
                i = 2111995455;
                str = "DelightsAnimation";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            default:
                return null;
        }
    }

    @Override // com.facebook.graphql.modelutil.BaseModelWithTree
    public /* bridge */ /* synthetic */ BaseModelWithTree A0I() {
        TWK twkA0Y;
        Class<C56524SCg> cls;
        int i;
        String str;
        SCP scpA0m;
        String strA0o;
        Class<C56524SCg> cls2;
        int i2;
        Tree treeA1S;
        int i3;
        SCP scpA00;
        Class<C56524SCg> cls3;
        String str2;
        switch (this.mTypeTag) {
            case -2092494384:
                i3 = -2092494384;
                scpA00 = A00(A01(this, this), -2092494384);
                cls3 = C56524SCg.class;
                str2 = "CopyrightAttributionIntegrityContextTrigger";
                treeA1S = scpA00.A1S(str2, cls3, i3);
                return (BaseModelWithTree) treeA1S;
            case -2022935311:
                twkA0Y = SCP.A0W(this);
                cls = C56524SCg.class;
                i = -2022935311;
                str = "FeedProductData";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1973568040:
                twkA0Y = SCP.A0N(this);
                cls = C56524SCg.class;
                i = -1973568040;
                str = "DigitalStoreObject";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1964582365:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1964582365);
                TWK.A0x(twkA0Y, this, -1542001370);
                cls = C56524SCg.class;
                i = -1964582365;
                str = "EventDiscoverCategoryFormatData";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1936805586:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, -1936805586);
                TWK.A0x(scpA0m, this, 3355);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = -1936805586;
                treeA1S = scpA0m.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case -1904160431:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1904160431);
                TWK.A19(twkA0Y, this, C56522SCd.class, 104993457, -1510224035);
                cls = C56524SCg.class;
                i = -1904160431;
                str = "CommentPlaceInfoToPlaceListItemsConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1876226731:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1876226731);
                TWK.A14(twkA0Y, this, 3059181);
                TWK.A11(twkA0Y, this, -1724546052);
                TWK.A0x(twkA0Y, this, -1857640538);
                cls = C56524SCg.class;
                i = -1876226731;
                str = "Error";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1760022620:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1760022620);
                TWK.A13(twkA0Y, this, 3560141);
                twkA0Y.A1U();
                cls = C56524SCg.class;
                i = -1760022620;
                str = "BackdatedTime";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1759677061:
                return SCP.A0F(this).A1y();
            case -1647873320:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1647873320);
                TWK.A0x(twkA0Y, this, 3355);
                cls = C56524SCg.class;
                i = -1647873320;
                str = "Crisis";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1610614711:
                treeA1S = SCP.A04(this).A1S("AggregatedEntitiesAtRange", C56524SCg.class, -1610614711);
                return (BaseModelWithTree) treeA1S;
            case -1567452104:
                twkA0Y = SCP.A0I(this);
                cls = C56524SCg.class;
                i = -1567452104;
                str = "CopyrightBlockInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1535420939:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1535420939);
                TWK.A18(twkA0Y, this, -1385596165);
                cls = C56524SCg.class;
                i = -1535420939;
                str = "ExternalUrl";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1527972752:
                twkA0Y = SCP.A0S(this);
                cls = C56524SCg.class;
                i = -1527972752;
                str = "Event";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1516556106:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1516556106);
                TWK.A14(twkA0Y, this, 94851343);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, 482887193);
                cls = C56524SCg.class;
                i = -1516556106;
                str = "EventConnectedUsersConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1483096376:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1483096376);
                TWK.A14(twkA0Y, this, 94851343);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, -1527972752);
                cls = C56524SCg.class;
                i = -1483096376;
                str = "EventToSiblingEventsConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1407940443:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0k(this), -1407940443);
                TWK.A14(twkA0Y, this, 94851343);
                TWK.A19(twkA0Y, this, C56524SCg.class, 96356950, 1555395239);
                cls = C56524SCg.class;
                i = -1407940443;
                str = "FeedbackFriendActionsConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1405413791:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1405413791);
                cls = C56524SCg.class;
                TWK.A1A(twkA0Y, this, cls, 627988058, 1876003472);
                TWK.A1B(twkA0Y, this, cls, -78192837, 1876003472);
                i = -1405413791;
                str = "ClickToMessageOnFeedInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1364356904:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1364356904);
                TWK.A1B(twkA0Y, this, C56524SCg.class, -1377881982, 2070882041);
                cls = C56524SCg.class;
                i = -1364356904;
                str = "BloksAction";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1350144367:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, -1350144367);
                TWK.A15(scpA0m, this, 128883435);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = -1350144367;
                treeA1S = scpA0m.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case -1341787646:
                twkA0Y = SCP.A0Q(this);
                cls = C56524SCg.class;
                i = -1341787646;
                str = "DisplayTimeBlockAppealInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1315010290:
                twkA0Y = SCP.A0T(this);
                cls = C56524SCg.class;
                i = -1315010290;
                str = "FBStoryColorInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1259693044:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1259693044);
                TWK.A11(twkA0Y, this, 575402001);
                TWK.A0x(twkA0Y, this, 1776758148);
                cls = C56524SCg.class;
                i = -1259693044;
                str = "CurrencyQuantity";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1192965181:
                i3 = -1192965181;
                scpA00 = A00(A01(this, this), -1192965181);
                cls3 = C56524SCg.class;
                str2 = "CrisisListing";
                treeA1S = scpA00.A1S(str2, cls3, i3);
                return (BaseModelWithTree) treeA1S;
            case -1178617923:
                twkA0Y = SCP.A0M(this);
                cls = C56524SCg.class;
                i = -1178617923;
                str = "DesiredUIPosition";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1127571216:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1127571216);
                TWK.A14(twkA0Y, this, 102102);
                TWK.A0x(twkA0Y, this, 3575610);
                cls = C56524SCg.class;
                i = -1127571216;
                str = "AdEgoGapHints";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1109976308:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1109976308);
                TWK.A11(twkA0Y, this, 94842723);
                TWK.A12(twkA0Y, this, 109250890);
                TWK.A12(twkA0Y, this, 109264530);
                TWK.A15(twkA0Y, this, 71759954);
                cls = C56524SCg.class;
                i = -1109976308;
                str = "ConsiderationAggregatedScoreInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1089971936:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1089971936);
                TWK.A0x(twkA0Y, this, 3355);
                cls = C56524SCg.class;
                i = -1089971936;
                str = "Ad";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1076423635:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -1076423635);
                TWK.A0s(twkA0Y, this, -539919476);
                TWK.A0s(twkA0Y, this, -1615241875);
                TWK.A0s(twkA0Y, this, -1019517672);
                twkA0Y.A1U();
                cls = C56524SCg.class;
                i = -1076423635;
                str = "FBStoryCTAColorInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -996994743:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -996994743);
                TWK.A16(twkA0Y, this, -1408207997);
                TWK.A11(twkA0Y, this, 831542510);
                TWK.A0x(twkA0Y, this, -180214992);
                cls = C56524SCg.class;
                i = -996994743;
                str = "FBStoryAdsShowreelInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -990365378:
                twkA0Y = SCP.A05(this);
                cls = C56524SCg.class;
                i = -990365378;
                str = "Album";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -956272513:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -956272513);
                TWK.A19(twkA0Y, this, C56524SCg.class, 885064421, 1591574522);
                cls = C56524SCg.class;
                i = -956272513;
                str = "FeedTopicContent";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -944034738:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -944034738);
                TWK.A1B(twkA0Y, this, C56524SCg.class, 48140377, 1537265041);
                cls = C56524SCg.class;
                i = -944034738;
                str = "BoostedComponentWrapper";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -902203767:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, -902203767);
                cls2 = C56524SCg.class;
                TWK.A1B(scpA0m, this, cls2, 48140377, 1537265041);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                i2 = -902203767;
                treeA1S = scpA0m.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case -810537851:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -810537851);
                TWK.A1B(twkA0Y, this, C56521SCc.class, -1071752347, 1670815897);
                cls = C56524SCg.class;
                i = -810537851;
                str = "AvatarStoryTextFormatNotification";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -790181227:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -790181227);
                twkA0Y.A1t((SVE) A0P(SVE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -892481550), -892481550);
                twkA0Y.A1U();
                cls = C56524SCg.class;
                i = -790181227;
                str = "ConversationGuideSuggestionDetails";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -729579838:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -729579838);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, 1306304894);
                cls = C56524SCg.class;
                i = -729579838;
                str = "DirectInboxBroadcastBucketConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -685391969:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, -685391969);
                TWK.A0p(scpA0m, this);
                TWK.A0q(scpA0m, this);
                SCP.A0a(scpA0m, this, 915832975);
                SCP.A0a(scpA0m, this, 1782764648);
                scpA0m.A1U();
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = -685391969;
                treeA1S = scpA0m.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case -569523757:
                SCP scpA0m2 = TWK.A0m(AbstractC56225RyY.A0k(this), this, -569523757);
                TWK.A0p(scpA0m2, this);
                TWK.A1A(scpA0m2, this, GraphQLPage.class, 3433103, 423427227);
                TWK.A0x(scpA0m2, this, 178023924);
                return scpA0m2.A1x();
            case -504588144:
                twkA0Y = SCP.A0C(this);
                cls = C56524SCg.class;
                i = -504588144;
                str = "BoostedComponentMessage";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -494121474:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -494121474);
                TWK.A16(twkA0Y, this, 859024475);
                twkA0Y.A1U();
                cls = C56524SCg.class;
                i = -494121474;
                str = "AvatarNewStickersNotification";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -459770721:
                twkA0Y = SCP.A07(this);
                cls = C56524SCg.class;
                i = -459770721;
                str = "Application";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -444128572:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -444128572);
                TWK.A0v(twkA0Y, this, 36548994);
                TWK.A0u(twkA0Y, this, -189273714);
                cls = C56524SCg.class;
                i = -444128572;
                str = "ClientCachePolicy";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -425141331:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -425141331);
                TWK.A1B(twkA0Y, this, C56524SCg.class, 3386882, 482887193);
                cls = C56524SCg.class;
                i = -425141331;
                str = "EventHostsEdge";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -383319730:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -383319730);
                TWK.A12(twkA0Y, this, 273184065);
                TWK.A0u(twkA0Y, this, 747804969);
                cls = C56524SCg.class;
                i = -383319730;
                str = "AdPositionDiscount";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -290780365:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -290780365);
                TWK.A1A(twkA0Y, this, C56521SCc.class, -446003354, -827838883);
                TWK.A1B(twkA0Y, this, C56521SCc.class, -116184238, -827838883);
                cls = C56524SCg.class;
                i = -290780365;
                str = "FaceBox";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -269321458:
                twkA0Y = SCP.A0K(this);
                cls = C56524SCg.class;
                i = -269321458;
                str = "DelightAtRange";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -266244264:
                i3 = -266244264;
                scpA00 = A00(A01(this, this), -266244264);
                cls3 = C56524SCg.class;
                str2 = "AssociatedAdgroupsEdge";
                treeA1S = scpA00.A1S(str2, cls3, i3);
                return (BaseModelWithTree) treeA1S;
            case -218251728:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -218251728);
                BaseModel.A05(twkA0Y, this);
                cls = C56524SCg.class;
                i = -218251728;
                str = "EditHistoryConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -177132365:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, -177132365);
                TWK.A0x(scpA0m, this, 3355);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = -177132365;
                treeA1S = scpA0m.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case -135014883:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -135014883);
                BaseModel.A05(twkA0Y, this);
                cls = C56524SCg.class;
                i = -135014883;
                str = "EligiblePagesToJoinGroupConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -34638537:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -34638537);
                TWK.A11(twkA0Y, this, 106079);
                TWK.A19(twkA0Y, this, C56524SCg.class, -1002886428, -383319730);
                cls = C56524SCg.class;
                i = -34638537;
                str = "AdPDCurveSet";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -10147892:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), -10147892);
                TWK.A14(twkA0Y, this, 94851343);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, -1527972752);
                cls = C56524SCg.class;
                i = -10147892;
                str = "EventToChildEventsConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 57527406:
                i3 = 57527406;
                scpA00 = A00(A01(this, this), 57527406);
                cls3 = C56524SCg.class;
                str2 = "FBBloksRootComponent";
                treeA1S = scpA00.A1S(str2, cls3, i3);
                return (BaseModelWithTree) treeA1S;
            case 71081503:
                twkA0Y = SCP.A08(this);
                cls = C56524SCg.class;
                i = 71081503;
                str = "Asset3DEncoding";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 115014596:
                twkA0Y = SCP.A0V(this);
                cls = C56524SCg.class;
                i = 115014596;
                str = "FeedBackendData";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 143832812:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 143832812);
                TWK.A17(twkA0Y, this, -387566431);
                SCP.A0a(twkA0Y, this, 3226745);
                TWK.A0x(twkA0Y, this, -2060497896);
                cls = C56524SCg.class;
                i = 143832812;
                str = "AboutContextItem";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 146748266:
                twkA0Y = SCP.A06(this);
                cls = C56524SCg.class;
                i = 146748266;
                str = "AlbumsConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 199770217:
                twkA0Y = SCP.A0E(this);
                cls = C56524SCg.class;
                i = 199770217;
                str = "Comment";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 233203638:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 233203638);
                twkA0Y.A1Z(A0W(), -1298275357);
                TWK.A14(twkA0Y, this, -1106363674);
                TWK.A0u(twkA0Y, this, -1019779949);
                cls = C56524SCg.class;
                i = 233203638;
                str = "ComposedEntityAtRange";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 244213951:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 244213951);
                TWK.A11(twkA0Y, this, -2060497896);
                TWK.A0x(twkA0Y, this, 110371416);
                cls = C56524SCg.class;
                i = 244213951;
                str = "CustomStickerNuxContent";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 300819792:
                i3 = 300819792;
                scpA00 = A00(A01(this, this), 300819792);
                cls3 = C56524SCg.class;
                str2 = "AppStoreApplication";
                treeA1S = scpA00.A1S(str2, cls3, i3);
                return (BaseModelWithTree) treeA1S;
            case 316518410:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 316518410);
                TWK.A0v(twkA0Y, this, 1842499411);
                TWK.A15(twkA0Y, this, -350060784);
                cls = C56524SCg.class;
                i = 316518410;
                str = "CollectionDesignConfig";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 330632207:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 330632207);
                TWK.A15(twkA0Y, this, -944669532);
                cls = C56524SCg.class;
                i = 330632207;
                str = "EntGKCheck";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 419573620:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 419573620);
                TWK.A11(twkA0Y, this, 106079);
                TWK.A0t(twkA0Y, this, 111972721);
                cls = C56524SCg.class;
                i = 419573620;
                str = "AttachmentProperty";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 440488121:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 440488121);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, 1575959993);
                cls = C56524SCg.class;
                i = 440488121;
                str = "ContextualCommentRelevantContextualRepliesConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 468792574:
                twkA0Y = SCP.A09(this);
                cls = C56524SCg.class;
                i = 468792574;
                str = "AudioAsset";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 482887193:
                return SCP.A03(this).A1w();
            case 485016088:
                twkA0Y = SCP.A0A(this);
                cls = C56524SCg.class;
                i = 485016088;
                str = "BoostedComponent";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 503361237:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 503361237);
                TWK.A0p(twkA0Y, this);
                TWK.A19(twkA0Y, this, C56524SCg.class, 3560248, 1275358346);
                cls = C56524SCg.class;
                i = 503361237;
                str = "AYMTChannel";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 593159411:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 593159411);
                TWK.A1B(twkA0Y, this, C56524SCg.class, -1422950858, -1364356904);
                cls = C56524SCg.class;
                i = 593159411;
                str = "BloksRootAction";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 595577145:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 595577145);
                TWK.A19(twkA0Y, this, C56524SCg.class, 96356950, -266244264);
                cls = C56524SCg.class;
                i = 595577145;
                str = "AssociatedAdgroupsConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 625736892:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 625736892);
                TWK.A15(twkA0Y, this, 111603192);
                cls = C56524SCg.class;
                i = 625736892;
                str = "DirectMessageThreadBucketToThreadsConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 798010489:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 798010489);
                TWK.A19(twkA0Y, this, C56521SCc.class, 104993457, -857105319);
                cls = C56524SCg.class;
                i = 798010489;
                str = "BroadcastScheduleFacepileUsersConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 880474975:
                i3 = 880474975;
                scpA00 = A00(A01(this, this), 880474975);
                cls3 = C56524SCg.class;
                str2 = "BrandedContentIntegrityContextTrigger";
                treeA1S = scpA00.A1S(str2, cls3, i3);
                return (BaseModelWithTree) treeA1S;
            case 998639053:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 998639053);
                TWK.A0x(twkA0Y, this, 1814466875);
                cls = C56524SCg.class;
                i = 998639053;
                str = "CurrencyAmount";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1048000913:
                return SCP.A0R(this).A1z();
            case 1144390673:
                twkA0Y = SCP.A0D(this);
                cls = C56524SCg.class;
                i = 1144390673;
                str = "ClickToCallInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1148491538:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1148491538);
                TWK.A14(twkA0Y, this, 99228);
                TWK.A14(twkA0Y, this, 104080000);
                TWK.A0u(twkA0Y, this, 3704893);
                cls = C56524SCg.class;
                i = 1148491538;
                str = "Date";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1187412608:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1187412608);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, 1306304894);
                cls = C56524SCg.class;
                i = 1187412608;
                str = "ConversationStarterOwnerBucketEdgeViewConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1250120425:
                twkA0Y = SCP.A0X(this);
                cls = C56524SCg.class;
                i = 1250120425;
                str = "FeedbackContext";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1275358346:
                twkA0Y = SCP.A02(this);
                cls = C56524SCg.class;
                i = 1275358346;
                str = "AYMTTip";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1306304894:
                twkA0Y = SCP.A0O(this);
                cls = C56524SCg.class;
                i = 1306304894;
                str = "DirectMessageThreadBucket";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1355704389:
                twkA0Y = SCP.A0J(this);
                cls = C56524SCg.class;
                i = 1355704389;
                str = "CustomFeedBackTargetFormat";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1413379967:
                SCP scpA0m3 = TWK.A0m(AbstractC56225RyY.A0k(this), this, 1413379967);
                TWK.A0p(scpA0m3, this);
                SCP.A0a(scpA0m3, this, 100313435);
                SCP.A0a(scpA0m3, this, 734993873);
                scpA0m3.A1U();
                return scpA0m3.A20();
            case 1520334619:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1520334619);
                TWK.A15(twkA0Y, this, -883413170);
                cls = C56524SCg.class;
                i = 1520334619;
                str = "EligibilityContextForBackgroundPlayback";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1537265041:
                scpA0m = SCP.A0B(this);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = 1537265041;
                treeA1S = scpA0m.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case 1555395239:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0k(this), 1555395239);
                TWK.A1B(twkA0Y, this, C56520SCa.class, 3386882, -787600294);
                cls = C56524SCg.class;
                i = 1555395239;
                str = "FeedbackFriendActionsEdge";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1575959993:
                twkA0Y = SCP.A0G(this);
                cls = C56524SCg.class;
                i = 1575959993;
                str = "ContextualComment";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1591574522:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1591574522);
                TWK.A0p(twkA0Y, this);
                TWK.A0q(twkA0Y, this);
                TWK.A0t(twkA0Y, this, 517203800);
                cls = C56524SCg.class;
                i = 1591574522;
                str = "ExploreFeed";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1596057184:
                scpA0m = TWK.A0m(AbstractC56225RyY.A0k(this), this, 1596057184);
                TWK.A17(scpA0m, this, 1615269514);
                TWK.A18(scpA0m, this, 116076);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = 1596057184;
                treeA1S = scpA0m.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case 1621018943:
                scpA0m = SCP.A0H(this);
                strA0o = TWK.A0o(scpA0m);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56524SCg.class;
                i2 = 1621018943;
                treeA1S = scpA0m.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case 1622331472:
                twkA0Y = SCP.A0P(this);
                cls = C56524SCg.class;
                i = 1622331472;
                str = "DisplayTimeBlockAppealButton";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1841460787:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1841460787);
                TWK.A19(twkA0Y, this, C56524SCg.class, 96356950, -425141331);
                cls = C56524SCg.class;
                i = 1841460787;
                str = "EventHostsConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1876003472:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1876003472);
                TWK.A11(twkA0Y, this, 688108573);
                TWK.A0y(twkA0Y, this, 253607422);
                TWK.A0x(twkA0Y, this, -214699517);
                cls = C56524SCg.class;
                i = 1876003472;
                str = "ClickToMessageOnFeedDestinationSpecificInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1914502665:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 1914502665);
                TWK.A17(twkA0Y, this, 951530617);
                TWK.A18(twkA0Y, this, -737588055);
                cls = C56524SCg.class;
                i = 1914502665;
                str = "DisplayTimeBlockAppealWarning";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1925564361:
                twkA0Y = SCP.A0U(this);
                cls = C56524SCg.class;
                i = 1925564361;
                str = "FBStoryPortalInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 2018285585:
                twkA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 2018285585);
                TWK.A11(twkA0Y, this, 1637756785);
                TWK.A0z(twkA0Y, this, 3226745);
                TWK.A0z(twkA0Y, this, -801074910);
                TWK.A0x(twkA0Y, this, -33822595);
                cls = C56524SCg.class;
                i = 2018285585;
                str = "CopyrightBannerInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 2070882041:
                SCP scpA0Y = SCP.A0Y(AbstractC56225RyY.A0k(this), 2070882041);
                TWK.A0x(scpA0Y, this, 1502950793);
                treeA1S = scpA0Y.A1S("BloksBundle", C56524SCg.class, 2070882041);
                return (BaseModelWithTree) treeA1S;
            case 2111995455:
                twkA0Y = SCP.A0L(this);
                cls = C56524SCg.class;
                i = 2111995455;
                str = "DelightsAnimation";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            default:
                return null;
        }
    }

    public final GraphQLEntity A0W() {
        return (GraphQLEntity) A0M(GraphQLEntity.class, -1298275357, 440617967);
    }

    public final GraphQLFeedback A0X() {
        return (GraphQLFeedback) A0M(GraphQLFeedback.class, -191501435, -1096498488);
    }

    @Deprecated
    public final SCV A0Y(int i) {
        return (SCV) A0L(i);
    }

    @Override // com.facebook.graphservice.tree.TreeJNI
    public boolean equals(Object obj) {
        String strA0S;
        String strA0T;
        GraphQLFeedback graphQLFeedbackA0X;
        String strA0T2;
        GraphQLFeedback graphQLFeedbackA0X2;
        GraphQLFeedback graphQLFeedbackA0X3;
        if (199770217 != this.mTypeTag) {
            return super.equals(obj);
        }
        if (!(obj instanceof C56524SCg)) {
            return false;
        }
        C56524SCg c56524SCg = (C56524SCg) obj;
        if (c56524SCg.mTypeTag != 199770217) {
            return false;
        }
        if (this == c56524SCg) {
            return true;
        }
        String strA0T3 = A0T(37109963);
        if (strA0T3 == null || (strA0S = c56524SCg.A0T(37109963)) == null) {
            BaseModelWithTree baseModelWithTreeA0K = A0K(-1354297236);
            if (baseModelWithTreeA0K != null && Objects.equal(baseModelWithTreeA0K.A0T(-538310583), "fb_comment_component_bloks_id") && (graphQLFeedbackA0X2 = A0X()) != (graphQLFeedbackA0X3 = c56524SCg.A0X())) {
                if (graphQLFeedbackA0X2 == null || graphQLFeedbackA0X3 == null) {
                    return false;
                }
                BaseModelWithTree baseModelWithTreeA0M = graphQLFeedbackA0X2.A0M(C56523SCf.class, -2043453801, 1717475186);
                BaseModelWithTree baseModelWithTreeA0M2 = graphQLFeedbackA0X3.A0M(C56523SCf.class, -2043453801, 1717475186);
                if (baseModelWithTreeA0M != baseModelWithTreeA0M2 && (baseModelWithTreeA0M == null || baseModelWithTreeA0M2 == null || !Objects.equal(baseModelWithTreeA0M.A0S(), baseModelWithTreeA0M2.A0S()))) {
                    return false;
                }
            }
            GraphQLFeedback graphQLFeedbackA0X4 = A0X();
            if (graphQLFeedbackA0X4 != null && (strA0T = graphQLFeedbackA0X4.A0T(236710015)) != null && (graphQLFeedbackA0X = c56524SCg.A0X()) != null && (strA0T2 = graphQLFeedbackA0X.A0T(236710015)) != null) {
                return Objects.equal(A02(strA0T), A02(strA0T2));
            }
            strA0T3 = A0S();
            if (strA0T3 == null || (strA0S = c56524SCg.A0S()) == null) {
                return false;
            }
        }
        return strA0T3.equals(strA0S);
    }

    @Override // com.facebook.graphql.modelutil.BaseModel, p000X.HTY, com.facebook.graphservice.tree.TreeJNI, com.facebook.graphservice.interfaces.Tree
    public final String getTypeName() {
        switch (this.mTypeTag) {
            case -2092494384:
                break;
            case -2022935311:
                break;
            case -1973568040:
                break;
            case -1964582365:
                break;
            case -1936805586:
            case -1759677061:
            case -1350144367:
            case -902203767:
            case -685391969:
            case -569523757:
            case -177132365:
            case 482887193:
            case 1413379967:
            case 1537265041:
            case 1596057184:
            case 1621018943:
                if (!isValidGraphServicesJNIModel()) {
                    break;
                } else {
                    break;
                }
            case -1904160431:
                break;
            case -1876226731:
                break;
            case -1760022620:
                break;
            case -1647873320:
                break;
            case -1610614711:
                break;
            case -1567452104:
                break;
            case -1535420939:
                break;
            case -1527972752:
                break;
            case -1516556106:
                break;
            case -1483096376:
                break;
            case -1407940443:
                break;
            case -1405413791:
                break;
            case -1364356904:
                break;
            case -1341787646:
                break;
            case -1315010290:
                break;
            case -1259693044:
                break;
            case -1192965181:
                break;
            case -1178617923:
                break;
            case -1127571216:
                break;
            case -1109976308:
                break;
            case -1089971936:
                break;
            case -1076423635:
                break;
            case -996994743:
                break;
            case -990365378:
                break;
            case -956272513:
                break;
            case -944034738:
                break;
            case -810537851:
                break;
            case -790181227:
                break;
            case -729579838:
                break;
            case -504588144:
                break;
            case -494121474:
                break;
            case -459770721:
                break;
            case -444128572:
                break;
            case -425141331:
                break;
            case -383319730:
                break;
            case -290780365:
                break;
            case -269321458:
                break;
            case -266244264:
                break;
            case -218251728:
                break;
            case -135014883:
                break;
            case -34638537:
                break;
            case -10147892:
                break;
            case 57527406:
                break;
            case 71081503:
                break;
            case 115014596:
                break;
            case 143832812:
                break;
            case 146748266:
                break;
            case 199770217:
                break;
            case 233203638:
                break;
            case 244213951:
                break;
            case 300819792:
                break;
            case 316518410:
                break;
            case 330632207:
                break;
            case 419573620:
                break;
            case 440488121:
                break;
            case 468792574:
                break;
            case 485016088:
                break;
            case 503361237:
                break;
            case 593159411:
                break;
            case 595577145:
                break;
            case 625736892:
                break;
            case 798010489:
                break;
            case 880474975:
                break;
            case 998639053:
                break;
            case 1048000913:
                break;
            case 1144390673:
                break;
            case 1148491538:
                break;
            case 1187412608:
                break;
            case 1250120425:
                break;
            case 1275358346:
                break;
            case 1306304894:
                break;
            case 1355704389:
                break;
            case 1520334619:
                break;
            case 1555395239:
                break;
            case 1575959993:
                break;
            case 1591574522:
                break;
            case 1622331472:
                break;
            case 1841460787:
                break;
            case 1876003472:
                break;
            case 1914502665:
                break;
            case 1925564361:
                break;
            case 2018285585:
                break;
            case 2070882041:
                break;
            case 2111995455:
                break;
        }
        return super.getTypeName();
    }

    @Override // com.facebook.graphservice.tree.TreeJNI
    public int hashCode() {
        Object[] objArr;
        String strA0S;
        String strA0T;
        if (199770217 != this.mTypeTag) {
            return super.hashCode();
        }
        GraphQLFeedback graphQLFeedbackA0X = A0X();
        if (graphQLFeedbackA0X == null || (strA0T = graphQLFeedbackA0X.A0T(236710015)) == null) {
            objArr = new Object[1];
            strA0S = A0S();
        } else {
            objArr = new Object[1];
            strA0S = A02(strA0T);
        }
        objArr[0] = strA0S;
        return Arrays.hashCode(objArr);
    }
}
