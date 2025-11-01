package p000X;

import com.facebook.graphql.model.GraphQLPage;
import com.facebook.graphql.model.GraphQLPageRecommendationsTag;
import com.facebook.graphql.model.GraphQLStory;
import com.facebook.graphql.modelutil.BaseModel;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.graphservice.interfaces.Tree;
import com.google.common.collect.ImmutableList;

/* renamed from: X.SCd */
/* loaded from: classes11.dex */
public final class C56522SCd extends BaseModelWithTree implements InterfaceC39431ne {
    public C56522SCd(int i, int[] iArr) {
        super(i, iArr);
    }

    @Override // com.facebook.graphql.modelutil.BaseModelWithTree
    public /* bridge */ /* synthetic */ BaseModelWithTree A0H() {
        TWK twkA0c;
        Class<C56522SCd> cls;
        int i;
        String str;
        SCQ scqA0l;
        Class<C56522SCd> cls2;
        String strA0o;
        int i2;
        int i3;
        SCQ scqA0c;
        Class<C56522SCd> cls3;
        String str2;
        Tree treeA1T;
        switch (this.mTypeTag) {
            case -2120312191:
                scqA0l = TWK.A0l(AbstractC56225RyY.A0l(this), this, -2120312191);
                TWK.A0x(scqA0l, this, 3355);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = -2120312191;
                treeA1T = scqA0l.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -2096842763:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -2096842763);
                TWK.A11(twkA0c, this, 400760068);
                TWK.A0x(twkA0c, this, -386073128);
                cls = C56522SCd.class;
                i = -2096842763;
                str = "PageCrisisInfo";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1994105266:
                twkA0c = SCQ.A0I(this);
                cls = C56522SCd.class;
                i = -1994105266;
                str = "OfferItem";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1962837888:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1962837888);
                TWK.A1B(twkA0c, this, C56521SCc.class, 1901043637, -827838883);
                cls = C56522SCd.class;
                i = -1962837888;
                str = "PhotoTag";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1954025168:
                twkA0c = SCQ.A0B(this);
                cls = C56522SCd.class;
                i = -1954025168;
                str = "NativeTemplateView";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1938908365:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1938908365);
                TWK.A11(twkA0c, this, -1390558165);
                TWK.A1B(twkA0c, this, C56523SCf.class, 1901043637, -832834223);
                cls = C56522SCd.class;
                i = -1938908365;
                str = "PlaceListAggregatedPin";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1851957902:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1851957902);
                TWK.A19(twkA0c, this, GraphQLPageRecommendationsTag.class, 104993457, 302031534);
                cls = C56522SCd.class;
                i = -1851957902;
                str = "PageRecommendationInfoToPageRexTagsConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1837833931:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1837833931);
                TWK.A18(twkA0c, this, 358888159);
                cls = C56522SCd.class;
                i = -1837833931;
                str = "PageOutcomeButton";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1833507305:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1833507305);
                TWK.A0u(twkA0c, this, -2028914261);
                cls = C56522SCd.class;
                i = -1833507305;
                str = "OfferItemInsights";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1823047293:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1823047293);
                TWK.A14(twkA0c, this, 94851343);
                TWK.A19(twkA0c, this, C56521SCc.class, 104993457, -1885602147);
                cls = C56522SCd.class;
                i = -1823047293;
                str = "PlaceListItemRecommendersConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1813737181:
                C56522SCd c56522SCd = this;
                if (!isValidGraphServicesJNIModel()) {
                    c56522SCd = null;
                }
                i3 = -1813737181;
                scqA0c = SCQ.A0c(c56522SCd, -1813737181);
                scqA0c.A1U();
                cls3 = C56522SCd.class;
                str2 = "NativeTemplateScreenIntent";
                treeA1T = scqA0c.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case -1804372271:
                twkA0c = SCR.A0i(AbstractC56225RyY.A0l(this), -1804372271);
                TWK.A1G(twkA0c, this, 2068014616);
                twkA0c.A1U();
                cls = C56522SCd.class;
                i = -1804372271;
                str = "ProductCatalog";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1694923488:
                twkA0c = SCQ.A0K(this);
                cls = C56522SCd.class;
                i = -1694923488;
                str = "OnFeedMessageExtensibleAttachment";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1683307369:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1683307369);
                TWK.A0p(twkA0c, this);
                TWK.A18(twkA0c, this, 116076);
                cls = C56522SCd.class;
                i = -1683307369;
                str = "Mask3DAsset";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1672777488:
                twkA0c = SCQ.A0Z(this);
                cls = C56522SCd.class;
                i = -1672777488;
                str = "PrivacyOption";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1586966763:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1586966763);
                TWK.A1B(twkA0c, this, C56522SCd.class, -1769519858, 1532841382);
                cls = C56522SCd.class;
                i = -1586966763;
                str = "PageRecommendationsTagsInfo";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1568598034:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1568598034);
                twkA0c.A1t((PgJ) A0P(PgJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -892481550), -892481550);
                twkA0c.A1U();
                cls = C56522SCd.class;
                i = -1568598034;
                str = "PagePostPromotionInfo";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1510224035:
                twkA0c = SCQ.A0R(this);
                cls = C56522SCd.class;
                i = -1510224035;
                str = "PlaceListItem";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1491698010:
                twkA0c = SCR.A0h(this);
                cls = C56522SCd.class;
                i = -1491698010;
                str = "ProductItem";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1484255579:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1484255579);
                TWK.A19(twkA0c, this, C56520SCa.class, 241352577, 995350766);
                cls = C56522SCd.class;
                i = -1484255579;
                str = "PersonalizedUFIConfig";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1409337219:
                twkA0c = SCQ.A0C(this);
                cls = C56522SCd.class;
                i = -1409337219;
                str = "NegativeFeedbackAction";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1361509912:
                twkA0c = SCQ.A07(this);
                cls = C56522SCd.class;
                i = -1361509912;
                str = "MusicSong";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1245223050:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1245223050);
                TWK.A11(twkA0c, this, -77796550);
                TWK.A0v(twkA0c, this, -1575811850);
                TWK.A0v(twkA0c, this, 1547858418);
                TWK.A0x(twkA0c, this, -439748141);
                cls = C56522SCd.class;
                i = -1245223050;
                str = "PageInfo";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1195629873:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1195629873);
                TWK.A0p(twkA0c, this);
                TWK.A19(twkA0c, this, GraphQLPage.class, -985774004, 423427227);
                cls = C56522SCd.class;
                i = -1195629873;
                str = "PendingPlaceSlot";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1167568264:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1167568264);
                TWK.A1C(twkA0c, this, C56522SCd.class, -258339049, 429620754);
                TWK.A0x(twkA0c, this, -1773366604);
                cls = C56522SCd.class;
                i = -1167568264;
                str = "PreclickInfoExtension";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1145057054:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1145057054);
                TWK.A0x(twkA0c, this, 110371416);
                cls = C56522SCd.class;
                i = -1145057054;
                str = "OnFeedMessageQuickReply";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1128115019:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1128115019);
                TWK.A1B(twkA0c, this, C56522SCd.class, -612351174, 1736175551);
                cls = C56522SCd.class;
                i = -1128115019;
                str = "Phone";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1085288113:
                twkA0c = SCQ.A03(this);
                cls = C56522SCd.class;
                i = -1085288113;
                str = "MarketplaceListingIntegrityStatusNotice";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1072986958:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1072986958);
                TWK.A14(twkA0c, this, 94851343);
                TWK.A19(twkA0c, this, C56522SCd.class, 104993457, -1510224035);
                cls = C56522SCd.class;
                i = -1072986958;
                str = "PlaceListItemsFromPlaceListConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1035969863:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1035969863);
                TWK.A1B(twkA0c, this, C56522SCd.class, 114586, -1962837888);
                cls = C56522SCd.class;
                i = -1035969863;
                str = "PhotoTagsEdge";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1016182429:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1016182429);
                BaseModel.A05(twkA0c, this);
                cls = C56522SCd.class;
                i = -1016182429;
                str = "PageLikersConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -1006491080:
                twkA0c = SCQ.A0b(this);
                cls = C56522SCd.class;
                i = -1006491080;
                str = "PrivacyScope";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -976795097:
                scqA0l = TWK.A0l(AbstractC56225RyY.A0l(this), this, -976795097);
                scqA0l.A1t((EnumC56788SVw) A0P(EnumC56788SVw.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1248001709), -1248001709);
                scqA0l.A1U();
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = -976795097;
                treeA1T = scqA0l.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -964009042:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -964009042);
                TWK.A19(twkA0c, this, SCV.class, 96356950, -1904141351);
                cls = C56522SCd.class;
                i = -964009042;
                str = "PaginatedPeopleYouMayKnowFeedUnitUsersConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -947441193:
                twkA0c = SCQ.A06(this);
                cls = C56522SCd.class;
                i = -947441193;
                str = "MessengerCallInviteLink";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -891497324:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -891497324);
                TWK.A1F(twkA0c, this, 100313435);
                TWK.A11(twkA0c, this, -2060497896);
                TWK.A0x(twkA0c, this, 110371416);
                cls = C56522SCd.class;
                i = -891497324;
                str = "OnFeedMessageImageAttachment";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -888441607:
                twkA0c = SCQ.A0V(this);
                cls = C56522SCd.class;
                i = -888441607;
                str = "PollSticker";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -779669276:
                scqA0l = TWK.A0l(AbstractC56225RyY.A0l(this), this, -779669276);
                TWK.A0p(scqA0l, this);
                TWK.A0x(scqA0l, this, 3373707);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = -779669276;
                treeA1T = scqA0l.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -766656949:
                twkA0c = SCQ.A0O(this);
                cls = C56522SCd.class;
                i = -766656949;
                str = "PhotoTile";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -757940661:
                twkA0c = SCQ.A0a(this);
                cls = C56522SCd.class;
                i = -757940661;
                str = "PrivacyRowInput";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -747443972:
                scqA0l = SCQ.A08(this);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = -747443972;
                treeA1T = scqA0l.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -707340485:
                scqA0l = TWK.A0l(AbstractC56225RyY.A0l(this), this, -707340485);
                cls2 = C56522SCd.class;
                TWK.A1B(scqA0l, this, cls2, 864709746, 1206575380);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                i2 = -707340485;
                treeA1T = scqA0l.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case -595970350:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -595970350);
                TWK.A0x(twkA0c, this, 1333374219);
                cls = C56522SCd.class;
                i = -595970350;
                str = "MarketplaceBrowseTabURIParams";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -549616824:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -549616824);
                TWK.A19(twkA0c, this, C56522SCd.class, 96356950, 1498019351);
                cls = C56522SCd.class;
                i = -549616824;
                str = "PrivacyOptionsContentConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -510191519:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -510191519);
                TWK.A19(twkA0c, this, C56522SCd.class, 2078677755, -747443972);
                cls = C56522SCd.class;
                i = -510191519;
                str = "NativeTemplateBundle";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -493292361:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -493292361);
                cls = C56522SCd.class;
                TWK.A1A(twkA0c, this, cls, 3143036, -1683307369);
                TWK.A1B(twkA0c, this, cls, 2066854973, -1683307369);
                i = -493292361;
                str = "NativeMask";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -403443732:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -403443732);
                BaseModel.A05(twkA0c, this);
                cls = C56522SCd.class;
                i = -403443732;
                str = "PageVisitsConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -203125838:
                twkA0c = SCQ.A09(this);
                cls = C56522SCd.class;
                i = -203125838;
                str = "NamePart";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -165949966:
                twkA0c = SCR.A0g(this);
                cls = C56522SCd.class;
                i = -165949966;
                str = "PrivateReplyContext";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -137939828:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -137939828);
                TWK.A11(twkA0c, this, 1386095478);
                TWK.A0x(twkA0c, this, 1098553432);
                cls = C56522SCd.class;
                i = -137939828;
                str = "PrivacyRowInputTargetingFields";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -104850569:
                twkA0c = SCQ.A0D(this);
                cls = C56522SCd.class;
                i = -104850569;
                str = "NegativeFeedbackActionsConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case -68384857:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -68384857);
                TWK.A0x(twkA0c, this, 3355);
                cls = C56522SCd.class;
                i = -68384857;
                str = "PlaceList";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 4478602:
                twkA0c = SCQ.A0Y(this);
                cls = C56522SCd.class;
                i = 4478602;
                str = "PrivacyEducationInfo";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 7090198:
                twkA0c = SCQ.A0W(this);
                cls = C56522SCd.class;
                i = 7090198;
                str = "PostTranslatability";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 67591834:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 67591834);
                TWK.A15(twkA0c, this, 621483800);
                cls = C56522SCd.class;
                i = 67591834;
                str = "P2BMessagingInBlueConfigWrapper";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 89956704:
                twkA0c = SCQ.A0H(this);
                cls = C56522SCd.class;
                i = 89956704;
                str = "ObjectionableContentWarningScreenText";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 137471471:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 137471471);
                TWK.A19(twkA0c, this, C56524SCg.class, 104993457, 1306304894);
                cls = C56522SCd.class;
                i = 137471471;
                str = "PageStoryConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 166574835:
                twkA0c = SCQ.A0E(this);
                cls = C56522SCd.class;
                i = 166574835;
                str = "NewsFeedUserEducation";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 222019595:
                twkA0c = SCQ.A0P(this);
                cls = C56522SCd.class;
                i = 222019595;
                str = "PhotosphereMetadata";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 366865400:
                scqA0l = TWK.A0l(AbstractC56225RyY.A0l(this), this, 366865400);
                TWK.A1F(scqA0l, this, 100313435);
                scqA0l.A1U();
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = 366865400;
                treeA1T = scqA0l.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 429620754:
                twkA0c = SCQ.A0X(this);
                cls = C56522SCd.class;
                i = 429620754;
                str = "PreclickInfoExtensionEntry";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 488413358:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 488413358);
                twkA0c.A1t((EnumC56774SVi) A0P(EnumC56774SVi.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1422950858), -1422950858);
                TWK.A10(twkA0c, this, 102727412);
                twkA0c.A1U();
                cls = C56522SCd.class;
                i = 488413358;
                str = "MarketplaceListingIntegrityStatusNoticeCTA";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 529487884:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 529487884);
                TWK.A19(twkA0c, this, C56522SCd.class, 96356950, -1035969863);
                cls = C56522SCd.class;
                i = 529487884;
                str = "PhotoTagsConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 666209519:
                twkA0c = SCQ.A0J(this);
                cls = C56522SCd.class;
                i = 666209519;
                str = "OnFeedMessage";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 704322008:
                twkA0c = SCQ.A0T(this);
                cls = C56522SCd.class;
                i = 704322008;
                str = "PollItem";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 711195461:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 711195461);
                TWK.A19(twkA0c, this, C56524SCg.class, 104993457, -290780365);
                cls = C56522SCd.class;
                i = 711195461;
                str = "PhotoFaceBoxesConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 787496674:
                twkA0c = SCQ.A0L(this);
                cls = C56522SCd.class;
                i = 787496674;
                str = "OverlayAnimation";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 817432669:
                twkA0c = SCQ.A0M(this);
                cls = C56522SCd.class;
                i = 817432669;
                str = "PageRecommendationInfo";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 834585523:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 834585523);
                TWK.A19(twkA0c, this, C56524SCg.class, 104993457, 199770217);
                cls = C56522SCd.class;
                i = 834585523;
                str = "PlaceListItemToRecommendingCommentsConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 852718513:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 852718513);
                twkA0c.A1t((EnumC56778SVm) A0P(EnumC56778SVm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3575610), 3575610);
                twkA0c.A1U();
                cls = C56522SCd.class;
                i = 852718513;
                str = "OnlineEventSetup";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 954409887:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 954409887);
                BaseModel.A05(twkA0c, this);
                cls = C56522SCd.class;
                i = 954409887;
                str = "MediaSetMediaConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 995505444:
                scqA0l = SCQ.A04(this);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = 995505444;
                treeA1T = scqA0l.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 1028337215:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1028337215);
                TWK.A0x(twkA0c, this, 357651212);
                cls = C56522SCd.class;
                i = 1028337215;
                str = "PageExclusivePostInfo";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1100996767:
                twkA0c = SCQ.A0U(this);
                cls = C56522SCd.class;
                i = 1100996767;
                str = "PollItemVideoClip";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1131104437:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1131104437);
                TWK.A0x(twkA0c, this, 3355);
                cls = C56522SCd.class;
                i = 1131104437;
                str = "PredictedFeedTopic";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1138394383:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1138394383);
                TWK.A1B(twkA0c, this, C56522SCd.class, 3386882, -1409337219);
                cls = C56522SCd.class;
                i = 1138394383;
                str = "NegativeFeedbackActionsEdge";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1164947880:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1164947880);
                TWK.A0v(twkA0c, this, 1446345939);
                TWK.A15(twkA0c, this, 56480774);
                cls = C56522SCd.class;
                i = 1164947880;
                str = "PayToAccessPackage";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1206575380:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1206575380);
                TWK.A0x(twkA0c, this, 642643451);
                cls = C56522SCd.class;
                i = 1206575380;
                str = "NativeTemplateRootAction";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1216200218:
                scqA0l = SCQ.A0N(this);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = 1216200218;
                treeA1T = scqA0l.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 1219768381:
                twkA0c = SCQ.A0S(this);
                cls = C56522SCd.class;
                i = 1219768381;
                str = "PlaceListMapRenderingInfo";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1240346759:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1240346759);
                TWK.A1C(twkA0c, this, C56522SCd.class, 106437344, -203125838);
                TWK.A0x(twkA0c, this, 3556653);
                cls = C56522SCd.class;
                i = 1240346759;
                str = "Name";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1314353429:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1314353429);
                TWK.A1A(twkA0c, this, C56523SCf.class, 1655014950, 1554779868);
                TWK.A0t(twkA0c, this, 954925063);
                cls = C56522SCd.class;
                i = 1314353429;
                str = "MultilingualPostTranslation";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1331752677:
                twkA0c = SCR.A0i(AbstractC56225RyY.A0l(this), 1331752677);
                TWK.A1F(twkA0c, this, 100313435);
                twkA0c.A1U();
                cls = C56522SCd.class;
                i = 1331752677;
                str = "ProductImage";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1366158715:
                twkA0c = SCQ.A0G(this);
                cls = C56522SCd.class;
                i = 1366158715;
                str = "ObjectionableContentInfo";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1498019351:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1498019351);
                TWK.A0v(twkA0c, this, -1941268695);
                TWK.A1B(twkA0c, this, C56522SCd.class, 3386882, -1672777488);
                cls = C56522SCd.class;
                i = 1498019351;
                str = "PrivacyOptionsContentEdge";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1532841382:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1532841382);
                BaseModel.A05(twkA0c, this);
                cls = C56522SCd.class;
                i = 1532841382;
                str = "PageRecommendationsTagsConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1723500528:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1723500528);
                TWK.A0p(twkA0c, this);
                TWK.A1B(twkA0c, this, C56522SCd.class, -2135266, 1921006636);
                cls = C56522SCd.class;
                i = 1723500528;
                str = "NarrativeThread";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1736175551:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1736175551);
                TWK.A0x(twkA0c, this, -1057996867);
                cls = C56522SCd.class;
                i = 1736175551;
                str = "PhoneNumber";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1750903187:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1750903187);
                TWK.A0x(twkA0c, this, -1938933922);
                cls = C56522SCd.class;
                i = 1750903187;
                str = "PageAdminInfo";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1806845032:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1806845032);
                TWK.A0y(twkA0c, this, 1205173643);
                TWK.A15(twkA0c, this, 1547753022);
                cls = C56522SCd.class;
                i = 1806845032;
                str = "Offer";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1815767364:
                scqA0l = SCQ.A0F(this);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = 1815767364;
                treeA1T = scqA0l.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 1864669438:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1864669438);
                TWK.A0u(twkA0c, this, -140957318);
                cls = C56522SCd.class;
                i = 1864669438;
                str = "PostInsightsMetricsGroup";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1915373690:
                C56522SCd c56522SCd2 = this;
                if (!isValidGraphServicesJNIModel()) {
                    c56522SCd2 = null;
                }
                i3 = 1915373690;
                scqA0c = SCQ.A0c(c56522SCd2, 1915373690);
                scqA0c.A1U();
                cls3 = C56522SCd.class;
                str2 = "NeoApprovedUser";
                treeA1T = scqA0c.A1T(str2, cls3, i3);
                return (BaseModelWithTree) treeA1T;
            case 1921006636:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1921006636);
                TWK.A14(twkA0c, this, 94851343);
                TWK.A19(twkA0c, this, GraphQLStory.class, 104993457, -541423194);
                cls = C56522SCd.class;
                i = 1921006636;
                str = "NarrativeThreadThreadStoriesConnection";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1929650300:
                twkA0c = SCQ.A05(this);
                cls = C56522SCd.class;
                i = 1929650300;
                str = "MessengerAdsOnFeedMessagesWrapper";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 1953415981:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1953415981);
                TWK.A11(twkA0c, this, -763807553);
                TWK.A0t(twkA0c, this, 110371416);
                cls = C56522SCd.class;
                i = 1953415981;
                str = "NegativeFeedbackTag";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 2026062967:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 2026062967);
                TWK.A11(twkA0c, this, -2088817530);
                TWK.A0x(twkA0c, this, -1698851154);
                cls = C56522SCd.class;
                i = 2026062967;
                str = "MusicVideoMetadata";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 2067610892:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 2067610892);
                TWK.A10(twkA0c, this, 110371416);
                twkA0c.A1U();
                cls = C56522SCd.class;
                i = 2067610892;
                str = "OnFeedMessageCtaButton";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            case 2073882631:
                scqA0l = SCQ.A0Q(this);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = 2073882631;
                treeA1T = scqA0l.A1T(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1T;
            case 2108753897:
                twkA0c = SCQ.A0A(this);
                cls = C56522SCd.class;
                i = 2108753897;
                str = "NarrativeThreadMetadata";
                treeA1T = twkA0c.A1T(str, cls, i);
                return (BaseModelWithTree) treeA1T;
            default:
                return null;
        }
    }

    @Override // com.facebook.graphql.modelutil.BaseModelWithTree
    public /* bridge */ /* synthetic */ BaseModelWithTree A0I() {
        TWK twkA0c;
        Class<C56522SCd> cls;
        int i;
        String str;
        SCQ scqA0l;
        Class<C56522SCd> cls2;
        String strA0o;
        int i2;
        Tree treeA1S;
        switch (this.mTypeTag) {
            case -2120312191:
                scqA0l = TWK.A0l(AbstractC56225RyY.A0l(this), this, -2120312191);
                TWK.A0x(scqA0l, this, 3355);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = -2120312191;
                treeA1S = scqA0l.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case -2096842763:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -2096842763);
                TWK.A11(twkA0c, this, 400760068);
                TWK.A0x(twkA0c, this, -386073128);
                cls = C56522SCd.class;
                i = -2096842763;
                str = "PageCrisisInfo";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1994105266:
                twkA0c = SCQ.A0I(this);
                cls = C56522SCd.class;
                i = -1994105266;
                str = "OfferItem";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1962837888:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1962837888);
                TWK.A1B(twkA0c, this, C56521SCc.class, 1901043637, -827838883);
                cls = C56522SCd.class;
                i = -1962837888;
                str = "PhotoTag";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1954025168:
                twkA0c = SCQ.A0B(this);
                cls = C56522SCd.class;
                i = -1954025168;
                str = "NativeTemplateView";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1938908365:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1938908365);
                TWK.A11(twkA0c, this, -1390558165);
                TWK.A1B(twkA0c, this, C56523SCf.class, 1901043637, -832834223);
                cls = C56522SCd.class;
                i = -1938908365;
                str = "PlaceListAggregatedPin";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1851957902:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1851957902);
                TWK.A19(twkA0c, this, GraphQLPageRecommendationsTag.class, 104993457, 302031534);
                cls = C56522SCd.class;
                i = -1851957902;
                str = "PageRecommendationInfoToPageRexTagsConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1837833931:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1837833931);
                TWK.A18(twkA0c, this, 358888159);
                cls = C56522SCd.class;
                i = -1837833931;
                str = "PageOutcomeButton";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1833507305:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1833507305);
                TWK.A0u(twkA0c, this, -2028914261);
                cls = C56522SCd.class;
                i = -1833507305;
                str = "OfferItemInsights";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1823047293:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1823047293);
                TWK.A14(twkA0c, this, 94851343);
                TWK.A19(twkA0c, this, C56521SCc.class, 104993457, -1885602147);
                cls = C56522SCd.class;
                i = -1823047293;
                str = "PlaceListItemRecommendersConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1813737181:
                C56522SCd c56522SCd = this;
                if (!isValidGraphServicesJNIModel()) {
                    c56522SCd = null;
                }
                SCQ scqA0c = SCQ.A0c(c56522SCd, -1813737181);
                scqA0c.A1U();
                treeA1S = scqA0c.A1S("NativeTemplateScreenIntent", C56522SCd.class, -1813737181);
                return (BaseModelWithTree) treeA1S;
            case -1804372271:
                twkA0c = SCR.A0i(AbstractC56225RyY.A0l(this), -1804372271);
                TWK.A1G(twkA0c, this, 2068014616);
                twkA0c.A1U();
                cls = C56522SCd.class;
                i = -1804372271;
                str = "ProductCatalog";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1694923488:
                twkA0c = SCQ.A0K(this);
                cls = C56522SCd.class;
                i = -1694923488;
                str = "OnFeedMessageExtensibleAttachment";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1683307369:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1683307369);
                TWK.A0p(twkA0c, this);
                TWK.A18(twkA0c, this, 116076);
                cls = C56522SCd.class;
                i = -1683307369;
                str = "Mask3DAsset";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1672777488:
                twkA0c = SCQ.A0Z(this);
                cls = C56522SCd.class;
                i = -1672777488;
                str = "PrivacyOption";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1586966763:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1586966763);
                TWK.A1B(twkA0c, this, C56522SCd.class, -1769519858, 1532841382);
                cls = C56522SCd.class;
                i = -1586966763;
                str = "PageRecommendationsTagsInfo";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1568598034:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1568598034);
                twkA0c.A1t((PgJ) A0P(PgJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -892481550), -892481550);
                twkA0c.A1U();
                cls = C56522SCd.class;
                i = -1568598034;
                str = "PagePostPromotionInfo";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1510224035:
                twkA0c = SCQ.A0R(this);
                cls = C56522SCd.class;
                i = -1510224035;
                str = "PlaceListItem";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1491698010:
                twkA0c = SCR.A0h(this);
                cls = C56522SCd.class;
                i = -1491698010;
                str = "ProductItem";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1484255579:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1484255579);
                TWK.A19(twkA0c, this, C56520SCa.class, 241352577, 995350766);
                cls = C56522SCd.class;
                i = -1484255579;
                str = "PersonalizedUFIConfig";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1409337219:
                twkA0c = SCQ.A0C(this);
                cls = C56522SCd.class;
                i = -1409337219;
                str = "NegativeFeedbackAction";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1361509912:
                twkA0c = SCQ.A07(this);
                cls = C56522SCd.class;
                i = -1361509912;
                str = "MusicSong";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1245223050:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1245223050);
                TWK.A11(twkA0c, this, -77796550);
                TWK.A0v(twkA0c, this, -1575811850);
                TWK.A0v(twkA0c, this, 1547858418);
                TWK.A0x(twkA0c, this, -439748141);
                cls = C56522SCd.class;
                i = -1245223050;
                str = "PageInfo";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1195629873:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1195629873);
                TWK.A0p(twkA0c, this);
                TWK.A19(twkA0c, this, GraphQLPage.class, -985774004, 423427227);
                cls = C56522SCd.class;
                i = -1195629873;
                str = "PendingPlaceSlot";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1167568264:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1167568264);
                TWK.A1C(twkA0c, this, C56522SCd.class, -258339049, 429620754);
                TWK.A0x(twkA0c, this, -1773366604);
                cls = C56522SCd.class;
                i = -1167568264;
                str = "PreclickInfoExtension";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1145057054:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1145057054);
                TWK.A0x(twkA0c, this, 110371416);
                cls = C56522SCd.class;
                i = -1145057054;
                str = "OnFeedMessageQuickReply";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1128115019:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1128115019);
                TWK.A1B(twkA0c, this, C56522SCd.class, -612351174, 1736175551);
                cls = C56522SCd.class;
                i = -1128115019;
                str = "Phone";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1085288113:
                twkA0c = SCQ.A03(this);
                cls = C56522SCd.class;
                i = -1085288113;
                str = "MarketplaceListingIntegrityStatusNotice";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1072986958:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1072986958);
                TWK.A14(twkA0c, this, 94851343);
                TWK.A19(twkA0c, this, C56522SCd.class, 104993457, -1510224035);
                cls = C56522SCd.class;
                i = -1072986958;
                str = "PlaceListItemsFromPlaceListConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1035969863:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1035969863);
                TWK.A1B(twkA0c, this, C56522SCd.class, 114586, -1962837888);
                cls = C56522SCd.class;
                i = -1035969863;
                str = "PhotoTagsEdge";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1016182429:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -1016182429);
                BaseModel.A05(twkA0c, this);
                cls = C56522SCd.class;
                i = -1016182429;
                str = "PageLikersConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -1006491080:
                twkA0c = SCQ.A0b(this);
                cls = C56522SCd.class;
                i = -1006491080;
                str = "PrivacyScope";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -976795097:
                scqA0l = TWK.A0l(AbstractC56225RyY.A0l(this), this, -976795097);
                scqA0l.A1t((EnumC56788SVw) A0P(EnumC56788SVw.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1248001709), -1248001709);
                scqA0l.A1U();
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = -976795097;
                treeA1S = scqA0l.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case -964009042:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -964009042);
                TWK.A19(twkA0c, this, SCV.class, 96356950, -1904141351);
                cls = C56522SCd.class;
                i = -964009042;
                str = "PaginatedPeopleYouMayKnowFeedUnitUsersConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -947441193:
                twkA0c = SCQ.A06(this);
                cls = C56522SCd.class;
                i = -947441193;
                str = "MessengerCallInviteLink";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -891497324:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -891497324);
                TWK.A1F(twkA0c, this, 100313435);
                TWK.A11(twkA0c, this, -2060497896);
                TWK.A0x(twkA0c, this, 110371416);
                cls = C56522SCd.class;
                i = -891497324;
                str = "OnFeedMessageImageAttachment";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -888441607:
                twkA0c = SCQ.A0V(this);
                cls = C56522SCd.class;
                i = -888441607;
                str = "PollSticker";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -779669276:
                scqA0l = TWK.A0l(AbstractC56225RyY.A0l(this), this, -779669276);
                TWK.A0p(scqA0l, this);
                TWK.A0x(scqA0l, this, 3373707);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = -779669276;
                treeA1S = scqA0l.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case -766656949:
                twkA0c = SCQ.A0O(this);
                cls = C56522SCd.class;
                i = -766656949;
                str = "PhotoTile";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -757940661:
                twkA0c = SCQ.A0a(this);
                cls = C56522SCd.class;
                i = -757940661;
                str = "PrivacyRowInput";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -747443972:
                scqA0l = SCQ.A08(this);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = -747443972;
                treeA1S = scqA0l.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case -707340485:
                scqA0l = TWK.A0l(AbstractC56225RyY.A0l(this), this, -707340485);
                cls2 = C56522SCd.class;
                TWK.A1B(scqA0l, this, cls2, 864709746, 1206575380);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                i2 = -707340485;
                treeA1S = scqA0l.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case -595970350:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -595970350);
                TWK.A0x(twkA0c, this, 1333374219);
                cls = C56522SCd.class;
                i = -595970350;
                str = "MarketplaceBrowseTabURIParams";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -549616824:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -549616824);
                TWK.A19(twkA0c, this, C56522SCd.class, 96356950, 1498019351);
                cls = C56522SCd.class;
                i = -549616824;
                str = "PrivacyOptionsContentConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -510191519:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -510191519);
                TWK.A19(twkA0c, this, C56522SCd.class, 2078677755, -747443972);
                cls = C56522SCd.class;
                i = -510191519;
                str = "NativeTemplateBundle";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -493292361:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -493292361);
                cls = C56522SCd.class;
                TWK.A1A(twkA0c, this, cls, 3143036, -1683307369);
                TWK.A1B(twkA0c, this, cls, 2066854973, -1683307369);
                i = -493292361;
                str = "NativeMask";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -403443732:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -403443732);
                BaseModel.A05(twkA0c, this);
                cls = C56522SCd.class;
                i = -403443732;
                str = "PageVisitsConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -203125838:
                twkA0c = SCQ.A09(this);
                cls = C56522SCd.class;
                i = -203125838;
                str = "NamePart";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -165949966:
                twkA0c = SCR.A0g(this);
                cls = C56522SCd.class;
                i = -165949966;
                str = "PrivateReplyContext";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -137939828:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -137939828);
                TWK.A11(twkA0c, this, 1386095478);
                TWK.A0x(twkA0c, this, 1098553432);
                cls = C56522SCd.class;
                i = -137939828;
                str = "PrivacyRowInputTargetingFields";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -104850569:
                twkA0c = SCQ.A0D(this);
                cls = C56522SCd.class;
                i = -104850569;
                str = "NegativeFeedbackActionsConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case -68384857:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), -68384857);
                TWK.A0x(twkA0c, this, 3355);
                cls = C56522SCd.class;
                i = -68384857;
                str = "PlaceList";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 4478602:
                twkA0c = SCQ.A0Y(this);
                cls = C56522SCd.class;
                i = 4478602;
                str = "PrivacyEducationInfo";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 7090198:
                twkA0c = SCQ.A0W(this);
                cls = C56522SCd.class;
                i = 7090198;
                str = "PostTranslatability";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 67591834:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 67591834);
                TWK.A15(twkA0c, this, 621483800);
                cls = C56522SCd.class;
                i = 67591834;
                str = "P2BMessagingInBlueConfigWrapper";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 89956704:
                twkA0c = SCQ.A0H(this);
                cls = C56522SCd.class;
                i = 89956704;
                str = "ObjectionableContentWarningScreenText";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 137471471:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 137471471);
                TWK.A19(twkA0c, this, C56524SCg.class, 104993457, 1306304894);
                cls = C56522SCd.class;
                i = 137471471;
                str = "PageStoryConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 166574835:
                twkA0c = SCQ.A0E(this);
                cls = C56522SCd.class;
                i = 166574835;
                str = "NewsFeedUserEducation";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 222019595:
                twkA0c = SCQ.A0P(this);
                cls = C56522SCd.class;
                i = 222019595;
                str = "PhotosphereMetadata";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 366865400:
                scqA0l = TWK.A0l(AbstractC56225RyY.A0l(this), this, 366865400);
                TWK.A1F(scqA0l, this, 100313435);
                scqA0l.A1U();
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = 366865400;
                treeA1S = scqA0l.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case 429620754:
                twkA0c = SCQ.A0X(this);
                cls = C56522SCd.class;
                i = 429620754;
                str = "PreclickInfoExtensionEntry";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 488413358:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 488413358);
                twkA0c.A1t((EnumC56774SVi) A0P(EnumC56774SVi.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1422950858), -1422950858);
                TWK.A10(twkA0c, this, 102727412);
                twkA0c.A1U();
                cls = C56522SCd.class;
                i = 488413358;
                str = "MarketplaceListingIntegrityStatusNoticeCTA";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 529487884:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 529487884);
                TWK.A19(twkA0c, this, C56522SCd.class, 96356950, -1035969863);
                cls = C56522SCd.class;
                i = 529487884;
                str = "PhotoTagsConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 666209519:
                twkA0c = SCQ.A0J(this);
                cls = C56522SCd.class;
                i = 666209519;
                str = "OnFeedMessage";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 704322008:
                twkA0c = SCQ.A0T(this);
                cls = C56522SCd.class;
                i = 704322008;
                str = "PollItem";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 711195461:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 711195461);
                TWK.A19(twkA0c, this, C56524SCg.class, 104993457, -290780365);
                cls = C56522SCd.class;
                i = 711195461;
                str = "PhotoFaceBoxesConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 787496674:
                twkA0c = SCQ.A0L(this);
                cls = C56522SCd.class;
                i = 787496674;
                str = "OverlayAnimation";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 817432669:
                twkA0c = SCQ.A0M(this);
                cls = C56522SCd.class;
                i = 817432669;
                str = "PageRecommendationInfo";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 834585523:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 834585523);
                TWK.A19(twkA0c, this, C56524SCg.class, 104993457, 199770217);
                cls = C56522SCd.class;
                i = 834585523;
                str = "PlaceListItemToRecommendingCommentsConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 852718513:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 852718513);
                twkA0c.A1t((EnumC56778SVm) A0P(EnumC56778SVm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3575610), 3575610);
                twkA0c.A1U();
                cls = C56522SCd.class;
                i = 852718513;
                str = "OnlineEventSetup";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 954409887:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 954409887);
                BaseModel.A05(twkA0c, this);
                cls = C56522SCd.class;
                i = 954409887;
                str = "MediaSetMediaConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 995505444:
                return SCQ.A04(this).A1v();
            case 1028337215:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1028337215);
                TWK.A0x(twkA0c, this, 357651212);
                cls = C56522SCd.class;
                i = 1028337215;
                str = "PageExclusivePostInfo";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1100996767:
                twkA0c = SCQ.A0U(this);
                cls = C56522SCd.class;
                i = 1100996767;
                str = "PollItemVideoClip";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1131104437:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1131104437);
                TWK.A0x(twkA0c, this, 3355);
                cls = C56522SCd.class;
                i = 1131104437;
                str = "PredictedFeedTopic";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1138394383:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1138394383);
                TWK.A1B(twkA0c, this, C56522SCd.class, 3386882, -1409337219);
                cls = C56522SCd.class;
                i = 1138394383;
                str = "NegativeFeedbackActionsEdge";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1164947880:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1164947880);
                TWK.A0v(twkA0c, this, 1446345939);
                TWK.A15(twkA0c, this, 56480774);
                cls = C56522SCd.class;
                i = 1164947880;
                str = "PayToAccessPackage";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1206575380:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1206575380);
                TWK.A0x(twkA0c, this, 642643451);
                cls = C56522SCd.class;
                i = 1206575380;
                str = "NativeTemplateRootAction";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1216200218:
                scqA0l = SCQ.A0N(this);
                strA0o = TWK.A0o(scqA0l);
                AbstractC56225RyY.A1G(strA0o);
                cls2 = C56522SCd.class;
                i2 = 1216200218;
                treeA1S = scqA0l.A1S(strA0o, cls2, i2);
                return (BaseModelWithTree) treeA1S;
            case 1219768381:
                twkA0c = SCQ.A0S(this);
                cls = C56522SCd.class;
                i = 1219768381;
                str = "PlaceListMapRenderingInfo";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1240346759:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1240346759);
                TWK.A1C(twkA0c, this, C56522SCd.class, 106437344, -203125838);
                TWK.A0x(twkA0c, this, 3556653);
                cls = C56522SCd.class;
                i = 1240346759;
                str = "Name";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1314353429:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1314353429);
                TWK.A1A(twkA0c, this, C56523SCf.class, 1655014950, 1554779868);
                TWK.A0t(twkA0c, this, 954925063);
                cls = C56522SCd.class;
                i = 1314353429;
                str = "MultilingualPostTranslation";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1331752677:
                twkA0c = SCR.A0i(AbstractC56225RyY.A0l(this), 1331752677);
                TWK.A1F(twkA0c, this, 100313435);
                twkA0c.A1U();
                cls = C56522SCd.class;
                i = 1331752677;
                str = "ProductImage";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1366158715:
                twkA0c = SCQ.A0G(this);
                cls = C56522SCd.class;
                i = 1366158715;
                str = "ObjectionableContentInfo";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1498019351:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1498019351);
                TWK.A0v(twkA0c, this, -1941268695);
                TWK.A1B(twkA0c, this, C56522SCd.class, 3386882, -1672777488);
                cls = C56522SCd.class;
                i = 1498019351;
                str = "PrivacyOptionsContentEdge";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1532841382:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1532841382);
                BaseModel.A05(twkA0c, this);
                cls = C56522SCd.class;
                i = 1532841382;
                str = "PageRecommendationsTagsConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1723500528:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1723500528);
                TWK.A0p(twkA0c, this);
                TWK.A1B(twkA0c, this, C56522SCd.class, -2135266, 1921006636);
                cls = C56522SCd.class;
                i = 1723500528;
                str = "NarrativeThread";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1736175551:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1736175551);
                TWK.A0x(twkA0c, this, -1057996867);
                cls = C56522SCd.class;
                i = 1736175551;
                str = "PhoneNumber";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1750903187:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1750903187);
                TWK.A0x(twkA0c, this, -1938933922);
                cls = C56522SCd.class;
                i = 1750903187;
                str = "PageAdminInfo";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1806845032:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1806845032);
                TWK.A0y(twkA0c, this, 1205173643);
                TWK.A15(twkA0c, this, 1547753022);
                cls = C56522SCd.class;
                i = 1806845032;
                str = "Offer";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1815767364:
                return SCQ.A0F(this).A1w();
            case 1864669438:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1864669438);
                TWK.A0u(twkA0c, this, -140957318);
                cls = C56522SCd.class;
                i = 1864669438;
                str = "PostInsightsMetricsGroup";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1915373690:
                C56522SCd c56522SCd2 = this;
                if (!isValidGraphServicesJNIModel()) {
                    c56522SCd2 = null;
                }
                SCQ scqA0c2 = SCQ.A0c(c56522SCd2, 1915373690);
                scqA0c2.A1U();
                return (BaseModelWithTree) scqA0c2.A1S("NeoApprovedUser", C56522SCd.class, 1915373690);
            case 1921006636:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1921006636);
                TWK.A14(twkA0c, this, 94851343);
                TWK.A19(twkA0c, this, GraphQLStory.class, 104993457, -541423194);
                cls = C56522SCd.class;
                i = 1921006636;
                str = "NarrativeThreadThreadStoriesConnection";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1929650300:
                twkA0c = SCQ.A05(this);
                cls = C56522SCd.class;
                i = 1929650300;
                str = "MessengerAdsOnFeedMessagesWrapper";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 1953415981:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 1953415981);
                TWK.A11(twkA0c, this, -763807553);
                TWK.A0t(twkA0c, this, 110371416);
                cls = C56522SCd.class;
                i = 1953415981;
                str = "NegativeFeedbackTag";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 2026062967:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 2026062967);
                TWK.A11(twkA0c, this, -2088817530);
                TWK.A0x(twkA0c, this, -1698851154);
                cls = C56522SCd.class;
                i = 2026062967;
                str = "MusicVideoMetadata";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 2067610892:
                twkA0c = SCQ.A0c(AbstractC56225RyY.A0l(this), 2067610892);
                TWK.A10(twkA0c, this, 110371416);
                twkA0c.A1U();
                cls = C56522SCd.class;
                i = 2067610892;
                str = "OnFeedMessageCtaButton";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            case 2073882631:
                return SCQ.A0Q(this).A1x();
            case 2108753897:
                twkA0c = SCQ.A0A(this);
                cls = C56522SCd.class;
                i = 2108753897;
                str = "NarrativeThreadMetadata";
                treeA1S = twkA0c.A1S(str, cls, i);
                return (BaseModelWithTree) treeA1S;
            default:
                return null;
        }
    }

    public final C6J2 A0W() {
        return (C6J2) A0P(C6J2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -351684304);
    }

    public final SCV A0X(int i) {
        return (SCV) A0L(i);
    }

    public final ImmutableList A0Y() {
        return A0N(-1363133599, C56520SCa.class, -1087353613);
    }

    @Override // com.facebook.graphql.modelutil.BaseModel, p000X.HTY, com.facebook.graphservice.tree.TreeJNI, com.facebook.graphservice.interfaces.Tree
    public final String getTypeName() {
        switch (this.mTypeTag) {
            case -2120312191:
            case -976795097:
            case -779669276:
            case -747443972:
            case -707340485:
            case 366865400:
            case 995505444:
            case 1216200218:
            case 1815767364:
            case 2073882631:
                if (!isValidGraphServicesJNIModel()) {
                    break;
                } else {
                    break;
                }
            case -2096842763:
                break;
            case -1994105266:
                break;
            case -1962837888:
                break;
            case -1954025168:
                break;
            case -1938908365:
                break;
            case -1851957902:
                break;
            case -1837833931:
                break;
            case -1833507305:
                break;
            case -1823047293:
                break;
            case -1813737181:
                break;
            case -1804372271:
                break;
            case -1694923488:
                break;
            case -1683307369:
                break;
            case -1672777488:
                break;
            case -1586966763:
                break;
            case -1568598034:
                break;
            case -1510224035:
                break;
            case -1491698010:
                break;
            case -1484255579:
                break;
            case -1409337219:
                break;
            case -1361509912:
                break;
            case -1245223050:
                break;
            case -1195629873:
                break;
            case -1167568264:
                break;
            case -1145057054:
                break;
            case -1128115019:
                break;
            case -1085288113:
                break;
            case -1072986958:
                break;
            case -1035969863:
                break;
            case -1016182429:
                break;
            case -1006491080:
                break;
            case -964009042:
                break;
            case -947441193:
                break;
            case -891497324:
                break;
            case -888441607:
                break;
            case -766656949:
                break;
            case -757940661:
                break;
            case -595970350:
                break;
            case -549616824:
                break;
            case -510191519:
                break;
            case -493292361:
                break;
            case -403443732:
                break;
            case -203125838:
                break;
            case -165949966:
                break;
            case -137939828:
                break;
            case -104850569:
                break;
            case -68384857:
                break;
            case 4478602:
                break;
            case 7090198:
                break;
            case 67591834:
                break;
            case 89956704:
                break;
            case 137471471:
                break;
            case 166574835:
                break;
            case 222019595:
                break;
            case 429620754:
                break;
            case 488413358:
                break;
            case 529487884:
                break;
            case 666209519:
                break;
            case 704322008:
                break;
            case 711195461:
                break;
            case 787496674:
                break;
            case 817432669:
                break;
            case 834585523:
                break;
            case 852718513:
                break;
            case 954409887:
                break;
            case 1028337215:
                break;
            case 1100996767:
                break;
            case 1131104437:
                break;
            case 1138394383:
                break;
            case 1164947880:
                break;
            case 1206575380:
                break;
            case 1219768381:
                break;
            case 1240346759:
                break;
            case 1314353429:
                break;
            case 1331752677:
                break;
            case 1366158715:
                break;
            case 1498019351:
                break;
            case 1532841382:
                break;
            case 1723500528:
                break;
            case 1736175551:
                break;
            case 1750903187:
                break;
            case 1806845032:
                break;
            case 1864669438:
                break;
            case 1915373690:
                break;
            case 1921006636:
                break;
            case 1929650300:
                break;
            case 1953415981:
                break;
            case 2026062967:
                break;
            case 2067610892:
                break;
            case 2108753897:
                break;
        }
        return super.getTypeName();
    }
}
