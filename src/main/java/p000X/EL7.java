package p000X;

import android.text.TextUtils;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.games.model.InstantGameChannel;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.user.model.AlohaProxyUser;
import com.facebook.user.model.AlohaUser;
import com.facebook.user.model.ManagingParent;
import com.facebook.user.model.Name;
import com.facebook.user.model.NeoUserStatusSetting;
import com.facebook.user.model.NeoUserStatusTag;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EL7 {
    public final C83263ta A00 = (C83263ta) AbstractC272018e.A05(99882);

    @NeverInline
    public EL7() {
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(String str, Map map) {
        boolean z;
        if (map == null || !map.containsKey(str) || map.get(str) == null) {
            z = false;
        } else {
            z = true;
            if (AbstractC29281Ij.A0A(((HT4) map.get(str)).A0t(-1708833845))) {
            }
        }
        if (z) {
            try {
                return Integer.parseInt(((HT4) map.get(str)).A0t(-1708833845));
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Name A01(HS1 hs1) {
        String strSubstring;
        HT4 ht4 = (HT4) hs1;
        String strA0k = ht4.A0k();
        String strSubstring2 = null;
        if (strA0k != null) {
            C4GG it = ht4.A0c(106437344, C58462jc.class, 24026291).iterator();
            strSubstring = null;
            while (it.hasNext()) {
                HT4 ht42 = (HT4) it.next();
                int intValue = ht42.getIntValue(-1019779949);
                int intValue2 = intValue + ht42.getIntValue(-1106363674);
                Enum enumA0h = ht42.A0h(ELF.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3433459);
                if (enumA0h == ELF.FIRST) {
                    strSubstring2 = strA0k.substring(intValue, intValue2);
                } else if (enumA0h == ELF.LAST) {
                    strSubstring = strA0k.substring(intValue, intValue2);
                }
            }
        } else {
            strSubstring = null;
        }
        return new Name(strSubstring2, strSubstring, strA0k);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x037c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static User A02(EL3 el3) {
        Class<EL8> cls;
        int i;
        EL8 el8;
        Class<ELI> cls2;
        int i2;
        ImmutableList immutableListBuild;
        Class<ELP> cls3;
        int i3;
        TreeJNI treeJNIA0L;
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A18 = "GQLUserConverter";
        c1cpA0g.A04(el3.A0m());
        c1cpA0g.A1F = el3.A0t(1734904220);
        C1CR c1crA0F = ECH.A0F(el3);
        c1cpA0g.A00(c1crA0F);
        switch (el3.mTypeTag) {
            case 567424580:
                cls = EL8.class;
                i = 160005132;
                el8 = (EL8) el3.A0L(1254546617, cls, i);
                if (el8 != null) {
                    c1cpA0g.A0v = el3.A0l();
                    break;
                } else {
                    c1cpA0g.A0S = A01(el8);
                    C31685Eqm c31685Eqm = (C31685Eqm) el8.A0L(-234190070, C31685Eqm.class, -810688903);
                    if (c31685Eqm != null) {
                        c1cpA0g.A0T = A01(c31685Eqm);
                        break;
                    }
                }
                break;
            case 1911470645:
                cls = EL8.class;
                i = 2058675190;
                el8 = (EL8) el3.A0L(1254546617, cls, i);
                if (el8 != null) {
                }
                break;
        }
        c1cpA0g.A1O = el3.A0t(-265713450);
        c1cpA0g.A0h = ELA.A00(C18N.A0K(el3, -1058332932, 1679342960), C18N.A0K(el3, 1372341280, 1679342960), C18N.A0K(el3, -1065138896, 1679342960));
        boolean booleanValue = el3.getBooleanValue(908917545);
        c1cpA0g.A1f = booleanValue;
        ECJ.A14(el3, c1cpA0g);
        c1cpA0g.A2B = el3.getBooleanValue(2046506688);
        c1cpA0g.A1p = el3.getBooleanValue(662896582);
        c1cpA0g.A2J = el3.getBooleanValue(-1728689765);
        c1cpA0g.A0I = ECF.A07(el3, -1843959493);
        String strA0t = el3.A0t(65077265);
        if (!TextUtils.isEmpty(strA0t) && (treeJNIA0L = el3.A0L(1065241414, C58462jc.class, -1161602470)) != null && treeJNIA0L.getBooleanValue(-944669532)) {
            c1cpA0g.A1Q = strA0t;
        }
        c1cpA0g.A1e = el3.getBooleanValue(-220546204);
        c1cpA0g.A0g = ELB.A00(el3);
        Object objBOw = el3.BOw();
        if (objBOw != null) {
            c1cpA0g.A0f = ECJ.A0W((HT4) objBOw);
        }
        c1cpA0g.A1d = el3.getBooleanValue(-401406676);
        c1cpA0g.A2H = el3.getBooleanValue(707375980);
        c1cpA0g.A1v = el3.getBooleanValue(1659787470);
        c1cpA0g.A2D = el3.getBooleanValue(177515070);
        Enum enumA0h = el3.A0h(EL6.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2123609235);
        if (enumA0h != null) {
            c1cpA0g.A0z = enumA0h.toString();
        }
        c1cpA0g.A2O = el3.getBooleanValue(1396718445);
        c1cpA0g.A1f = booleanValue;
        String strA0t2 = el3.A0t(-875324);
        c1cpA0g.A0K = !AbstractC29281Ij.A0A(strA0t2) ? Long.parseLong(strA0t2) : 0L;
        c1cpA0g.A1r = !el3.getBooleanValue(-1234294370);
        c1cpA0g.A29 = el3.getBooleanValue(-965958303);
        c1cpA0g.A2C = el3.A0L(-360139541, C58462jc.class, -1829929656) != null;
        c1cpA0g.A0L = el3.getTimeValue(-1345409389);
        c1cpA0g.A0X = ELC.A00((EnumC121675o9) el3.A0h(EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -617021961));
        TreeJNI treeJNIA0L2 = el3.A0L(-600094315, C58462jc.class, 1372834045);
        c1cpA0g.A08 = treeJNIA0L2 != null ? AbstractC22354AkF.A01(treeJNIA0L2) : 0;
        TreeJNI treeJNIA0L3 = el3.A0L(1003689066, C58462jc.class, -199368575);
        c1cpA0g.A0A = treeJNIA0L3 != null ? AbstractC22354AkF.A01(treeJNIA0L3) : 0;
        HT4 ht4 = (HT4) el3.A0X(ELH.class, "NeoApprovedUserConnectable", 2020446187, 1948858444);
        c1cpA0g.A1H = ht4 != null ? ht4.A0t(-742647111) : null;
        String strA0t3 = el3.A0t(-1843381686);
        c1cpA0g.A1P = strA0t3 != null ? strA0t3 : null;
        if (c1crA0F == C1CR.A03) {
            c1cpA0g.A01 = (float) el3.getDoubleValue(-29772510);
            c1cpA0g.A1z = el3.getBooleanValue(797854486);
            c1cpA0g.A2M = el3.getBooleanValue(1565553213);
            c1cpA0g.A1n = el3.getBooleanValue(715993815);
            c1cpA0g.A0l = A04((ELG) el3.A0L(1737943201, ELG.class, -727647831));
            C58462jc c58462jcA0K = C18N.A0K(el3, 1044789589, -1327539386);
            if (c58462jcA0K == null) {
                immutableListBuild = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it = c58462jcA0K.A1J(1254365858).iterator();
                while (it.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                    String strA0m = ht4A0V.A0m();
                    if (strA0m != null) {
                        builder.add((Object) new AlohaProxyUser(strA0m, ht4A0V.A0t(114423389)));
                    }
                }
                immutableListBuild = builder.build();
            }
            c1cpA0g.A0m = immutableListBuild;
            c1cpA0g.A28 = el3.getBooleanValue(1594589286);
            switch (el3.mTypeTag) {
                case 567424580:
                    cls3 = ELP.class;
                    i3 = -1518260294;
                    break;
                case 1911470645:
                    cls3 = ELP.class;
                    i3 = 729822302;
                    break;
            }
            TreeJNI treeJNIA0L4 = el3.A0L(-1209078547, cls3, i3);
            if (treeJNIA0L4 != null) {
                int intValue = treeJNIA0L4.getIntValue(104080000);
                int intValue2 = treeJNIA0L4.getIntValue(99228);
                c1cpA0g.A05 = intValue;
                c1cpA0g.A04 = intValue2;
            }
        } else if (c1crA0F == C1CR.A05) {
            Integer num = el3.getBooleanValue(-592482624) ? C0RG.A01 : C0RG.A0C;
            Preconditions.checkNotNull(num);
            c1cpA0g.A0t = num;
            c1cpA0g.A2M = el3.getBooleanValue(-756277092);
            String strA0t4 = el3.A0t(-1642176151);
            if (!AbstractC29281Ij.A0A(strA0t4)) {
                c1cpA0g.A0v = strA0t4;
            }
            String strA0t5 = el3.A0t(1357418199);
            if (strA0t5 != null) {
                c1cpA0g.A1O = strA0t5;
            }
            c1cpA0g.A25 = el3.getBooleanValue(-1707437051);
            c1cpA0g.A24 = el3.getBooleanValue(-140493021);
            c1cpA0g.A26 = el3.getBooleanValue(311276174);
            c1cpA0g.A23 = el3.getBooleanValue(-143789102);
        } else if (c1crA0F == C1CR.A08) {
            A06(el3, c1cpA0g);
        } else if (c1crA0F == C1CR.A09) {
            A05(el3, c1cpA0g);
        }
        switch (el3.mTypeTag) {
            case 567424580:
                cls2 = ELI.class;
                i2 = 2009743907;
                break;
            case 1911470645:
                cls2 = ELI.class;
                i2 = 1216150222;
                break;
            default:
                c1cpA0g.A0E = ECF.A07(el3, 872021230);
                String strA0t6 = el3.A0t(-34444170);
                c1cpA0g.A0F = TextUtils.isEmpty(strA0t6) ? 0L : Long.parseLong(strA0t6);
                c1cpA0g.A1c = el3.getBooleanValue(458439203);
                c1cpA0g.A0H = System.currentTimeMillis();
                return ECF.A11(c1cpA0g);
        }
        HT4 ht4A0J = C18N.A0J(el3, cls2, -1479097612, i2);
        if (ht4A0J != null) {
            c1cpA0g.A03(AbstractC1920093d.A02((C8N0) ht4A0J.A0h(C8N0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1228196154)));
            c1cpA0g.A0Z = AbstractC1920093d.A00((C8N1) el3.A0h(C8N1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1907103615));
            c1cpA0g.A0j = C176518Mc.A01((ELK) ht4A0J.A0h(ELK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -483544115));
            if (c1crA0F != C1CR.A05) {
                c1cpA0g.A23 = ht4A0J.getBooleanValue(-143789102);
            }
        }
        c1cpA0g.A0E = ECF.A07(el3, 872021230);
        String strA0t62 = el3.A0t(-34444170);
        c1cpA0g.A0F = TextUtils.isEmpty(strA0t62) ? 0L : Long.parseLong(strA0t62);
        c1cpA0g.A1c = el3.getBooleanValue(458439203);
        c1cpA0g.A0H = System.currentTimeMillis();
        return ECF.A11(c1cpA0g);
    }

    public static UserKey A03(String str, Map map) {
        HT4 ht4A0J;
        if (map == null || !map.containsKey(str) || map.get(str) == null || (ht4A0J = C18N.A0J((HT4) map.get(str), C58462jc.class, 1960030857, -875908010)) == null) {
            return null;
        }
        return C18N.A0a(ht4A0J.A0m());
    }

    public static ImmutableList A04(ELG elg) {
        if (elg == null) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = elg.A0a(1880992959, C58462jc.class).iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            String strA0m = ht4A0V.A0m();
            if (strA0m != null) {
                builder.add((Object) new AlohaUser(A01((C31685Eqm) ht4A0V.A0L(1066871207, C31685Eqm.class, -810688903)), strA0m));
            }
        }
        return builder.build();
    }

    public static void A05(EL3 el3, C1CP c1cp) {
        C58462jc c58462jcA0K = C18N.A0K(el3, -1254814952, 1810746338);
        if (c58462jcA0K != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG it = c58462jcA0K.A1J(30219278).iterator();
            while (it.hasNext()) {
                String strA12 = ECI.A12(it);
                ManagingParent managingParent = new ManagingParent();
                managingParent.mId = strA12;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) managingParent);
            }
            c1cp.A0o = builder.build();
        }
        c1cp.A1A = el3.A0t(-1435060480);
        c1cp.A2N = el3.getBooleanValue(-1946290897);
        HT4 ht4A0J = C18N.A0J(el3, C58462jc.class, 791573251, -1416803347);
        NeoUserStatusSetting neoUserStatusSetting = null;
        if (ht4A0J != null) {
            HT4 ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 248346061, 1647831201);
            neoUserStatusSetting = new NeoUserStatusSetting(ht4A0J2 != null ? new NeoUserStatusTag(ht4A0J2.A0m(), ht4A0J2.A0t(96632902)) : null, (int) ht4A0J.getTimeValue(767170141), (int) ht4A0J.getTimeValue(-573446013));
        }
        c1cp.A0U = neoUserStatusSetting;
    }

    public static void A06(EL3 el3, C1CP c1cp) {
        HT4 ht4A0J;
        String strA0q;
        C58462jc c58462jcA0K;
        c1cp.A2E = el3.getBooleanValue(837536860);
        c1cp.A2L = el3.getBooleanValue(717057874);
        c1cp.A1a = el3.getBooleanValue(-155144336);
        c1cp.A1b = el3.getBooleanValue(-1337442736);
        c1cp.A1h = el3.getBooleanValue(910333305);
        c1cp.A2F = el3.getBooleanValue(-804627328);
        c1cp.A1t = el3.getBooleanValue(-486167309);
        ImmutableList<String> immutableListCopyOf = null;
        c1cp.A0Q = null;
        c1cp.A1s = el3.getBooleanValue(297677996);
        c1cp.A2M = el3.getBooleanValue(1565553213);
        EnumC681838w enumC681838w = (EnumC681838w) el3.A0h(EnumC681838w.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 844134022);
        if (enumC681838w != null) {
            int iOrdinal = enumC681838w.ordinal();
            if (iOrdinal == 1) {
                c1cp.A0p = C0RG.A00;
            } else if (iOrdinal == 3) {
                c1cp.A0p = C0RG.A01;
            } else if (iOrdinal == 4) {
                c1cp.A0p = C0RG.A0C;
            } else if (iOrdinal == 7) {
                c1cp.A0p = C0RG.A0N;
            } else if (iOrdinal != 5) {
                c1cp.A0p = C0RG.A0Y;
            } else {
                c1cp.A0p = C0RG.A0j;
            }
        }
        ImmutableList immutableListA0e = el3.A0e(EnumC32468FLk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1904206481);
        if (!immutableListA0e.isEmpty()) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG it = immutableListA0e.iterator();
            while (it.hasNext()) {
                switch (((EnumC32468FLk) it.next()).ordinal()) {
                    case 1:
                        builder.add((Object) FL3.COMMERCE_FAQ_ENABLED);
                        break;
                    case 2:
                        builder.add((Object) FL3.COMMERCE_NUX_ENABLED);
                        break;
                    case 3:
                        builder.add((Object) FL3.COMPOSER_INPUT_DISABLED);
                        break;
                    case 4:
                        builder.add((Object) FL3.IN_MESSENGER_SHOPPING_ENABLED);
                        break;
                    case 5:
                        builder.add((Object) FL3.NULL_STATE_CTA_BUTTON_ALWAYS_ENABLED);
                        break;
                    case 6:
                        builder.add((Object) FL3.STRUCTURED_MENU_ENABLED);
                        break;
                    case 7:
                        builder.add((Object) FL3.USER_CONTROL_TOPIC_MANAGE_ENABLED);
                        break;
                }
            }
            c1cp.A0k = builder.build();
        }
        HT4 ht4A0J2 = C18N.A0J(el3, C58462jc.class, -389744812, -560977491);
        if (ht4A0J2 != null && (ht4A0J = C18N.A0J(ht4A0J2, C58462jc.class, 1554253136, -925913220)) != null) {
            String strA0m = ht4A0J.A0m();
            HT4 ht4A0J3 = C18N.A0J(ht4A0J, C58462jc.class, -1058180099, -1170571582);
            if (ht4A0J3 == null || (c58462jcA0K = C18N.A0K(ht4A0J3, 869853039, 1574953658)) == null) {
                strA0q = null;
            } else {
                strA0q = AbstractC22361AkM.A0q(c58462jcA0K, C58462jc.class, -1724546052, -40924795);
                ImmutableList immutableListA1K = c58462jcA0K.A1K(102977279, 686486440);
                if (immutableListA1K != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C4GG it2 = immutableListA1K.iterator();
                    while (it2.hasNext()) {
                        String strA0v = AbstractC93734aB.A0V(it2).A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(113), -517618225);
                        if (strA0v != null) {
                            arrayListA0t.add(strA0v);
                        }
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                }
            }
            InstantGameChannel instantGameChannel = new InstantGameChannel();
            instantGameChannel.applicationId = strA0m;
            instantGameChannel.privacyText = strA0q;
            instantGameChannel.permissionList = immutableListCopyOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1cp.A0R = instantGameChannel;
        }
        ImmutableList immutableListA0c = el3.A0c(806617697, C121885oW.class, 1115908367);
        if (immutableListA0c.isEmpty()) {
            return;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableListA0c);
        while (c4ggA0e.hasNext()) {
            CallToAction callToActionA00 = AbstractC121895oX.A00((C121885oW) c4ggA0e.next());
            if (callToActionA00 != null) {
                builderA0x.add((Object) callToActionA00);
            }
        }
        c1cp.A0n = C1C4.A01(builderA0x);
    }

    public ParticipantInfo A07(C58462jc c58462jc) {
        WorkUserForeignEntityInfo workUserForeignEntityInfo;
        C58462jc c58462jcA0K = C18N.A0K(c58462jc, 266399994, -1892209117);
        String strA0m = c58462jcA0K.A0m();
        String strA0l = c58462jcA0K.A0l();
        C1CR c1crA0F = ECH.A0F(c58462jcA0K);
        HT4 ht4A0J = C18N.A0J(c58462jcA0K, C58462jc.class, -420572559, -996839745);
        if (ht4A0J != null) {
            workUserForeignEntityInfo = new WorkUserForeignEntityInfo((EnumC28091Ch) ht4A0J.A0g(EnumC28091Ch.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), ht4A0J.A0v(GraphQLStringDefUtil.A00(), "GraphQLWorkForeignEntityDetail", -1335224239));
        } else {
            workUserForeignEntityInfo = null;
        }
        if (strA0l == null) {
            this.A00.A00("GQLUserConverter.getParticipantInfoFromModel", strA0m);
        }
        return new ParticipantInfo(c1crA0F, C2MA.NOT_BLOCKED, C18N.A0a(strA0m), workUserForeignEntityInfo, C1CS.A05, strA0l, null, null, null, null, null, null, null, null, 0, 0, 0, -1L, 0L, 0L, 0L, 0L, false, false, false, false);
    }

    public ImmutableMap A08(Collection collection) {
        String strA0m;
        ImmutableMap.Builder builderA15 = ECF.A15();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            EL3 el3 = (EL3) it.next();
            if (el3 != null && (strA0m = el3.A0m()) != null) {
                builderA15.put(strA0m, A02(el3));
            }
        }
        return builderA15.build();
    }
}
