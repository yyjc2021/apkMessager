package p000X;

/* loaded from: classes8.dex */
public abstract class JD4 {
    public static Integer A00(String str) {
        if (str == null) {
            return C0RG.A0S;
        }
        try {
            if (str.equals("Album")) {
                return C0RG.A00;
            }
            if (str.equals("Application")) {
                return C0RG.A01;
            }
            if (str.equals("BatchMentions")) {
                return C0RG.A0C;
            }
            if (str.equals("Crisis")) {
                return C0RG.A0N;
            }
            if (str.equals("DittoUser")) {
                return C0RG.A0Y;
            }
            if (str.equals(AbstractC56223RyW.A00(1))) {
                return C0RG.A0j;
            }
            if (str.equals("EventHoist")) {
                return C0RG.A0u;
            }
            if (str.equals("EventPermalinkHoist")) {
                return C0RG.A15;
            }
            if (str.equals("ExternalUrl")) {
                return C0RG.A1G;
            }
            if (str.equals("FamilyNonUserMember")) {
                return C0RG.A1O;
            }
            if (str.equals("FriendList")) {
                return C0RG.A02;
            }
            if (str.equals("FundraiserPersonForPerson")) {
                return C0RG.A03;
            }
            if (str.equals("FundraiserPersonToCharity")) {
                return C0RG.A04;
            }
            if (str.equals("GeneralGroupContextualProfile")) {
                return C0RG.A05;
            }
            if (str.equals("Group")) {
                return C0RG.A06;
            }
            if (str.equals("GroupDiscoveryCategory")) {
                return C0RG.A07;
            }
            if (str.equals("GroupRule")) {
                return C0RG.A08;
            }
            if (str.equals("GroupRuleAttachmentActionLink")) {
                return C0RG.A09;
            }
            if (str.equals("Hashtag")) {
                return C0RG.A0A;
            }
            if (str.equals(AbstractC56223RyW.A00(7))) {
                return C0RG.A0B;
            }
            if (str.equals("LocalCommunity")) {
                return C0RG.A0D;
            }
            if (str.equals("MarketplacePost")) {
                return C0RG.A0E;
            }
            if (str.equals("Note")) {
                return C0RG.A0F;
            }
            if (str.equals("OpenGraphObject")) {
                return C0RG.A0G;
            }
            if (str.equals("Page")) {
                return C0RG.A0H;
            }
            if (str.equals("PageWhatsAppNumber")) {
                return C0RG.A0I;
            }
            if (str.equals("Photo")) {
                return C0RG.A0J;
            }
            if (str.equals("Place")) {
                return C0RG.A0K;
            }
            if (str.equals("ProductItem")) {
                return C0RG.A0L;
            }
            if (str.equals("SalesPromo")) {
                return C0RG.A0M;
            }
            if (str.equals("Story")) {
                return C0RG.A0O;
            }
            if (str.equals("ThirdPartyUser")) {
                return C0RG.A0P;
            }
            if (str.equals("Video")) {
                return C0RG.A0Q;
            }
            if (str.equals("User")) {
                return C0RG.A0R;
            }
            if (str.equals("UNSET")) {
                return C0RG.A0S;
            }
            if (str.equals("XFBProductLink")) {
                return C0RG.A0T;
            }
            throw AnonymousClass001.A0L(str);
        } catch (IllegalArgumentException e) {
            AbstractC19000nL.A04("TargetGraphQLType", AbstractC10760Rg.A0Z("Unknown GraphQL type: ", str), e);
            return C0RG.A0S;
        }
    }
}
