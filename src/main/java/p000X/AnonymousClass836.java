package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.836, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass836 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0271 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C26T A00(FbUserSession fbUserSession, C186418px c186418px, C1GB c1gb, C1GB c1gb2, C1GB c1gb3, C1GB c1gb4, C1GB c1gb5, C41681s6 c41681s6, C29V c29v, C29V c29v2, C29V c29v3, C29T c29t, MigColorScheme migColorScheme, InterfaceC22121Ag3 interfaceC22121Ag3, C83N c83n, AnonymousClass836 anonymousClass836, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Float f, Integer num, String str, List list, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        AnonymousClass271 anonymousClass271;
        C1GB c1gbA2N;
        AnonymousClass834 anonymousClass834;
        CharSequence charSequence5;
        CharSequence charSequence6;
        boolean z4;
        AnonymousClass271 anonymousClass2712;
        C2H9 c2h9A2N;
        C2H9 c2h9A2N2;
        String strValueOf;
        String string;
        AnonymousClass271 anonymousClass2713;
        C1GB c1gb6;
        Number number;
        EnumC34131dQ enumC34131dQ;
        Uri uriBuild;
        Object obj;
        AnonymousClass273 anonymousClass273A01;
        C1GB c1gbA2N2;
        if ((charSequence == null || charSequence.length() == 0) && ((charSequence3 == null || charSequence3.length() == 0) && c1gb2 == null && c186418px == null && c1gb5 == null)) {
            anonymousClass271 = null;
        } else {
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            if (c1gb2 != null) {
                C44301x5 c44301x5 = new C44301x5();
                c1gb2.measure(c41681s6, 0, 0, c44301x5);
                if (c44301x5.A01 > 0) {
                    AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A014.A0Y(0.0f);
                    anonymousClass273A014.A0Z(0.0f);
                    anonymousClass273A014.A1s(AnonymousClass277.START, EnumC45451zD.A04.A00());
                    anonymousClass273A014.A2P(c1gb2);
                    anonymousClass2712 = anonymousClass273A014.A00;
                } else {
                    anonymousClass2712 = null;
                }
                anonymousClass273A013.A2P(anonymousClass2712);
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                c26uA01.A0q(100.0f);
                C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                c2heA05.A2p(migColorScheme);
                c2heA05.A2o(c29t);
                c2heA05.A2n(c29v);
                c2heA05.A2q(charSequence);
                c2heA05.A2g(i2);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                c2heA05.A1t(anonymousClass277, enumC45451zD.A00());
                if (f != null) {
                    c2heA05.A0x(f.floatValue());
                }
                if (charSequence == null || charSequence.length() == 0) {
                    c2h9A2N = null;
                } else {
                    anonymousClass836.A01(fbUserSession, migColorScheme, c2heA05, z);
                    c2h9A2N = c2heA05.A2N();
                }
                c26uA01.A2P(c2h9A2N);
                AnonymousClass271 anonymousClass2714 = null;
                anonymousClass2714 = null;
                anonymousClass2714 = null;
                anonymousClass2714 = null;
                if (charSequence2 != null && charSequence2.length() != 0) {
                    EnumC183138jc enumC183138jc = EnumC183138jc.A02;
                    if (i == enumC183138jc.captionBodyType) {
                        EnumC34131dQ enumC34131dQ2 = enumC183138jc.migIconName;
                        if (enumC34131dQ2 != null) {
                            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                            Context contextA00 = FbInjector.A00();
                            int iA04 = c45761zkA0O.A04(enumC34131dQ2);
                            Resources resourcesA0F = C18N.A0F(contextA00);
                            Uri uriBuild2 = new Uri.Builder().scheme("android.resource").authority(resourcesA0F.getResourcePackageName(iA04)).appendPath(resourcesA0F.getResourceTypeName(iA04)).appendPath(resourcesA0F.getResourceEntryName(iA04)).build();
                            if (uriBuild2 != null) {
                                C1732486z c1732486z = new C1732486z(c41681s6, new C1732386y());
                                C1732386y c1732386y = c1732486z.A01;
                                c1732386y.A01 = fbUserSession;
                                BitSet bitSet = c1732486z.A02;
                                bitSet.set(1);
                                c1732386y.A04 = migColorScheme;
                                bitSet.set(0);
                                c1732386y.A06 = num;
                                c1732386y.A05 = charSequence2;
                                c1732386y.A03 = C29T.A02;
                                bitSet.set(3);
                                c1732386y.A02 = c29v;
                                bitSet.set(2);
                                c1732386y.A07 = uriBuild2.toString();
                                c1732386y.A09 = false;
                                c1732386y.A08 = true;
                                c1732486z.A0w(10.0f);
                                C18O.A13(c1732486z, enumC45451zD, AnonymousClass277.END);
                                AbstractC88894Cm.A02(bitSet, c1732486z.A03);
                                C18Q.A0O(c1732486z);
                                anonymousClass2714 = c1732386y;
                            }
                        }
                    } else {
                        if (i == EnumC183138jc.A04.captionBodyType) {
                            C45761zk c45761zkA0O2 = AbstractC93754aD.A0O();
                            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                            anonymousClass273A01.A27("has_caption_body_text_with_verified_badge_icon");
                            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                            c2heA0n.A2Z();
                            c2heA0n.A2n(c29v);
                            c2heA0n.A2q(charSequence2);
                            c2heA0n.A2g(i3);
                            C18O.A13(c2heA0n, enumC45451zD, AnonymousClass277.START);
                            anonymousClass836.A01(fbUserSession, migColorScheme, c2heA0n, z);
                            anonymousClass273A01.A2P(c2heA0n.A2N());
                            int iCsG = migColorScheme.CsG(EnumC45781zm.A02);
                            C2GG c2ggA05 = C2GF.A05(c41681s6);
                            c2ggA05.A2P(iCsG);
                            c2ggA05.A2T(c45761zkA0O2.A0A(EnumC34131dQ.A0x, iCsG));
                            EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
                            c2ggA05.A0p(AbstractC165607oQ.A02(enumC45451zD2));
                            c2ggA05.A0a(AbstractC165607oQ.A02(enumC45451zD2));
                            c2ggA05.A0h(AbstractC165607oQ.A02(enumC45451zD2));
                            c2ggA05.A0g(AbstractC165607oQ.A02(enumC45451zD2));
                            c2ggA05.A0G();
                            c1gbA2N2 = AbstractC165617oR.A0C(c2ggA05);
                        } else {
                            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                            anonymousClass273A01.A27("has_caption_body_text");
                            C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                            c2heA0n2.A2Z();
                            c2heA0n2.A2n(c29v);
                            c2heA0n2.A2q(charSequence2);
                            c2heA0n2.A2g(i3);
                            AbstractC93744aC.A1D(c2heA0n2, enumC45451zD);
                            anonymousClass836.A01(fbUserSession, migColorScheme, c2heA0n2, z);
                            c1gbA2N2 = c2heA0n2.A2N();
                        }
                        anonymousClass273A01.A2P(c1gbA2N2);
                        anonymousClass2714 = anonymousClass273A01.A00;
                    }
                }
                c26uA01.A2P(anonymousClass2714);
                boolean z5 = (c186418px == null || (c186418px.A02 == null && c186418px.A00 == null)) ? false : true;
                boolean zA02 = anonymousClass836.A02(c186418px);
                C2H9 c2h9A2N3 = null;
                if (z3 || !z5 || zA02) {
                    C2HE c2heA052 = C2H9.A05(c41681s6, 0);
                    c2heA052.A27("has_subtitle");
                    c2heA052.A2p(migColorScheme);
                    c2heA052.A2o(C29T.A04);
                    c2heA052.A2n(c29v2);
                    c2heA052.A2q(charSequence3);
                    c2heA052.A2g(i4);
                    c2heA052.A1t(anonymousClass277, enumC45451zD.A00());
                    if (charSequence3 != null && charSequence3.length() != 0) {
                        anonymousClass836.A01(fbUserSession, migColorScheme, c2heA052, z);
                        c2h9A2N3 = c2heA052.A2N();
                    }
                }
                c26uA01.A2P(c2h9A2N3);
                if (charSequence4 == null || charSequence4.length() == 0) {
                    c2h9A2N2 = null;
                } else {
                    C2HE c2heA053 = C2H9.A05(c41681s6, 0);
                    c2heA053.A27("has_body_description");
                    c2heA053.A2p(migColorScheme);
                    c2heA053.A2Z();
                    c2heA053.A2U();
                    c2heA053.A2q(charSequence4);
                    AbstractC93744aC.A1D(c2heA053, enumC45451zD);
                    if (f != null) {
                        c2heA053.A0y(f.floatValue());
                    }
                    anonymousClass836.A01(fbUserSession, migColorScheme, c2heA053, z);
                    c2h9A2N2 = c2heA053.A2N();
                }
                c26uA01.A2P(c2h9A2N2);
                C1732386y c1732386y2 = null;
                if (c186418px == null || (obj = c186418px.A01) == null) {
                    if (!anonymousClass836.A02(c186418px)) {
                        strValueOf = String.valueOf(charSequence3);
                        if (c186418px == null) {
                            string = null;
                        }
                        boolean z6 = true;
                        int i5 = c83n == C83N.A03 ? 1 : Integer.MAX_VALUE;
                        if (c186418px != null) {
                            C1732486z c1732486z2 = new C1732486z(c41681s6, new C1732386y());
                            c1732386y2 = c1732486z2.A01;
                            c1732386y2.A01 = fbUserSession;
                            BitSet bitSet2 = c1732486z2.A02;
                            bitSet2.set(1);
                            c1732386y2.A04 = migColorScheme;
                            bitSet2.set(0);
                            c1732386y2.A06 = num;
                            c1732386y2.A05 = strValueOf;
                            c1732386y2.A03 = C29T.A04;
                            bitSet2.set(3);
                            c1732386y2.A02 = c29v3;
                            bitSet2.set(2);
                            c1732386y2.A07 = string;
                            c1732386y2.A00 = i5;
                            if (anonymousClass836.A02(c186418px)) {
                                boolean z7 = z;
                                c1732386y2.A09 = z7;
                                AnonymousClass835.A0e.A00.get();
                                if (!AnonymousClass831.A01(fbUserSession) && !z) {
                                    z6 = false;
                                }
                                c1732386y2.A0B = z6;
                                c1732486z2.A1t(AnonymousClass277.START, string != null ? 10.0f : AbstractC165607oQ.A02(enumC45451zD));
                                c1732486z2.A1t(AnonymousClass277.END, enumC45451zD.A00());
                                c1732386y2.A0A = z;
                                AbstractC88894Cm.A05(bitSet2, c1732486z2.A03, 4);
                                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                    c1732486z2.A0D();
                                }
                            }
                        }
                        AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A015.A0q(100.0f);
                        anonymousClass273A015.A2P(c1732386y2);
                        anonymousClass2713 = anonymousClass273A015.A00;
                        c26uA01.A2P(anonymousClass2713);
                        c26uA01.A1o(C28u.CENTER);
                        c26uA01.A2R(C28u.FLEX_START);
                        anonymousClass273A013.A2P(c26uA01.A00);
                        anonymousClass273A012.A2O(anonymousClass273A013);
                        anonymousClass273A012.A2P(c1gb5);
                        if (str == null && z) {
                            AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c41681s6, null);
                            anonymousClass273A016.A0q(100.0f);
                            anonymousClass273A016.A2S(EnumC49622Gn.FLEX_END);
                            anonymousClass273A016.A25(C2GD.ABSOLUTE);
                            anonymousClass273A016.A1o(C28u.FLEX_END);
                            AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
                            anonymousClass273A016.A1t(anonymousClass2772, 6.0f);
                            C2HE c2heA054 = C2H9.A05(c41681s6, 0);
                            c2heA054.A2p(migColorScheme);
                            c2heA054.A2q(str);
                            c2heA054.A2o(C29T.A04);
                            c2heA054.A2n(C29V.A0G);
                            c2heA054.A2g(1);
                            c2heA054.A1s(anonymousClass2772, 10.0f);
                            anonymousClass836.A01(fbUserSession, migColorScheme, c2heA054, true);
                            anonymousClass273A016.A2P(c2heA054.A2N());
                            c1gb6 = anonymousClass273A016.A00;
                        } else {
                            c1gb6 = null;
                        }
                        anonymousClass273A012.A2P(c1gb6);
                        anonymousClass273A012.A2S(EnumC49622Gn.SPACE_BETWEEN);
                        anonymousClass271 = anonymousClass273A012.A00;
                    }
                    anonymousClass2713 = null;
                    c26uA01.A2P(anonymousClass2713);
                    c26uA01.A1o(C28u.CENTER);
                    c26uA01.A2R(C28u.FLEX_START);
                    anonymousClass273A013.A2P(c26uA01.A00);
                    anonymousClass273A012.A2O(anonymousClass273A013);
                    anonymousClass273A012.A2P(c1gb5);
                    if (str == null) {
                        c1gb6 = null;
                        anonymousClass273A012.A2P(c1gb6);
                        anonymousClass273A012.A2S(EnumC49622Gn.SPACE_BETWEEN);
                        anonymousClass271 = anonymousClass273A012.A00;
                    }
                } else {
                    strValueOf = obj.toString();
                }
                string = c186418px.A02;
                if ((string == null || string.length() == 0) && (number = (Number) c186418px.A00) != null) {
                    switch (number.intValue()) {
                        case 0:
                            enumC34131dQ = EnumC34131dQ.A0b;
                            Context contextA002 = FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02;
                            int iA05 = ((C45761zk) C272118f.A01(16710)).A05(enumC34131dQ, EnumC45771zl.SIZE_32);
                            Resources resources = contextA002.getResources();
                            C24750yX.A0C(resources);
                            uriBuild = new Uri.Builder().scheme("android.resource").authority(resources.getResourcePackageName(iA05)).appendPath(resources.getResourceTypeName(iA05)).appendPath(resources.getResourceEntryName(iA05)).build();
                            if (uriBuild != null) {
                                string = uriBuild.toString();
                                break;
                            }
                            anonymousClass2713 = null;
                            c26uA01.A2P(anonymousClass2713);
                            c26uA01.A1o(C28u.CENTER);
                            c26uA01.A2R(C28u.FLEX_START);
                            anonymousClass273A013.A2P(c26uA01.A00);
                            anonymousClass273A012.A2O(anonymousClass273A013);
                            anonymousClass273A012.A2P(c1gb5);
                            if (str == null) {
                            }
                            break;
                        case 1:
                            enumC34131dQ = EnumC34131dQ.A0K;
                            if (FbInjector.A02 != null) {
                            }
                            int iA052 = ((C45761zk) C272118f.A01(16710)).A05(enumC34131dQ, EnumC45771zl.SIZE_32);
                            Resources resources2 = contextA002.getResources();
                            C24750yX.A0C(resources2);
                            uriBuild = new Uri.Builder().scheme("android.resource").authority(resources2.getResourcePackageName(iA052)).appendPath(resources2.getResourceTypeName(iA052)).appendPath(resources2.getResourceEntryName(iA052)).build();
                            if (uriBuild != null) {
                            }
                            anonymousClass2713 = null;
                            c26uA01.A2P(anonymousClass2713);
                            c26uA01.A1o(C28u.CENTER);
                            c26uA01.A2R(C28u.FLEX_START);
                            anonymousClass273A013.A2P(c26uA01.A00);
                            anonymousClass273A012.A2O(anonymousClass273A013);
                            anonymousClass273A012.A2P(c1gb5);
                            if (str == null) {
                            }
                            break;
                        case 2:
                            enumC34131dQ = EnumC34131dQ.A0S;
                            if (FbInjector.A02 != null) {
                            }
                            int iA0522 = ((C45761zk) C272118f.A01(16710)).A05(enumC34131dQ, EnumC45771zl.SIZE_32);
                            Resources resources22 = contextA002.getResources();
                            C24750yX.A0C(resources22);
                            uriBuild = new Uri.Builder().scheme("android.resource").authority(resources22.getResourcePackageName(iA0522)).appendPath(resources22.getResourceTypeName(iA0522)).appendPath(resources22.getResourceEntryName(iA0522)).build();
                            if (uriBuild != null) {
                            }
                            anonymousClass2713 = null;
                            c26uA01.A2P(anonymousClass2713);
                            c26uA01.A1o(C28u.CENTER);
                            c26uA01.A2R(C28u.FLEX_START);
                            anonymousClass273A013.A2P(c26uA01.A00);
                            anonymousClass273A012.A2O(anonymousClass273A013);
                            anonymousClass273A012.A2P(c1gb5);
                            if (str == null) {
                            }
                            break;
                        case 3:
                            enumC34131dQ = EnumC34131dQ.A0O;
                            if (FbInjector.A02 != null) {
                            }
                            int iA05222 = ((C45761zk) C272118f.A01(16710)).A05(enumC34131dQ, EnumC45771zl.SIZE_32);
                            Resources resources222 = contextA002.getResources();
                            C24750yX.A0C(resources222);
                            uriBuild = new Uri.Builder().scheme("android.resource").authority(resources222.getResourcePackageName(iA05222)).appendPath(resources222.getResourceTypeName(iA05222)).appendPath(resources222.getResourceEntryName(iA05222)).build();
                            if (uriBuild != null) {
                            }
                            anonymousClass2713 = null;
                            c26uA01.A2P(anonymousClass2713);
                            c26uA01.A1o(C28u.CENTER);
                            c26uA01.A2R(C28u.FLEX_START);
                            anonymousClass273A013.A2P(c26uA01.A00);
                            anonymousClass273A012.A2O(anonymousClass273A013);
                            anonymousClass273A012.A2P(c1gb5);
                            if (str == null) {
                            }
                            break;
                        case 4:
                            enumC34131dQ = EnumC34131dQ.A0Y;
                            if (FbInjector.A02 != null) {
                            }
                            int iA052222 = ((C45761zk) C272118f.A01(16710)).A05(enumC34131dQ, EnumC45771zl.SIZE_32);
                            Resources resources2222 = contextA002.getResources();
                            C24750yX.A0C(resources2222);
                            uriBuild = new Uri.Builder().scheme("android.resource").authority(resources2222.getResourcePackageName(iA052222)).appendPath(resources2222.getResourceTypeName(iA052222)).appendPath(resources2222.getResourceEntryName(iA052222)).build();
                            if (uriBuild != null) {
                            }
                            anonymousClass2713 = null;
                            c26uA01.A2P(anonymousClass2713);
                            c26uA01.A1o(C28u.CENTER);
                            c26uA01.A2R(C28u.FLEX_START);
                            anonymousClass273A013.A2P(c26uA01.A00);
                            anonymousClass273A012.A2O(anonymousClass273A013);
                            anonymousClass273A012.A2P(c1gb5);
                            if (str == null) {
                            }
                            break;
                        case 5:
                            enumC34131dQ = EnumC34131dQ.A0Z;
                            if (FbInjector.A02 != null) {
                            }
                            int iA0522222 = ((C45761zk) C272118f.A01(16710)).A05(enumC34131dQ, EnumC45771zl.SIZE_32);
                            Resources resources22222 = contextA002.getResources();
                            C24750yX.A0C(resources22222);
                            uriBuild = new Uri.Builder().scheme("android.resource").authority(resources22222.getResourcePackageName(iA0522222)).appendPath(resources22222.getResourceTypeName(iA0522222)).appendPath(resources22222.getResourceEntryName(iA0522222)).build();
                            if (uriBuild != null) {
                            }
                            anonymousClass2713 = null;
                            c26uA01.A2P(anonymousClass2713);
                            c26uA01.A1o(C28u.CENTER);
                            c26uA01.A2R(C28u.FLEX_START);
                            anonymousClass273A013.A2P(c26uA01.A00);
                            anonymousClass273A012.A2O(anonymousClass273A013);
                            anonymousClass273A012.A2P(c1gb5);
                            if (str == null) {
                            }
                            break;
                        case 6:
                            enumC34131dQ = EnumC34131dQ.A54;
                            if (FbInjector.A02 != null) {
                            }
                            int iA05222222 = ((C45761zk) C272118f.A01(16710)).A05(enumC34131dQ, EnumC45771zl.SIZE_32);
                            Resources resources222222 = contextA002.getResources();
                            C24750yX.A0C(resources222222);
                            uriBuild = new Uri.Builder().scheme("android.resource").authority(resources222222.getResourcePackageName(iA05222222)).appendPath(resources222222.getResourceTypeName(iA05222222)).appendPath(resources222222.getResourceEntryName(iA05222222)).build();
                            if (uriBuild != null) {
                            }
                            anonymousClass2713 = null;
                            c26uA01.A2P(anonymousClass2713);
                            c26uA01.A1o(C28u.CENTER);
                            c26uA01.A2R(C28u.FLEX_START);
                            anonymousClass273A013.A2P(c26uA01.A00);
                            anonymousClass273A012.A2O(anonymousClass273A013);
                            anonymousClass273A012.A2P(c1gb5);
                            if (str == null) {
                            }
                            break;
                        case 7:
                            enumC34131dQ = EnumC34131dQ.A0M;
                            if (FbInjector.A02 != null) {
                            }
                            int iA052222222 = ((C45761zk) C272118f.A01(16710)).A05(enumC34131dQ, EnumC45771zl.SIZE_32);
                            Resources resources2222222 = contextA002.getResources();
                            C24750yX.A0C(resources2222222);
                            uriBuild = new Uri.Builder().scheme("android.resource").authority(resources2222222.getResourcePackageName(iA052222222)).appendPath(resources2222222.getResourceTypeName(iA052222222)).appendPath(resources2222222.getResourceEntryName(iA052222222)).build();
                            if (uriBuild != null) {
                            }
                            anonymousClass2713 = null;
                            c26uA01.A2P(anonymousClass2713);
                            c26uA01.A1o(C28u.CENTER);
                            c26uA01.A2R(C28u.FLEX_START);
                            anonymousClass273A013.A2P(c26uA01.A00);
                            anonymousClass273A012.A2O(anonymousClass273A013);
                            anonymousClass273A012.A2P(c1gb5);
                            if (str == null) {
                            }
                            break;
                        default:
                            anonymousClass2713 = null;
                            c26uA01.A2P(anonymousClass2713);
                            c26uA01.A1o(C28u.CENTER);
                            c26uA01.A2R(C28u.FLEX_START);
                            anonymousClass273A013.A2P(c26uA01.A00);
                            anonymousClass273A012.A2O(anonymousClass273A013);
                            anonymousClass273A012.A2P(c1gb5);
                            if (str == null) {
                            }
                            break;
                    }
                }
                boolean z62 = true;
                if (c83n == C83N.A03) {
                }
                if (c186418px != null) {
                }
                AnonymousClass273 anonymousClass273A0152 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A0152.A0q(100.0f);
                anonymousClass273A0152.A2P(c1732386y2);
                anonymousClass2713 = anonymousClass273A0152.A00;
                c26uA01.A2P(anonymousClass2713);
                c26uA01.A1o(C28u.CENTER);
                c26uA01.A2R(C28u.FLEX_START);
                anonymousClass273A013.A2P(c26uA01.A00);
                anonymousClass273A012.A2O(anonymousClass273A013);
                anonymousClass273A012.A2P(c1gb5);
                if (str == null) {
                }
            }
        }
        if (list == null || list.isEmpty()) {
            c1gbA2N = null;
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                AnonymousClass834 anonymousClass8342 = (AnonymousClass834) list.get(i6);
                CharSequence charSequence7 = anonymousClass8342.A05;
                if (charSequence7 != null) {
                    charSequence6 = charSequence7;
                    if (charSequence7.length() == 0) {
                        charSequence6 = "";
                    }
                }
                C6GF c6gfA05 = C6GE.A05(c41681s6);
                c6gfA05.A2P(fbUserSession);
                c6gfA05.A29(AbstractC10760Rg.A0V("xc", i6));
                EnumC34131dQ enumC34131dQ3 = anonymousClass8342.A01;
                C6GE c6ge = c6gfA05.A01;
                c6ge.A01 = enumC34131dQ3;
                c6ge.A03 = anonymousClass8342.A03;
                c6gfA05.A2Q(migColorScheme);
                c6gfA05.A2R(charSequence6);
                c6gfA05.A1a(c41681s6.A06(C1GE.A03, AnonymousClass835.class, "MigXmaTemplate", new Object[]{anonymousClass8342, interfaceC22121Ag3}, 1927954519));
                c6ge.A07 = anonymousClass8342.A07;
                c6ge.A02 = anonymousClass8342.A02;
                c6gfA05.A0Y(1.0f);
                if (charSequence7 == null || charSequence7.length() == 0) {
                    z4 = true;
                    if (enumC34131dQ3 == null) {
                        z4 = false;
                    }
                }
                c6ge.A06 = z4;
                builder.add((Object) c6gfA05.A2N());
            }
            if (list.size() != 2 || (!((charSequence5 = (anonymousClass834 = (AnonymousClass834) list.get(1)).A05) == null || charSequence5.length() == 0) || anonymousClass834.A01 == null)) {
                C83P c83pA05 = C83O.A05(c41681s6);
                c83pA05.A2S(builder.build());
                EnumC45451zD enumC45451zD3 = EnumC45451zD.A04;
                c83pA05.A2Q(enumC45451zD3.A00());
                EnumC45451zD enumC45451zD4 = EnumC45451zD.A05;
                c83pA05.A2P(enumC45451zD4.A00());
                c83pA05.A2R(enumC45451zD4.A00());
                c83pA05.A1s(AnonymousClass277.TOP, enumC45451zD3.A00());
                c1gbA2N = c83pA05.A2N();
            } else {
                c1gbA2N = new C196149Mj(fbUserSession, C1C4.A01(builder));
            }
        }
        float fA02 = c83n == C83N.A03 ? AbstractC165607oQ.A02(EnumC45451zD.A06) : (c186418px == null || (c186418px.A02 == null && c186418px.A00 == null)) ? EnumC45451zD.A04.A00() : 10.0f;
        if (anonymousClass271 == null && c1gbA2N == null && c1gb3 == null && c1gb4 == null && (!z2 || c1gb == null)) {
            return null;
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A1t(AnonymousClass277.TOP, EnumC45451zD.A04.A00());
        c26uA012.A1t(AnonymousClass277.BOTTOM, fA02);
        c26uA012.A2P(z2 ? c1gb : null);
        c26uA012.A2P(anonymousClass271);
        c26uA012.A2P(c1gb3);
        c26uA012.A2P(c1gbA2N);
        c26uA012.A2P(c1gb4);
        return c26uA012.A00;
    }

    private final void A01(FbUserSession fbUserSession, MigColorScheme migColorScheme, C2HE c2he, boolean z) {
        if (!z) {
            AnonymousClass835.A0e.A00.get();
            if (!AnonymousClass831.A01(fbUserSession)) {
                return;
            }
        }
        C2H9 c2h9 = c2he.A01;
        c2h9.A05 = 4.0f;
        c2h9.A04 = 0.5f;
        c2h9.A0B = migColorScheme.CsG(EnumC84673wg.A03);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A02(C186418px c186418px) {
        Boolean boolValueOf;
        Object obj;
        String str;
        Object obj2 = null;
        if (c186418px != null) {
            String str2 = c186418px.A02;
            if (str2 == null || !AbstractC18130li.A0V(str2, "app_messenger_color", false)) {
                obj2 = c186418px.A00;
                if (obj2 != C0RG.A0C) {
                }
            }
        } else if (obj2 != C0RG.A0C) {
            Object obj3 = null;
            if (c186418px == null || (str = c186418px.A02) == null) {
                boolValueOf = null;
                if (c186418px != null) {
                }
                boolean z = obj3 == C0RG.A01;
                if (!C24750yX.areEqual(boolValueOf, true) && !z) {
                    obj = null;
                    if (c186418px != null) {
                        String str3 = c186418px.A02;
                        if (str3 != null && AbstractC18130li.A0V(str3, "app_horizon", false)) {
                            return true;
                        }
                        obj = c186418px.A00;
                    }
                    if (obj == C0RG.A15) {
                        return false;
                    }
                }
            } else {
                boolValueOf = Boolean.valueOf(AbstractC18130li.A0V(str, "app_facebook_color", false));
            }
            obj3 = c186418px.A00;
            if (obj3 == C0RG.A01) {
            }
            if (!C24750yX.areEqual(boolValueOf, true)) {
                obj = null;
                if (c186418px != null) {
                }
                if (obj == C0RG.A15) {
                }
            }
        }
        return true;
    }
}
