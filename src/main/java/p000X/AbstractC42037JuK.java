package p000X;

import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.CreatorAttribution;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JuK */
/* loaded from: classes8.dex */
public abstract class AbstractC42037JuK {
    public static EZI A00(ImageAspectRatio imageAspectRatio, String str) {
        EZI ezi = new EZI(106);
        ezi.A0A("prompt", str);
        ezi.A0A("client_mutation_id", AbstractC066106z.A00().toString());
        ezi.A0A("orientation", A09(imageAspectRatio));
        return ezi;
    }

    public static C39433Iox A01(Object obj) {
        return new C39433Iox(A05((CQD) ((C39433Iox) obj).A00));
    }

    public static final C40966JZv A02(L66 l66, ImageAspectRatio imageAspectRatio, String str, String str2, String str3, String str4) {
        HT4 ht4;
        String strA0n;
        Object next;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        C24750yX.A0G(str, 1);
        Object objAsc = l66.Asc();
        if (objAsc == null || (strA0n = (ht4 = (HT4) objAsc).A0n()) == null) {
            return null;
        }
        String strA0u = AbstractC36438HSt.A0u(ht4, -859601281);
        String strA0t = ht4.A0t(1847552473);
        String strA0t2 = ht4.A0t(37109963);
        EnumC40019Iyi enumC40019Iyi = EnumC40019Iyi.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        EnumC39826IvX enumC39826IvXA04 = A04((EnumC40019Iyi) ht4.A0h(enumC40019Iyi, 1939875509));
        String strA0t3 = ht4.A0t(-861072765);
        Iterator<E> it = EnumC40013Iyc.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((EnumC40013Iyc) next).value, strA0t3)) {
                break;
            }
        }
        EnumC40013Iyc enumC40013Iyc = (EnumC40013Iyc) next;
        if (enumC40013Iyc == null) {
            enumC40013Iyc = EnumC40013Iyc.A02;
        }
        EnumC40019Iyi enumC40019Iyi2 = (EnumC40019Iyi) ht4.A0h(enumC40019Iyi, 1939875509);
        if (imageAspectRatio == null) {
            imageAspectRatio2 = ImageAspectRatio.A03;
        }
        return new C40966JZv(null, enumC39826IvXA04, enumC40013Iyc, strA0u, strA0n, str, strA0t, strA0t2, str2, null, strA0n, str3, str4, (enumC40019Iyi2 == null || enumC40019Iyi2.ordinal() != 2) ? imageAspectRatio2 == ImageAspectRatio.A03 ? ImagineNetworkService.A0B : ImagineNetworkService.A0A : imageAspectRatio2 == ImageAspectRatio.A03 ? ImagineNetworkService.A09 : ImagineNetworkService.A08, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C41774JnK A03(InterfaceC44707L2p interfaceC44707L2p) {
        HT4 ht4 = (HT4) interfaceC44707L2p;
        String strA0t = ht4.A0t(1561923207);
        if (strA0t == null) {
            strA0t = "";
        }
        String strA0t2 = ht4.A0t(-979805852);
        if (strA0t2 == null) {
            strA0t2 = "";
        }
        return new C41774JnK(null, C0RG.A00, strA0t, strA0t2, ht4.A0t(1022542301), ht4.A0t(-877823864), AbstractC36437HSs.A14(ht4, EnumC39981Iy6.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1939875509), AbstractC36437HSs.A14(ht4, EnumC40035Iz1.A0j, -1183762788), ht4.A0t(-798298666));
    }

    public static final EnumC39826IvX A04(EnumC40019Iyi enumC40019Iyi) {
        if (enumC40019Iyi != null) {
            int iOrdinal = enumC40019Iyi.ordinal();
            if (iOrdinal == 5) {
                return EnumC39826IvX.A04;
            }
            if (iOrdinal == 2) {
                return EnumC39826IvX.A02;
            }
            if (iOrdinal == 11) {
                return EnumC39826IvX.A07;
            }
            if (iOrdinal == 10) {
                return EnumC39826IvX.A06;
            }
            if (iOrdinal == 3) {
                return EnumC39826IvX.A03;
            }
        }
        return EnumC39826IvX.A05;
    }

    public static final ImagineError A05(CQD cqd) {
        C24750yX.A0G(cqd, 0);
        if (cqd instanceof C39653Ish) {
            return new ImagineError.InvalidResponse(null);
        }
        Throwable th = ((C25876CHw) cqd).A00;
        ImagineError.GraphQLFailure graphQLFailure = new ImagineError.GraphQLFailure();
        graphQLFailure.A00 = th;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return graphQLFailure;
    }

    public static ImagineError A06(Object obj) {
        return A05((CQD) ((C39433Iox) obj).A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImagineGeneratedMedia A07(EnumC40013Iyc enumC40013Iyc, L66 l66, ImageAspectRatio imageAspectRatio, Boolean bool, String str, String str2, String str3, String str4, String str5, C03R c03r) {
        HT4 ht4;
        String strA0n;
        boolean booleanValue;
        String strA0t;
        Object next;
        C03R c03r2 = c03r;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        C24750yX.A0G(str, 1);
        Object objAsc = l66.Asc();
        if (objAsc == null || (strA0n = (ht4 = (HT4) objAsc).A0n()) == null) {
            return null;
        }
        if (ht4.hasFieldValue(269273472)) {
            booleanValue = ht4.getBooleanValue(269273472);
        } else if (ht4.A0t(37109963) != null) {
            booleanValue = true;
            if (ht4.A0t(1847552473) == null) {
                booleanValue = false;
            }
        }
        String strA0u = AbstractC36438HSt.A0u(ht4, -859601281);
        Object objAsc2 = l66.Asc();
        if (objAsc2 == null || (strA0t = ((HT4) objAsc2).A0t(158575112)) == null) {
            strA0t = str;
        }
        String strA0t2 = ht4.A0t(1847552473);
        String strA0t3 = ht4.A0t(37109963);
        EnumC40019Iyi enumC40019Iyi = EnumC40019Iyi.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        EnumC39826IvX enumC39826IvXA04 = A04((EnumC40019Iyi) ht4.A0h(enumC40019Iyi, 1939875509));
        if (c03r == null) {
            EnumC40019Iyi enumC40019Iyi2 = (EnumC40019Iyi) ht4.A0h(enumC40019Iyi, 1939875509);
            if (imageAspectRatio == null) {
                imageAspectRatio2 = ImageAspectRatio.A03;
            }
            c03r2 = (enumC40019Iyi2 == null || enumC40019Iyi2.ordinal() != 2) ? imageAspectRatio2 == ImageAspectRatio.A03 ? ImagineNetworkService.A0B : ImagineNetworkService.A0A : imageAspectRatio2 == ImageAspectRatio.A03 ? ImagineNetworkService.A09 : ImagineNetworkService.A08;
        }
        String strA0t4 = ht4.A0t(-861072765);
        Iterator<E> it = EnumC40013Iyc.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((EnumC40013Iyc) next).value, strA0t4)) {
                break;
            }
        }
        EnumC40013Iyc enumC40013Iyc2 = (EnumC40013Iyc) next;
        if (enumC40013Iyc2 == null) {
            enumC40013Iyc2 = enumC40013Iyc == null ? EnumC40013Iyc.A02 : enumC40013Iyc;
        }
        return new ImagineGeneratedMedia(enumC39826IvXA04, enumC40013Iyc2, null, null, null, bool, strA0n, strA0u, strA0t, str2, strA0t2, strA0t3, str3, str4, ht4.A0t(497766598), ht4.A0t(-1132784995), str5, null, AnonymousClass001.A0t(), c03r2, booleanValue, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0030 A[PHI: r0
      0x0030: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v61 java.lang.String) binds: [B:113:0x0023, B:115:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x014c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01d9 A[PHI: r4
      0x01d9: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v6 java.lang.String) binds: [B:174:0x01c4, B:176:0x01d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x01fd A[PHI: r2 r13
      0x01fd: PHI (r2v13 java.lang.Object) = (r2v31 java.lang.Object), (r2v32 java.lang.Object) binds: [B:183:0x01f9, B:150:0x013f] A[DONT_GENERATE, DONT_INLINE]
      0x01fd: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v4 java.lang.String) binds: [B:183:0x01f9, B:150:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0247  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImagineSuggestion A08(L3M l3m) {
        String str;
        boolean booleanValue;
        Object next;
        EnumC39826IvX enumC39826IvX;
        Object next2;
        CreatorAttribution creatorAttribution;
        Object obj;
        Object obj2;
        String strA1J;
        Object obj3;
        Long lA0g;
        String strA1J2;
        Object obj4;
        Object obj5;
        Object obj6;
        String strA0t;
        Object obj7;
        String strA0t2;
        C24750yX.A0G(l3m, 0);
        HT4 ht4 = (HT4) l3m;
        String strA0t3 = ht4.A0t(1022542301);
        SuggestionsPromptMetadata suggestionsPromptMetadata = null;
        suggestionsPromptMetadata = null;
        if (strA0t3 == null && (strA0t3 = ht4.A0t(-979805852)) == null) {
            return null;
        }
        String strA0t4 = ht4.A0t(-176345728);
        if (strA0t4 == null) {
            strA0t4 = ht4.A0t(1561923207);
            str = strA0t3;
            if (strA0t4 != null) {
                str = strA0t4;
            }
        }
        if (ht4.hasFieldValue(269273472)) {
            booleanValue = ht4.getBooleanValue(269273472);
        } else if (ht4.A0t(1387593311) != null) {
            booleanValue = true;
            if (ht4.A0t(762863301) == null) {
                booleanValue = false;
            }
        }
        String strA0t5 = ht4.A0t(-877823864);
        EnumC39981Iy6 enumC39981Iy6 = EnumC39981Iy6.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        if (ht4.A0h(enumC39981Iy6, 1939875509) == null) {
            enumC39826IvX = EnumC39826IvX.A04;
        } else {
            String strA14 = AbstractC36437HSs.A14(ht4, enumC39981Iy6, 1939875509);
            Iterator<E> it = EnumC39826IvX.A00.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (C24750yX.areEqual(((EnumC39826IvX) next).name(), strA14)) {
                    break;
                }
            }
            enumC39826IvX = (EnumC39826IvX) next;
            if (enumC39826IvX == null) {
                enumC39826IvX = EnumC39826IvX.A05;
            }
        }
        String strA142 = AbstractC36437HSs.A14(ht4, EnumC40035Iz1.A0j, -1183762788);
        Iterator<E> it2 = EnumC39849Ivu.A00.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (C24750yX.areEqual(next2.toString(), strA142)) {
                break;
            }
        }
        EnumC39849Ivu enumC39849Ivu = (EnumC39849Ivu) next2;
        if (enumC39849Ivu == null) {
            enumC39849Ivu = EnumC39849Ivu.A0I;
        }
        String strA0t6 = ht4.A0t(1387593311);
        String strA0t7 = ht4.A0t(762863301);
        Object obj8 = (L3K) ht4.A0L(42437868, IBL.class, -1826177619);
        if (obj8 == null || (obj7 = (InterfaceC44733L3p) AbstractC165607oQ.A0H((HT4) obj8, C38208IBt.class, -951574209, 1497655289)) == null) {
            creatorAttribution = null;
        } else {
            HT4 ht42 = (HT4) obj7;
            String strA0m = ht42.A0m();
            creatorAttribution = null;
            if (strA0m != null && (strA0t2 = ht42.A0t(-265713450)) != null) {
                String strA0t8 = ht42.A0t(715085080);
                boolean booleanValue2 = ht42.getBooleanValue(1565553213);
                creatorAttribution = new CreatorAttribution();
                creatorAttribution.A00 = strA0m;
                creatorAttribution.A01 = strA0t2;
                creatorAttribution.A02 = strA0t8;
                creatorAttribution.A03 = booleanValue2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        Object obj9 = (L3L) ht4.A0L(-1893206215, IBM.class, 1087275025);
        if (obj9 != null && (obj = (InterfaceC44736L3s) AbstractC165607oQ.A0H((HT4) obj9, C38211IBw.class, -1554751796, 2116711834)) != null) {
            HT4 ht43 = (HT4) obj;
            String str2 = (String) AbstractC12100Xa.A0V(AbstractC93764aE.A0R(ht43, 1685821847));
            Object obj10 = (InterfaceC44735L3r) ht43.A0L(1597460462, C38210IBv.class, 1955802992);
            String strA0t9 = null;
            suggestionsPromptMetadata = null;
            if (obj10 != null) {
                Object obj11 = (InterfaceC44734L3q) ((HT4) obj10).A0L(708370837, C38209IBu.class, 598604614);
                obj2 = obj11;
                if (obj11 != null) {
                    strA1J = AbstractC36435HSq.A1J(obj11);
                    obj6 = obj11;
                }
                strA0t = ((HT4) obj10).A0t(1324364035);
                obj3 = obj6;
                if (strA0t == null) {
                    lA0g = AbstractC18180ln.A0g(strA0t);
                    obj5 = obj6;
                } else {
                    lA0g = null;
                    obj5 = obj3;
                    if (obj10 == null) {
                        strA1J2 = null;
                        obj4 = obj3;
                    }
                    if (strA1J2 != null || str2 == null || !AbstractC18130li.A0Q(str2)) {
                        String strA1J3 = obj10 == null ? AbstractC36435HSq.A1J(obj10) : null;
                        if (str2 != null || !AbstractC22353AkE.A1Z(str2)) {
                            str2 = null;
                        }
                        String strA0k = obj10 == null ? ((HT4) obj10).A0k() : null;
                        if (obj4 == null) {
                            HT4 ht44 = (HT4) obj4;
                            strA0t9 = ht44.A0t(715085080);
                            boolean z = ht44.getBooleanValue(1565553213);
                            SuggestionsPromptMetadata suggestionsPromptMetadata2 = new SuggestionsPromptMetadata();
                            suggestionsPromptMetadata2.A04 = strA1J3;
                            suggestionsPromptMetadata2.A00 = lA0g;
                            suggestionsPromptMetadata2.A02 = strA1J;
                            suggestionsPromptMetadata2.A05 = str2;
                            suggestionsPromptMetadata2.A01 = strA0k;
                            suggestionsPromptMetadata2.A06 = z;
                            suggestionsPromptMetadata2.A03 = strA0t9;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            suggestionsPromptMetadata = suggestionsPromptMetadata2;
                        }
                    }
                }
                strA1J2 = AbstractC36435HSq.A1J(obj10);
                obj4 = obj5;
                if (strA1J2 != null) {
                    if (obj10 == null) {
                    }
                    if (str2 != null) {
                        str2 = null;
                        if (obj10 == null) {
                        }
                        if (obj4 == null) {
                        }
                    }
                }
            } else {
                obj2 = null;
            }
            strA1J = null;
            obj6 = obj2;
            obj3 = obj2;
            if (obj10 != null) {
                strA0t = ((HT4) obj10).A0t(1324364035);
                obj3 = obj6;
                if (strA0t == null) {
                }
                strA1J2 = AbstractC36435HSq.A1J(obj10);
                obj4 = obj5;
                if (strA1J2 != null) {
                }
            }
        }
        boolean booleanValue3 = ht4.hasFieldValue(-1333104338) ? ht4.getBooleanValue(-1333104338) : false;
        EnumC39996IyL enumC39996IyL = (EnumC39996IyL) ht4.A0h(EnumC39996IyL.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1261014186);
        if (enumC39996IyL == null) {
            enumC39996IyL = EnumC39996IyL.SUGGESTED;
        }
        String strA0t10 = ht4.A0t(-798298666);
        String strA0e = C18O.A0e();
        C24750yX.A0G(strA0e, 12);
        ImagineSuggestion imagineSuggestion = new ImagineSuggestion();
        imagineSuggestion.A08 = strA0t3;
        imagineSuggestion.A05 = str;
        imagineSuggestion.A07 = strA0t5;
        imagineSuggestion.A03 = enumC39849Ivu;
        imagineSuggestion.A00 = enumC39826IvX;
        imagineSuggestion.A0D = booleanValue;
        imagineSuggestion.A0A = strA0t6;
        imagineSuggestion.A0B = strA0t7;
        imagineSuggestion.A02 = creatorAttribution;
        imagineSuggestion.A04 = suggestionsPromptMetadata;
        imagineSuggestion.A0C = booleanValue3;
        imagineSuggestion.A06 = strA0e;
        imagineSuggestion.A01 = enumC39996IyL;
        imagineSuggestion.A09 = strA0t10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return imagineSuggestion;
    }

    public static final String A09(ImageAspectRatio imageAspectRatio) {
        int iA0D = AbstractC36436HSr.A0D(imageAspectRatio, 0);
        if (iA0D == 1) {
            return "SQUARE";
        }
        if (iA0D == 0) {
            return "VERTICAL";
        }
        throw C18N.A16();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List A0A(InterfaceC44721L3d interfaceC44721L3d) {
        ImmutableList immutableListA0c = ((HT4) interfaceC44721L3d).A0c(231733138, C38195IBg.class, 169692872);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
        Iterator<E> it = immutableListA0c.iterator();
        while (it.hasNext()) {
            ImagineSuggestion imagineSuggestionA08 = A08((L3M) AbstractC165607oQ.A0H((HT4) ((InterfaceC44720L3c) it.next()), IBN.class, 1016514438, -1456627657));
            if (imagineSuggestionA08 != null) {
                arrayListA0y.add(imagineSuggestionA08);
            }
        }
        return arrayListA0y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List A0B(InterfaceC44724L3g interfaceC44724L3g) {
        ImmutableList immutableListA0c = ((HT4) interfaceC44724L3g).A0c(-1078031089, C38197IBi.class, 1314815037);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
        Iterator<E> it = immutableListA0c.iterator();
        while (it.hasNext()) {
            ImagineSuggestion imagineSuggestionA08 = A08((L3M) AbstractC165607oQ.A0H((HT4) ((InterfaceC44722L3e) it.next()), IBN.class, 1016514438, -1456627657));
            if (imagineSuggestionA08 != null) {
                arrayListA0y.add(imagineSuggestionA08);
            }
        }
        return arrayListA0y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List A0C(InterfaceC44724L3g interfaceC44724L3g) {
        ImmutableList immutableListA0c = ((HT4) interfaceC44724L3g).A0c(-1651369353, C38198IBj.class, 934382491);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
        Iterator<E> it = immutableListA0c.iterator();
        while (it.hasNext()) {
            ImagineSuggestion imagineSuggestionA08 = A08((L3M) AbstractC165607oQ.A0H((HT4) ((InterfaceC44723L3f) it.next()), IBN.class, 1016514438, -1456627657));
            if (imagineSuggestionA08 != null) {
                arrayListA0y.add(imagineSuggestionA08);
            }
        }
        return arrayListA0y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A0D(AbstractCollection abstractCollection, Iterator it) {
        InterfaceC44724L3g interfaceC44724L3g = (InterfaceC44724L3g) it.next();
        HT4 ht4 = (HT4) interfaceC44724L3g;
        abstractCollection.add(new SpotlightItem(ht4.A0q(), ht4.A0i(), A0B(interfaceC44724L3g), A0C(interfaceC44724L3g), ht4.getBooleanValue(-1991961678)));
    }
}
