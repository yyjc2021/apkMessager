package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6eb */
/* loaded from: classes4.dex */
public final class C138696eb {
    public InterfaceC76673fl A00;
    public final C0M4 A02 = new C271818c(284);
    public final C0M4 A03 = new C271918d((InterfaceC76673fl) null, 68354);
    public final C0M4 A04 = new C271918d((InterfaceC76673fl) null, 68386);
    public final C0M4 A05 = new C271818c(67757);
    public final C0M4 A01 = new C271918d((InterfaceC76673fl) null, 66026);

    public C138696eb(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 4;
        }
    }

    @NeverInline
    public static Tree A01() {
        Object obj = HTY.A01;
        C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("XMALayoutInfo", C64Z.class, -1874146071);
        c64z.setString("layout_type", "ADMIN");
        return c64z.getResult(C58462jc.class, -1874146071);
    }

    public static C138736ef A02(C0C9 c0c9, C130766Df c130766Df) {
        String string;
        String string2 = c130766Df.mResultSet.getString(0, 26);
        String string3 = c130766Df.mResultSet.getString(0, 18);
        String string4 = c130766Df.mResultSet.getString(0, 19);
        Long nullableLong = c130766Df.mResultSet.getNullableLong(0, 20);
        String strA04 = c0c9.A04(Long.valueOf(nullableLong == null ? 0L : nullableLong.longValue()), string3, string4, false);
        if (string2 == null && strA04 == null) {
            return null;
        }
        Object obj = HTY.A01;
        C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("Media", C64Z.class, 1449442550);
        if (string2 != null || strA04 != null) {
            Integer nullableInteger = c130766Df.mResultSet.getNullableInteger(0, 34);
            Integer nullableInteger2 = c130766Df.mResultSet.getNullableInteger(0, 33);
            C64Z c64zA00 = C119085j7.A00();
            c64zA00.A07(Property.ICON_TEXT_FIT_HEIGHT, nullableInteger == null ? 0 : nullableInteger.intValue());
            c64zA00.A07(Property.ICON_TEXT_FIT_WIDTH, nullableInteger2 == null ? 0 : nullableInteger2.intValue());
            if (string2 == null) {
                string2 = strA04;
            }
            c64zA00.setString(TraceFieldType.Uri, string2);
            Tree result = c64zA00.getResult(C119085j7.class, 537206042);
            c64z.setTree("imageLarge", result);
            c64z.setTree("image", result);
            if (strA04 != null && (string = c130766Df.mResultSet.getString(0, 21)) != null && (string.startsWith("video/") || string.startsWith("image/"))) {
                c64z.setString(ECE.A00(77), strA04);
                Long nullableLong2 = c130766Df.mResultSet.getNullableLong(0, 22);
                if (nullableLong2 != null) {
                    c64z.A07(ECE.A00(18), nullableLong2.intValue());
                }
                c64z.A0A("is_playable", true);
                if (c130766Df.mResultSet.getString(0, 21) != null && AbstractC93734aB.A16(c130766Df, 0, 21).contains("image/gif")) {
                    c64z.setTree("animated_image", ((TreeBuilderJNI) C58482jf.A00().newTreeBuilder("Image", C64Z.class, -1912895114)).getResult(C58462jc.class, -1912895114));
                }
            }
        }
        c64z.setString("id", c130766Df.mResultSet.getString(0, 9));
        return (C138736ef) c64z.getResult(C138736ef.class, 1449442550);
    }

    public static C138736ef A03(C6S2 c6s2, int i) {
        if (c6s2.mResultSet.getString(i, 5) == null) {
            return null;
        }
        Integer nullableInteger = c6s2.mResultSet.getNullableInteger(i, 10);
        Integer nullableInteger2 = c6s2.mResultSet.getNullableInteger(i, 9);
        C64Z c64zA00 = C119085j7.A00();
        c64zA00.A07(Property.ICON_TEXT_FIT_HEIGHT, AbstractC93754aD.A03(nullableInteger));
        c64zA00.A07(Property.ICON_TEXT_FIT_WIDTH, nullableInteger2 != null ? nullableInteger2.intValue() : 0);
        c64zA00.setString(TraceFieldType.Uri, AbstractC93734aB.A16(c6s2, i, 5));
        Tree result = c64zA00.getResult(C119085j7.class, 537206042);
        TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("Media", C64Z.class, -727321470);
        treeBuilderJNI.setTree("imageLarge", result);
        return (C138736ef) treeBuilderJNI.getResult(C138736ef.class, -727321470);
    }

    public static C118275hO A04(C6S2 c6s2, C130766Df c130766Df, int i) {
        Object obj = HTY.A01;
        TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("MessengerGenericXMATemplateExtraFields", C64Z.class, -1632508951);
        treeBuilderJNI.setString("favicon_url", c6s2.mResultSet.getString(i, 34));
        Long nullableLong = c6s2.mResultSet.getNullableLong(0, 36);
        treeBuilderJNI.setString("favicon_url_expiration_timestamp_ms", nullableLong == null ? null : nullableLong.toString());
        treeBuilderJNI.setString("favicon_url_fallback", c6s2.mResultSet.getString(0, 35));
        treeBuilderJNI.setString("attachment_logging_type", c130766Df.mResultSet.getString(0, 163));
        treeBuilderJNI.setString("accessibility_summary_text", AbstractC93744aC.A0o(c130766Df, 0));
        if (c6s2.mResultSet.getString(i, 39) != null) {
            Integer nullableInteger = c6s2.mResultSet.getNullableInteger(i, 37);
            C64Z c64zA00 = C118285hP.A00();
            c64zA00.A07("attachment_index", (int) c6s2.mResultSet.getLong(i, 3));
            c64zA00.setString("action_url", c6s2.mResultSet.getString(i, 41));
            c64zA00.setString("type", c6s2.mResultSet.getString(i, 39));
            A06(c64zA00, c6s2.mResultSet, i, 38);
            c64zA00.A07("cta_id", AbstractC93754aD.A03(nullableInteger));
            treeBuilderJNI.setTree("default_cta", (Tree) c64zA00.A02());
        }
        if (c6s2.mResultSet.getString(i, 20) != null) {
            Integer nullableInteger2 = c6s2.mResultSet.getNullableInteger(i, 18);
            C64Z c64zA002 = C118285hP.A00();
            c64zA002.setString("type", AbstractC93734aB.A16(c6s2, i, 20));
            A06(c64zA002, c6s2.mResultSet, i, 19);
            c64zA002.A07("cta_id", AbstractC93754aD.A03(nullableInteger2));
            treeBuilderJNI.setTree("cta1", (Tree) c64zA002.A02());
        }
        if (c6s2.mResultSet.getString(i, 24) != null) {
            Integer nullableInteger3 = c6s2.mResultSet.getNullableInteger(i, 21);
            C64Z c64zA003 = C118285hP.A00();
            c64zA003.setString("type", AbstractC93734aB.A16(c6s2, i, 24));
            A06(c64zA003, c6s2.mResultSet, i, 23);
            c64zA003.A07("cta_id", AbstractC93754aD.A03(nullableInteger3));
            treeBuilderJNI.setTree("cta2", (Tree) c64zA003.A02());
        }
        if (c6s2.mResultSet.getString(i, 28) != null) {
            Integer nullableInteger4 = c6s2.mResultSet.getNullableInteger(i, 26);
            C64Z c64zA004 = C118285hP.A00();
            c64zA004.setString("type", AbstractC93734aB.A16(c6s2, i, 28));
            A06(c64zA004, c6s2.mResultSet, i, 27);
            c64zA004.A07("cta_id", nullableInteger4 != null ? nullableInteger4.intValue() : 0);
            treeBuilderJNI.setTree("cta3", (Tree) c64zA004.A02());
        }
        return (C118275hO) treeBuilderJNI.getResult(C118275hO.class, -1632508951);
    }

    /* JADX WARN: Removed duplicated region for block: B:307:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x08f1  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x09ba  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x09e5  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x09fa  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0a49  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0a4c  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0a68  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0a77  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0a7a  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0a7d  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0a83  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0a86  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0a89  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0ab6  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0aba  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0acf  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0ad5  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0adb  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0ae1  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x032d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C118275hO A05(C130766Df c130766Df) {
        EnumC34131dQ enumC34131dQ;
        Object objBPU;
        Integer nullableInteger;
        Long nullableLong;
        Boolean nullableBoolean;
        Long nullableLong2;
        Integer nullableInteger2;
        Integer nullableInteger3;
        EnumC1926096h enumC1926096h;
        Integer nullableInteger4;
        Integer num;
        String string;
        int iIntValue;
        String str;
        Tree result;
        int iIntValue2;
        int iIntValue3;
        Object obj = HTY.A01;
        C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("MessengerGenericXMATemplateExtraFields", C64Z.class, -1368874338);
        c64z.setString("favicon_url", c130766Df.mResultSet.getString(0, 81));
        c64z.setString("accessibility_summary_text", c130766Df.mResultSet.getString(0, 91));
        c64z.setString("attachment_logging_type", c130766Df.mResultSet.getString(0, 163));
        Long nullableLong3 = c130766Df.mResultSet.getNullableLong(0, 83);
        c64z.setString("favicon_url_expiration_timestamp_ms", nullableLong3 == null ? null : nullableLong3.toString());
        c64z.setString("favicon_url_fallback", c130766Df.mResultSet.getString(0, 82));
        c64z.A09(AbstractC134236Rx.A00(c130766Df.mResultSet.getNullableInteger(0, 153)), "preview_image_decoration_type");
        c64z.setString("preview_url_fallback", c130766Df.mResultSet.getString(0, 27));
        Integer nullableInteger5 = c130766Df.mResultSet.getNullableInteger(0, 155);
        c64z.A07("max_title_lines", nullableInteger5 != null ? nullableInteger5.intValue() : 3);
        c64z.A07("avatar_count", c130766Df.mResultSet.getNullableLong(0, 145) != null ? c130766Df.mResultSet.getNullableLong(0, 145).intValue() : 0);
        c64z.setString("avatar_view_title_list", c130766Df.mResultSet.getString(0, 140));
        c64z.setString("avatar_view_url_list", c130766Df.mResultSet.getString(0, 141));
        c64z.setString("avatar_view_url_fallback_list", c130766Df.mResultSet.getString(0, 143));
        c64z.setString("avatar_view_url_expiration_timestamp_list", c130766Df.mResultSet.getString(0, 142));
        c64z.setString("avatar_view_size_list", c130766Df.mResultSet.getString(0, 201));
        c64z.setString("avatar_view_space", c130766Df.mResultSet.getString(0, 202));
        c64z.setString("avatar_view_decor_list", c130766Df.mResultSet.getString(0, 203));
        c64z.setString("avatar_view_accessibility_label", c130766Df.mResultSet.getString(0, 144));
        c64z.setString("header_subtitle", c130766Df.mResultSet.getString(0, 152));
        Long nullableLong4 = c130766Df.mResultSet.getNullableLong(0, 214);
        c64z.setString("thread_subscription_source_id_str", nullableLong4 == null ? null : nullableLong4.toString());
        c64z.A0A("is_content_subscribed", c130766Df.mResultSet.getBoolean(0, 215));
        Long nullableLong5 = c130766Df.mResultSet.getNullableLong(0, 216);
        c64z.setString("thread_subscription_id", nullableLong5 == null ? null : nullableLong5.toString());
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (c130766Df.mResultSet.getNullableInteger(0, 195) == null || c130766Df.mResultSet.getNullableInteger(0, 195).intValue() != A00(C0RG.A01) || !C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36321438910662244L)) {
            if (c130766Df.mResultSet.getNullableInteger(0, 195) == null || c130766Df.mResultSet.getNullableInteger(0, 195).intValue() != A00(C0RG.A0C)) {
                if (c130766Df.mResultSet.getNullableInteger(0, 195) != null && c130766Df.mResultSet.getNullableInteger(0, 195).intValue() == A00(C0RG.A0N)) {
                    enumC34131dQ = EnumC34131dQ.A0S;
                }
            } else if (((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(C1DO.A0A, 36322400983403359L)) {
                enumC34131dQ = EnumC34131dQ.A0K;
            }
            objBPU = c130766Df.BPU();
            if (objBPU != null) {
                AbstractC187648sH abstractC187648sH = (AbstractC187648sH) objBPU;
                if (abstractC187648sH.A02(C139146fP.class, "extension") != null) {
                    AbstractC187648sH abstractC187648sHA02 = abstractC187648sH.A02(C139146fP.class, "extension");
                    if (AbstractC93754aD.A01(abstractC187648sHA02) == -1326750831) {
                        c64z.A07("preview_overlay_countdown_expiry", (int) abstractC187648sHA02.A00.optLong("preview_overlay_countdown_expiry"));
                    }
                }
            }
            if (c130766Df.mResultSet.getNullableInteger(0, 196) != null && C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36321438910662244L)) {
                iIntValue3 = c130766Df.mResultSet.getNullableInteger(0, 196).intValue();
                EnumC142696ls enumC142696ls = EnumC142696ls.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                if (iIntValue3 != 0) {
                    enumC142696ls = EnumC142696ls.NOT_VERIFIED;
                } else if (iIntValue3 == 1) {
                    enumC142696ls = EnumC142696ls.DEFAULT;
                } else if (iIntValue3 == 2) {
                    enumC142696ls = EnumC142696ls.VERIFIED_FOOTER;
                }
                c64z.A00(enumC142696ls, "verified_type");
            }
            if (c130766Df.mResultSet.getNullableInteger(0, 219) != null) {
                Integer nullableInteger6 = c130766Df.mResultSet.getNullableInteger(0, 219);
                c64z.A00((nullableInteger6 == null || (iIntValue2 = nullableInteger6.intValue()) == 0) ? EnumC183068jT.DEFAULT : iIntValue2 != 1 ? iIntValue2 != 2 ? EnumC183068jT.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : EnumC183068jT.BELOW_PREVIEW : EnumC183068jT.OVERLAY_PREVIEW, "header_layout_type");
            }
            if (c130766Df.mResultSet.getString(0, 220) != null) {
                c64z.setString("background_color", AbstractC93734aB.A16(c130766Df, 0, 220));
            }
            nullableInteger = c130766Df.mResultSet.getNullableInteger(0, 37);
            if (nullableInteger != null) {
                c64z.A07("xma_content_type", nullableInteger.intValue());
            }
            nullableLong = c130766Df.mResultSet.getNullableLong(0, 146);
            if (nullableLong != null) {
                c64z.setString("countdown_timestamp_ms_str", nullableLong.toString());
            }
            nullableBoolean = c130766Df.mResultSet.getNullableBoolean(0, 147);
            if (nullableBoolean != null) {
                c64z.A0A("should_blur_subattachments", nullableBoolean.booleanValue());
            }
            nullableLong2 = c130766Df.mResultSet.getNullableLong(0, 94);
            if (nullableLong2 != null) {
                try {
                    int iA00 = AbstractC1519478z.A00(nullableLong2.longValue());
                    if (Integer.valueOf(iA00) != null) {
                        c64z.A07("reply_count", iA00);
                    }
                } catch (ArithmeticException e) {
                    C18960nH.A0K("MsysFacebookMessagingXmaConverter", "failed to convert %s from long to int", e, "replyCount");
                }
            }
            nullableInteger2 = c130766Df.mResultSet.getNullableInteger(0, 38);
            if (nullableInteger2 != null && nullableInteger2.intValue() == 16) {
                if (((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(C1DO.A0A, 36322456817912712L)) {
                    c64z.setString("preview_url_list", c130766Df.mResultSet.getString(0, 95));
                    Integer nullableInteger7 = c130766Df.mResultSet.getNullableInteger(0, 96);
                    c64z.A07("media_attachment_count", nullableInteger7 != null ? nullableInteger7.intValue() : 0);
                }
            }
            if (c130766Df.mResultSet.getString(0, 42) != null) {
                Long nullableLong6 = c130766Df.mResultSet.getNullableLong(0, 100);
                Integer nullableInteger8 = c130766Df.mResultSet.getNullableInteger(0, 40);
                C64Z c64zA00 = C118285hP.A00();
                c64zA00.setString("action_url", c130766Df.AjB());
                c64zA00.setString("action_content_blob", c130766Df.mResultSet.getString(0, 99));
                c64zA00.setString("type", c130766Df.mResultSet.getString(0, 42));
                c64zA00.setString("title", c130766Df.mResultSet.getString(0, 41));
                c64zA00.setString("target_id", nullableLong6 == null ? null : nullableLong6.toString());
                c64zA00.A07("cta_id", nullableInteger8 == null ? 0 : nullableInteger8.intValue());
                c64z.setTree("default_cta", (Tree) c64zA00.A02());
            }
            if (c130766Df.mResultSet.getNullableInteger(0, 43) != null) {
                Long nullableLong7 = c130766Df.mResultSet.getNullableLong(0, 51);
                Integer nullableInteger9 = c130766Df.mResultSet.getNullableInteger(0, 43);
                C64Z c64zA002 = C118285hP.A00();
                c64zA002.setString("type", c130766Df.mResultSet.getString(0, 45));
                c64zA002.setString("title", c130766Df.mResultSet.getString(0, 44));
                c64zA002.A07("cta_id", nullableInteger9 == null ? 0 : nullableInteger9.intValue());
                c64zA002.setString("action_url", c130766Df.mResultSet.getString(0, 48));
                c64zA002.setString("native_url", c130766Df.mResultSet.getString(0, 47));
                Integer nullableInteger10 = c130766Df.mResultSet.getNullableInteger(0, 46);
                c64zA002.A07("icon_type", nullableInteger10 != null ? nullableInteger10.intValue() : 0);
                c64zA002.setString("platform_token", c130766Df.mResultSet.getString(0, 49));
                Integer nullableInteger11 = c130766Df.mResultSet.getNullableInteger(0, 50);
                c64zA002.A07("extension_height_type", nullableInteger11 != null ? nullableInteger11.intValue() : 0);
                c64zA002.setString("attachment_fbid", c130766Df.mResultSet.getString(0, 9));
                c64zA002.setString("target_id", nullableLong7 == null ? null : nullableLong7.toString());
                c64zA002.setString("action_content_blob", c130766Df.mResultSet.getString(0, 52));
                c64z.setTree("cta1", (Tree) c64zA002.A02());
            }
            if (c130766Df.mResultSet.getNullableInteger(0, 53) != null) {
                Long nullableLong8 = c130766Df.mResultSet.getNullableLong(0, 61);
                Integer nullableInteger12 = c130766Df.mResultSet.getNullableInteger(0, 53);
                C64Z c64zA003 = C118285hP.A00();
                c64zA003.setString("type", c130766Df.mResultSet.getString(0, 55));
                c64zA003.setString("title", c130766Df.mResultSet.getString(0, 54));
                c64zA003.A07("cta_id", nullableInteger12 == null ? 0 : nullableInteger12.intValue());
                c64zA003.setString("action_url", c130766Df.mResultSet.getString(0, 58));
                c64zA003.setString("native_url", c130766Df.mResultSet.getString(0, 57));
                Integer nullableInteger13 = c130766Df.mResultSet.getNullableInteger(0, 56);
                c64zA003.A07("icon_type", nullableInteger13 != null ? nullableInteger13.intValue() : 0);
                c64zA003.setString("platform_token", c130766Df.mResultSet.getString(0, 59));
                Integer nullableInteger14 = c130766Df.mResultSet.getNullableInteger(0, 60);
                c64zA003.A07("extension_height_type", nullableInteger14 != null ? nullableInteger14.intValue() : 0);
                c64zA003.setString("attachment_fbid", c130766Df.mResultSet.getString(0, 9));
                c64zA003.setString("target_id", nullableLong8 == null ? null : nullableLong8.toString());
                c64zA003.setString("action_content_blob", c130766Df.mResultSet.getString(0, 62));
                c64z.setTree("cta2", (Tree) c64zA003.A02());
            }
            if (c130766Df.mResultSet.getNullableInteger(0, 63) != null) {
                Long nullableLong9 = c130766Df.mResultSet.getNullableLong(0, 71);
                Integer nullableInteger15 = c130766Df.mResultSet.getNullableInteger(0, 63);
                C64Z c64zA004 = C118285hP.A00();
                c64zA004.setString("type", c130766Df.mResultSet.getString(0, 65));
                A06(c64zA004, c130766Df.mResultSet, 0, 64);
                c64zA004.A07("cta_id", AbstractC93754aD.A03(nullableInteger15));
                c64zA004.setString("action_url", c130766Df.mResultSet.getString(0, 68));
                c64zA004.setString("native_url", c130766Df.mResultSet.getString(0, 67));
                Integer nullableInteger16 = c130766Df.mResultSet.getNullableInteger(0, 66);
                c64zA004.A07("icon_type", nullableInteger16 != null ? nullableInteger16.intValue() : 0);
                c64zA004.setString("platform_token", c130766Df.mResultSet.getString(0, 69));
                Integer nullableInteger17 = c130766Df.mResultSet.getNullableInteger(0, 70);
                c64zA004.A07("extension_height_type", nullableInteger17 != null ? nullableInteger17.intValue() : 0);
                c64zA004.setString("attachment_fbid", c130766Df.mResultSet.getString(0, 9));
                c64zA004.setString("target_id", nullableLong9 != null ? nullableLong9.toString() : null);
                c64zA004.setString("action_content_blob", c130766Df.mResultSet.getString(0, 72));
                c64z.setTree("cta3", (Tree) c64zA004.A02());
            }
            C0C9 c0c9 = (C0C9) this.A02.get();
            String string2 = c130766Df.mResultSet.getString(0, 148);
            String string3 = c130766Df.mResultSet.getString(0, 149);
            Long nullableLong10 = c130766Df.mResultSet.getNullableLong(0, MapboxConstants.ANIMATION_DURATION_SHORT);
            String strA04 = c0c9.A04(Long.valueOf(nullableLong10 != null ? 0L : nullableLong10.longValue()), string2, string3, false);
            Integer nullableInteger18 = c130766Df.mResultSet.getNullableInteger(0, 35);
            c64z.A07("custom_preview_type", nullableInteger18 != null ? nullableInteger18.intValue() : 0);
            c64z.setString("media_owner_profile_name", c130766Df.mResultSet.getString(0, 151));
            c64z.setString("media_owner_profile_pic_uri", strA04);
            Long nullableLong11 = c130766Df.mResultSet.getNullableLong(0, 101);
            c64z.A07("list_items_id", nullableLong11 != null ? nullableLong11.intValue() : 0);
            c64z.setString("list_items_description_text", c130766Df.mResultSet.getString(0, 102));
            c64z.setString("list_items_description_subtitle_text", c130766Df.mResultSet.getString(0, 103));
            c64z.setString("list_items_secondary_description_text", c130766Df.mResultSet.getString(0, 106));
            c64z.setString("list_items_prefix_list", c130766Df.mResultSet.getString(0, 199));
            c64z.setString("list_items_suffix_list", c130766Df.mResultSet.getString(0, 200));
            Long nullableLong12 = c130766Df.mResultSet.getNullableLong(0, 107);
            c64z.setString("list_item_id_1", nullableLong12 != null ? null : nullableLong12.toString());
            c64z.setString("list_item_title_text_1", c130766Df.mResultSet.getString(0, MinidumpReader.MODULE_FULL_SIZE));
            c64z.setString("list_item_contact_url_list_1", c130766Df.mResultSet.getString(0, 109));
            c64z.setString("list_item_contact_url_expiration_timestamp_list_1", c130766Df.mResultSet.getString(0, 111));
            c64z.setString("list_item_contact_url_fallback_list_1", c130766Df.mResultSet.getString(0, 112));
            c64z.setString("list_item_accessibility_text_1", c130766Df.mResultSet.getString(0, 113));
            c64z.setString("list_item_profile_picture_url_1", c130766Df.mResultSet.getString(0, 114));
            Long nullableLong13 = c130766Df.mResultSet.getNullableLong(0, 117);
            c64z.A07("list_item_total_count_1", nullableLong13 != null ? nullableLong13.intValue() : 0);
            c64z.setString("list_item_profile_picture_url_expiration_timestamp_1", c130766Df.mResultSet.getString(0, 115));
            c64z.setString("list_item_profile_picture_url_fallback_1", c130766Df.mResultSet.getString(0, 116));
            Integer nullableInteger19 = c130766Df.mResultSet.getNullableInteger(0, 110);
            c64z.A07("list_item_progress_bar_filled_percentage_1", nullableInteger19 != null ? nullableInteger19.intValue() : 0);
            Long nullableLong14 = c130766Df.mResultSet.getNullableLong(0, 118);
            c64z.setString("list_item_id_2", nullableLong14 != null ? null : nullableLong14.toString());
            c64z.setString("list_item_title_text_2", c130766Df.mResultSet.getString(0, 119));
            c64z.setString("list_item_contact_url_list_2", c130766Df.mResultSet.getString(0, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS));
            c64z.setString("list_item_contact_url_expiration_timestamp_list_2", c130766Df.mResultSet.getString(0, 122));
            c64z.setString("list_item_contact_url_fallback_list_2", c130766Df.mResultSet.getString(0, 123));
            c64z.setString("list_item_accessibility_text_2", c130766Df.mResultSet.getString(0, 124));
            c64z.setString("list_item_profile_picture_url_2", c130766Df.mResultSet.getString(0, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS));
            c64z.setString("list_item_profile_picture_url_expiration_timestamp_2", c130766Df.mResultSet.getString(0, 126));
            c64z.setString("list_item_profile_picture_url_fallback_2", c130766Df.mResultSet.getString(0, StringTreeSet.OFFSET_BASE_ENCODING));
            Integer nullableInteger20 = c130766Df.mResultSet.getNullableInteger(0, 121);
            c64z.A07("list_item_progress_bar_filled_percentage_2", nullableInteger20 != null ? nullableInteger20.intValue() : 0);
            Long nullableLong15 = c130766Df.mResultSet.getNullableLong(0, 128);
            c64z.A07("list_item_total_count_2", nullableLong15 != null ? nullableLong15.intValue() : 0);
            Long nullableLong16 = c130766Df.mResultSet.getNullableLong(0, 129);
            c64z.setString("list_item_id_3", nullableLong16 != null ? null : nullableLong16.toString());
            c64z.setString("list_item_title_text_3", c130766Df.mResultSet.getString(0, 130));
            c64z.setString("list_item_contact_url_list_3", c130766Df.mResultSet.getString(0, 131));
            c64z.setString("list_item_contact_url_expiration_timestamp_list_3", c130766Df.mResultSet.getString(0, 133));
            c64z.setString("list_item_contact_url_fallback_list_3", c130766Df.mResultSet.getString(0, 134));
            c64z.setString("list_item_accessibility_text_3", c130766Df.mResultSet.getString(0, 135));
            c64z.setString("list_item_profile_picture_url_3", c130766Df.mResultSet.getString(0, 136));
            c64z.setString("list_item_profile_picture_url_expiration_timestamp_3", c130766Df.mResultSet.getString(0, 137));
            c64z.setString("list_item_profile_picture_url_fallback_3", c130766Df.mResultSet.getString(0, 138));
            Integer nullableInteger21 = c130766Df.mResultSet.getNullableInteger(0, 132);
            c64z.A07("list_item_progress_bar_filled_percentage_3", nullableInteger21 != null ? nullableInteger21.intValue() : 0);
            Long nullableLong17 = c130766Df.mResultSet.getNullableLong(0, 139);
            c64z.A07("list_item_total_count_3", nullableLong17 != null ? nullableLong17.intValue() : 0);
            c64z.setString("avatar_view_title_list", c130766Df.mResultSet.getString(0, 140));
            c64z.setString("avatar_view_url_list", c130766Df.mResultSet.getString(0, 141));
            c64z.setString("avatar_view_url_expiration_timestamp_list", c130766Df.mResultSet.getString(0, 142));
            c64z.setString("avatar_view_url_fallback_list", c130766Df.mResultSet.getString(0, 143));
            c64z.setString("avatar_view_accessibility_label", c130766Df.mResultSet.getString(0, 144));
            c64z.setString("avatar_view_context_text", c130766Df.mResultSet.getString(0, 197));
            c64z.setString("music_preview_country_restrictions", c130766Df.mResultSet.getString(0, 186));
            c64z.setString("music_preview_url", c130766Df.mResultSet.getString(0, 185));
            c64z.setString("music_preview_url_type", c130766Df.mResultSet.getString(0, 187));
            Integer nullableInteger22 = c130766Df.mResultSet.getNullableInteger(0, 166);
            c64z.A07("segmented_progress_bar_num_of_segments", nullableInteger22 != null ? nullableInteger22.intValue() : 0);
            Integer nullableInteger23 = c130766Df.mResultSet.getNullableInteger(0, 167);
            c64z.A07("segmented_progress_bar_num_of_filled_segments", nullableInteger23 != null ? nullableInteger23.intValue() : 0);
            c64z.setString("social_proof_data", c130766Df.mResultSet.getString(0, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
            c64z.setString("overlay_text", c130766Df.mResultSet.getString(0, 105));
            nullableInteger3 = c130766Df.mResultSet.getNullableInteger(0, 191);
            if (nullableInteger3 != null) {
                enumC1926096h = null;
            } else {
                int iIntValue4 = nullableInteger3.intValue();
                enumC1926096h = iIntValue4 != 0 ? iIntValue4 != 1 ? EnumC1926096h.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : EnumC1926096h.ALWAYS_VERTICAL : EnumC1926096h.HORIZONTAL_IF_POSSIBLE;
            }
            c64z.A00(enumC1926096h, "cta_layout_style");
            boolean zEquals = Boolean.TRUE.equals(c130766Df.mResultSet.getNullableBoolean(0, 165));
            c64z.A0A("should_autoplay_video", zEquals);
            c64z.A0A("should_loop_video", zEquals);
            nullableInteger4 = c130766Df.mResultSet.getNullableInteger(0, 178);
            if (nullableInteger4 == null) {
                num = C0RG.A00;
            } else {
                int iIntValue5 = nullableInteger4.intValue();
                if (iIntValue5 == 3) {
                    num = C0RG.A0N;
                } else if (iIntValue5 == 1) {
                    num = C0RG.A01;
                } else if (iIntValue5 == 2) {
                    num = C0RG.A0C;
                } else if (iIntValue5 == 4) {
                    num = C0RG.A0Y;
                } else if (iIntValue5 == 5) {
                    num = C0RG.A0j;
                } else if (iIntValue5 == 6) {
                    num = C0RG.A0u;
                } else if (iIntValue5 == 7) {
                    num = C0RG.A15;
                }
            }
            string = c130766Df.mResultSet.getString(0, 179);
            if (string == null) {
                string = "";
            }
            c130766Df.mResultSet.getString(0, 180);
            C24750yX.A0G(num, 1);
            this.A03.get();
            iIntValue = num.intValue();
            if (iIntValue != 5 || iIntValue == 6 || iIntValue == 4 || iIntValue == 7) {
                TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("ShareInformTreatment", C64Z.class, 2078139175);
                treeBuilderJNI.setString("share_treatment_name", string);
                switch (num.intValue()) {
                    case 1:
                        str = "PRIVATE";
                        break;
                    case 2:
                        str = "SENSITIVE";
                        break;
                    case 3:
                        str = "MISINFORMATION";
                        break;
                    case 4:
                        str = "MEDIA_LABEL";
                        break;
                    case 5:
                        str = "POST_COVER";
                        break;
                    case 6:
                        str = "POST_LABEL";
                        break;
                    case 7:
                        str = "WARNING_SCREENS";
                        break;
                    default:
                        str = "NONE";
                        break;
                }
                treeBuilderJNI.setString("share_treatment_type", str);
                result = treeBuilderJNI.getResult(C58462jc.class, 2078139175);
            } else {
                result = null;
            }
            c64z.setTree("share_inform_treatment", result);
            int integer = c130766Df.mResultSet.getInteger(0, 85);
            c64z.A00((integer != 20 || integer == 40 || integer == 60) ? EnumC198349Yp.PENDING : null, "state_indicator");
            return (C118275hO) c64z.getResult(C118275hO.class, -1368874338);
        }
        enumC34131dQ = EnumC34131dQ.A0b;
        int iA04 = ((C45761zk) C272118f.A01(16710)).A04(enumC34131dQ);
        Resources resources = ((Context) this.A01.get()).getResources();
        c64z.setString("preview_source_icon_uri", new Uri.Builder().scheme("android.resource").authority(resources.getResourcePackageName(iA04)).appendPath(resources.getResourceTypeName(iA04)).appendPath(resources.getResourceEntryName(iA04)).build().toString());
        objBPU = c130766Df.BPU();
        if (objBPU != null) {
        }
        if (c130766Df.mResultSet.getNullableInteger(0, 196) != null) {
            iIntValue3 = c130766Df.mResultSet.getNullableInteger(0, 196).intValue();
            EnumC142696ls enumC142696ls2 = EnumC142696ls.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
            if (iIntValue3 != 0) {
            }
            c64z.A00(enumC142696ls2, "verified_type");
        }
        if (c130766Df.mResultSet.getNullableInteger(0, 219) != null) {
        }
        if (c130766Df.mResultSet.getString(0, 220) != null) {
        }
        nullableInteger = c130766Df.mResultSet.getNullableInteger(0, 37);
        if (nullableInteger != null) {
        }
        nullableLong = c130766Df.mResultSet.getNullableLong(0, 146);
        if (nullableLong != null) {
        }
        nullableBoolean = c130766Df.mResultSet.getNullableBoolean(0, 147);
        if (nullableBoolean != null) {
        }
        nullableLong2 = c130766Df.mResultSet.getNullableLong(0, 94);
        if (nullableLong2 != null) {
        }
        nullableInteger2 = c130766Df.mResultSet.getNullableInteger(0, 38);
        if (nullableInteger2 != null) {
            if (((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(C1DO.A0A, 36322456817912712L)) {
            }
        }
        if (c130766Df.mResultSet.getString(0, 42) != null) {
        }
        if (c130766Df.mResultSet.getNullableInteger(0, 43) != null) {
        }
        if (c130766Df.mResultSet.getNullableInteger(0, 53) != null) {
        }
        if (c130766Df.mResultSet.getNullableInteger(0, 63) != null) {
        }
        C0C9 c0c92 = (C0C9) this.A02.get();
        String string22 = c130766Df.mResultSet.getString(0, 148);
        String string32 = c130766Df.mResultSet.getString(0, 149);
        Long nullableLong102 = c130766Df.mResultSet.getNullableLong(0, MapboxConstants.ANIMATION_DURATION_SHORT);
        String strA042 = c0c92.A04(Long.valueOf(nullableLong102 != null ? 0L : nullableLong102.longValue()), string22, string32, false);
        Integer nullableInteger182 = c130766Df.mResultSet.getNullableInteger(0, 35);
        c64z.A07("custom_preview_type", nullableInteger182 != null ? nullableInteger182.intValue() : 0);
        c64z.setString("media_owner_profile_name", c130766Df.mResultSet.getString(0, 151));
        c64z.setString("media_owner_profile_pic_uri", strA042);
        Long nullableLong112 = c130766Df.mResultSet.getNullableLong(0, 101);
        c64z.A07("list_items_id", nullableLong112 != null ? nullableLong112.intValue() : 0);
        c64z.setString("list_items_description_text", c130766Df.mResultSet.getString(0, 102));
        c64z.setString("list_items_description_subtitle_text", c130766Df.mResultSet.getString(0, 103));
        c64z.setString("list_items_secondary_description_text", c130766Df.mResultSet.getString(0, 106));
        c64z.setString("list_items_prefix_list", c130766Df.mResultSet.getString(0, 199));
        c64z.setString("list_items_suffix_list", c130766Df.mResultSet.getString(0, 200));
        Long nullableLong122 = c130766Df.mResultSet.getNullableLong(0, 107);
        c64z.setString("list_item_id_1", nullableLong122 != null ? null : nullableLong122.toString());
        c64z.setString("list_item_title_text_1", c130766Df.mResultSet.getString(0, MinidumpReader.MODULE_FULL_SIZE));
        c64z.setString("list_item_contact_url_list_1", c130766Df.mResultSet.getString(0, 109));
        c64z.setString("list_item_contact_url_expiration_timestamp_list_1", c130766Df.mResultSet.getString(0, 111));
        c64z.setString("list_item_contact_url_fallback_list_1", c130766Df.mResultSet.getString(0, 112));
        c64z.setString("list_item_accessibility_text_1", c130766Df.mResultSet.getString(0, 113));
        c64z.setString("list_item_profile_picture_url_1", c130766Df.mResultSet.getString(0, 114));
        Long nullableLong132 = c130766Df.mResultSet.getNullableLong(0, 117);
        c64z.A07("list_item_total_count_1", nullableLong132 != null ? nullableLong132.intValue() : 0);
        c64z.setString("list_item_profile_picture_url_expiration_timestamp_1", c130766Df.mResultSet.getString(0, 115));
        c64z.setString("list_item_profile_picture_url_fallback_1", c130766Df.mResultSet.getString(0, 116));
        Integer nullableInteger192 = c130766Df.mResultSet.getNullableInteger(0, 110);
        c64z.A07("list_item_progress_bar_filled_percentage_1", nullableInteger192 != null ? nullableInteger192.intValue() : 0);
        Long nullableLong142 = c130766Df.mResultSet.getNullableLong(0, 118);
        c64z.setString("list_item_id_2", nullableLong142 != null ? null : nullableLong142.toString());
        c64z.setString("list_item_title_text_2", c130766Df.mResultSet.getString(0, 119));
        c64z.setString("list_item_contact_url_list_2", c130766Df.mResultSet.getString(0, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS));
        c64z.setString("list_item_contact_url_expiration_timestamp_list_2", c130766Df.mResultSet.getString(0, 122));
        c64z.setString("list_item_contact_url_fallback_list_2", c130766Df.mResultSet.getString(0, 123));
        c64z.setString("list_item_accessibility_text_2", c130766Df.mResultSet.getString(0, 124));
        c64z.setString("list_item_profile_picture_url_2", c130766Df.mResultSet.getString(0, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS));
        c64z.setString("list_item_profile_picture_url_expiration_timestamp_2", c130766Df.mResultSet.getString(0, 126));
        c64z.setString("list_item_profile_picture_url_fallback_2", c130766Df.mResultSet.getString(0, StringTreeSet.OFFSET_BASE_ENCODING));
        Integer nullableInteger202 = c130766Df.mResultSet.getNullableInteger(0, 121);
        c64z.A07("list_item_progress_bar_filled_percentage_2", nullableInteger202 != null ? nullableInteger202.intValue() : 0);
        Long nullableLong152 = c130766Df.mResultSet.getNullableLong(0, 128);
        c64z.A07("list_item_total_count_2", nullableLong152 != null ? nullableLong152.intValue() : 0);
        Long nullableLong162 = c130766Df.mResultSet.getNullableLong(0, 129);
        c64z.setString("list_item_id_3", nullableLong162 != null ? null : nullableLong162.toString());
        c64z.setString("list_item_title_text_3", c130766Df.mResultSet.getString(0, 130));
        c64z.setString("list_item_contact_url_list_3", c130766Df.mResultSet.getString(0, 131));
        c64z.setString("list_item_contact_url_expiration_timestamp_list_3", c130766Df.mResultSet.getString(0, 133));
        c64z.setString("list_item_contact_url_fallback_list_3", c130766Df.mResultSet.getString(0, 134));
        c64z.setString("list_item_accessibility_text_3", c130766Df.mResultSet.getString(0, 135));
        c64z.setString("list_item_profile_picture_url_3", c130766Df.mResultSet.getString(0, 136));
        c64z.setString("list_item_profile_picture_url_expiration_timestamp_3", c130766Df.mResultSet.getString(0, 137));
        c64z.setString("list_item_profile_picture_url_fallback_3", c130766Df.mResultSet.getString(0, 138));
        Integer nullableInteger212 = c130766Df.mResultSet.getNullableInteger(0, 132);
        c64z.A07("list_item_progress_bar_filled_percentage_3", nullableInteger212 != null ? nullableInteger212.intValue() : 0);
        Long nullableLong172 = c130766Df.mResultSet.getNullableLong(0, 139);
        c64z.A07("list_item_total_count_3", nullableLong172 != null ? nullableLong172.intValue() : 0);
        c64z.setString("avatar_view_title_list", c130766Df.mResultSet.getString(0, 140));
        c64z.setString("avatar_view_url_list", c130766Df.mResultSet.getString(0, 141));
        c64z.setString("avatar_view_url_expiration_timestamp_list", c130766Df.mResultSet.getString(0, 142));
        c64z.setString("avatar_view_url_fallback_list", c130766Df.mResultSet.getString(0, 143));
        c64z.setString("avatar_view_accessibility_label", c130766Df.mResultSet.getString(0, 144));
        c64z.setString("avatar_view_context_text", c130766Df.mResultSet.getString(0, 197));
        c64z.setString("music_preview_country_restrictions", c130766Df.mResultSet.getString(0, 186));
        c64z.setString("music_preview_url", c130766Df.mResultSet.getString(0, 185));
        c64z.setString("music_preview_url_type", c130766Df.mResultSet.getString(0, 187));
        Integer nullableInteger222 = c130766Df.mResultSet.getNullableInteger(0, 166);
        c64z.A07("segmented_progress_bar_num_of_segments", nullableInteger222 != null ? nullableInteger222.intValue() : 0);
        Integer nullableInteger232 = c130766Df.mResultSet.getNullableInteger(0, 167);
        c64z.A07("segmented_progress_bar_num_of_filled_segments", nullableInteger232 != null ? nullableInteger232.intValue() : 0);
        c64z.setString("social_proof_data", c130766Df.mResultSet.getString(0, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
        c64z.setString("overlay_text", c130766Df.mResultSet.getString(0, 105));
        nullableInteger3 = c130766Df.mResultSet.getNullableInteger(0, 191);
        if (nullableInteger3 != null) {
        }
        c64z.A00(enumC1926096h, "cta_layout_style");
        boolean zEquals2 = Boolean.TRUE.equals(c130766Df.mResultSet.getNullableBoolean(0, 165));
        c64z.A0A("should_autoplay_video", zEquals2);
        c64z.A0A("should_loop_video", zEquals2);
        nullableInteger4 = c130766Df.mResultSet.getNullableInteger(0, 178);
        if (nullableInteger4 == null) {
        }
        string = c130766Df.mResultSet.getString(0, 179);
        if (string == null) {
        }
        c130766Df.mResultSet.getString(0, 180);
        C24750yX.A0G(num, 1);
        this.A03.get();
        iIntValue = num.intValue();
        if (iIntValue != 5) {
            TreeBuilderJNI treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("ShareInformTreatment", C64Z.class, 2078139175);
            treeBuilderJNI2.setString("share_treatment_name", string);
            switch (num.intValue()) {
            }
            treeBuilderJNI2.setString("share_treatment_type", str);
            result = treeBuilderJNI2.getResult(C58462jc.class, 2078139175);
        }
        c64z.setTree("share_inform_treatment", result);
        int integer2 = c130766Df.mResultSet.getInteger(0, 85);
        c64z.A00((integer2 != 20 || integer2 == 40 || integer2 == 60) ? EnumC198349Yp.PENDING : null, "state_indicator");
        return (C118275hO) c64z.getResult(C118275hO.class, -1368874338);
    }

    @NeverInline
    public static void A06(TreeBuilderJNI treeBuilderJNI, CQLResultSet cQLResultSet, int i, int i2) {
        treeBuilderJNI.setString("title", cQLResultSet.getString(i, i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6GM A07(C6S2 c6s2, C130766Df c130766Df) {
        boolean z;
        C118265hN c118265hNA03;
        Tree result;
        C64Z c64zA00;
        Tree treeA01;
        C118275hO c118275hOA05;
        Tree result2;
        C138736ef c138736efA02;
        String string;
        String string2;
        String string3;
        Tree result3;
        C6GL c6gl;
        String str;
        Tree result4;
        Tree result5;
        if (c130766Df.mResultSet.getCount() > 0) {
            z = c130766Df.AZp(0) == 7;
        }
        Preconditions.checkArgument(z);
        Integer nullableInteger = c130766Df.mResultSet.getNullableInteger(0, 38);
        if (nullableInteger == null) {
            nullableInteger = 0;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (c6s2 == null) {
            this.A04.get();
            C24750yX.A0G(fbUserSessionA06, 0);
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320107470798858L) || ((c6s2 == null && (c130766Df.mResultSet.getNullableInteger(0, 43) == null || !C18M.A00(616).equals(c130766Df.mResultSet.getString(0, 45)))) || nullableInteger.intValue() != 12)) {
                int iIntValue = nullableInteger.intValue();
                if (iIntValue == 14) {
                    this.A05.get();
                    if (C113005Rn.A00(fbUserSessionA06) && C18N.A1X(C1CO.A08(), 36320794665960269L)) {
                        treeA01 = A05(c130766Df);
                        String string4 = c130766Df.mResultSet.getString(0, 77);
                        String string5 = c130766Df.mResultSet.getString(0, 78);
                        String string6 = c130766Df.mResultSet.getString(0, 76);
                        if (TextUtils.isEmpty(string6)) {
                            string6 = c130766Df.AjB();
                        }
                        c64zA00 = C118265hN.A00();
                        AbstractC93754aD.A1C(c64zA00, C6GL.A1J);
                        c64zA00.setString("title", string4);
                        c64zA00.setString("subtitle", string5);
                        c64zA00.setString("url", string6);
                        str = "messenger_generic_xma_template_extra_info";
                        c64zA00.setTree(str, treeA01);
                        c118265hNA03 = c64zA00.A03();
                    }
                } else if (iIntValue == 22) {
                    C64Z c64zA002 = C118265hN.A00();
                    AbstractC93754aD.A1C(c64zA002, C6GL.A0y);
                    c118265hNA03 = c64zA002.A03();
                }
                C118275hO c118275hOA052 = A05(c130766Df);
                if (c130766Df.mResultSet.getString(0, 79) == null) {
                    result = null;
                } else {
                    C64Z c64zA003 = C183048jR.A00();
                    c64zA003.setString("text", c130766Df.mResultSet.getString(0, 79));
                    result = c64zA003.getResult(C183048jR.class, 1469243950);
                }
                C138736ef c138736efA022 = A02((C0C9) this.A02.get(), c130766Df);
                String string7 = c130766Df.mResultSet.getString(0, 78);
                String string8 = c130766Df.mResultSet.getString(0, 190);
                String string9 = c130766Df.mResultSet.getString(0, 80);
                Integer nullableInteger2 = c130766Df.mResultSet.getNullableInteger(0, 38);
                String string10 = c130766Df.mResultSet.getString(0, 76);
                if (TextUtils.isEmpty(string10)) {
                    string10 = c130766Df.AjB();
                }
                C64Z c64zA004 = C138726ee.A00();
                c64zA004.setString("text", string9);
                Tree result6 = c64zA004.getResult(C138726ee.class, -389312696);
                c64zA00 = C118265hN.A00();
                c64zA00.A05(ImmutableList.m411of((Object) C6GL.A0e), "style_list");
                c64zA00.setString("title", c130766Df.mResultSet.getString(0, 77));
                c64zA00.setString("subtitle", string7);
                c64zA00.setString("caption_body_text", string8);
                c64zA00.setTree(Property.SYMBOL_Z_ORDER_SOURCE, result6);
                c64zA00.setTree("description", result);
                c64zA00.setTree("media", (Tree) c138736efA022);
                c64zA00.setString("url", string10);
                c64zA00.setTree("messenger_generic_xma_template_extra_info", (Tree) c118275hOA052);
                if (nullableInteger2 != null && nullableInteger2.intValue() == 2) {
                    treeA01 = A01();
                    str = "xma_layout_info";
                    c64zA00.setTree(str, treeA01);
                }
                c118265hNA03 = c64zA00.A03();
            } else {
                c118275hOA05 = A05(c130766Df);
                if (c130766Df.mResultSet.getString(0, 79) == null) {
                    result2 = null;
                } else {
                    C64Z c64zA005 = C183048jR.A00();
                    c64zA005.setString("text", AbstractC93734aB.A16(c130766Df, 0, 79));
                    result2 = c64zA005.getResult(C183048jR.class, 1469243950);
                }
                c138736efA02 = A02((C0C9) this.A02.get(), c130766Df);
                string = c130766Df.mResultSet.getString(0, 78);
                String string11 = c130766Df.mResultSet.getString(0, 80);
                string2 = c130766Df.mResultSet.getString(0, 190);
                string3 = c130766Df.mResultSet.getString(0, 76);
                if (TextUtils.isEmpty(string3)) {
                    string3 = c130766Df.AjB();
                }
                C64Z c64zA006 = C138726ee.A00();
                c64zA006.setString("text", string11);
                result3 = c64zA006.getResult(C138726ee.class, -389312696);
                C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("XMALayoutInfo", C64Z.class, -1874146071);
                c64z.setString("layout_type", "ADMIN");
                treeA01 = c64z.getResult(C58462jc.class, -1874146071);
                c64zA00 = C118265hN.A00();
                c6gl = C6GL.A1H;
                c64zA00.A05(ImmutableList.m411of((Object) c6gl), "style_list");
                c64zA00.setString("title", c130766Df.mResultSet.getString(0, 77));
                c64zA00.setString("subtitle", string);
                c64zA00.setString("caption_body_text", string2);
                c64zA00.setTree(Property.SYMBOL_Z_ORDER_SOURCE, result3);
                c64zA00.setTree("description", result2);
                c64zA00.setTree("media", (Tree) c138736efA02);
                c64zA00.setString("url", string3);
                c64zA00.setTree("messenger_generic_xma_template_extra_info", (Tree) c118275hOA05);
                str = "xma_layout_info";
                c64zA00.setTree(str, treeA01);
                c118265hNA03 = c64zA00.A03();
            }
        } else {
            int iIntValue2 = nullableInteger.intValue();
            if (iIntValue2 == 1) {
                ImmutableList.Builder builder = ImmutableList.builder();
                Integer nullableInteger3 = c130766Df.mResultSet.getNullableInteger(0, 37);
                C6GL c6gl2 = (nullableInteger3 == null || nullableInteger3.intValue() != 3009) ? C6GL.A0e : C6GL.A0z;
                for (int i = 0; i < C18N.A04(c6s2); i++) {
                    C64Z c64zA007 = C7IZ.A00();
                    AbstractC93754aD.A1C(c64zA007, c6gl2);
                    A06(c64zA007, c6s2.mResultSet, i, 15);
                    c64zA007.setString("subtitle", c6s2.mResultSet.getString(i, 16));
                    c64zA007.setTree("media", (Tree) A03(c6s2, i));
                    c64zA007.setString("url", c6s2.mResultSet.getString(i, 41));
                    c64zA007.setTree("messenger_generic_xma_template_extra_info", (Tree) A04(c6s2, c130766Df, i));
                    builder.add((Object) c64zA007.getResult(C7IZ.class, -548190323));
                }
                String string12 = c130766Df.mResultSet.getString(0, 78);
                String string13 = c130766Df.mResultSet.getString(0, 190);
                String string14 = c130766Df.mResultSet.getString(0, 80);
                C64Z c64zA008 = C138726ee.A00();
                c64zA008.setString("text", string14);
                Tree result7 = c64zA008.getResult(C138726ee.class, -389312696);
                if (c130766Df.mResultSet.getString(0, 79) == null) {
                    result5 = null;
                } else {
                    C64Z c64zA009 = C183048jR.A00();
                    c64zA009.setString("text", AbstractC93734aB.A16(c130766Df, 0, 79));
                    result5 = c64zA009.getResult(C183048jR.class, 1469243950);
                }
                c64zA00 = C118265hN.A00();
                AbstractC93754aD.A1C(c64zA00, C6GL.A0M);
                A06(c64zA00, c130766Df.mResultSet, 0, 77);
                c64zA00.setString("subtitle", string12);
                c64zA00.setString("caption_body_text", string13);
                c64zA00.setTree(Property.SYMBOL_Z_ORDER_SOURCE, result7);
                c64zA00.setTree("description", result5);
                c64zA00.setString("url", c130766Df.AjB());
                c64zA00.setTreeList(AbstractC165597oP.A00(MinidumpReader.MODULE_FULL_SIZE), (Iterable) builder.build());
                treeA01 = A05(c130766Df);
                str = "messenger_generic_xma_template_extra_info";
                c64zA00.setTree(str, treeA01);
                c118265hNA03 = c64zA00.A03();
            } else if (iIntValue2 == 10) {
                ImmutableList.Builder builder2 = ImmutableList.builder();
                for (int i2 = 0; i2 < C18N.A04(c6s2); i2++) {
                    C138736ef c138736efA03 = A03(c6s2, i2);
                    C64Z c64zA0010 = C7IZ.A00();
                    A06(c64zA0010, c6s2.mResultSet, i2, 15);
                    c64zA0010.setString("subtitle", c6s2.mResultSet.getString(i2, 16));
                    c64zA0010.setString("url", c6s2.mResultSet.getString(i2, 41));
                    c64zA0010.setTree("media", (Tree) c138736efA03);
                    c64zA0010.setTree("messenger_generic_xma_template_extra_info", (Tree) A04(c6s2, c130766Df, i2));
                    builder2.add((Object) c64zA0010.getResult(C7IZ.class, -548190323));
                }
                String string15 = c130766Df.mResultSet.getString(0, 80);
                C64Z c64zA0011 = C138726ee.A00();
                c64zA0011.setString("text", string15);
                Tree result8 = c64zA0011.getResult(C138726ee.class, -389312696);
                if (c130766Df.mResultSet.getString(0, 79) == null) {
                    result4 = null;
                } else {
                    C64Z c64zA0012 = C183048jR.A00();
                    c64zA0012.setString("text", AbstractC93734aB.A16(c130766Df, 0, 79));
                    result4 = c64zA0012.getResult(C183048jR.class, 1469243950);
                }
                treeA01 = A01();
                c64zA00 = C118265hN.A00();
                AbstractC93754aD.A1C(c64zA00, C6GL.A1E);
                c64zA00.setTree(Property.SYMBOL_Z_ORDER_SOURCE, result8);
                c64zA00.setTree("description", result4);
                A06(c64zA00, c130766Df.mResultSet, 0, 77);
                c64zA00.setString("subtitle", c130766Df.mResultSet.getString(0, 78));
                c64zA00.setString("caption_body_text", c130766Df.mResultSet.getString(0, 190));
                c64zA00.setString("url", c130766Df.AjB());
                c64zA00.setTree("messenger_generic_xma_template_extra_info", (Tree) A05(c130766Df));
                c64zA00.setTreeList(AbstractC165597oP.A00(MinidumpReader.MODULE_FULL_SIZE), (Iterable) builder2.build());
                str = "xma_layout_info";
                c64zA00.setTree(str, treeA01);
                c118265hNA03 = c64zA00.A03();
            } else {
                if (iIntValue2 == 15) {
                    c118275hOA05 = A05(c130766Df);
                    if (c130766Df.mResultSet.getString(0, 79) == null) {
                        result2 = null;
                    } else {
                        C64Z c64zA0013 = C183048jR.A00();
                        c64zA0013.setString("text", AbstractC93734aB.A16(c130766Df, 0, 79));
                        result2 = c64zA0013.getResult(C183048jR.class, 1469243950);
                    }
                    c138736efA02 = A02((C0C9) this.A02.get(), c130766Df);
                    string = c130766Df.mResultSet.getString(0, 78);
                    String string16 = c130766Df.mResultSet.getString(0, 80);
                    string2 = c130766Df.mResultSet.getString(0, 190);
                    string3 = c130766Df.mResultSet.getString(0, 76);
                    if (TextUtils.isEmpty(string3)) {
                        string3 = c130766Df.AjB();
                    }
                    C64Z c64zA0014 = C138726ee.A00();
                    c64zA0014.setString("text", string16);
                    result3 = c64zA0014.getResult(C138726ee.class, -389312696);
                    treeA01 = A01();
                    c64zA00 = C118265hN.A00();
                    c6gl = C6GL.A0W;
                }
                c64zA00.A05(ImmutableList.m411of((Object) c6gl), "style_list");
                c64zA00.setString("title", c130766Df.mResultSet.getString(0, 77));
                c64zA00.setString("subtitle", string);
                c64zA00.setString("caption_body_text", string2);
                c64zA00.setTree(Property.SYMBOL_Z_ORDER_SOURCE, result3);
                c64zA00.setTree("description", result2);
                c64zA00.setTree("media", (Tree) c138736efA02);
                c64zA00.setString("url", string3);
                c64zA00.setTree("messenger_generic_xma_template_extra_info", (Tree) c118275hOA05);
                str = "xma_layout_info";
                c64zA00.setTree(str, treeA01);
                c118265hNA03 = c64zA00.A03();
            }
        }
        C64Z c64zA0015 = C6GM.A00();
        c64zA0015.setString("id", c130766Df.mResultSet.getString(0, 9));
        c64zA0015.setTree("story_attachment", (Tree) c118265hNA03);
        c64zA0015.A0A("is_forwardable", c130766Df.mResultSet.getBoolean(0, 17));
        return c64zA0015.A04();
    }
}
