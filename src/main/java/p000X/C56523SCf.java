package p000X;

import android.util.SparseArray;
import com.facebook.graphql.model.GraphQLStory;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.graphql.modelutil.BaseModel;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.graphservice.factory.GraphQLServiceFactory;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;

/* renamed from: X.SCf */
/* loaded from: classes11.dex */
public final class C56523SCf extends BaseModelWithTree implements InterfaceC39431ne {
    public C56523SCf(int i, int[] iArr) {
        super(i, iArr);
    }

    public static SCO A00(TreeJNI treeJNI, int i) {
        SCO sco = new SCO(treeJNI, i);
        sco.A1U();
        return sco;
    }

    public static C56523SCf A01(C56523SCf c56523SCf, TreeJNI treeJNI) {
        if (treeJNI.isValidGraphServicesJNIModel()) {
            return c56523SCf;
        }
        return null;
    }

    @Override // com.facebook.graphql.modelutil.BaseModelWithTree
    public /* bridge */ /* synthetic */ BaseModelWithTree A0H() {
        TWK twkA0Y;
        Class<C56523SCf> cls;
        int i;
        String str;
        SCO scoA0k;
        String strA0o;
        Class<C56523SCf> cls2;
        int i2;
        int i3;
        SCO scoA00;
        Class<C56523SCf> cls3;
        String str2;
        Tree treeA1T;
        UB1 ub1NewTreeBuilder;
        int i4;
        SCO scoA0k2;
        int i5;
        switch (this.mTypeTag) {
            case -2123090903:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -2123090903);
                TWK.A0q(twkA0Y, this);
                TWK.A18(twkA0Y, this, 116076);
                cls = C56523SCf.class;
                i = -2123090903;
                str = "Icon";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -2105737026:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -2105737026);
                TWK.A11(twkA0Y, this, 3556653);
                twkA0Y.A1t((SVS) A0P(SVS.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3575610), 3575610);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = -2105737026;
                str = "GroupEnforcementViolationStatsComet";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -2091554890:
                i3 = -2091554890;
                scoA00 = A00(A01(this, this), -2091554890);
                cls3 = C56523SCf.class;
                str2 = "LeadGenThankYouPage";
                treeA1T = scoA00.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case -2046399982:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -2046399982);
                twkA0Y.A1t((EnumC56773SVh) A0P(EnumC56773SVh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 494732324), 494732324);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = -2046399982;
                str = "LiveVirtualEventInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -2021705568:
                i4 = -2021705568;
                scoA0k2 = TWK.A0k(AbstractC56225RyY.A0i(this), this, -2021705568);
                i5 = 1994016017;
                TWK.A0x(scoA0k2, this, i5);
                String strA0o2 = TWK.A0o(scoA0k2);
                AbstractC56225RyY.A1G(strA0o2);
                treeA1T = scoA0k2.A1T(strA0o2, C56523SCf.class, i4);
                return (BaseModelWithTree) treeA1T;
            case -1999494651:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1999494651);
                TWK.A0p(twkA0Y, this);
                TWK.A0x(twkA0Y, this, 3373707);
                cls = C56523SCf.class;
                i = -1999494651;
                str = "LiveDestinationInterest";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1967147955:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1967147955);
                TWK.A19(twkA0Y, this, C56523SCf.class, 96356950, -1223419698);
                cls = C56523SCf.class;
                i = -1967147955;
                str = "FollowUpFeedUnitsConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1928343575:
                C56523SCf c56523SCfA0i = AbstractC56225RyY.A0i(this);
                new SparseArray(8);
                SparseArray sparseArray = new SparseArray(8);
                sparseArray.put(-2073950043, getTypeName());
                SparseArray sparseArrayClone = sparseArray.clone();
                String strA04 = BaseModel.A04(sparseArray, sparseArrayClone);
                AbstractC56225RyY.A1G(strA04);
                GraphQLServiceFactory graphQLServiceFactoryA00 = C58482jf.A00();
                if (c56523SCfA0i != null) {
                    ub1NewTreeBuilder = graphQLServiceFactoryA00.newTreeBuilder(strA04, TreeBuilderJNI.class, 0, c56523SCfA0i);
                } else {
                    for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                        int iKeyAt = sparseArray.keyAt(i6);
                        sparseArrayClone.put(iKeyAt, sparseArray.get(iKeyAt));
                    }
                    ub1NewTreeBuilder = graphQLServiceFactoryA00.newTreeBuilder(strA04);
                }
                treeA1T = ub1NewTreeBuilder.getResult(C56523SCf.class, -1928343575);
                return (BaseModelWithTree) treeA1T;
            case -1869465652:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1869465652);
                TWK.A11(twkA0Y, this, -1724546052);
                TWK.A0x(twkA0Y, this, 110371416);
                cls = C56523SCf.class;
                i = -1869465652;
                str = "GroupAskAdminToPostAcceptPendingDialog";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1822061582:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1822061582);
                TWK.A1B(twkA0Y, this, C56521SCc.class, -1429847026, -857105319);
                cls = C56523SCf.class;
                i = -1822061582;
                str = "GroupNavigationInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1806029636:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1806029636);
                BaseModel.A05(twkA0Y, this);
                cls = C56523SCf.class;
                i = -1806029636;
                str = "FeedbackUnifiedReactorsConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1763916367:
                twkA0Y = SCO.A0C(this);
                cls = C56523SCf.class;
                i = -1763916367;
                str = "GroupMembership";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1723273906:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1723273906);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, 482887193);
                cls = C56523SCf.class;
                i = -1723273906;
                str = "ImportantReactorsConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1712381816:
                twkA0Y = SCO.A0O(this);
                cls = C56523SCf.class;
                i = -1712381816;
                str = "LeadGenContextPage";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1552901595:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1552901595);
                TWK.A11(twkA0Y, this, -877823864);
                TWK.A11(twkA0Y, this, -597985916);
                TWK.A0x(twkA0Y, this, 3556653);
                cls = C56523SCf.class;
                i = -1552901595;
                str = "IdentityBadge";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1489492388:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1489492388);
                TWK.A1B(twkA0Y, this, C56522SCd.class, -344003329, 1206575380);
                cls = C56523SCf.class;
                i = -1489492388;
                str = "GroupNativeTemplatesActions";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1414323348:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1414323348);
                TWK.A11(twkA0Y, this, 1265525146);
                TWK.A11(twkA0Y, this, 1386692239);
                TWK.A0x(twkA0Y, this, 3373707);
                cls = C56523SCf.class;
                i = -1414323348;
                str = "LeadGenDependentQuestionStaticInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1376756022:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1376756022);
                TWK.A16(twkA0Y, this, 1159980532);
                TWK.A0x(twkA0Y, this, 1481071862);
                cls = C56523SCf.class;
                i = -1376756022;
                str = "LeadGenPhoneNumberValidationExemption";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1321534887:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1321534887);
                twkA0Y.A1t((SVZ) A0P(SVZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1231659051), 1231659051);
                TWK.A0t(twkA0Y, this, 281035123);
                cls = C56523SCf.class;
                i = -1321534887;
                str = "IAWExtensionInfoEntry";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1272250096:
                twkA0Y = SCO.A01(this);
                cls = C56523SCf.class;
                i = -1272250096;
                str = "FocusedImage";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1223419698:
                twkA0Y = SCO.A03(this);
                cls = C56523SCf.class;
                i = -1223419698;
                str = "FollowUpFeedUnitsEdge";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1198592389:
                twkA0Y = SCO.A0A(this);
                cls = C56523SCf.class;
                i = -1198592389;
                str = "GroupFeedSortingSwitcher";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1165848237:
                twkA0Y = SCO.A0I(this);
                cls = C56523SCf.class;
                i = -1165848237;
                str = "InlineStyleAtRange";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1151910554:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1151910554);
                TWK.A0p(twkA0Y, this);
                TWK.A1A(twkA0Y, this, C56523SCf.class, 1903483936, 2106356367);
                TWK.A0x(twkA0Y, this, 1663147559);
                cls = C56523SCf.class;
                i = -1151910554;
                str = "InstantArticle";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1118489746:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1118489746);
                TWK.A11(twkA0Y, this, 3556653);
                twkA0Y.A1t((SVV) A0P(SVV.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3575610), 3575610);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = -1118489746;
                str = "GroupsContentModerationMemberStat";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1088509825:
                twkA0Y = SCO.A06(this);
                cls = C56523SCf.class;
                i = -1088509825;
                str = "GeoRectangle";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1039603140:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1039603140);
                TWK.A11(twkA0Y, this, -1367074078);
                TWK.A0v(twkA0Y, this, 1434242890);
                TWK.A15(twkA0Y, this, -2104192335);
                cls = C56523SCf.class;
                i = -1039603140;
                str = "GroupMallAdsEducationInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1034094619:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1034094619);
                TWK.A12(twkA0Y, this, -1298293018);
                TWK.A14(twkA0Y, this, -1886225454);
                TWK.A0u(twkA0Y, this, -1383231969);
                cls = C56523SCf.class;
                i = -1034094619;
                str = "InstreamExtraConfig";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1009859364:
                i4 = -1009859364;
                scoA0k2 = TWK.A0k(AbstractC56225RyY.A0i(this), this, -1009859364);
                i5 = -417040372;
                TWK.A0x(scoA0k2, this, i5);
                String strA0o22 = TWK.A0o(scoA0k2);
                AbstractC56225RyY.A1G(strA0o22);
                treeA1T = scoA0k2.A1T(strA0o22, C56523SCf.class, i4);
                return (BaseModelWithTree) treeA1T;
            case -903898370:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -903898370);
                TWK.A0x(twkA0Y, this, 2026060306);
                cls = C56523SCf.class;
                i = -903898370;
                str = "GroupReportRoleActionLink";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -878166325:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -878166325);
                TWK.A17(twkA0Y, this, 306690206);
                TWK.A0v(twkA0Y, this, 1463717670);
                TWK.A0v(twkA0Y, this, -1128169708);
                TWK.A0x(twkA0Y, this, 141812505);
                cls = C56523SCf.class;
                i = -878166325;
                str = "LeadGenLegalContentCheckbox";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -865065118:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -865065118);
                TWK.A11(twkA0Y, this, 3029410);
                TWK.A11(twkA0Y, this, -1759410662);
                TWK.A0x(twkA0Y, this, 110371416);
                cls = C56523SCf.class;
                i = -865065118;
                str = "LeadGenPostSubmissionCheckScreen";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -832834223:
                twkA0Y = SCQ.A0c(AbstractC56225RyY.A0i(this), -832834223);
                TWK.A12(twkA0Y, this, -1439978388);
                TWK.A12(twkA0Y, this, 137365935);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = -832834223;
                str = "Location";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -815306333:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -815306333);
                TWK.A14(twkA0Y, this, 94851343);
                TWK.A19(twkA0Y, this, C56523SCf.class, 96356950, 2082840380);
                cls = C56523SCf.class;
                i = -815306333;
                str = "FriendsWhoLikeConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -763314349:
                i3 = -763314349;
                scoA00 = A00(A01(this, this), -763314349);
                cls3 = C56523SCf.class;
                str2 = "LeadGenCallBackAdInfo";
                treeA1T = scoA00.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case -758502372:
                twkA0Y = SCO.A0T(this);
                cls = C56523SCf.class;
                i = -758502372;
                str = "LeadGenNativeFormRoutingInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -747150394:
                twkA0Y = SCO.A02(this);
                cls = C56523SCf.class;
                i = -747150394;
                str = "FocusedPhoto";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -727357811:
                twkA0Y = SCO.A04(this);
                cls = C56523SCf.class;
                i = -727357811;
                str = "FunFactPrompt";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -677607499:
                twkA0Y = SCO.A0J(this);
                cls = C56523SCf.class;
                i = -677607499;
                str = "InlineSurveyStoryActionLink";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -648329743:
                scoA0k = SCO.A0B(this);
                strA0o = TWK.A0o(scoA0k);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56523SCf.class;
                i2 = -648329743;
                treeA1T = scoA0k.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -624790591:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -624790591);
                TWK.A0t(twkA0Y, this, 110371416);
                cls = C56523SCf.class;
                i = -624790591;
                str = "GroupSnippet";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -589997300:
                twkA0Y = SCO.A0G(this);
                cls = C56523SCf.class;
                i = -589997300;
                str = "InformTreatmentViewModel";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -439078972:
                twkA0Y = SCO.A0U(this);
                cls = C56523SCf.class;
                i = -439078972;
                str = "LeadGenPostSubmissionCheckConfigScreen";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -324105364:
                i3 = -324105364;
                scoA00 = A00(A01(this, this), -324105364);
                cls3 = C56523SCf.class;
                str2 = "LiveVideoRehearsalInfo";
                treeA1T = scoA00.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case -273380876:
                scoA0k = SCO.A0N(this);
                strA0o = TWK.A0o(scoA0k);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56523SCf.class;
                i2 = -273380876;
                treeA1T = scoA0k.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -106843511:
                twkA0Y = SCO.A0W(this);
                cls = C56523SCf.class;
                i = -106843511;
                str = "LeadGenQuotePriceTextData";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -26176325:
                twkA0Y = SCO.A0F(this);
                cls = C56523SCf.class;
                i = -26176325;
                str = "ImageAtRange";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 44209832:
                i3 = 44209832;
                scoA00 = A00(A01(this, this), 44209832);
                cls3 = C56523SCf.class;
                str2 = "LinkTargetStoreData";
                treeA1T = scoA00.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case 59994420:
                twkA0Y = SCO.A08(this);
                cls = C56523SCf.class;
                i = 59994420;
                str = "Group";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 153242639:
                scoA0k = SCO.A05(this);
                strA0o = TWK.A0o(scoA0k);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56523SCf.class;
                i2 = 153242639;
                treeA1T = scoA0k.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 153492059:
                twkA0Y = SCO.A0V(this);
                cls = C56523SCf.class;
                i = 153492059;
                str = "LeadGenQualityAdUnit";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 162951166:
                twkA0Y = SCO.A0M(this);
                cls = C56523SCf.class;
                i = 162951166;
                str = "InstreamVideoAdBreak";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 184927522:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 184927522);
                TWK.A11(twkA0Y, this, -1745040396);
                TWK.A18(twkA0Y, this, 2082485045);
                cls = C56523SCf.class;
                i = 184927522;
                str = "InformTreatmentLearnMoreViewModel";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 219492346:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 219492346);
                TWK.A11(twkA0Y, this, 1775846958);
                TWK.A1B(twkA0Y, this, C56523SCf.class, 1963806136, 1478880094);
                cls = C56523SCf.class;
                i = 219492346;
                str = "GroupHashtagWithDisplayString";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 264703363:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 264703363);
                TWK.A0q(twkA0Y, this);
                TWK.A0w(twkA0Y, this, 1782764648);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = 264703363;
                str = "InstagramUserV2";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 319803632:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 319803632);
                TWK.A11(twkA0Y, this, -340323263);
                TWK.A0x(twkA0Y, this, -2118185013);
                cls = C56523SCf.class;
                i = 319803632;
                str = "LeadGenPostThankYouCustomContent";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 329257907:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 329257907);
                BaseModel.A05(twkA0Y, this);
                cls = C56523SCf.class;
                i = 329257907;
                str = "LikersOfContentConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 342223236:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 342223236);
                TWK.A15(twkA0Y, this, 548718735);
                cls = C56523SCf.class;
                i = 342223236;
                str = "InstreamTapAds";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 398225996:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 398225996);
                TWK.A19(twkA0Y, this, C56523SCf.class, 104993457, -624790591);
                cls = C56523SCf.class;
                i = 398225996;
                str = "GroupSnippetsConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 422913742:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 422913742);
                TWK.A0u(twkA0Y, this, -2023389329);
                cls = C56523SCf.class;
                i = 422913742;
                str = "GroupCommerceProductItemPotentialBuyersConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 439964565:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 439964565);
                TWK.A11(twkA0Y, this, -1367074078);
                TWK.A0v(twkA0Y, this, 1434242890);
                TWK.A0y(twkA0Y, this, 550023747);
                TWK.A15(twkA0Y, this, -2104192335);
                cls = C56523SCf.class;
                i = 439964565;
                str = "FullIndexEducationInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 464552352:
                i3 = 464552352;
                scoA00 = A00(A01(this, this), 464552352);
                cls3 = C56523SCf.class;
                str2 = "LocalPivot";
                treeA1T = scoA00.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case 516467355:
                twkA0Y = SCO.A0K(this);
                cls = C56523SCf.class;
                i = 516467355;
                str = "InspirationsCustomFont";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 578088555:
                twkA0Y = SCO.A0X(this);
                cls = C56523SCf.class;
                i = 578088555;
                str = "LinkOpenActionLink";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 604211332:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 604211332);
                twkA0Y.A1t((SW8) A0P(SW8.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 375833953), 375833953);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = 604211332;
                str = "FeedbackMessageAction";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 678248343:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 678248343);
                TWK.A0x(twkA0Y, this, -1681546198);
                cls = C56523SCf.class;
                i = 678248343;
                str = "GamesInstantPlayStyleInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 826394684:
                twkA0Y = SCO.A0H(this);
                cls = C56523SCf.class;
                i = 826394684;
                str = "InlineActivity";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 827089475:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 827089475);
                TWK.A19(twkA0Y, this, C56523SCf.class, -1434478500, -439078972);
                cls = C56523SCf.class;
                i = 827089475;
                str = "LeadGenPostSubmissionCheckConfig";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 830230794:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 830230794);
                TWK.A11(twkA0Y, this, -391211750);
                TWK.A1B(twkA0Y, this, C56523SCf.class, 1960434964, 1502088776);
                cls = C56523SCf.class;
                i = 830230794;
                str = "GroupPostInsights";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 853965893:
                i3 = 853965893;
                scoA00 = A00(A01(this, this), 853965893);
                cls3 = C56523SCf.class;
                str2 = "IntegrityContextImageContextTrigger";
                treeA1T = scoA00.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case 876287505:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 876287505);
                TWK.A0p(twkA0Y, this);
                TWK.A1B(twkA0Y, this, C56522SCd.class, 3344108, -493292361);
                cls = C56523SCf.class;
                i = 876287505;
                str = "HotspotEffect";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 884436645:
                twkA0Y = SCO.A09(this);
                cls = C56523SCf.class;
                i = 884436645;
                str = "GroupCommentInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 907417532:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 907417532);
                TWK.A0p(twkA0Y, this);
                TWK.A1B(twkA0Y, this, GraphQLStory.class, 109770997, -541423194);
                cls = C56523SCf.class;
                i = 907417532;
                str = "GroupCommerceProductItem";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1054682295:
                scoA0k = SCO.A0E(this);
                strA0o = TWK.A0o(scoA0k);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56523SCf.class;
                i2 = 1054682295;
                treeA1T = scoA0k.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 1064171795:
                twkA0Y = SCO.A0R(this);
                cls = C56523SCf.class;
                i = 1064171795;
                str = "LeadGenInfoFieldData";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1127008570:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1127008570);
                TWK.A0v(twkA0Y, this, 1442693436);
                TWK.A0v(twkA0Y, this, 1959280821);
                TWK.A0v(twkA0Y, this, -1646188531);
                TWK.A15(twkA0Y, this, -1146454968);
                cls = C56523SCf.class;
                i = 1127008570;
                str = "LeadGenFormExperienceExperiment";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1258378332:
                twkA0Y = SCO.A0Q(this);
                cls = C56523SCf.class;
                i = 1258378332;
                str = "LeadGenDeepLinkUserStatus";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1261774110:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1261774110);
                TWK.A0p(twkA0Y, this);
                TWK.A0v(twkA0Y, this, -87093038);
                TWK.A0x(twkA0Y, this, 3373707);
                cls = C56523SCf.class;
                i = 1261774110;
                str = "GroupPostTag";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1272630876:
                twkA0Y = SCO.A0S(this);
                cls = C56523SCf.class;
                i = 1272630876;
                str = "LeadGenLegalContent";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1292144731:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1292144731);
                TWK.A19(twkA0Y, this, C56523SCf.class, 104993457, 826394684);
                cls = C56523SCf.class;
                i = 1292144731;
                str = "InlineActivitiesConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1294502747:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1294502747);
                TWK.A14(twkA0Y, this, 94851343);
                TWK.A19(twkA0Y, this, C56521SCc.class, 104993457, -857105319);
                cls = C56523SCf.class;
                i = 1294502747;
                str = "GroupMemberProfilesConnection";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1313093494:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1313093494);
                TWK.A11(twkA0Y, this, 1636184324);
                twkA0Y.A1t((PgW) A0P(PgW.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1386692239), 1386692239);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = 1313093494;
                str = "LeadGenErrorNode";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1355694094:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1355694094);
                TWK.A11(twkA0Y, this, -196041627);
                TWK.A0x(twkA0Y, this, 116079);
                cls = C56523SCf.class;
                i = 1355694094;
                str = "GiphyStickerImage";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1436655048:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1436655048);
                TWK.A19(twkA0Y, this, GraphQLTextWithEntities.class, 92313602, -618821372);
                cls = C56523SCf.class;
                i = 1436655048;
                str = "GraphSearchSnippet";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1478880094:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1478880094);
                TWK.A0p(twkA0Y, this);
                TWK.A0v(twkA0Y, this, -524107635);
                TWK.A0x(twkA0Y, this, 114586);
                cls = C56523SCf.class;
                i = 1478880094;
                str = "GroupHashtag";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1502088776:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1502088776);
                TWK.A0u(twkA0Y, this, 110549828);
                cls = C56523SCf.class;
                i = 1502088776;
                str = "GroupPostInsightsMetric";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1554779868:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1554779868);
                TWK.A11(twkA0Y, this, 134243535);
                TWK.A0x(twkA0Y, this, 3373707);
                cls = C56523SCf.class;
                i = 1554779868;
                str = "LanguageDialect";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1577384830:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1577384830);
                TWK.A0v(twkA0Y, this, 1462773001);
                TWK.A15(twkA0Y, this, -57559218);
                cls = C56523SCf.class;
                i = 1577384830;
                str = "LiveVideoLiveWithEligibility";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1625591094:
                twkA0Y = SCO.A0P(this);
                cls = C56523SCf.class;
                i = 1625591094;
                str = "LeadGenData";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1647723330:
                scoA0k = TWK.A0k(AbstractC56225RyY.A0i(this), this, 1647723330);
                TWK.A0p(scoA0k, this);
                TWK.A0w(scoA0k, this, 100313435);
                scoA0k.A1U();
                strA0o = TWK.A0o(scoA0k);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56523SCf.class;
                i2 = 1647723330;
                treeA1T = scoA0k.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 1675042897:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1675042897);
                TWK.A14(twkA0Y, this, -2107390546);
                TWK.A0p(twkA0Y, this);
                TWK.A0q(twkA0Y, this);
                TWK.A0w(twkA0Y, this, 1782764648);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = 1675042897;
                str = "Game";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1717475186:
                twkA0Y = SCO.A00(this);
                cls = C56523SCf.class;
                i = 1717475186;
                str = "FeedbackReactionInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1894372869:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1894372869);
                TWK.A11(twkA0Y, this, 954925063);
                TWK.A11(twkA0Y, this, -872779225);
                TWK.A11(twkA0Y, this, -340323263);
                TWK.A18(twkA0Y, this, 1244415298);
                cls = C56523SCf.class;
                i = 1894372869;
                str = "IceBreakerMessage";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1941938020:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1941938020);
                TWK.A19(twkA0Y, this, C56523SCf.class, -258339049, -1321534887);
                cls = C56523SCf.class;
                i = 1941938020;
                str = "IAWLoadingStateExtension";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 2018676732:
                twkA0Y = SCO.A0D(this);
                cls = C56523SCf.class;
                i = 2018676732;
                str = "GroupsPendingPostMetadata";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 2057041437:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 2057041437);
                TWK.A0z(twkA0Y, this, 1607416135);
                TWK.A0z(twkA0Y, this, 1341572638);
                TWK.A0z(twkA0Y, this, -2136197959);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = 2057041437;
                str = "InstreamAdsNativeTemplateViews";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 2082840380:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 2082840380);
                TWK.A1B(twkA0Y, this, C56521SCc.class, 3386882, -1885602147);
                cls = C56523SCf.class;
                i = 2082840380;
                str = "FriendsWhoLikeEdge";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 2102261621:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 2102261621);
                TWK.A11(twkA0Y, this, -1152584517);
                TWK.A1C(twkA0Y, this, C56523SCf.class, 42315621, 2102261621);
                TWK.A0x(twkA0Y, this, 111972721);
                cls = C56523SCf.class;
                i = 2102261621;
                str = "LeadGenDependentQuestionDynamicInfo";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 2106356367:
                twkA0Y = SCO.A0L(this);
                cls = C56523SCf.class;
                i = 2106356367;
                str = "InstantArticleVersion";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 2145211222:
                twkA0Y = SCO.A07(this);
                cls = C56523SCf.class;
                i = 2145211222;
                str = "GraphSearchResultDecoration";
                treeA1T = twkA0Y.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            default:
                return null;
        }
    }

    @Override // com.facebook.graphql.modelutil.BaseModelWithTree
    public /* bridge */ /* synthetic */ BaseModelWithTree A0I() {
        TWK twkA0Y;
        Class<C56523SCf> cls;
        int i;
        String str;
        SCO scoA0k;
        String strA0o;
        Class<C56523SCf> cls2;
        int i2;
        int i3;
        SCO scoA00;
        Class<C56523SCf> cls3;
        String str2;
        Tree treeA1S;
        UB1 ub1NewTreeBuilder;
        int i4;
        SCO scoA0k2;
        int i5;
        switch (this.mTypeTag) {
            case -2123090903:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -2123090903);
                TWK.A0q(twkA0Y, this);
                TWK.A18(twkA0Y, this, 116076);
                cls = C56523SCf.class;
                i = -2123090903;
                str = "Icon";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -2105737026:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -2105737026);
                TWK.A11(twkA0Y, this, 3556653);
                twkA0Y.A1t((SVS) A0P(SVS.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3575610), 3575610);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = -2105737026;
                str = "GroupEnforcementViolationStatsComet";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -2091554890:
                i3 = -2091554890;
                scoA00 = A00(A01(this, this), -2091554890);
                cls3 = C56523SCf.class;
                str2 = "LeadGenThankYouPage";
                treeA1S = scoA00.A1S(str2, cls3, i3);
                return (BaseModelWithTree) treeA1S;
            case -2046399982:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -2046399982);
                twkA0Y.A1t((EnumC56773SVh) A0P(EnumC56773SVh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 494732324), 494732324);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = -2046399982;
                str = "LiveVirtualEventInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -2021705568:
                i4 = -2021705568;
                scoA0k2 = TWK.A0k(AbstractC56225RyY.A0i(this), this, -2021705568);
                i5 = 1994016017;
                TWK.A0x(scoA0k2, this, i5);
                String strA0o2 = TWK.A0o(scoA0k2);
                AbstractC56225RyY.A1G(strA0o2);
                treeA1S = scoA0k2.A1S(strA0o2, C56523SCf.class, i4);
                return (BaseModelWithTree) treeA1S;
            case -1999494651:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1999494651);
                TWK.A0p(twkA0Y, this);
                TWK.A0x(twkA0Y, this, 3373707);
                cls = C56523SCf.class;
                i = -1999494651;
                str = "LiveDestinationInterest";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1967147955:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1967147955);
                TWK.A19(twkA0Y, this, C56523SCf.class, 96356950, -1223419698);
                cls = C56523SCf.class;
                i = -1967147955;
                str = "FollowUpFeedUnitsConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1928343575:
                C56523SCf c56523SCfA0i = AbstractC56225RyY.A0i(this);
                new SparseArray(8);
                SparseArray sparseArray = new SparseArray(8);
                sparseArray.put(-2073950043, getTypeName());
                SparseArray sparseArrayClone = sparseArray.clone();
                String strA04 = BaseModel.A04(sparseArray, sparseArrayClone);
                AbstractC56225RyY.A1G(strA04);
                GraphQLServiceFactory graphQLServiceFactoryA00 = C58482jf.A00();
                if (c56523SCfA0i != null) {
                    ub1NewTreeBuilder = graphQLServiceFactoryA00.newTreeBuilder(strA04, TreeBuilderJNI.class, 0, c56523SCfA0i);
                } else {
                    for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                        int iKeyAt = sparseArray.keyAt(i6);
                        sparseArrayClone.put(iKeyAt, sparseArray.get(iKeyAt));
                    }
                    ub1NewTreeBuilder = graphQLServiceFactoryA00.newTreeBuilder(strA04);
                }
                treeA1S = ub1NewTreeBuilder.getResult(C56523SCf.class, -1928343575);
                return (BaseModelWithTree) treeA1S;
            case -1869465652:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1869465652);
                TWK.A11(twkA0Y, this, -1724546052);
                TWK.A0x(twkA0Y, this, 110371416);
                cls = C56523SCf.class;
                i = -1869465652;
                str = "GroupAskAdminToPostAcceptPendingDialog";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1822061582:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1822061582);
                TWK.A1B(twkA0Y, this, C56521SCc.class, -1429847026, -857105319);
                cls = C56523SCf.class;
                i = -1822061582;
                str = "GroupNavigationInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1806029636:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1806029636);
                BaseModel.A05(twkA0Y, this);
                cls = C56523SCf.class;
                i = -1806029636;
                str = "FeedbackUnifiedReactorsConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1763916367:
                twkA0Y = SCO.A0C(this);
                cls = C56523SCf.class;
                i = -1763916367;
                str = "GroupMembership";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1723273906:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1723273906);
                TWK.A19(twkA0Y, this, C56524SCg.class, 104993457, 482887193);
                cls = C56523SCf.class;
                i = -1723273906;
                str = "ImportantReactorsConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1712381816:
                twkA0Y = SCO.A0O(this);
                cls = C56523SCf.class;
                i = -1712381816;
                str = "LeadGenContextPage";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1552901595:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1552901595);
                TWK.A11(twkA0Y, this, -877823864);
                TWK.A11(twkA0Y, this, -597985916);
                TWK.A0x(twkA0Y, this, 3556653);
                cls = C56523SCf.class;
                i = -1552901595;
                str = "IdentityBadge";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1489492388:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1489492388);
                TWK.A1B(twkA0Y, this, C56522SCd.class, -344003329, 1206575380);
                cls = C56523SCf.class;
                i = -1489492388;
                str = "GroupNativeTemplatesActions";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1414323348:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1414323348);
                TWK.A11(twkA0Y, this, 1265525146);
                TWK.A11(twkA0Y, this, 1386692239);
                TWK.A0x(twkA0Y, this, 3373707);
                cls = C56523SCf.class;
                i = -1414323348;
                str = "LeadGenDependentQuestionStaticInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1376756022:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1376756022);
                TWK.A16(twkA0Y, this, 1159980532);
                TWK.A0x(twkA0Y, this, 1481071862);
                cls = C56523SCf.class;
                i = -1376756022;
                str = "LeadGenPhoneNumberValidationExemption";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1321534887:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1321534887);
                twkA0Y.A1t((SVZ) A0P(SVZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1231659051), 1231659051);
                TWK.A0t(twkA0Y, this, 281035123);
                cls = C56523SCf.class;
                i = -1321534887;
                str = "IAWExtensionInfoEntry";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1272250096:
                twkA0Y = SCO.A01(this);
                cls = C56523SCf.class;
                i = -1272250096;
                str = "FocusedImage";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1223419698:
                twkA0Y = SCO.A03(this);
                cls = C56523SCf.class;
                i = -1223419698;
                str = "FollowUpFeedUnitsEdge";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1198592389:
                twkA0Y = SCO.A0A(this);
                cls = C56523SCf.class;
                i = -1198592389;
                str = "GroupFeedSortingSwitcher";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1165848237:
                twkA0Y = SCO.A0I(this);
                cls = C56523SCf.class;
                i = -1165848237;
                str = "InlineStyleAtRange";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1151910554:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1151910554);
                TWK.A0p(twkA0Y, this);
                TWK.A1A(twkA0Y, this, C56523SCf.class, 1903483936, 2106356367);
                TWK.A0x(twkA0Y, this, 1663147559);
                cls = C56523SCf.class;
                i = -1151910554;
                str = "InstantArticle";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1118489746:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1118489746);
                TWK.A11(twkA0Y, this, 3556653);
                twkA0Y.A1t((SVV) A0P(SVV.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3575610), 3575610);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = -1118489746;
                str = "GroupsContentModerationMemberStat";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1088509825:
                twkA0Y = SCO.A06(this);
                cls = C56523SCf.class;
                i = -1088509825;
                str = "GeoRectangle";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1039603140:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1039603140);
                TWK.A11(twkA0Y, this, -1367074078);
                TWK.A0v(twkA0Y, this, 1434242890);
                TWK.A15(twkA0Y, this, -2104192335);
                cls = C56523SCf.class;
                i = -1039603140;
                str = "GroupMallAdsEducationInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1034094619:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -1034094619);
                TWK.A12(twkA0Y, this, -1298293018);
                TWK.A14(twkA0Y, this, -1886225454);
                TWK.A0u(twkA0Y, this, -1383231969);
                cls = C56523SCf.class;
                i = -1034094619;
                str = "InstreamExtraConfig";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1009859364:
                i4 = -1009859364;
                scoA0k2 = TWK.A0k(AbstractC56225RyY.A0i(this), this, -1009859364);
                i5 = -417040372;
                TWK.A0x(scoA0k2, this, i5);
                String strA0o22 = TWK.A0o(scoA0k2);
                AbstractC56225RyY.A1G(strA0o22);
                treeA1S = scoA0k2.A1S(strA0o22, C56523SCf.class, i4);
                return (BaseModelWithTree) treeA1S;
            case -903898370:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -903898370);
                TWK.A0x(twkA0Y, this, 2026060306);
                cls = C56523SCf.class;
                i = -903898370;
                str = "GroupReportRoleActionLink";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -878166325:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -878166325);
                TWK.A17(twkA0Y, this, 306690206);
                TWK.A0v(twkA0Y, this, 1463717670);
                TWK.A0v(twkA0Y, this, -1128169708);
                TWK.A0x(twkA0Y, this, 141812505);
                cls = C56523SCf.class;
                i = -878166325;
                str = "LeadGenLegalContentCheckbox";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -865065118:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -865065118);
                TWK.A11(twkA0Y, this, 3029410);
                TWK.A11(twkA0Y, this, -1759410662);
                TWK.A0x(twkA0Y, this, 110371416);
                cls = C56523SCf.class;
                i = -865065118;
                str = "LeadGenPostSubmissionCheckScreen";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -832834223:
                twkA0Y = SCQ.A0c(AbstractC56225RyY.A0i(this), -832834223);
                TWK.A12(twkA0Y, this, -1439978388);
                TWK.A12(twkA0Y, this, 137365935);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = -832834223;
                str = "Location";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -815306333:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -815306333);
                TWK.A14(twkA0Y, this, 94851343);
                TWK.A19(twkA0Y, this, C56523SCf.class, 96356950, 2082840380);
                cls = C56523SCf.class;
                i = -815306333;
                str = "FriendsWhoLikeConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -763314349:
                i3 = -763314349;
                scoA00 = A00(A01(this, this), -763314349);
                cls3 = C56523SCf.class;
                str2 = "LeadGenCallBackAdInfo";
                treeA1S = scoA00.A1S(str2, cls3, i3);
                return (BaseModelWithTree) treeA1S;
            case -758502372:
                twkA0Y = SCO.A0T(this);
                cls = C56523SCf.class;
                i = -758502372;
                str = "LeadGenNativeFormRoutingInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -747150394:
                twkA0Y = SCO.A02(this);
                cls = C56523SCf.class;
                i = -747150394;
                str = "FocusedPhoto";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -727357811:
                twkA0Y = SCO.A04(this);
                cls = C56523SCf.class;
                i = -727357811;
                str = "FunFactPrompt";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -677607499:
                twkA0Y = SCO.A0J(this);
                cls = C56523SCf.class;
                i = -677607499;
                str = "InlineSurveyStoryActionLink";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -648329743:
                scoA0k = SCO.A0B(this);
                strA0o = TWK.A0o(scoA0k);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56523SCf.class;
                i2 = -648329743;
                treeA1S = scoA0k.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case -624790591:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), -624790591);
                TWK.A0t(twkA0Y, this, 110371416);
                cls = C56523SCf.class;
                i = -624790591;
                str = "GroupSnippet";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -589997300:
                twkA0Y = SCO.A0G(this);
                cls = C56523SCf.class;
                i = -589997300;
                str = "InformTreatmentViewModel";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -439078972:
                twkA0Y = SCO.A0U(this);
                cls = C56523SCf.class;
                i = -439078972;
                str = "LeadGenPostSubmissionCheckConfigScreen";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -324105364:
                i3 = -324105364;
                scoA00 = A00(A01(this, this), -324105364);
                cls3 = C56523SCf.class;
                str2 = "LiveVideoRehearsalInfo";
                treeA1S = scoA00.A1S(str2, cls3, i3);
                return (BaseModelWithTree) treeA1S;
            case -273380876:
                scoA0k = SCO.A0N(this);
                strA0o = TWK.A0o(scoA0k);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56523SCf.class;
                i2 = -273380876;
                treeA1S = scoA0k.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case -106843511:
                twkA0Y = SCO.A0W(this);
                cls = C56523SCf.class;
                i = -106843511;
                str = "LeadGenQuotePriceTextData";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -26176325:
                treeA1S = SCO.A0F(this).A1S("ImageAtRange", C56523SCf.class, -26176325);
                return (BaseModelWithTree) treeA1S;
            case 44209832:
                i3 = 44209832;
                scoA00 = A00(A01(this, this), 44209832);
                cls3 = C56523SCf.class;
                str2 = "LinkTargetStoreData";
                treeA1S = scoA00.A1S(str2, cls3, i3);
                return (BaseModelWithTree) treeA1S;
            case 59994420:
                twkA0Y = SCO.A08(this);
                cls = C56523SCf.class;
                i = 59994420;
                str = "Group";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 153242639:
                scoA0k = SCO.A05(this);
                strA0o = TWK.A0o(scoA0k);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56523SCf.class;
                i2 = 153242639;
                treeA1S = scoA0k.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case 153492059:
                twkA0Y = SCO.A0V(this);
                cls = C56523SCf.class;
                i = 153492059;
                str = "LeadGenQualityAdUnit";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 162951166:
                twkA0Y = SCO.A0M(this);
                cls = C56523SCf.class;
                i = 162951166;
                str = "InstreamVideoAdBreak";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 184927522:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 184927522);
                TWK.A11(twkA0Y, this, -1745040396);
                TWK.A18(twkA0Y, this, 2082485045);
                cls = C56523SCf.class;
                i = 184927522;
                str = "InformTreatmentLearnMoreViewModel";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 219492346:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 219492346);
                TWK.A11(twkA0Y, this, 1775846958);
                TWK.A1B(twkA0Y, this, C56523SCf.class, 1963806136, 1478880094);
                cls = C56523SCf.class;
                i = 219492346;
                str = "GroupHashtagWithDisplayString";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 264703363:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 264703363);
                TWK.A0q(twkA0Y, this);
                TWK.A0w(twkA0Y, this, 1782764648);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = 264703363;
                str = "InstagramUserV2";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 319803632:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 319803632);
                TWK.A11(twkA0Y, this, -340323263);
                TWK.A0x(twkA0Y, this, -2118185013);
                cls = C56523SCf.class;
                i = 319803632;
                str = "LeadGenPostThankYouCustomContent";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 329257907:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 329257907);
                BaseModel.A05(twkA0Y, this);
                cls = C56523SCf.class;
                i = 329257907;
                str = "LikersOfContentConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 342223236:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 342223236);
                TWK.A15(twkA0Y, this, 548718735);
                cls = C56523SCf.class;
                i = 342223236;
                str = "InstreamTapAds";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 398225996:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 398225996);
                TWK.A19(twkA0Y, this, C56523SCf.class, 104993457, -624790591);
                cls = C56523SCf.class;
                i = 398225996;
                str = "GroupSnippetsConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 422913742:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 422913742);
                TWK.A0u(twkA0Y, this, -2023389329);
                cls = C56523SCf.class;
                i = 422913742;
                str = "GroupCommerceProductItemPotentialBuyersConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 439964565:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 439964565);
                TWK.A11(twkA0Y, this, -1367074078);
                TWK.A0v(twkA0Y, this, 1434242890);
                TWK.A0y(twkA0Y, this, 550023747);
                TWK.A15(twkA0Y, this, -2104192335);
                cls = C56523SCf.class;
                i = 439964565;
                str = "FullIndexEducationInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 464552352:
                i3 = 464552352;
                scoA00 = A00(A01(this, this), 464552352);
                cls3 = C56523SCf.class;
                str2 = "LocalPivot";
                treeA1S = scoA00.A1S(str2, cls3, i3);
                return (BaseModelWithTree) treeA1S;
            case 516467355:
                twkA0Y = SCO.A0K(this);
                cls = C56523SCf.class;
                i = 516467355;
                str = "InspirationsCustomFont";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 578088555:
                twkA0Y = SCO.A0X(this);
                cls = C56523SCf.class;
                i = 578088555;
                str = "LinkOpenActionLink";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 604211332:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 604211332);
                twkA0Y.A1t((SW8) A0P(SW8.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 375833953), 375833953);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = 604211332;
                str = "FeedbackMessageAction";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 678248343:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 678248343);
                TWK.A0x(twkA0Y, this, -1681546198);
                cls = C56523SCf.class;
                i = 678248343;
                str = "GamesInstantPlayStyleInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 826394684:
                twkA0Y = SCO.A0H(this);
                cls = C56523SCf.class;
                i = 826394684;
                str = "InlineActivity";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 827089475:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 827089475);
                TWK.A19(twkA0Y, this, C56523SCf.class, -1434478500, -439078972);
                cls = C56523SCf.class;
                i = 827089475;
                str = "LeadGenPostSubmissionCheckConfig";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 830230794:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 830230794);
                TWK.A11(twkA0Y, this, -391211750);
                TWK.A1B(twkA0Y, this, C56523SCf.class, 1960434964, 1502088776);
                cls = C56523SCf.class;
                i = 830230794;
                str = "GroupPostInsights";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 853965893:
                i3 = 853965893;
                scoA00 = A00(A01(this, this), 853965893);
                cls3 = C56523SCf.class;
                str2 = "IntegrityContextImageContextTrigger";
                treeA1S = scoA00.A1S(str2, cls3, i3);
                return (BaseModelWithTree) treeA1S;
            case 876287505:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 876287505);
                TWK.A0p(twkA0Y, this);
                TWK.A1B(twkA0Y, this, C56522SCd.class, 3344108, -493292361);
                cls = C56523SCf.class;
                i = 876287505;
                str = "HotspotEffect";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 884436645:
                twkA0Y = SCO.A09(this);
                cls = C56523SCf.class;
                i = 884436645;
                str = "GroupCommentInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 907417532:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 907417532);
                TWK.A0p(twkA0Y, this);
                TWK.A1B(twkA0Y, this, GraphQLStory.class, 109770997, -541423194);
                cls = C56523SCf.class;
                i = 907417532;
                str = "GroupCommerceProductItem";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1054682295:
                scoA0k = SCO.A0E(this);
                strA0o = TWK.A0o(scoA0k);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56523SCf.class;
                i2 = 1054682295;
                treeA1S = scoA0k.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case 1064171795:
                twkA0Y = SCO.A0R(this);
                cls = C56523SCf.class;
                i = 1064171795;
                str = "LeadGenInfoFieldData";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1127008570:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1127008570);
                TWK.A0v(twkA0Y, this, 1442693436);
                TWK.A0v(twkA0Y, this, 1959280821);
                TWK.A0v(twkA0Y, this, -1646188531);
                TWK.A15(twkA0Y, this, -1146454968);
                cls = C56523SCf.class;
                i = 1127008570;
                str = "LeadGenFormExperienceExperiment";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1258378332:
                twkA0Y = SCO.A0Q(this);
                cls = C56523SCf.class;
                i = 1258378332;
                str = "LeadGenDeepLinkUserStatus";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1261774110:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1261774110);
                TWK.A0p(twkA0Y, this);
                TWK.A0v(twkA0Y, this, -87093038);
                TWK.A0x(twkA0Y, this, 3373707);
                cls = C56523SCf.class;
                i = 1261774110;
                str = "GroupPostTag";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1272630876:
                twkA0Y = SCO.A0S(this);
                cls = C56523SCf.class;
                i = 1272630876;
                str = "LeadGenLegalContent";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1292144731:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1292144731);
                TWK.A19(twkA0Y, this, C56523SCf.class, 104993457, 826394684);
                cls = C56523SCf.class;
                i = 1292144731;
                str = "InlineActivitiesConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1294502747:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1294502747);
                TWK.A14(twkA0Y, this, 94851343);
                TWK.A19(twkA0Y, this, C56521SCc.class, 104993457, -857105319);
                cls = C56523SCf.class;
                i = 1294502747;
                str = "GroupMemberProfilesConnection";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1313093494:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1313093494);
                TWK.A11(twkA0Y, this, 1636184324);
                twkA0Y.A1t((PgW) A0P(PgW.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1386692239), 1386692239);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = 1313093494;
                str = "LeadGenErrorNode";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1355694094:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1355694094);
                TWK.A11(twkA0Y, this, -196041627);
                TWK.A0x(twkA0Y, this, 116079);
                cls = C56523SCf.class;
                i = 1355694094;
                str = "GiphyStickerImage";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1436655048:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1436655048);
                TWK.A19(twkA0Y, this, GraphQLTextWithEntities.class, 92313602, -618821372);
                cls = C56523SCf.class;
                i = 1436655048;
                str = "GraphSearchSnippet";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1478880094:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1478880094);
                TWK.A0p(twkA0Y, this);
                TWK.A0v(twkA0Y, this, -524107635);
                TWK.A0x(twkA0Y, this, 114586);
                cls = C56523SCf.class;
                i = 1478880094;
                str = "GroupHashtag";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1502088776:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1502088776);
                TWK.A0u(twkA0Y, this, 110549828);
                cls = C56523SCf.class;
                i = 1502088776;
                str = "GroupPostInsightsMetric";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1554779868:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1554779868);
                TWK.A11(twkA0Y, this, 134243535);
                TWK.A0x(twkA0Y, this, 3373707);
                cls = C56523SCf.class;
                i = 1554779868;
                str = "LanguageDialect";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1577384830:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1577384830);
                TWK.A0v(twkA0Y, this, 1462773001);
                TWK.A15(twkA0Y, this, -57559218);
                cls = C56523SCf.class;
                i = 1577384830;
                str = "LiveVideoLiveWithEligibility";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1625591094:
                twkA0Y = SCO.A0P(this);
                cls = C56523SCf.class;
                i = 1625591094;
                str = "LeadGenData";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1647723330:
                scoA0k = TWK.A0k(AbstractC56225RyY.A0i(this), this, 1647723330);
                TWK.A0p(scoA0k, this);
                TWK.A0w(scoA0k, this, 100313435);
                scoA0k.A1U();
                strA0o = TWK.A0o(scoA0k);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56523SCf.class;
                i2 = 1647723330;
                treeA1S = scoA0k.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case 1675042897:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1675042897);
                TWK.A14(twkA0Y, this, -2107390546);
                TWK.A0p(twkA0Y, this);
                TWK.A0q(twkA0Y, this);
                TWK.A0w(twkA0Y, this, 1782764648);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = 1675042897;
                str = "Game";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1717475186:
                twkA0Y = SCO.A00(this);
                cls = C56523SCf.class;
                i = 1717475186;
                str = "FeedbackReactionInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1894372869:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1894372869);
                TWK.A11(twkA0Y, this, 954925063);
                TWK.A11(twkA0Y, this, -872779225);
                TWK.A11(twkA0Y, this, -340323263);
                TWK.A18(twkA0Y, this, 1244415298);
                cls = C56523SCf.class;
                i = 1894372869;
                str = "IceBreakerMessage";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1941938020:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 1941938020);
                TWK.A19(twkA0Y, this, C56523SCf.class, -258339049, -1321534887);
                cls = C56523SCf.class;
                i = 1941938020;
                str = "IAWLoadingStateExtension";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 2018676732:
                twkA0Y = SCO.A0D(this);
                cls = C56523SCf.class;
                i = 2018676732;
                str = "GroupsPendingPostMetadata";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 2057041437:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 2057041437);
                TWK.A0z(twkA0Y, this, 1607416135);
                TWK.A0z(twkA0Y, this, 1341572638);
                TWK.A0z(twkA0Y, this, -2136197959);
                twkA0Y.A1U();
                cls = C56523SCf.class;
                i = 2057041437;
                str = "InstreamAdsNativeTemplateViews";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 2082840380:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 2082840380);
                TWK.A1B(twkA0Y, this, C56521SCc.class, 3386882, -1885602147);
                cls = C56523SCf.class;
                i = 2082840380;
                str = "FriendsWhoLikeEdge";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 2102261621:
                twkA0Y = SCO.A0Y(AbstractC56225RyY.A0i(this), 2102261621);
                TWK.A11(twkA0Y, this, -1152584517);
                TWK.A1C(twkA0Y, this, C56523SCf.class, 42315621, 2102261621);
                TWK.A0x(twkA0Y, this, 111972721);
                cls = C56523SCf.class;
                i = 2102261621;
                str = "LeadGenDependentQuestionDynamicInfo";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 2106356367:
                twkA0Y = SCO.A0L(this);
                cls = C56523SCf.class;
                i = 2106356367;
                str = "InstantArticleVersion";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 2145211222:
                twkA0Y = SCO.A07(this);
                cls = C56523SCf.class;
                i = 2145211222;
                str = "GraphSearchResultDecoration";
                treeA1S = twkA0Y.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            default:
                return null;
        }
    }

    @Override // com.facebook.graphql.modelutil.BaseModel, p000X.HTY, com.facebook.graphservice.tree.TreeJNI, com.facebook.graphservice.interfaces.Tree
    public final String getTypeName() {
        switch (this.mTypeTag) {
            case -2123090903:
                break;
            case -2105737026:
                break;
            case -2091554890:
                break;
            case -2046399982:
                break;
            case -2021705568:
            case -1928343575:
            case -1009859364:
            case -648329743:
            case -273380876:
            case 153242639:
            case 1054682295:
            case 1647723330:
                if (!isValidGraphServicesJNIModel()) {
                    break;
                } else {
                    break;
                }
            case -1999494651:
                break;
            case -1967147955:
                break;
            case -1869465652:
                break;
            case -1822061582:
                break;
            case -1806029636:
                break;
            case -1763916367:
                break;
            case -1723273906:
                break;
            case -1712381816:
                break;
            case -1552901595:
                break;
            case -1489492388:
                break;
            case -1414323348:
                break;
            case -1376756022:
                break;
            case -1321534887:
                break;
            case -1272250096:
                break;
            case -1223419698:
                break;
            case -1198592389:
                break;
            case -1165848237:
                break;
            case -1151910554:
                break;
            case -1118489746:
                break;
            case -1088509825:
                break;
            case -1039603140:
                break;
            case -1034094619:
                break;
            case -903898370:
                break;
            case -878166325:
                break;
            case -865065118:
                break;
            case -832834223:
                break;
            case -815306333:
                break;
            case -763314349:
                break;
            case -758502372:
                break;
            case -747150394:
                break;
            case -727357811:
                break;
            case -677607499:
                break;
            case -624790591:
                break;
            case -589997300:
                break;
            case -439078972:
                break;
            case -324105364:
                break;
            case -106843511:
                break;
            case -26176325:
                break;
            case 44209832:
                break;
            case 59994420:
                break;
            case 153492059:
                break;
            case 162951166:
                break;
            case 184927522:
                break;
            case 219492346:
                break;
            case 264703363:
                break;
            case 319803632:
                break;
            case 329257907:
                break;
            case 342223236:
                break;
            case 398225996:
                break;
            case 422913742:
                break;
            case 439964565:
                break;
            case 464552352:
                break;
            case 516467355:
                break;
            case 578088555:
                break;
            case 604211332:
                break;
            case 678248343:
                break;
            case 826394684:
                break;
            case 827089475:
                break;
            case 830230794:
                break;
            case 853965893:
                break;
            case 876287505:
                break;
            case 884436645:
                break;
            case 907417532:
                break;
            case 1064171795:
                break;
            case 1127008570:
                break;
            case 1258378332:
                break;
            case 1261774110:
                break;
            case 1272630876:
                break;
            case 1292144731:
                break;
            case 1294502747:
                break;
            case 1313093494:
                break;
            case 1355694094:
                break;
            case 1436655048:
                break;
            case 1478880094:
                break;
            case 1502088776:
                break;
            case 1554779868:
                break;
            case 1577384830:
                break;
            case 1625591094:
                break;
            case 1675042897:
                break;
            case 1717475186:
                break;
            case 1894372869:
                break;
            case 1941938020:
                break;
            case 2018676732:
                break;
            case 2057041437:
                break;
            case 2082840380:
                break;
            case 2102261621:
                break;
            case 2106356367:
                break;
            case 2145211222:
                break;
        }
        return super.getTypeName();
    }
}
