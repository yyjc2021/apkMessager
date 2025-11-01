package p000X;

import android.net.Uri;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.Jqw */
/* loaded from: classes8.dex */
public final class C41876Jqw {
    public final C02P A00 = (C02P) AbstractC93734aB.A11();
    public final C0M4 A01 = C271818c.A00(164250);

    public static String A00(C41876Jqw c41876Jqw, Integer num, Object obj) {
        return c41876Jqw.A01(num, obj, null, null, null, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x008b, code lost:
    
        if (r0 != null) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String A01(Integer num, Object... objArr) {
        String strA0Z;
        StringBuilder sbA0n;
        switch (num.intValue()) {
            case 0:
                strA0Z = C33651cP.A0e;
                break;
            case 1:
                strA0Z = C33651cP.A02;
                break;
            case 2:
            case 4:
            case 8:
            case 20:
            case 23:
            case 25:
            case 31:
            default:
                return null;
            case 3:
            case 15:
                this.A01.get();
                return null;
            case 5:
                strA0Z = C33651cP.A0B;
                break;
            case 6:
                strA0Z = C33651cP.A08;
                break;
            case 7:
                strA0Z = C33651cP.A09;
                break;
            case 9:
                strA0Z = C33651cP.A0f;
                break;
            case 10:
                strA0Z = C33651cP.A0H;
                break;
            case 11:
            case 12:
                strA0Z = C33651cP.A0I;
                break;
            case 13:
                strA0Z = AbstractC10760Rg.A0Z(C33651cP.A1C, "contextual_profile_view?member_id=%s&group_id=%s");
                break;
            case 14:
                String strA0x = AbstractC10760Rg.A0x(C33651cP.A0M, "?", "group_view_referrer", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                if (objArr[1] == null || objArr[2] == null) {
                    sbA0n = AnonymousClass001.A0n(strA0x);
                    sbA0n.append("graphql_link");
                } else {
                    sbA0n = AnonymousClass001.A0n(strA0x);
                    sbA0n.append("%s&ref=%s");
                }
                strA0Z = sbA0n.toString();
                break;
            case 16:
                strA0Z = "groups/rules?group_feed_id={group_feed_id}&rule_id={?rule_id}&is_from_highlights={?!is_from_highlights}&surface={?surface}";
                return StringFormatUtil.formatStrLocaleSafe(strA0Z, objArr);
            case 17:
                strA0Z = AbstractC10760Rg.A12(C33651cP.A0M, "?", "group_view_referrer", InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, "graphql_link");
                break;
            case 18:
                strA0Z = C33651cP.A0P;
                break;
            case 19:
                strA0Z = C33651cP.A1B;
                break;
            case 21:
            case 28:
                strA0Z = AbstractC10760Rg.A0Z(C33651cP.A0W, "?id=%s");
                break;
            case 22:
                strA0Z = C33651cP.A0m;
                break;
            case 24:
            case 27:
                strA0Z = AbstractC10760Rg.A0Z(C33651cP.A1C, "page/%s");
                break;
            case 26:
                strA0Z = C33651cP.A0u;
                break;
            case 29:
                strA0Z = C33651cP.A0p;
                break;
            case 30:
                strA0Z = C33651cP.A0D;
                break;
            case 32:
                strA0Z = C33651cP.A17;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                strA0Z = C33651cP.A0x;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:188:0x00ec, code lost:
    
        if (com.google.common.base.Platform.stringIsNullOrEmpty(r1) == false) goto L189;
     */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A02(C58462jc c58462jc) {
        Optional optionalM407of;
        boolean zA02;
        Integer num;
        Object[] objArr;
        String strA0m;
        String strLocaleSafe;
        if (this.A00 != C02P.A0H && (c58462jc.getTypeName() == null || !c58462jc.getTypeName().equals("Game"))) {
            String strA0m2 = c58462jc.A0m();
            String strA0l = c58462jc.A0l();
            ImmutableList immutableListA0c = c58462jc.A0c(334866017, C58462jc.class, -197155540);
            if (immutableListA0c == null || immutableListA0c.isEmpty()) {
                optionalM407of = Absent.INSTANCE;
                if (optionalM407of.isPresent()) {
                    return (String) optionalM407of.get();
                }
                if (c58462jc.getTypeName() != null) {
                    if (!c58462jc.getTypeName().equals("Video")) {
                        if (c58462jc.getTypeName().equals("Hashtag")) {
                            String strA0t = c58462jc.A0t(114586);
                            if (!Platform.stringIsNullOrEmpty(strA0t)) {
                                String typeName = c58462jc.getTypeName();
                                if (strA0l == null) {
                                    strA0l = "";
                                }
                                if (strA0m2 == null) {
                                    strA0m2 = "";
                                }
                                return A01(JD4.A00(typeName), strA0t, strA0l, strA0m2);
                            }
                        } else if (!c58462jc.getTypeName().equals("FamilyNonUserMember")) {
                            HT4 ht4 = (HT4) c58462jc.A0U(C58462jc.class, 148052296);
                            if (ht4 != null && (strA0m = ht4.A0m()) != null && !c58462jc.getTypeName().equals("ProductItem") && !c58462jc.getTypeName().equals("SalesPromo")) {
                                return A00(this, C0RG.A0H, strA0m);
                            }
                            if (c58462jc.getTypeName().equals("Page")) {
                                return A00(this, C0RG.A0H, strA0m2);
                            }
                            if (c58462jc.getTypeName().equals(AbstractC56223RyW.A00(7))) {
                                num = C0RG.A0B;
                            } else if (c58462jc.getTypeName().equals("Note")) {
                                num = C0RG.A0F;
                            } else if (!c58462jc.getTypeName().equals("KnowledgeNote") && !c58462jc.getTypeName().equals("FBGroupChatThreadPublicMetadata") && !c58462jc.getTypeName().equals("WorkKnowledgeCollection") && !c58462jc.getTypeName().equals("CoronavirusHub") && !c58462jc.getTypeName().equals("CrisisHub") && !c58462jc.getTypeName().equals("XFBTeamBasedFantasyGame") && !c58462jc.getTypeName().equals("XFBDailyFantasyGame") && !c58462jc.getTypeName().equals("ProxyPAYEntFlashSalesEvent") && !c58462jc.getTypeName().equals("SyntheticActor")) {
                                if (c58462jc.getTypeName().equals("GeneralGroupContextualProfile") && (strA0t = c58462jc.A0t(506361563)) != null) {
                                    num = C0RG.A05;
                                    objArr = new Object[2];
                                    objArr[0] = strA0m2;
                                    objArr[1] = strA0t;
                                    return A01(num, objArr);
                                }
                                if (!c58462jc.getTypeName().equals("GroupChallenge") && !c58462jc.getTypeName().equals("TitleSentenceLink") && !c58462jc.getTypeName().equals("XFBProductLink") && !c58462jc.getTypeName().equals("BatchMentions")) {
                                    String typeName2 = c58462jc.getTypeName();
                                    String strA0o = c58462jc.A0o();
                                    Integer numA00 = JD4.A00(typeName2);
                                    if (numA00 == C0RG.A0P || numA00 == C0RG.A1G || numA00 == C0RG.A0G) {
                                        if (Platform.stringIsNullOrEmpty(strA0o)) {
                                            zA02 = false;
                                        } else {
                                            try {
                                                Uri uriA04 = C0C4.A04(strA0o);
                                                zA02 = C0CU.A06(uriA04) ? false : C53A.A02(uriA04);
                                            } catch (Exception unused) {
                                            }
                                        }
                                        return zA02 ? StringFormatUtil.formatStrLocaleSafe(C33651cP.A1A, Uri.encode(strA0o)) : strA0o;
                                    }
                                    if (numA00 != C0RG.A0O && numA00 != C0RG.A0Q) {
                                        return ((numA00 == C0RG.A0L || numA00 == C0RG.A0M) && !Platform.stringIsNullOrEmpty(strA0o) && C0CU.A06(C0C4.A04(strA0o))) ? strA0o : A00(this, numA00, strA0m2);
                                    }
                                    if (!Platform.stringIsNullOrEmpty(strA0o)) {
                                        Uri uriA042 = C0C4.A04(strA0o);
                                        return A00(this, numA00, new Uri.Builder().path(uriA042.getPath()).query(uriA042.getQuery()).fragment(uriA042.getFragment()).toString());
                                    }
                                }
                            }
                            objArr = new Object[2];
                            objArr[0] = strA0m2;
                            String strA0t2 = c58462jc.A0o();
                            objArr[1] = strA0t2;
                            return A01(num, objArr);
                        }
                    }
                    return A00(this, JD4.A00(c58462jc.getTypeName()), strA0m2);
                }
                return null;
            }
            Enum enumA0h = AbstractC165607oQ.A0G(immutableListA0c, 0).A0h(EnumC39974Ixv.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -934964668);
            EnumC39974Ixv enumC39974Ixv = EnumC39974Ixv.REDIRECT_TO_CITY_GUIDE;
            String strA0o2 = AbstractC165607oQ.A0G(immutableListA0c, 0).A0o();
            if (enumA0h == enumC39974Ixv) {
                strLocaleSafe = strA0o2 != null ? AbstractC165607oQ.A0G(immutableListA0c, 0).A0o() : StringFormatUtil.formatStrLocaleSafe(C33651cP.A04, strA0m2, strA0l, "redirect_from_link", null, null);
            } else {
                if (strA0o2 != null) {
                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A0G, Uri.encode(AbstractC165607oQ.A0G(immutableListA0c, 0).A0o()));
                }
                optionalM407of = Absent.INSTANCE;
                if (optionalM407of.isPresent()) {
                }
            }
            optionalM407of = Optional.m407of(strLocaleSafe);
            if (optionalM407of.isPresent()) {
            }
        }
        return c58462jc.A0o();
    }
}
