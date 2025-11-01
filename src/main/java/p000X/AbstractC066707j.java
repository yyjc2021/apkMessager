package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.voltron.metadata.VoltronModuleMetadataHelper;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.07j */
/* loaded from: classes.dex */
public abstract class AbstractC066707j {
    public static final int[] APP_MODULE_RANGES = {116195, 116195, 116199, 116199, 116202, 116202, 116204, 116206, 116211, 116224, 116226, 122881, 122882, 123423, 123424, 125333, 125340, 126751, 126754, 126787, 126807, 126808, 126811, 129588, 129589, 129589, 129593, 129867};
    public static final int[] APP_MODULE_INDICES = {0, 1, 2, 23, 25, 27, 28, 80, 81, 83, 85, 89, 91, 92};

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:361:0x002c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(String str) {
        switch (str.hashCode()) {
            case -2073469748:
                return str.equals("longtail") ? 82 : -1;
            case -1833928446:
                if (str.equals("effects")) {
                    return 25;
                }
                break;
            case -1630683214:
                if (str.equals("fb4a_stories_homebase")) {
                    return 28;
                }
                break;
            case -1574297951:
                return !str.equals("baseline_profiles_9_11") ? -1 : 12;
            case -1507720379:
                if (str.equals("baseline_profiles_9_11_rtc_call_outgoing_ms_exc")) {
                    return 20;
                }
                break;
            case -1399152509:
                if (str.equals("compphoto")) {
                    return 23;
                }
                break;
            case -1358232544:
                if (str.equals("i18n_af_ZA")) {
                    return 29;
                }
                break;
            case -1357875810:
                if (str.equals("i18n_ar_AR")) {
                    return 30;
                }
                break;
            case -1357279970:
                if (str.equals("i18n_bg_BG")) {
                    return 31;
                }
                break;
            case -1357071209:
                if (str.equals("i18n_bn_IN")) {
                    return 32;
                }
                break;
            case -1355998907:
                if (str.equals("i18n_cs_CZ")) {
                    return 33;
                }
                break;
            case -1355611608:
                if (str.equals("i18n_da_DK")) {
                    return 34;
                }
                break;
            case -1355492450:
                if (str.equals("i18n_de_DE")) {
                    return 35;
                }
                break;
            case -1354360286:
                if (str.equals("i18n_el_GR")) {
                    return 36;
                }
                break;
            case -1354300720:
                if (str.equals("i18n_en_GB")) {
                    return 37;
                }
                break;
            case -1354151810:
                if (str.equals("i18n_es_ES")) {
                    return 38;
                }
                break;
            case -1354151611:
                if (str.equals("i18n_es_LA")) {
                    return 39;
                }
                break;
            case -1353764404:
                if (str.equals("i18n_fa_IR")) {
                    return 40;
                }
                break;
            case -1353734661:
                if (str.equals("i18n_fb_HA")) {
                    return 41;
                }
                break;
            case -1353526178:
                if (str.equals("i18n_fi_FI")) {
                    return 42;
                }
                break;
            case -1353258050:
                if (str.equals("i18n_fr_FR")) {
                    return 43;
                }
                break;
            case -1352245067:
                if (str.equals("i18n_gu_IN")) {
                    return 44;
                }
                break;
            case -1351798204:
                if (str.equals("i18n_he_IL")) {
                    return 45;
                }
                break;
            case -1351679038:
                if (str.equals("i18n_hi_IN")) {
                    return 46;
                }
                break;
            case -1351410946:
                if (str.equals("i18n_hr_HR")) {
                    return 47;
                }
                break;
            case -1351321570:
                if (str.equals("i18n_hu_HU")) {
                    return 48;
                }
                break;
            case -1350904482:
                if (str.equals("i18n_id_ID")) {
                    return 49;
                }
                break;
            case -1350427810:
                if (str.equals("i18n_it_IT")) {
                    return 50;
                }
                break;
            case -1350070291:
                if (str.equals("i18n_ja_JP")) {
                    return 51;
                }
                break;
            case -1348789255:
                if (str.equals("i18n_km_KH")) {
                    return 52;
                }
                break;
            case -1348759520:
                if (str.equals("i18n_kn_IN")) {
                    return 53;
                }
                break;
            case -1348729663:
                if (str.equals("i18n_ko_KR")) {
                    return 54;
                }
                break;
            case -1346972060:
                if (str.equals("i18n_ml_IN")) {
                    return 55;
                }
                break;
            case -1346793314:
                if (str.equals("i18n_mr_IN")) {
                    return 56;
                }
                break;
            case -1346763388:
                if (str.equals("i18n_ms_MY")) {
                    return 57;
                }
                break;
            case -1346584654:
                if (str.equals("i18n_my_MM")) {
                    return 58;
                }
                break;
            case -1346346293:
                if (str.equals("i18n_nb_NO")) {
                    return 59;
                }
                break;
            case -1346048386:
                if (str.equals("i18n_nl_NL")) {
                    return 60;
                }
                break;
            case -1344529198:
                if (str.equals("i18n_pa_IN")) {
                    return 61;
                }
                break;
            case -1344201282:
                if (str.equals("i18n_pl_PL")) {
                    return 62;
                }
                break;
            case -1343963382:
                if (str.equals("i18n_pt_BR")) {
                    return 63;
                }
                break;
            case -1343962946:
                if (str.equals("i18n_pt_PT")) {
                    return 64;
                }
                break;
            case -1342264802:
                if (str.equals("i18n_ro_RO")) {
                    return 65;
                }
                break;
            case -1342086050:
                if (str.equals("i18n_ru_RU")) {
                    return 66;
                }
                break;
            case -1341460418:
                if (str.equals("i18n_sk_SK")) {
                    return 67;
                }
                break;
            case -1341251904:
                if (str.equals("i18n_sr_RS")) {
                    return 68;
                }
                break;
            case -1341132723:
                if (str.equals("i18n_sv_SE")) {
                    return 69;
                }
                break;
            case -1340835114:
                if (str.equals("i18n_ta_IN")) {
                    return 70;
                }
                break;
            case -1340715950:
                if (str.equals("i18n_te_IN")) {
                    return 71;
                }
                break;
            case -1340626242:
                if (str.equals("i18n_th_TH")) {
                    return 72;
                }
                break;
            case -1340507202:
                if (str.equals("i18n_tl_PH")) {
                    return 73;
                }
                break;
            case -1340328322:
                if (str.equals("i18n_tr_TR")) {
                    return 74;
                }
                break;
            case -1339613324:
                if (str.equals("i18n_uk_UA")) {
                    return 75;
                }
                break;
            case -1338749341:
                if (str.equals("i18n_vi_VN")) {
                    return 76;
                }
                break;
            case -1335085637:
                if (str.equals("i18n_zh_CN")) {
                    return 77;
                }
                break;
            case -1335085485:
                if (str.equals("i18n_zh_HK")) {
                    return 78;
                }
                break;
            case -1335085101:
                if (str.equals("i18n_zh_TW")) {
                    return 79;
                }
                break;
            case -1317439696:
                if (str.equals("instantgamesads")) {
                    return 80;
                }
                break;
            case -1310260084:
                if (str.equals("baseline_profiles_9_11_msgr_tltv_ms_exc")) {
                    return 19;
                }
                break;
            case -1110694693:
                if (str.equals("baseline_profiles_12_plus_bloks_screen_tti_ms")) {
                    return 9;
                }
                break;
            case -1081373969:
                if (str.equals("mapbox")) {
                    return 83;
                }
                break;
            case -995487190:
                if (str.equals("papaya")) {
                    return 85;
                }
                break;
            case -887854626:
                if (str.equals("baseline_profiles_12_plus_act_tltv_ttrc_ms")) {
                    return 4;
                }
                break;
            case -839205555:
                if (str.equals("arservicesforexpressionfitting")) {
                    return 1;
                }
                break;
            case -743385003:
                if (str.equals("creditcardscanner")) {
                    return 24;
                }
                break;
            case -619095147:
                if (str.equals("baseline_profiles_9_11_all_ms_2")) {
                    return 16;
                }
                break;
            case -488433109:
                if (str.equals("s_arservicesforexpressionfitting_slam")) {
                    return 87;
                }
                break;
            case -346198445:
                if (str.equals("arsegmentation")) {
                    return 0;
                }
                break;
            case -182647761:
                if (str.equals("baseline_profiles_12_plus_act_tltv_ttrc_ms_exc")) {
                    return 5;
                }
                break;
            case -145536679:
                if (str.equals("baseline_profiles_12_plus_all_ms_2")) {
                    return 7;
                }
                break;
            case 114096:
                if (str.equals("spm")) {
                    return 91;
                }
                break;
            case 3532869:
                if (str.equals("slam")) {
                    return 90;
                }
                break;
            case 211456648:
                if (str.equals("s_416359002")) {
                    return 86;
                }
                break;
            case 263246876:
                if (str.equals("cgnativeplayer")) {
                    return 21;
                }
                break;
            case 278776499:
                if (str.equals("mlkittextrecognition")) {
                    return 84;
                }
                break;
            case 414351386:
                if (str.equals("baseline_profiles_9_11_act_tltv_ttrc_ms")) {
                    return 13;
                }
                break;
            case 514363414:
                if (str.equals("s_fb4a_stories_editor_fb4a_stories_homebase")) {
                    return 89;
                }
                break;
            case 539696248:
                if (str.equals("executorch")) {
                    return 26;
                }
                break;
            case 763991327:
                if (str.equals("baseline_profiles_9_11_bloks_screen_tti_ms")) {
                    return 18;
                }
                break;
            case 888137993:
                if (str.equals("baseline_profiles_12_plus_rtc_call_outgoing_ms_exc")) {
                    return 11;
                }
                break;
            case 1099916655:
                if (str.equals("fb4a_stories_editor")) {
                    return 27;
                }
                break;
            case 1116985575:
                if (str.equals("s_compphoto_fb4a_stories_editor")) {
                    return 88;
                }
                break;
            case 1166307313:
                if (str.equals("cgwebrtc")) {
                    return 22;
                }
                break;
            case 1378673757:
                if (str.equals("baseline_profiles_12_plus")) {
                    return 3;
                }
                break;
            case 1669819388:
                if (str.equals("arservicesforruntimerigmapping")) {
                    return 2;
                }
                break;
            case 1682501200:
                if (str.equals("baseline_profiles_12_plus_msgr_tltv_ms_exc")) {
                    return 10;
                }
                break;
            case 1736399572:
                if (str.equals("baseline_profiles_12_plus_all_classes_50")) {
                    return 6;
                }
                break;
            case 1842317843:
                if (str.equals("internalprefs")) {
                    return 81;
                }
                break;
            case 1857116530:
                if (str.equals("supmediastreamcontroller")) {
                    return 92;
                }
                break;
            case 1873225079:
                if (str.equals("baseline_profiles_12_plus_all_ms_exc")) {
                    return 8;
                }
                break;
            case 1961218064:
                if (str.equals("baseline_profiles_9_11_all_classes_50")) {
                    return 15;
                }
                break;
            case 2050070707:
                if (str.equals("baseline_profiles_9_11_all_ms_exc")) {
                    return 17;
                }
                break;
            case 2098044011:
                if (str.equals("baseline_profiles_9_11_act_tltv_ttrc_ms_exc")) {
                    return 14;
                }
                break;
        }
    }

    public static String A1C(String str) {
        str.hashCode();
        switch (str) {
            case "com.facebook.ads.androidx.media3.extractor.flv.package-info":
            case "com.facebook.ads.androidx.media3.extractor.metadata.emsg.package-info":
            case "com.facebook.ads.androidx.media3.exoplayer.scheduler.package-info":
            case "com.facebook.ads.androidx.media3.common.util.package-info":
            case "com.facebook.ads.androidx.media3.extractor.text.cea.package-info":
            case "com.facebook.ads.androidx.media3.extractor.text.ssa.package-info":
            case "com.facebook.ads.androidx.media3.extractor.metadata.id3.package-info":
            case "com.facebook.ads.androidx.media3.extractor.text.pgs.package-info":
            case "com.facebook.ads.androidx.media3.extractor.metadata.scte35.package-info":
            case "com.facebook.ads.androidx.media3.exoplayer.mediacodec.package-info":
            case "com.facebook.ads.androidx.media3.extractor.metadata.vorbis.package-info":
            case "com.facebook.ads.androidx.media3.extractor.wav.package-info":
            case "com.facebook.ads.androidx.media3.exoplayer.source.mediaparser.package-info":
            case "com.facebook.ads.androidx.media3.exoplayer.video.spherical.package-info":
            case "com.facebook.ads.androidx.media3.extractor.text.tx3g.package-info":
            case "com.facebook.ads.androidx.media3.database.package-info":
            case "com.facebook.ads.androidx.media3.extractor.mp4.package-info":
            case "com.facebook.ads.androidx.media3.extractor.amr.package-info":
            case "com.facebook.ads.androidx.media3.extractor.metadata.package-info":
            case "com.facebook.ads.androidx.media3.extractor.mp3.package-info":
            case "com.facebook.ads.androidx.media3.extractor.metadata.icy.package-info":
            case "com.facebook.ads.androidx.media3.extractor.text.ttml.package-info":
            case "com.facebook.ads.androidx.media3.extractor.text.webvtt.package-info":
            case "com.facebook.ads.androidx.media3.extractor.metadata.flac.package-info":
            case "com.facebook.ads.androidx.media3.extractor.flac.package-info":
            case "com.facebook.ads.androidx.media3.extractor.ts.package-info":
            case "com.facebook.ads.androidx.media3.extractor.metadata.mp4.package-info":
            case "com.facebook.ads.androidx.media3.extractor.text.subrip.package-info":
            case "com.facebook.ads.androidx.media3.exoplayer.analytics.package-info":
            case "com.facebook.ads.androidx.media3.extractor.metadata.dvbsi.package-info":
            case "com.facebook.ads.androidx.media3.extractor.text.dvb.package-info":
            case "com.facebook.ads.androidx.media3.decoder.d":
            case "com.facebook.ads.androidx.media3.common.video.package-info":
            case "com.facebook.ads.androidx.media3.extractor.mkv.package-info":
            case "com.facebook.ads.androidx.media3.extractor.package-info":
            case "com.facebook.ads.google.android.exoplayer2.package-info":
            case "com.facebook.ads.androidx.media3.decoder.package-info":
            case "com.facebook.ads.androidx.media3.extractor.text.package-info":
            case "com.facebook.ads.androidx.media3.extractor.ogg.package-info":
                return getModuleName(80);
            case "MCCodeGen.FORCE.GeneratedMobileConfigStub_MCCodeGen_FORCE_ui":
                return getModuleName(81);
            case "com.facebook.messenger.languagepacks.i18nAfZa":
                return getModuleName(29);
            case "com.facebook.messenger.languagepacks.i18nArAr":
                return getModuleName(30);
            case "com.facebook.messenger.languagepacks.i18nBgBg":
                return getModuleName(31);
            case "com.facebook.messenger.languagepacks.i18nBnIn":
                return getModuleName(32);
            case "com.facebook.messenger.languagepacks.i18nCsCz":
                return getModuleName(33);
            case "com.facebook.messenger.languagepacks.i18nDaDk":
                return getModuleName(34);
            case "com.facebook.messenger.languagepacks.i18nDeDe":
                return getModuleName(35);
            case "com.facebook.messenger.languagepacks.i18nElGr":
                return getModuleName(36);
            case "com.facebook.messenger.languagepacks.i18nEnGb":
                return getModuleName(37);
            case "com.facebook.messenger.languagepacks.i18nEsEs":
                return getModuleName(38);
            case "com.facebook.messenger.languagepacks.i18nEsLa":
                return getModuleName(39);
            case "com.facebook.messenger.languagepacks.i18nFaIr":
                return getModuleName(40);
            case "com.facebook.messenger.languagepacks.i18nFbHa":
                return getModuleName(41);
            case "com.facebook.messenger.languagepacks.i18nFiFi":
                return getModuleName(42);
            case "com.facebook.messenger.languagepacks.i18nFrFr":
                return getModuleName(43);
            case "com.facebook.messenger.languagepacks.i18nGuIn":
                return getModuleName(44);
            case "com.facebook.messenger.languagepacks.i18nHeIl":
                return getModuleName(45);
            case "com.facebook.messenger.languagepacks.i18nHiIn":
                return getModuleName(46);
            case "com.facebook.messenger.languagepacks.i18nHrHr":
                return getModuleName(47);
            case "com.facebook.messenger.languagepacks.i18nHuHu":
                return getModuleName(48);
            case "com.facebook.messenger.languagepacks.i18nIdId":
                return getModuleName(49);
            case "com.facebook.messenger.languagepacks.i18nItIt":
                return getModuleName(50);
            case "com.facebook.messenger.languagepacks.i18nJaJp":
                return getModuleName(51);
            case "com.facebook.messenger.languagepacks.i18nKmKh":
                return getModuleName(52);
            case "com.facebook.messenger.languagepacks.i18nKnIn":
                return getModuleName(53);
            case "com.facebook.messenger.languagepacks.i18nKoKr":
                return getModuleName(54);
            case "com.facebook.messenger.languagepacks.i18nMlIn":
                return getModuleName(55);
            case "com.facebook.messenger.languagepacks.i18nMrIn":
                return getModuleName(56);
            case "com.facebook.messenger.languagepacks.i18nMsMy":
                return getModuleName(57);
            case "com.facebook.messenger.languagepacks.i18nMyMm":
                return getModuleName(58);
            case "com.facebook.messenger.languagepacks.i18nNbNo":
                return getModuleName(59);
            case "com.facebook.messenger.languagepacks.i18nNlNl":
                return getModuleName(60);
            case "com.facebook.messenger.languagepacks.i18nPaIn":
                return getModuleName(61);
            case "com.facebook.messenger.languagepacks.i18nPlPl":
                return getModuleName(62);
            case "com.facebook.messenger.languagepacks.i18nPtBr":
                return getModuleName(63);
            case "com.facebook.messenger.languagepacks.i18nPtPt":
                return getModuleName(64);
            case "com.facebook.messenger.languagepacks.i18nRoRo":
                return getModuleName(65);
            case "com.facebook.messenger.languagepacks.i18nRuRu":
                return getModuleName(66);
            case "com.facebook.messenger.languagepacks.i18nSkSk":
                return getModuleName(67);
            case "com.facebook.messenger.languagepacks.i18nSrRs":
                return getModuleName(68);
            case "com.facebook.messenger.languagepacks.i18nSvSe":
                return getModuleName(69);
            case "com.facebook.messenger.languagepacks.i18nTaIn":
                return getModuleName(70);
            case "com.facebook.messenger.languagepacks.i18nTeIn":
                return getModuleName(71);
            case "com.facebook.messenger.languagepacks.i18nThTh":
                return getModuleName(72);
            case "com.facebook.messenger.languagepacks.i18nTlPh":
                return getModuleName(73);
            case "com.facebook.messenger.languagepacks.i18nTrTr":
                return getModuleName(74);
            case "com.facebook.messenger.languagepacks.i18nUkUa":
                return getModuleName(75);
            case "com.facebook.messenger.languagepacks.i18nViVn":
                return getModuleName(76);
            case "com.facebook.messenger.languagepacks.i18nZhCn":
                return getModuleName(77);
            case "com.facebook.messenger.languagepacks.i18nZhHk":
                return getModuleName(78);
            case "com.facebook.messenger.languagepacks.i18nZhTw":
                return getModuleName(79);
            default:
                return null;
        }
    }

    public static Integer A01(String str) {
        switch (A00(str)) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 26:
            case 27:
            case 28:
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
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 46:
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
            case 91:
            case 92:
                return C0RG.A0N;
            case 25:
            case 82:
                return C0RG.A0C;
            default:
                C18960nH.A0G("VoltronModuleMetadata", AbstractC10760Rg.A0Z("Unexpected module name: ", str));
                return C0RG.A00;
        }
    }

    public static String A02(int i) {
        String strA03 = A03(i);
        if (strA03 != null) {
            return strA03;
        }
        String strA04 = A04(i);
        if (strA04 != null) {
            return strA04;
        }
        String strA0F = A0F(i);
        if (strA0F != null) {
            return strA0F;
        }
        String strA0Q = A0Q(i);
        if (strA0Q != null) {
            return strA0Q;
        }
        String strA0b = A0b(i);
        if (strA0b != null) {
            return strA0b;
        }
        String strA0m = A0m(i);
        if (strA0m != null) {
            return strA0m;
        }
        String strA0x = A0x(i);
        if (strA0x != null) {
            return strA0x;
        }
        String strA18 = A18(i);
        if (strA18 != null) {
            return strA18;
        }
        String strA19 = A19(i);
        if (strA19 != null) {
            return strA19;
        }
        String strA1A = A1A(i);
        if (strA1A != null) {
            return strA1A;
        }
        String strA05 = A05(i);
        if (strA05 != null) {
            return strA05;
        }
        String strA06 = A06(i);
        if (strA06 != null) {
            return strA06;
        }
        String strA07 = A07(i);
        if (strA07 != null) {
            return strA07;
        }
        String strA08 = A08(i);
        if (strA08 != null) {
            return strA08;
        }
        String strA09 = A09(i);
        if (strA09 != null) {
            return strA09;
        }
        String strA0A = A0A(i);
        if (strA0A != null) {
            return strA0A;
        }
        String strA0B = A0B(i);
        if (strA0B != null) {
            return strA0B;
        }
        String strA0C = A0C(i);
        if (strA0C != null) {
            return strA0C;
        }
        String strA0D = A0D(i);
        if (strA0D != null) {
            return strA0D;
        }
        String strA0E = A0E(i);
        if (strA0E != null) {
            return strA0E;
        }
        String strA0G = A0G(i);
        if (strA0G != null) {
            return strA0G;
        }
        String strA0H = A0H(i);
        if (strA0H != null) {
            return strA0H;
        }
        String strA0I = A0I(i);
        if (strA0I != null) {
            return strA0I;
        }
        String strA0J = A0J(i);
        if (strA0J != null) {
            return strA0J;
        }
        String strA0K = A0K(i);
        if (strA0K != null) {
            return strA0K;
        }
        String strA0L = A0L(i);
        if (strA0L != null) {
            return strA0L;
        }
        String strA0M = A0M(i);
        if (strA0M != null) {
            return strA0M;
        }
        String strA0N = A0N(i);
        if (strA0N != null) {
            return strA0N;
        }
        String strA0O = A0O(i);
        if (strA0O != null) {
            return strA0O;
        }
        String strA0P = A0P(i);
        if (strA0P != null) {
            return strA0P;
        }
        String strA0R = A0R(i);
        if (strA0R != null) {
            return strA0R;
        }
        String strA0S = A0S(i);
        if (strA0S != null) {
            return strA0S;
        }
        String strA0T = A0T(i);
        if (strA0T != null) {
            return strA0T;
        }
        String strA0U = A0U(i);
        if (strA0U != null) {
            return strA0U;
        }
        String strA0V = A0V(i);
        if (strA0V != null) {
            return strA0V;
        }
        String strA0W = A0W(i);
        if (strA0W != null) {
            return strA0W;
        }
        String strA0X = A0X(i);
        if (strA0X != null) {
            return strA0X;
        }
        String strA0Y = A0Y(i);
        if (strA0Y != null) {
            return strA0Y;
        }
        String strA0Z = A0Z(i);
        if (strA0Z != null) {
            return strA0Z;
        }
        String strA0a = A0a(i);
        if (strA0a != null) {
            return strA0a;
        }
        String strA0c = A0c(i);
        if (strA0c != null) {
            return strA0c;
        }
        String strA0d = A0d(i);
        if (strA0d != null) {
            return strA0d;
        }
        String strA0e = A0e(i);
        if (strA0e != null) {
            return strA0e;
        }
        String strA0f = A0f(i);
        if (strA0f != null) {
            return strA0f;
        }
        String strA0g = A0g(i);
        if (strA0g != null) {
            return strA0g;
        }
        String strA0h = A0h(i);
        if (strA0h != null) {
            return strA0h;
        }
        String strA0i = A0i(i);
        if (strA0i != null) {
            return strA0i;
        }
        String strA0j = A0j(i);
        if (strA0j != null) {
            return strA0j;
        }
        String strA0k = A0k(i);
        if (strA0k != null) {
            return strA0k;
        }
        String strA0l = A0l(i);
        if (strA0l != null) {
            return strA0l;
        }
        String strA0n = A0n(i);
        if (strA0n != null) {
            return strA0n;
        }
        String strA0o = A0o(i);
        if (strA0o != null) {
            return strA0o;
        }
        String strA0p = A0p(i);
        if (strA0p != null) {
            return strA0p;
        }
        String strA0q = A0q(i);
        if (strA0q != null) {
            return strA0q;
        }
        String strA0r = A0r(i);
        if (strA0r != null) {
            return strA0r;
        }
        String strA0s = A0s(i);
        if (strA0s != null) {
            return strA0s;
        }
        String strA0t = A0t(i);
        if (strA0t != null) {
            return strA0t;
        }
        String strA0u = A0u(i);
        if (strA0u != null) {
            return strA0u;
        }
        String strA0v = A0v(i);
        if (strA0v != null) {
            return strA0v;
        }
        String strA0w = A0w(i);
        if (strA0w != null) {
            return strA0w;
        }
        String strA0y = A0y(i);
        if (strA0y != null) {
            return strA0y;
        }
        String strA0z = A0z(i);
        if (strA0z != null) {
            return strA0z;
        }
        String strA10 = A10(i);
        if (strA10 != null) {
            return strA10;
        }
        String strA11 = A11(i);
        if (strA11 != null) {
            return strA11;
        }
        String strA12 = A12(i);
        if (strA12 != null) {
            return strA12;
        }
        String strA13 = A13(i);
        if (strA13 != null) {
            return strA13;
        }
        String strA14 = A14(i);
        if (strA14 != null) {
            return strA14;
        }
        String strA15 = A15(i);
        if (strA15 != null) {
            return strA15;
        }
        String strA16 = A16(i);
        if (strA16 != null) {
            return strA16;
        }
        String strA17 = A17(i);
        if (strA17 != null) {
            return strA17;
        }
        return null;
    }

    public static String A03(int i) {
        switch (i) {
            case -2001674842:
            case -1485780288:
            case -1411031408:
            case -1333088673:
            case -1092928044:
            case -923640963:
            case -834749744:
            case -432989065:
            case -365621343:
            case 37958441:
            case 139570136:
            case 314221406:
            case 331996240:
            case 679670625:
            case 807956999:
            case 853417284:
            case 1184420069:
            case 1213233522:
            case 1373498909:
            case 1525631193:
            case 1916841882:
                return getModuleName(22);
            case -1239886098:
            case 388345256:
            case 461244426:
            case 529200072:
            case 1732706226:
                return getModuleName(21);
            case -1047771569:
            case 993907953:
                return getModuleName(0);
            case -348047497:
                return getModuleName(2);
            case 1925773830:
                return getModuleName(1);
            default:
                return null;
        }
    }

    public static String A04(int i) {
        switch (i) {
            case -1569257338:
            case -1403406118:
            case -1163767316:
            case -1149794580:
            case -895471786:
            case -797044358:
            case -788777555:
            case -13990289:
            case 154899145:
            case 212586917:
            case 268149001:
            case 507141969:
            case 515868189:
            case 581083045:
            case 619188607:
            case 660120376:
            case 775436049:
            case 839378216:
            case 856228800:
            case 1171761833:
            case 1199054413:
            case 1337592751:
            case 1389412054:
            case 1419923489:
            case 1515636691:
            case 1947683259:
                return getModuleName(27);
            case -1104370090:
            case 19297285:
                return getModuleName(25);
            case 656510753:
            case 752505309:
                return getModuleName(23);
            default:
                return null;
        }
    }

    public static String A05(int i) {
        switch (i) {
            case -1698933087:
            case -1604017217:
            case -1359156853:
            case -1110962426:
            case -1052873846:
            case -1052854739:
            case -971042008:
            case -921181465:
            case -632210175:
            case -566249347:
            case -494316914:
            case -323672429:
            case -265965231:
            case -142868590:
            case 4791979:
            case 54356798:
            case 103773560:
            case 300235415:
            case 890471375:
            case 936814899:
            case 977571551:
            case 999615011:
            case 1033758939:
            case 1084846497:
            case 1269426550:
            case 1713107105:
            case 1927340318:
            case 1944936081:
            case 2006753700:
            case 2090127632:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A06(int i) {
        switch (i) {
            case -1938293092:
            case -1937430502:
            case -1808501149:
            case -1801327133:
            case -1524404329:
            case -1379029870:
            case -1273093892:
            case -668581727:
            case -541802410:
            case 30693926:
            case 69596601:
            case 107657275:
            case 146977230:
            case 247338158:
            case 249066951:
            case 351251378:
            case 453043343:
            case 560531413:
            case 775798650:
            case 867476329:
            case 1017835819:
            case 1189749266:
            case 1219486420:
            case 1640915454:
            case 1696956827:
            case 1793872091:
            case 1825411738:
            case 1841803641:
            case 2039742526:
            case 2146267054:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A07(int i) {
        switch (i) {
            case -2017532670:
            case -2017124896:
            case -1998532612:
            case -1990212221:
            case -1879375525:
            case -1844330465:
            case -1500710774:
            case -1091429624:
            case -1034317556:
            case -859250352:
            case -633608452:
            case -357893732:
            case -357849999:
            case -316080188:
            case -231541328:
            case -226695845:
            case 482008855:
            case 739471017:
            case 899635041:
            case 1037733044:
            case 1230817673:
            case 1305699725:
            case 1313630313:
            case 1316555329:
            case 1471633557:
            case 1610295025:
            case 1704334537:
            case 1784203158:
            case 1950693764:
            case 2033740100:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A08(int i) {
        switch (i) {
            case -1990407595:
            case -1974672720:
            case -1960157787:
            case -1762037181:
            case -1522979948:
            case -1173219866:
            case -911296991:
            case -741863467:
            case -639876066:
            case -610944257:
            case -534634577:
            case -469647241:
            case -375073742:
            case 172896085:
            case 294147854:
            case 382971148:
            case 529189434:
            case 710356694:
            case 767059859:
            case 777912821:
            case 826514685:
            case 866253280:
            case 1078968348:
            case 1130358382:
            case 1378443991:
            case 1386808606:
            case 1801265455:
            case 1840214259:
            case 1943881810:
            case 1964697771:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A09(int i) {
        switch (i) {
            case -2058173318:
            case -1781133354:
            case -1420365309:
            case -1360898643:
            case -1102070610:
            case -890505158:
            case -877738604:
            case -850414926:
            case -787461004:
            case -647616083:
            case -580895244:
            case -539660445:
            case -28743410:
            case 196090010:
            case 329086453:
            case 371724603:
            case 450935941:
            case 619981426:
            case 621677134:
            case 958312233:
            case 1004853924:
            case 1086241124:
            case 1219480778:
            case 1367848552:
            case 1483488271:
            case 1505264660:
            case 1612286003:
            case 1641659707:
            case 1675806852:
            case 1987499673:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0A(int i) {
        switch (i) {
            case -1934416944:
            case -1842336445:
            case -1584244057:
            case -1334590209:
            case -1271271842:
            case -956530331:
            case -876726620:
            case -863789718:
            case -816802580:
            case -704564066:
            case -621115155:
            case -534972529:
            case -489644810:
            case -297136337:
            case -293195703:
            case -170893034:
            case -46875784:
            case 48671069:
            case 133700745:
            case 147888603:
            case 194121566:
            case 254211501:
            case 256854043:
            case 769089030:
            case 808099869:
            case 905255518:
            case 938240200:
            case 1454295155:
            case 1901836277:
            case 2102999958:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0B(int i) {
        switch (i) {
            case -1956165840:
            case -1954097264:
            case -1900977432:
            case -1860610803:
            case -1842122088:
            case -1664847811:
            case -1293457638:
            case -1269047515:
            case -1266017303:
            case -1114735218:
            case -952644241:
            case -912085242:
            case -877400284:
            case -791837079:
            case -379532134:
            case -71704719:
            case -48754910:
            case 192858416:
            case 242971090:
            case 361037195:
            case 415771862:
            case 645265211:
            case 911770407:
            case 953955269:
            case 1023474689:
            case 1253410955:
            case 1263943443:
            case 1464598322:
            case 1629544876:
            case 1954759286:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0C(int i) {
        switch (i) {
            case -2052969433:
            case -2045065467:
            case -1811684464:
            case -1645243054:
            case -1639964440:
            case -906028048:
            case -778347983:
            case -486153723:
            case -427275872:
            case -240054275:
            case -204434740:
            case -191466848:
            case -74206116:
            case -38524588:
            case 33878711:
            case 175989490:
            case 194450587:
            case 253643510:
            case 394523038:
            case 458661503:
            case 587817806:
            case 701106474:
            case 701398761:
            case 705085097:
            case 784218160:
            case 787373652:
            case 1002048959:
            case 1592572038:
            case 1743591637:
            case 2110054438:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0D(int i) {
        switch (i) {
            case -1885615537:
            case -1682765403:
            case -1355307753:
            case -1335349330:
            case -1318025950:
            case -1244587253:
            case -1244567032:
            case -1220941867:
            case -1210189476:
            case -1209696882:
            case -1182031204:
            case -984855238:
            case -599429191:
            case -589662816:
            case -452017703:
            case -349319024:
            case -92712530:
            case 811862028:
            case 870730613:
            case 879035625:
            case 917937421:
            case 972328864:
            case 1473560713:
            case 1615414693:
            case 1640224255:
            case 1778183479:
            case 1915441125:
            case 2093157227:
            case 2116732077:
            case 2118880208:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0E(int i) {
        switch (i) {
            case -2052115219:
            case -1925123479:
            case -1887848811:
            case -1647916855:
            case -1506842351:
            case -1437582722:
            case -1322738981:
            case -1197435899:
            case -1098380106:
            case -643253540:
            case -269536327:
            case -219757984:
            case -204242525:
            case -110000724:
            case 52812333:
            case 115094596:
            case 261549367:
            case 578156558:
            case 667344488:
            case 673109357:
            case 898778817:
            case 911261647:
            case 964899809:
            case 1014621177:
            case 1130161044:
            case 1255252482:
            case 1717703799:
            case 1724419239:
            case 1811731306:
            case 1992075386:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0F(int i) {
        switch (i) {
            case -2059503748:
            case -2000964833:
            case -1933512062:
            case -1914511529:
            case -1898112840:
            case -1872511627:
            case -1748379433:
            case -1432672849:
            case -1409073018:
            case -1340552491:
            case -1299473831:
            case -792933242:
            case -562823710:
            case -502141082:
            case -478955886:
            case -423215829:
            case -83021561:
            case 30327528:
            case 242465665:
            case 340120511:
            case 382573063:
            case 453316215:
            case 472323227:
            case 749549659:
            case 859241954:
            case 1157129857:
            case 1281760423:
            case 1328311066:
            case 1972330198:
            case 1993111723:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0G(int i) {
        switch (i) {
            case -1913136853:
            case -1898301670:
            case -1871186278:
            case -1782472407:
            case -1460324594:
            case -961585814:
            case -944925870:
            case -696539727:
            case -585240501:
            case -528848938:
            case -495015858:
            case -420118442:
            case 206824167:
            case 409070799:
            case 492468552:
            case 539135184:
            case 573377283:
            case 636394769:
            case 669133183:
            case 808010417:
            case 814757664:
            case 937783336:
            case 1196281833:
            case 1371901766:
            case 1396068350:
            case 1662805232:
            case 1668995270:
            case 1797623890:
            case 1842779328:
            case 2111113387:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0H(int i) {
        switch (i) {
            case -1463049938:
            case -1249039512:
            case -1248533254:
            case -1070058845:
            case -984948867:
            case -904457568:
            case -791107764:
            case -623097865:
            case -588430851:
            case -581466704:
            case -558233822:
            case -528610624:
            case -465550889:
            case -76331528:
            case 300159658:
            case 527908169:
            case 583749670:
            case 591788883:
            case 928621796:
            case 1001265110:
            case 1237408275:
            case 1266722199:
            case 1289260391:
            case 1580344061:
            case 1580840882:
            case 1663496106:
            case 1744152176:
            case 1869412156:
            case 1885228497:
            case 2030810039:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0I(int i) {
        switch (i) {
            case -1947671820:
            case -1868539461:
            case -1867938334:
            case -1856588969:
            case -1834574070:
            case -1676031690:
            case -1423253615:
            case -1403001837:
            case -1343652098:
            case -1201386820:
            case -1145761189:
            case -863043540:
            case -838101783:
            case -600661818:
            case 142045995:
            case 349460458:
            case 558471033:
            case 1294036701:
            case 1310280142:
            case 1325996452:
            case 1366782193:
            case 1385351698:
            case 1389158336:
            case 1673055582:
            case 1760524600:
            case 1816130812:
            case 1884590107:
            case 1884708275:
            case 1901091256:
            case 2120615396:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0J(int i) {
        switch (i) {
            case -2015334498:
            case -1838266223:
            case -1829014189:
            case -1748876282:
            case -1739901577:
            case -1578073870:
            case -1578014650:
            case -1275203174:
            case -1216233099:
            case -1023761125:
            case -768611341:
            case -544058198:
            case -420733122:
            case 222740390:
            case 586313699:
            case 851827929:
            case 920059989:
            case 1131480023:
            case 1196439733:
            case 1417667938:
            case 1668062344:
            case 1800502196:
            case 1822821526:
            case 1837858273:
            case 1874497257:
            case 1883196099:
            case 1928759556:
            case 2034526731:
            case 2073930919:
            case 2147345472:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0K(int i) {
        switch (i) {
            case -1507474017:
            case -1507454910:
            case -1450016181:
            case -1178948075:
            case -1012161017:
            case -940390772:
            case -916571523:
            case -868196262:
            case -793861195:
            case -344881872:
            case -158887849:
            case -150606756:
            case -74803628:
            case 44646764:
            case 282120619:
            case 360654311:
            case 360677182:
            case 575049645:
            case 637996558:
            case 716772415:
            case 717233119:
            case 717296791:
            case 828141099:
            case 980989335:
            case 1209875128:
            case 1209897999:
            case 1644713935:
            case 1921829684:
            case 2123283607:
            case 2123867592:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0L(int i) {
        switch (i) {
            case -1944513052:
            case -1475127492:
            case -1405241239:
            case -1358779886:
            case -937927098:
            case -920958210:
            case -540390614:
            case -482265823:
            case -380738216:
            case -368102925:
            case -367387460:
            case -255533519:
            case -150155249:
            case 9872015:
            case 306419085:
            case 484036954:
            case 494042967:
            case 495103666:
            case 922347286:
            case 960508426:
            case 1177048248:
            case 1468852761:
            case 1566435747:
            case 1633599041:
            case 1677361916:
            case 1714758391:
            case 1737252115:
            case 1949070591:
            case 2013668756:
            case 2130054879:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0M(int i) {
        switch (i) {
            case -2011628377:
            case -1914085312:
            case -1566567880:
            case -868645458:
            case -800705226:
            case -792076279:
            case -654654835:
            case -300810530:
            case -173167060:
            case 324288201:
            case 414415101:
            case 508254035:
            case 631350122:
            case 840920550:
            case 860619118:
            case 976122205:
            case 981632530:
            case 1167850487:
            case 1176976956:
            case 1189660460:
            case 1285274942:
            case 1321932593:
            case 1350881331:
            case 1416682801:
            case 1439735694:
            case 1463540191:
            case 1569570024:
            case 1643996602:
            case 1726866079:
            case 1829737159:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0N(int i) {
        switch (i) {
            case -2090004211:
            case -2007423363:
            case -1843167418:
            case -1805368500:
            case -1655458523:
            case -1567809581:
            case -1561469671:
            case -1144640830:
            case -1007731340:
            case -948394102:
            case -621090350:
            case -453945821:
            case -365545705:
            case -365385331:
            case -365384579:
            case 76525462:
            case 257825505:
            case 311932260:
            case 450434414:
            case 468430647:
            case 480830943:
            case 590158570:
            case 812041647:
            case 852812484:
            case 880433592:
            case 987429875:
            case 1086963712:
            case 1454732203:
            case 1831185452:
            case 1942392642:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0O(int i) {
        switch (i) {
            case -2078275309:
            case -2055986176:
            case -2054990494:
            case -1943061666:
            case -1793482983:
            case -1281976744:
            case -1240200778:
            case -1232948002:
            case -1115780551:
            case -842065507:
            case -733373795:
            case -222807412:
            case 124708543:
            case 150935772:
            case 248124406:
            case 299948658:
            case 331426971:
            case 448335288:
            case 531998893:
            case 786857541:
            case 899198882:
            case 1106875635:
            case 1392582636:
            case 1447889677:
            case 1465892615:
            case 1466819022:
            case 1624910462:
            case 1681450102:
            case 1709256667:
            case 1940282245:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0P(int i) {
        switch (i) {
            case -2134241620:
            case -2117566993:
            case -1959647988:
            case -1801016128:
            case -1611475661:
            case -1450780246:
            case -1367896342:
            case -1332714654:
            case -1290415799:
            case -1261877528:
            case -1138816414:
            case -1026967840:
            case -936001458:
            case -845120021:
            case -602906383:
            case -572039628:
            case -160401220:
            case -92361718:
            case -47754697:
            case 66199208:
            case 205599317:
            case 314342126:
            case 746367516:
            case 998389654:
            case 1179366376:
            case 1568127353:
            case 1605457564:
            case 1968491528:
            case 2052169213:
            case 2088568029:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0Q(int i) {
        switch (i) {
            case -2013889845:
            case -1887066823:
            case -1817524836:
            case -1763498441:
            case -1661587831:
            case -1368606315:
            case -1366393803:
            case -1282198051:
            case -1099064421:
            case -802523571:
            case -801623633:
            case -743883984:
            case -565265317:
            case -300880985:
            case -277720672:
            case -47001007:
            case 32157992:
            case 69418382:
            case 346060123:
            case 367746620:
            case 485561822:
            case 631871964:
            case 1065468761:
            case 1067070757:
            case 1136383983:
            case 1476538377:
            case 1483752296:
            case 1726203635:
            case 1864442455:
            case 1992608962:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0R(int i) {
        switch (i) {
            case -2145948731:
            case -2033828055:
            case -1831744207:
            case -1663156555:
            case -1617508701:
            case -1614591018:
            case -1035994574:
            case -985080743:
            case -454347669:
            case -363993931:
            case -346337345:
            case -52700009:
            case 460403273:
            case 460808548:
            case 507894207:
            case 732687893:
            case 738456851:
            case 796780907:
            case 849703146:
            case 951750835:
            case 1003911783:
            case 1051653355:
            case 1364912719:
            case 1416205616:
            case 1584645073:
            case 1605505414:
            case 1730143738:
            case 1866038428:
            case 1930509816:
            case 2027803638:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0S(int i) {
        switch (i) {
            case -1931306033:
            case -1579509969:
            case -1491905509:
            case -1078307585:
            case -992858640:
            case -743613843:
            case -725178475:
            case -710675597:
            case -654074875:
            case -479365708:
            case -181815960:
            case -78046204:
            case 148566979:
            case 155481177:
            case 180007288:
            case 330862542:
            case 531848442:
            case 751029431:
            case 781816224:
            case 828106314:
            case 1023362868:
            case 1072873595:
            case 1158098841:
            case 1176159252:
            case 1331658510:
            case 1455906364:
            case 1671202876:
            case 1742134220:
                return getModuleName(27);
            case -1658076076:
            case 1662715992:
                return getModuleName(28);
            default:
                return null;
        }
    }

    public static String A0T(int i) {
        switch (i) {
            case -1949843851:
            case -1935230416:
            case -1744422813:
            case -1604526150:
            case -1475232589:
            case -1453812282:
            case -1244189555:
            case -822429579:
            case -808443573:
            case -707136337:
            case -639045215:
            case -586572380:
            case -221381037:
            case -56548716:
            case 81000405:
            case 215843343:
            case 242720159:
            case 384505215:
            case 409975767:
            case 431264597:
            case 630769560:
            case 807025983:
            case 1068741135:
            case 1118329873:
            case 1123705595:
            case 1135494472:
            case 1805354267:
            case 2000255937:
            case 2044977863:
            case 2118443192:
                return getModuleName(28);
            default:
                return null;
        }
    }

    public static String A0U(int i) {
        switch (i) {
            case -2108691282:
            case -1974108264:
            case -1840269867:
            case -1765510783:
            case -1616271769:
            case -533419691:
            case -467110988:
            case -371483703:
            case -93245952:
            case 166217450:
            case 268364382:
            case 310497028:
            case 706858678:
            case 1325962502:
            case 1384550357:
            case 1412075077:
            case 1514612528:
            case 1634466345:
            case 1910067117:
            case 1934906016:
            case 2124119084:
                return getModuleName(28);
            case -1423255098:
            case -1404218773:
            case -1096792904:
            case -738096835:
            case -738053102:
            case 583470293:
            case 720987313:
            case 1528180702:
            case 2094425774:
                return getModuleName(80);
            default:
                return null;
        }
    }

    public static String A0V(int i) {
        switch (i) {
            case -1991281759:
            case -1574528777:
            case -1455248258:
            case -1455219990:
            case -1336970839:
            case -1336966061:
            case -670463878:
            case -215749089:
            case 327009567:
            case 361021414:
            case 421294378:
            case 507249334:
            case 507249373:
            case 611000145:
            case 1064705526:
            case 1188131778:
            case 1449932657:
            case 1449976390:
            case 1471328741:
            case 1503724517:
            case 1566439724:
            case 1709325019:
            case 1796397407:
            case 1859693427:
            case 1903733492:
            case 1935615262:
            case 1981149714:
            case 1988296599:
            case 2000186039:
            case 2131272996:
                return getModuleName(80);
            default:
                return null;
        }
    }

    public static String A0W(int i) {
        switch (i) {
            case -2140693355:
            case -1949136376:
            case -1336959365:
            case -1336959277:
            case -1336959276:
            case -1336957582:
            case -1336950065:
            case -1310775569:
            case -458790568:
            case -360322526:
            case -187524139:
            case 196521900:
            case 233967164:
            case 383091170:
            case 507253551:
            case 989447069:
            case 1011666427:
            case 1011667916:
            case 1011679000:
            case 1011682237:
            case 1241996189:
            case 1277412263:
            case 1297409507:
            case 1297411548:
            case 1341740646:
            case 1504135594:
            case 1608436720:
            case 2052576944:
            case 2057364965:
            case 2082222854:
                return getModuleName(80);
            default:
                return null;
        }
    }

    public static String A0X(int i) {
        switch (i) {
            case -2135724975:
            case -2103682411:
            case -1780617188:
            case -1671733415:
            case -1452891706:
            case -1340089978:
            case -952830860:
            case -933470354:
            case -921792342:
            case -733850451:
            case -552424449:
            case -497243633:
            case -415046603:
            case -131031991:
            case 38462381:
            case 38462434:
            case 90785995:
            case 308890436:
            case 375869830:
            case 375888937:
            case 480602824:
            case 933313084:
            case 1306004257:
            case 1367662739:
            case 1394802792:
            case 1404695504:
            case 1414066533:
            case 1456397522:
            case 1624978549:
            case 1738346345:
                return getModuleName(80);
            default:
                return null;
        }
    }

    public static String A0Y(int i) {
        switch (i) {
            case -2041007763:
            case -2000833195:
            case -1960291365:
            case -1842104928:
            case -1691702792:
            case -1690908854:
            case -1200206245:
            case -1054442633:
            case -1022434378:
            case -845676658:
            case -801848751:
            case -737557871:
            case -617110055:
            case -497494522:
            case -432236517:
            case -392664499:
            case -304559564:
            case -274290368:
            case -266173261:
            case 38465447:
            case 38470116:
            case 223912394:
            case 482652125:
            case 562669711:
            case 869952905:
            case 1541488000:
            case 1604327652:
            case 1779557801:
            case 1785245457:
            case 2110698055:
                return getModuleName(80);
            default:
                return null;
        }
    }

    public static String A0Z(int i) {
        switch (i) {
            case -1719412836:
            case -1676935988:
            case -1663692505:
            case -1506353129:
            case -881847365:
            case -698393365:
            case -621007013:
            case -584430345:
            case -416345989:
            case -413859679:
            case -118163421:
            case 38473758:
            case 38478892:
            case 59977478:
            case 404719683:
            case 566385439:
            case 577929639:
            case 586139606:
            case 665517467:
            case 676152958:
            case 1092078755:
            case 1122444326:
            case 1192935226:
            case 1192954333:
            case 1250165200:
            case 1330044453:
            case 1405157502:
            case 1418771590:
            case 1494440214:
            case 2076682051:
                return getModuleName(80);
            default:
                return null;
        }
    }

    public static String A0a(int i) {
        switch (i) {
            case -2032956884:
            case -1992580159:
            case -1912120175:
            case -1791611172:
            case -1245175103:
            case -981624017:
            case -932057170:
            case -918138275:
            case -864014017:
            case -542885822:
            case -454145875:
            case 54513241:
            case 94099969:
            case 378214423:
            case 489066202:
            case 619263901:
            case 698759929:
            case 987865228:
            case 1124218635:
            case 1258774236:
            case 1348677736:
            case 1425663524:
            case 1562010396:
            case 1591767338:
            case 1610135773:
            case 1652370904:
            case 1705912224:
            case 1783495704:
            case 1785714900:
            case 1960359020:
                return getModuleName(80);
            default:
                return null;
        }
    }

    public static String A0b(int i) {
        switch (i) {
            case -1991210996:
            case -1954019069:
            case -1598350672:
            case -1597197148:
            case -1596319643:
            case -1478145645:
            case -1409150329:
            case -1327109793:
            case -1318899208:
            case -1238017837:
            case -1101960339:
            case -495123918:
            case -471661473:
            case -113710526:
            case -5927588:
            case 105792569:
            case 105792589:
            case 113047278:
            case 168327157:
            case 202310945:
            case 288361882:
            case 410595449:
            case 618079251:
            case 1269152185:
            case 1321238811:
            case 1429403456:
            case 1589080266:
            case 1635819055:
            case 1700308098:
            case 2088287512:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0c(int i) {
        switch (i) {
            case -1810752309:
            case -1653027493:
            case -1539823438:
            case -1209293018:
            case -1054405489:
            case -1005860423:
            case -825383535:
            case -25635244:
            case 106485324:
            case 131589108:
            case 482917925:
            case 765112646:
            case 907860409:
            case 925750749:
            case 1052338222:
            case 1163587436:
            case 1574433048:
            case 1574921948:
            case 1651761607:
            case 1755781296:
            case 1914989306:
            case 2116760766:
            case 2120199871:
                return getModuleName(81);
            case -447413754:
            case -106029319:
            case 54877243:
            case 573519370:
            case 668754930:
            case 1777796116:
            case 1922775500:
                return getModuleName(80);
            default:
                return null;
        }
    }

    public static String A0d(int i) {
        switch (i) {
            case -2075217643:
            case -1583037918:
            case -1469592064:
            case -1378754398:
            case -1376417757:
            case -1364250277:
            case -1099770738:
            case -983963582:
            case -834806129:
            case -708161590:
            case -660665795:
            case -505914570:
            case -386363168:
            case -386318502:
            case -370350005:
            case -307507417:
            case -165367049:
            case 161403949:
            case 319026566:
            case 399160662:
            case 842734288:
            case 871437607:
            case 896241407:
            case 1130273214:
            case 1179484796:
            case 1586550194:
            case 1881633778:
            case 1903697660:
            case 1982330499:
            case 1993661872:
                return getModuleName(81);
            default:
                return null;
        }
    }

    public static String A0e(int i) {
        switch (i) {
            case -1871941871:
            case -1820435998:
            case -1412690979:
            case -1397930380:
            case -1114469537:
            case -1082739113:
            case -458343934:
            case -386156330:
            case -230001719:
            case -140903581:
            case -140844887:
            case -138519842:
            case -131659694:
            case -44425782:
            case 85254915:
            case 140196838:
            case 166687284:
            case 253359856:
            case 280203009:
            case 681884373:
            case 753148260:
            case 777737213:
            case 888928375:
            case 932368141:
            case 980471104:
            case 1082198634:
            case 1292550760:
            case 1345579600:
            case 1520491559:
            case 1993455825:
                return getModuleName(81);
            default:
                return null;
        }
    }

    public static String A0f(int i) {
        switch (i) {
            case -2116084299:
            case -2040631951:
            case -1922992616:
            case -1696133211:
            case -1660986416:
            case -1536121101:
            case -1362976745:
            case -1314994605:
            case -1145485896:
            case -910909778:
            case -763256766:
            case -680802160:
            case -358786326:
            case -143871440:
            case -78871836:
            case 429619430:
            case 523717897:
            case 594044921:
            case 892395711:
            case 988394123:
            case 1043712085:
            case 1239834195:
            case 1332468189:
            case 1497773971:
            case 1537204383:
            case 1630112210:
            case 1809550287:
            case 1932125714:
            case 1933713308:
            case 2022503905:
                return getModuleName(81);
            default:
                return null;
        }
    }

    public static String A0g(int i) {
        switch (i) {
            case -1981196920:
            case -1919142450:
            case -1918980997:
            case -1870415645:
            case -1729711855:
            case -1504281732:
            case -1412649365:
            case -1218810227:
            case -1210568374:
            case -909556043:
            case -886405587:
            case -704597673:
            case -542818555:
            case -489984317:
            case 33278837:
            case 314259551:
            case 347862812:
            case 387427136:
            case 504055842:
            case 576557056:
            case 643753018:
            case 644839813:
            case 746523702:
            case 1052104910:
            case 1119807792:
            case 1160659956:
            case 1940276420:
            case 1972968977:
                return getModuleName(81);
            case -1910045719:
                return getModuleName(82);
            case 1061876953:
                return getModuleName(83);
            default:
                return null;
        }
    }

    public static String A0h(int i) {
        switch (i) {
            case -2036287542:
            case -485972600:
            case -481746542:
            case -184351768:
            case 681503687:
            case 1719550696:
                return getModuleName(83);
            case -1933644002:
            case -1920362207:
            case -1782496814:
            case -1744663735:
            case -1506756172:
            case -900095024:
            case -816791410:
            case -412148322:
            case -372848815:
            case -157387909:
            case 158490026:
            case 1016329483:
            case 1016853859:
            case 1287485117:
            case 1289728122:
            case 1431313713:
            case 1590399586:
            case 1790482602:
            case 1834588466:
            case 1871388981:
            case 1996423682:
            case 2005194637:
            case 2128274138:
                return getModuleName(89);
            case 324343151:
                return getModuleName(85);
            default:
                return null;
        }
    }

    public static String A0i(int i) {
        switch (i) {
            case -1923234445:
            case -1905753475:
            case -1802227498:
            case -1800812650:
            case -1746338693:
            case -1621773974:
            case -1585796527:
            case -1531788106:
            case -977790486:
            case -959989054:
            case -659518023:
            case -238490334:
            case -200674347:
            case 36353470:
            case 84168728:
            case 207350675:
            case 473025257:
            case 498721983:
            case 566410725:
            case 578209908:
            case 669530315:
            case 738407279:
            case 757851760:
            case 761316518:
            case 778526519:
            case 803171228:
            case 1421540873:
            case 1488462207:
            case 1591090706:
            case 1651992471:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0j(int i) {
        switch (i) {
            case -2019405765:
            case -1992673185:
            case -1865267469:
            case -1831509137:
            case -1719893592:
            case -1583929991:
            case -1431211108:
            case -1111862731:
            case -1031635596:
            case -1031610820:
            case -884392362:
            case -822841482:
            case -591560938:
            case -552841670:
            case -476667804:
            case 340984819:
            case 627090420:
            case 702214327:
            case 764687682:
            case 864763077:
            case 954235929:
            case 1047201289:
            case 1221399922:
            case 1306150729:
            case 1311851777:
            case 1400239651:
            case 1549951435:
            case 1750998126:
            case 1926110923:
            case 2006263779:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0k(int i) {
        switch (i) {
            case -2040092859:
            case -1979738410:
            case -1930633776:
            case -1614459423:
            case -1562973893:
            case -1270335328:
            case -1134040887:
            case -969095940:
            case -574760325:
            case -320809702:
            case -298441404:
            case -196856995:
            case 29376515:
            case 173162753:
            case 666059589:
            case 865907566:
            case 872715288:
            case 926443850:
            case 938679110:
            case 1014829902:
            case 1093675706:
            case 1174088774:
            case 1270628586:
            case 1479343395:
            case 1503290687:
            case 1627136325:
            case 1781832213:
            case 2094938510:
            case 2130417166:
            case 2130941542:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0l(int i) {
        switch (i) {
            case -2110843204:
            case -2055738661:
            case -1928945514:
            case -1644963735:
            case -1601381298:
            case -1345891856:
            case -1092702819:
            case -983234890:
            case -944304473:
            case -839434551:
            case -425337436:
            case -321349389:
            case -140758858:
            case -106894807:
            case -71200656:
            case 100091521:
            case 118843776:
            case 443230990:
            case 456601043:
            case 633262908:
            case 655653598:
            case 1001295691:
            case 1009860869:
            case 1561232885:
            case 1885697199:
            case 1892144189:
            case 1931273879:
            case 1966775165:
            case 1982815463:
            case 2102653622:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0m(int i) {
        switch (i) {
            case -2134810799:
            case -1997364745:
            case -1943719218:
            case -1505910564:
            case -1420349949:
            case -1107788538:
            case -1056616115:
            case -914834653:
            case -516907003:
            case -461963240:
            case -217862570:
            case -65509366:
            case 4479278:
            case 188795186:
            case 577377551:
            case 633731603:
            case 655036900:
            case 655543158:
            case 865485443:
            case 869009552:
            case 978830136:
            case 993950101:
            case 1222801927:
            case 1436535993:
            case 1521663382:
            case 1641136083:
            case 1835428820:
            case 1870257399:
            case 1915859085:
            case 2069920633:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0n(int i) {
        switch (i) {
            case -2126519388:
            case -2022444577:
            case -1617070943:
            case -1280146087:
            case -1205857702:
            case -1189362052:
            case -1160559673:
            case -1096442267:
            case -379024858:
            case -182321426:
            case -86405833:
            case -85944421:
            case -71809452:
            case 59096915:
            case 104779038:
            case 200230338:
            case 430298942:
            case 430309660:
            case 551531561:
            case 795708416:
            case 849641002:
            case 888026216:
            case 955923133:
            case 1126751317:
            case 1444649983:
            case 1613495049:
            case 1727391659:
            case 1818684889:
            case 1872731677:
            case 2095737194:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0o(int i) {
        switch (i) {
            case -1924576608:
            case -1907442444:
            case -1484959885:
            case -1464136232:
            case -1414965976:
            case -1217180255:
            case -687362441:
            case -595738782:
            case -540993245:
            case -176412961:
            case -95451221:
            case 41919412:
            case 285381505:
            case 348525925:
            case 366229785:
            case 377463763:
            case 423768828:
            case 455369150:
            case 638224858:
            case 642065956:
            case 1007691708:
            case 1015430533:
            case 1041077152:
            case 1194451208:
            case 1249167907:
            case 1588488348:
            case 1723390738:
            case 1771762749:
            case 2077526029:
            case 2105625643:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0p(int i) {
        switch (i) {
            case -1714241362:
            case -1669219088:
            case -1663471972:
            case -1622324164:
            case -1521890375:
            case -1490919736:
            case -1459058436:
            case -1263157299:
            case -1204523979:
            case -1183577432:
            case -788777041:
            case -714081007:
            case -394280571:
            case -83972780:
            case -5889199:
            case 92574557:
            case 141302155:
            case 634586900:
            case 762333118:
            case 995812899:
            case 1036976547:
            case 1150754631:
            case 1256096241:
            case 1379564543:
            case 1505988049:
            case 1645136335:
            case 1744363010:
            case 1964041696:
            case 2004551709:
            case 2023822130:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0q(int i) {
        switch (i) {
            case -2026623720:
            case -1920194979:
            case -1620294310:
            case -1126043033:
            case -1045059662:
            case -821747184:
            case -707978574:
            case -666523460:
            case -616688574:
            case -590667377:
            case -404196970:
            case -298172981:
            case -285726510:
            case -257732077:
            case -251074650:
            case -221208573:
            case -158558885:
            case -62393977:
            case 34487640:
            case 114602737:
            case 211856210:
            case 287325489:
            case 732623108:
            case 776900598:
            case 1028907275:
            case 1261377815:
            case 1510657731:
            case 1808366155:
            case 2093376923:
            case 2100529455:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0r(int i) {
        switch (i) {
            case -2089723857:
            case -1939217568:
            case -1844930136:
            case -1826679504:
            case -1434179649:
            case -1303258719:
            case -1285257952:
            case -1254029603:
            case -844655351:
            case -769434069:
            case -712125813:
            case -656789719:
            case -644009740:
            case -387339689:
            case -303542027:
            case -77520419:
            case 9190707:
            case 225256775:
            case 315350558:
            case 384501083:
            case 485635819:
            case 618629768:
            case 968810256:
            case 1326920182:
            case 1356176025:
            case 1644868610:
            case 1725872520:
            case 1821003583:
            case 1891704450:
            case 1929624752:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0s(int i) {
        switch (i) {
            case -1895776335:
            case -1784282438:
            case -1714385752:
            case -1555524544:
            case -961787298:
            case -914800160:
            case -819278536:
            case -458462387:
            case -118547168:
            case 62720812:
            case 62739919:
            case 207516826:
            case 221027796:
            case 561818936:
            case 648668034:
            case 848088678:
            case 1006068227:
            case 1136302533:
            case 1164014302:
            case 1330651591:
            case 1551135311:
            case 1726323910:
            case 1775774700:
            case 1823868113:
            case 1971506975:
            case 2076699009:
            case 2092211544:
            case 2092374641:
            case 2136252610:
            case 2141872303:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0t(int i) {
        switch (i) {
            case -1937151966:
            case -1835031324:
            case -1726091603:
            case -1641880024:
            case -1586528774:
            case -1491875275:
            case -1392048323:
            case -1386347275:
            case -1287992713:
            case -1014492818:
            case -919317006:
            case -751533919:
            case -611581658:
            case -317705814:
            case -274593116:
            case -251431058:
            case 147009178:
            case 254968461:
            case 592950070:
            case 734929923:
            case 738075746:
            case 1386685043:
            case 1523325046:
            case 1634303248:
            case 1669897735:
            case 1825490658:
            case 1892948491:
            case 2041721227:
            case 2054833588:
            case 2093409365:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0u(int i) {
        switch (i) {
            case -1713446936:
            case -1622140637:
            case -1504813272:
            case -1278151141:
            case -1253510874:
            case -1122726563:
            case -1099790014:
            case -944104438:
            case -911265043:
            case -911245936:
            case -706547261:
            case -615191252:
            case -606533883:
            case -389763936:
            case -329990890:
            case -214677127:
            case -130549176:
            case 445257495:
            case 533113546:
            case 864792802:
            case 872442434:
            case 954560029:
            case 1037776777:
            case 1041872531:
            case 1133797009:
            case 1813713750:
            case 1992584444:
            case 2032374309:
            case 2098353732:
            case 2105318545:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0v(int i) {
        switch (i) {
            case -2097743551:
            case -1971722400:
            case -1962475930:
            case -1855015750:
            case -1838791450:
            case -1799223626:
            case -1779026878:
            case -1353686349:
            case -1318771926:
            case -1271210618:
            case -1236461237:
            case -1119246556:
            case -1103091663:
            case -1086590043:
            case -1020329211:
            case -957371586:
            case -908576388:
            case -878806689:
            case -536503484:
            case -379593696:
            case -362154194:
            case -361974494:
            case 52605257:
            case 716191396:
            case 1017535718:
            case 1096604121:
            case 1142264311:
            case 1380940299:
            case 1948351358:
            case 2013038887:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0w(int i) {
        switch (i) {
            case -2113355247:
            case -1863810603:
            case -1818627037:
            case -1208592127:
            case -1086890003:
            case -802032355:
            case -773494281:
            case -698107012:
            case -669821405:
            case -489431765:
            case -365191377:
            case -282370988:
            case -84126593:
            case -76752578:
            case 5544338:
            case 42597128:
            case 510435444:
            case 542178290:
            case 1007456000:
            case 1052916584:
            case 1158822891:
            case 1274687034:
            case 1405663961:
            case 1412288229:
            case 1508414439:
            case 1606751508:
            case 1683877405:
            case 1763056921:
            case 1842721733:
            case 2037302263:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0x(int i) {
        switch (i) {
            case -2132370415:
            case -1764229107:
            case -1752540280:
            case -1534568917:
            case -1534355765:
            case -1531494777:
            case -1105752399:
            case -1043164953:
            case -1012186905:
            case -951468471:
            case -826846104:
            case -812034770:
            case -558476212:
            case -394567042:
            case 81954551:
            case 125743801:
            case 361358824:
            case 367980473:
            case 477181181:
            case 620099345:
            case 893745406:
            case 942212212:
            case 1257706601:
            case 1697767618:
            case 1768360275:
            case 1841997053:
            case 1867097207:
            case 1959753996:
            case 2014082788:
            case 2103459067:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A0y(int i) {
        switch (i) {
            case -1931327715:
            case -1923785563:
            case -1829352367:
            case -1610472772:
            case -1602154573:
            case -1464735149:
            case -1301151757:
            case -1254380111:
            case -973810014:
            case -828904662:
            case -736290656:
            case -688094349:
            case -558056611:
            case 20411905:
            case 21328468:
            case 39809574:
            case 96079516:
            case 149725046:
            case 178003765:
            case 343277027:
            case 604659453:
            case 699640250:
            case 891051556:
            case 921093160:
            case 1233962950:
            case 1275267952:
            case 1888736961:
            case 1900491581:
            case 1920138301:
            case 1934089334:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A0z(int i) {
        switch (i) {
            case -1814084249:
            case -1768539919:
            case -1604050841:
            case -1534745846:
            case -1478061093:
            case -1330907872:
            case -1199632724:
            case -682189046:
            case -678582676:
            case -621547624:
            case -391346806:
            case -370671474:
            case -295597972:
            case -265579883:
            case -124728311:
            case -58280525:
            case 412337403:
            case 607686063:
            case 816977688:
            case 899401312:
            case 934737085:
            case 1110832204:
            case 1412283952:
            case 1415325230:
            case 1483068824:
            case 1589933572:
            case 1661095195:
            case 1830552686:
            case 1847325654:
            case 2141712972:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A10(int i) {
        switch (i) {
            case -1912818030:
            case -1861573817:
            case -1815252254:
            case -1737107069:
            case -1675884798:
            case -1412803327:
            case -1386268512:
            case -1283616538:
            case -1228442624:
            case -1090054314:
            case -1070764343:
            case -882937329:
            case -568003286:
            case -529707488:
            case -470507915:
            case -266081356:
            case -17012343:
            case 67206070:
            case 68846760:
            case 78733118:
            case 193267936:
            case 363817485:
            case 400760514:
            case 825305137:
            case 906616477:
            case 959626412:
            case 1652409959:
            case 1710989340:
            case 1725865187:
            case 2014277935:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A11(int i) {
        switch (i) {
            case -2074892544:
            case -1724575881:
            case -1634612257:
            case -1486034593:
            case -1385990140:
            case -1086396023:
            case -1073305841:
            case -989656739:
            case -962383017:
            case -793190621:
            case -460165709:
            case -445517261:
            case -408894045:
            case -380326619:
            case -225509948:
            case -13189542:
            case 6843338:
            case 7245573:
            case 85352530:
            case 578986483:
            case 1062048280:
            case 1158717957:
            case 1320083046:
            case 1358771198:
            case 1388052243:
            case 1483773672:
            case 1683050038:
            case 1745751244:
            case 1966446130:
            case 2013681103:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A12(int i) {
        switch (i) {
            case -1990528606:
            case -1909829892:
            case -1699283679:
            case -1587424761:
            case -1555086730:
            case -1364480830:
            case -1332639437:
            case -1152472107:
            case -1070050481:
            case -1041849124:
            case -974220961:
            case -667833799:
            case -205747928:
            case -204983602:
            case -141396992:
            case -140922489:
            case 30566540:
            case 76540941:
            case 94465455:
            case 255590064:
            case 257035805:
            case 401810258:
            case 472830384:
            case 527668610:
            case 534954513:
            case 1246598878:
            case 1570740876:
            case 1707567543:
            case 1876920744:
            case 2122267674:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A13(int i) {
        switch (i) {
            case -2040188814:
            case -1711998019:
            case -1657134020:
            case -1609728353:
            case -1315252039:
            case -525356506:
            case -384599566:
            case -242757050:
            case -143929143:
            case 218948607:
            case 234105412:
            case 263901007:
            case 340313571:
            case 482467717:
            case 482949766:
            case 587773180:
            case 598642773:
            case 660580299:
            case 707584058:
            case 780997953:
            case 979328476:
            case 990036779:
            case 1185842595:
            case 1218788935:
            case 1394893485:
            case 1694136352:
            case 1732574848:
            case 1749343391:
            case 2028567722:
            case 2106908931:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A14(int i) {
        switch (i) {
            case -1830736498:
            case -1680475528:
            case -1382752417:
            case -968821490:
            case -819629958:
            case -531309449:
            case -385715012:
            case -344155573:
            case -247785362:
            case 156999973:
            case 201914051:
            case 219219695:
            case 248185554:
            case 257148106:
            case 271996046:
            case 359525985:
            case 386102279:
            case 413651505:
            case 633171162:
            case 641752197:
            case 696622684:
            case 839851221:
            case 1107593936:
            case 1118561634:
            case 1396487003:
            case 1668836139:
            case 1734405536:
            case 1995491584:
            case 1995854507:
            case 2028438427:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A15(int i) {
        switch (i) {
            case -2109718012:
            case -2057959466:
            case -1880028004:
            case -1829164093:
            case -1754206815:
            case -1633342777:
            case -1618322042:
            case -1495764685:
            case -1447029243:
            case -1382492298:
            case -1089469699:
            case -790625929:
            case -717637074:
            case -374187706:
            case -125873152:
            case 2537596:
            case 214993447:
            case 224298224:
            case 300262926:
            case 336644921:
            case 501479387:
            case 610733552:
            case 800925913:
            case 816792344:
            case 877202475:
            case 1124818633:
            case 1233492857:
            case 1545546826:
            case 1967304585:
            case 2126799240:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A16(int i) {
        switch (i) {
            case -1508758976:
            case -1366082794:
            case -1117278109:
            case -1113972207:
            case -603565780:
            case -572457637:
            case -572456558:
            case -555033386:
            case 407905270:
            case 649055699:
            case 870150242:
            case 887233481:
            case 897379441:
            case 900206162:
            case 900219554:
            case 959443925:
            case 1156756210:
            case 1427104731:
            case 1497082991:
            case 1620903928:
            case 1659499675:
            case 1743005117:
            case 1797757561:
            case 1885819850:
            case 1890133978:
            case 1968149056:
            case 1993433646:
            case 1996299363:
                return getModuleName(92);
            case 583487957:
                return getModuleName(91);
            case 1235735862:
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A17(int i) {
        switch (i) {
            case -2110449290:
            case -2038575489:
            case -1462102309:
            case -1371276153:
            case -1253670984:
            case -936186612:
            case -919626812:
            case -669358658:
            case -645126758:
            case -428169385:
            case -188062377:
            case -107546400:
            case 43809670:
            case 288498321:
            case 510502303:
            case 549770873:
            case 695299328:
            case 711275763:
            case 871951987:
            case 1017040504:
            case 1306681465:
            case 1388633286:
            case 1563466173:
            case 2012450429:
            case 2064399013:
                return getModuleName(92);
            default:
                return null;
        }
    }

    public static String A18(int i) {
        switch (i) {
            case -1749094788:
            case -1660607454:
            case -1618333943:
            case -1611493448:
            case -1562794918:
            case -1342430247:
            case -1314339805:
            case -1253009877:
            case -1184808402:
            case -793134056:
            case -792337445:
            case -596711136:
            case -403189079:
            case -298689426:
            case -183070797:
            case -102957557:
            case -61585214:
            case 737733408:
            case 805969349:
            case 1005753975:
            case 1055471615:
            case 1105683939:
            case 1112977365:
            case 1363439067:
            case 1391722434:
            case 1409253736:
            case 1500297143:
            case 1533609023:
            case 1585101397:
            case 2065191411:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A19(int i) {
        switch (i) {
            case -2103109452:
            case -1921195634:
            case -1645515147:
            case -1298761713:
            case -1263510724:
            case -960974640:
            case -949094994:
            case -511761285:
            case -376016285:
            case -136261485:
            case 28213936:
            case 55559753:
            case 139793522:
            case 245228023:
            case 282159256:
            case 414535218:
            case 523064660:
            case 584834529:
            case 705225262:
            case 736936933:
            case 839177137:
            case 862297583:
            case 974100338:
            case 1205447527:
            case 1237020420:
            case 1457145939:
            case 1831895005:
            case 1874740575:
            case 1989976045:
            case 2110926947:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A1A(int i) {
        switch (i) {
            case -2121400241:
            case -2027153135:
            case -1967346491:
            case -1875050746:
            case -1614893471:
            case -1604905319:
            case -1522424415:
            case -1243350654:
            case -1236692809:
            case -950663604:
            case -753404137:
            case -463773176:
            case -336454701:
            case -89453423:
            case 83916404:
            case 141458740:
            case 212131011:
            case 276761320:
            case 440547665:
            case 444813167:
            case 666018008:
            case 673183425:
            case 1087600660:
            case 1089893899:
            case 1112385024:
            case 1180289703:
            case 1572168295:
            case 1584458238:
            case 1663380924:
            case 2034961647:
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A1B(String str) {
        String shortNameForClass;
        String packageNameForClass = VoltronModuleMetadataHelper.getPackageNameForClass(str);
        if ("X".equals(packageNameForClass)) {
            int moduleRangeIndexForRedexClassName = VoltronModuleMetadataHelper.getModuleRangeIndexForRedexClassName(str, APP_MODULE_RANGES);
            if (moduleRangeIndexForRedexClassName == -1) {
                return null;
            }
            return getModuleName(APP_MODULE_INDICES[moduleRangeIndexForRedexClassName]);
        }
        shortNameForClass = VoltronModuleMetadataHelper.getShortNameForClass(str, packageNameForClass);
        packageNameForClass.hashCode();
        switch (packageNameForClass) {
            case "com.facebook.cvat.ctaudioeffectutils":
                return A1K(shortNameForClass);
            case "com.instagram.common.bloks.screens":
                return A1S(shortNameForClass);
            case "com.facebook.messaging.internalprefs":
                return A1P(shortNameForClass);
            case "com.facebook.media.upload.photo.model":
                return A1O(shortNameForClass);
            case "com.instagram.common.bloks.actions":
                return A1R(shortNameForClass);
            case "com.facebook.audience.snacks.fetch.api":
                return A1J(shortNameForClass);
            case "com.facebook.analytics.legacy":
                return A1I(shortNameForClass);
            case "":
                return A1C(shortNameForClass);
            case "org.webrtc":
                return A1U(shortNameForClass);
            case "com.crossapp.graphql.instagram.enums":
                return A1H(shortNameForClass);
            case "com.meta.foa.demo":
                return A1T(shortNameForClass);
            case "com.facebook.wearable.mediastream.api.proto":
                return A1Q(shortNameForClass);
            case "com.crossapp.graphql.facebook.calls":
                return A1F(shortNameForClass);
            case "com.crossapp.graphql.facebook.enums":
                return A1G(shortNameForClass);
            case "com.facebook.fds.tooltip":
                return A1M(shortNameForClass);
            case "com.facebook.http.prefs":
                return A1N(shortNameForClass);
            case "com.bloks.codegen.typedquerybuilder.screenquery.namedargs.generated":
                return A1E(shortNameForClass);
            case "com.facebook.cvat.ctsmartcreation.vts":
                return A1L(shortNameForClass);
            case "com.bloks.codegen.typedquerybuilder.screenquery.generated":
                return A1D(shortNameForClass);
            default:
                String strA02 = A02(packageNameForClass.hashCode());
                if (strA02 != null) {
                    return strA02;
                }
                return null;
        }
    }

    public static String A1D(String str) {
        str.hashCode();
        switch (str) {
            case "BloksAIAnimateScreenQuery$Companion":
            case "BloksAIAnimateScreenQuery":
            case "BloksAIAnimateScreenQuery$Builder":
                return getModuleName(89);
            case "BloksBrandedContentAdCodeCreationScreenQuery$Builder":
            case "BloksBrandedContentAdCodeCreationScreenQuery$Companion":
            case "BloksBrandedContentAdCodeCreationScreenQuery":
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A1E(String str) {
        str.hashCode();
        switch (str) {
            case "BloksAdvancedUpsellBottomsheetScreenQuery$Builder":
            case "BloksAdvancedUpsellBottomsheetScreenQuery":
            case "BloksAdvancedUpsellBottomsheetScreenQuery$Companion":
                return getModuleName(89);
            case "CLGrowthFBStoryIGGalleryScreenQuery$Builder":
            case "CLGrowthFBStoryIGGalleryScreenQuery$Companion":
            case "CLGrowthFBStoryIGGalleryScreenQuery":
                return getModuleName(28);
            case "BloksSimpleScreenQuery$Companion":
            case "BloksSimpleScreenQuery$Builder":
            case "MessengerFacialRecognitionScreenQuery$Builder":
            case "MessengerFacialRecognitionScreenQuery$Companion":
            case "BloksSimpleScreenQuery":
            case "MessengerFacialRecognitionScreenQuery":
                return getModuleName(81);
            case "BloksBouncerCopyrightCheckBAOResolveScreenQuery$Builder":
            case "BloksBouncerCopyrightCheckBAOResolveScreenQuery$Companion":
            case "BloksBouncerCopyrightCheckBAOResolveScreenQuery":
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A1G(String str) {
        str.hashCode();
        switch (str) {
            case "GraphQLXCXPIGPreviewMediaType":
                return getModuleName(28);
            case "GraphQLTimelineCoverVideoType":
            case "GraphQLAutoCreatedReelCategory":
            case "GraphQLVideoContainerType":
            case "GraphQLProfilePhotosTabPivotStyle":
            case "GraphQLXFBGenAITopicPillRenderLocation":
            case "GraphQLGroupRulesAgreementStatus":
            case "GraphQLTabListRenderStyle":
            case "GraphQLXFBProfileTileItemIconType":
            case "GraphQLSearchStoriesState":
            case "GraphQLContentRequestEligibilityStatus":
            case "GraphQLXFBMobileDefaultSFVToReelsOptedInState":
            case "GraphQLTimelineContextListItemTextColor":
            case "GraphQLXFBMobileAIProductTaggingStatus":
            case "GraphQLTimelineCoverPhotoType":
            case "GraphQLXFBSensitiveAction":
            case "GraphQLMentionsQueryType":
            case "GraphQLGroupAdminActivityTypeEnum":
            case "GraphQLProductTagConfidence":
            case "GraphQLGraphSearchResultRole":
            case "GraphQLXFBInspirationseditorSuggestionsBundleType":
            case "GraphQLSearchNullStateClientAction":
            case "GraphQLGroupPendingState":
            case "GraphQLXFBBouncerAppliedActions":
            case "GraphQLMentionsSurface":
            case "GraphQLXFBComposerPublishingFeatureIdentifiers":
            case "GraphQLProfileTilesActionLinkType":
                return getModuleName(27);
            case "GraphQLAudioLibraryPremiumMusicVideoUsageType":
            case "GraphQLXFBCommentPinFailReason":
            case "GraphQLXFBGenAiProductName":
            case "GraphQLMetaGalleryAlbumType":
            case "GraphQLXFBInspirationsEditorSuggestionType":
            case "GraphQLXFBStoriesDiscoverAddYoursTemplateSectionType":
            case "GraphQLAudioLibraryLyricsUsageType":
            case "GraphQLXFBAIExpanderPhotoEligibilityStatus":
            case "GraphQLXFBCreationGenAICloseNuxInteraction":
                return getModuleName(89);
            case "GraphQLTestEnum":
            case "GraphQLMessengerSandboxType":
                return getModuleName(81);
            case "GraphQLXFBHorizonSocialOverlayEvent":
                return getModuleName(22);
            default:
                return null;
        }
    }

    @NeverInline
    public static String A1H(String str) {
        str.hashCode();
        if (str.equals("GraphQLMAEntAccountType$Companion") || str.equals("GraphQLMAEntAccountType")) {
            return null;
        }
        return getModuleName(89);
    }

    public static String A1I(String str) {
        str.hashCode();
        switch (str) {
            case "CompostAnalyticsLoggerEventForMigration":
            case "GroupMembersTaggingLoggerEventForMigration":
            case "MediaPickerAnalyticsLoggerEventForMigration":
            case "PhotoUploadQualityControllerEventForMigration":
            case "FeedbackReactionsSettingsLoggerEventForMigration":
            case "ComposerAnalyticsLoggerEventForMigration":
            case "TaggingAnalyticHelperEventForMigration":
            case "FeedbackAnalyticsLoggerEventForMigration":
            case "PhotoTaggingAnalyticLoggerEventForMigration":
                return getModuleName(89);
            case "MessengerWhitehatPreferenceActivityEventForMigration":
                return getModuleName(81);
            case "PlaceCreationAnalyticsLoggerEventForMigration":
            case "PlacePickerAnalyticsEventForMigration":
            case "CrowdsourcingAnalyticsLoggerEventForMigration":
                return getModuleName(27);
            case "ThreadViewParticleEffectAnalyticsEventForMigration":
                return getModuleName(25);
            default:
                return null;
        }
    }

    public static String A1J(String str) {
        str.hashCode();
        switch (str) {
            case "StoriesFetchInput$Builder":
            case "StoriesFetchInput$SetsQueryReason":
            case "StoriesFetchInput":
            case "StoriesFetchInput$1":
            case "StoriesFetchInputSpec":
            case "StoriesFetchInput$SetsClientRequestId":
            case "StoriesFetchInputSpec$SecondaryIdProvider":
                return null;
            default:
                return getModuleName(27);
        }
    }

    @NeverInline
    public static String A1K(String str) {
        str.hashCode();
        if (str.equals("CTAudioEffectUtils")) {
            return getModuleName(27);
        }
        return null;
    }

    public static String A1L(String str) {
        str.hashCode();
        switch (str) {
            case "VideoEffectsFilterUpdaterKt":
            case "FilterChainTransition$Creator":
            case "IGLUParameterMapperKt":
            case "ParameterGroup":
            case "FilterChainTransitionFilterUpdater":
            case "VideoEffectsFilterUpdater":
            case "FilterChainTransition":
                return getModuleName(89);
            default:
                return null;
        }
    }

    public static String A1M(String str) {
        str.hashCode();
        switch (str) {
            case "TooltipCancelableOnTouchOutside":
            case "TooltipHideTimeout":
            case "TooltipClickListener":
            case "MaxWidthWithClickListener":
                return getModuleName(27);
            default:
                return null;
        }
    }

    @NeverInline
    public static String A1N(String str) {
        str.hashCode();
        if (str.equals("HttpPreferencesFactory")) {
            return getModuleName(81);
        }
        return null;
    }

    public static String A1O(String str) {
        str.hashCode();
        switch (str) {
            case "SecondStageUploadSpec$CallerContextDefaultValueProvider":
            case "SecondStageUploadSpec$UploadFileDefaultValueProvider":
            case "SecondStageUploadSpec$PhotoUploadRecordDefaultValueProvider":
            case "SecondStageUploadSpec$UploadPhotoParamsDefaultValueProvider":
            case "SecondStageUpload":
            case "PhotoUploadRecord$1":
            case "PhotoUploadRecordSpec":
            case "PhotoUploadRecordSpec$Util":
            case "PhotoUploadRecord$Deserializer":
            case "SecondStageUploadSpec":
            case "PhotoUploadRecord":
            case "SecondStageUpload$Deserializer":
            case "SecondStageUpload$Serializer":
            case "PhotoUploadRecord$Builder":
            case "SecondStageUpload$Builder":
            case "PhotoUploadRecord$Serializer":
            case "SecondStageUpload$1":
                return getModuleName(27);
            default:
                return null;
        }
    }

    public static String A1P(String str) {
        str.hashCode();
        switch (str) {
            case "MessengerInternalBasePreferenceActivity$Companion":
            case "MessengerInternalBasePreferenceActivity$showPinDialog$dialog$1":
            case "MessengerInternalBasePreferenceActivity$pinnedSharedPrefs$2":
            case "MessengerInternalBasePreferenceActivity$setupSearch$1":
            case "MessengerInternalBasePreferenceActivity$setupSearch$2":
            case "MessengerInternalBasePreferenceActivity$setupLongPressOnViews$1":
            case "MessengerInternalBasePreferenceActivity$pinnedCategory$2":
            case "MessengerInternalBasePreferenceActivity":
            case "GeneratedInternalprefsModule_fe2c9773":
            case "MessengerInternalBasePreferenceActivity$setupToolbar$1":
            case "MessengerInternalBasePreferenceActivity$setupToolbar$2":
                return null;
            default:
                return getModuleName(81);
        }
    }

    @NeverInline
    public static String A1Q(String str) {
        str.hashCode();
        if (str.equals("MediaStreamAppID$Companion") || str.equals("MediaStreamAppID")) {
            return null;
        }
        return getModuleName(92);
    }

    public static String A1R(String str) {
        str.hashCode();
        switch (str) {
            case "BloksSensitiveActionProtectionMaybeChallengeAsyncControllerAction$1":
            case "BloksSensitiveActionProtectionMaybeChallengeAsyncControllerAction$2":
            case "BloksSensitiveActionProtectionMaybeChallengeAsyncControllerAction":
                return getModuleName(27);
            case "BloksActionFromNativeExampleAsyncControllerAction":
                return getModuleName(81);
            default:
                return null;
        }
    }

    public static String A1S(String str) {
        str.hashCode();
        switch (str) {
            case "BloksScreenFromNativeExampleControllerScreen":
            case "BloksUnifiedDirectInstallSheetControllerScreen":
            case "BloksPlaygroundXEDebuggerControllerScreen":
            case "BloksFoAScreenExamplePrefetchWithCustomKeyControllerScreen":
                return getModuleName(81);
            default:
                return null;
        }
    }

    public static String A1T(String str) {
        str.hashCode();
        switch (str) {
            case "PlaygroundDemo":
            case "PlaygroundDemoGroup":
            case "PlaygroundDemoGroupProvider":
            case "PlaygroundDemoGroupProviderStatic":
                return null;
            default:
                return getModuleName(81);
        }
    }

    public static String A1U(String str) {
        str.hashCode();
        switch (str) {
            case "Camera2Session$1":
            case "Camera2Capturer":
            case "CameraCapturer$1":
            case "CameraCapturer$2":
            case "CameraCapturer$3":
            case "CameraCapturer$4":
            case "CameraCapturer$5":
            case "CameraCapturer$6":
            case "CameraCapturer$7":
            case "CameraCapturer$8":
            case "CameraCapturer$9":
            case "Camera1Session$SessionState":
            case "Camera1Session$1":
            case "Camera1Session$2":
            case "Camera2Session":
            case "ScreenCapturerAndroid$1":
            case "Camera2Session$SessionState":
            case "FileVideoCapturer":
            case "FileVideoCapturer$1":
            case "Camera1Enumerator":
            case "FileVideoCapturer$VideoReaderY4M":
            case "Camera2Session$CaptureSessionCallback":
            case "Camera2Session$CameraCaptureCallback":
            case "VideoFileRenderer":
            case "CameraEnumerationAndroid$1":
            case "CameraEnumerationAndroid$2":
            case "Camera1Capturer":
            case "CameraVideoCapturer$MediaRecorderHandler":
            case "Empty":
            case "CameraEnumerationAndroid$ClosestComparator":
            case "CameraVideoCapturer$CameraSwitchHandler":
            case "CameraEnumerationAndroid$CaptureFormat$FramerateRange":
            case "CameraVideoCapturer$CameraStatistics$1":
            case "CameraSession$FailureType":
            case "Camera2Session$CameraStateCallback":
            case "Camera1Session":
            case "ScreenCapturerAndroid":
            case "CameraVideoCapturer$CameraEventsHandler":
            case "CameraSession$Events":
            case "CameraCapturer$SwitchState":
            case "CameraSession":
            case "CameraVideoCapturer$CameraStatistics":
            case "CameraSession$CreateSessionCallback":
            case "CameraVideoCapturer":
            case "CameraEnumerationAndroid":
            case "Camera2Enumerator":
            case "CameraEnumerator":
            case "CameraEnumerationAndroid$CaptureFormat":
            case "CameraCapturer":
            case "VideoFileRenderer$1":
            case "FileVideoCapturer$VideoReader":
                return getModuleName(22);
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0014 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A1V(String str, int i) {
        int i2 = 1;
        switch (A00(str)) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 22:
            case 24:
            case 25:
            case 26:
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
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 46:
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 91:
            case 92:
                return null;
            case 1:
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                if (i == 0) {
                    return "s_arservicesforexpressionfitting_slam";
                }
                break;
            case 21:
                if (i == 0) {
                    return "cgwebrtc";
                }
                break;
            case 23:
                if (i == 0) {
                    return "s_416359002";
                }
                if (i != 1) {
                    return null;
                }
                return "s_compphoto_fb4a_stories_editor";
            case 27:
                if (i == 0) {
                    return "s_416359002";
                }
                if (i == 1) {
                    return "s_compphoto_fb4a_stories_editor";
                }
                i2 = 2;
                break;
            case 28:
                if (i == 0) {
                    return "s_416359002";
                }
                break;
            default:
                C18960nH.A0G("VoltronModuleMetadata", AbstractC10760Rg.A0Z("Unexpected module name: ", str));
                return null;
        }
        if (i == i2) {
            return "s_fb4a_stories_editor_fb4a_stories_homebase";
        }
    }

    public static boolean A1W(String str) {
        switch (A00(str)) {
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
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 46:
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
                return true;
            default:
                return false;
        }
    }

    public static String getModuleName(int i) {
        switch (i) {
            case 0:
                return "arsegmentation";
            case 1:
                return "arservicesforexpressionfitting";
            case 2:
                return "arservicesforruntimerigmapping";
            case 3:
                return "baseline_profiles_12_plus";
            case 4:
                return "baseline_profiles_12_plus_act_tltv_ttrc_ms";
            case 5:
                return "baseline_profiles_12_plus_act_tltv_ttrc_ms_exc";
            case 6:
                return "baseline_profiles_12_plus_all_classes_50";
            case 7:
                return "baseline_profiles_12_plus_all_ms_2";
            case 8:
                return "baseline_profiles_12_plus_all_ms_exc";
            case 9:
                return "baseline_profiles_12_plus_bloks_screen_tti_ms";
            case 10:
                return "baseline_profiles_12_plus_msgr_tltv_ms_exc";
            case 11:
                return "baseline_profiles_12_plus_rtc_call_outgoing_ms_exc";
            case 12:
                return "baseline_profiles_9_11";
            case 13:
                return "baseline_profiles_9_11_act_tltv_ttrc_ms";
            case 14:
                return "baseline_profiles_9_11_act_tltv_ttrc_ms_exc";
            case 15:
                return "baseline_profiles_9_11_all_classes_50";
            case 16:
                return "baseline_profiles_9_11_all_ms_2";
            case 17:
                return "baseline_profiles_9_11_all_ms_exc";
            case 18:
                return "baseline_profiles_9_11_bloks_screen_tti_ms";
            case 19:
                return "baseline_profiles_9_11_msgr_tltv_ms_exc";
            case 20:
                return "baseline_profiles_9_11_rtc_call_outgoing_ms_exc";
            case 21:
                return "cgnativeplayer";
            case 22:
                return "cgwebrtc";
            case 23:
                return "compphoto";
            case 24:
                return "creditcardscanner";
            case 25:
                return "effects";
            case 26:
                return "executorch";
            case 27:
                return "fb4a_stories_editor";
            case 28:
                return "fb4a_stories_homebase";
            case 29:
                return "i18n_af_ZA";
            case 30:
                return "i18n_ar_AR";
            case 31:
                return "i18n_bg_BG";
            case 32:
                return "i18n_bn_IN";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "i18n_cs_CZ";
            case 34:
                return "i18n_da_DK";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return "i18n_de_DE";
            case 36:
                return "i18n_el_GR";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return "i18n_en_GB";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return "i18n_es_ES";
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return "i18n_es_LA";
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return "i18n_fa_IR";
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return "i18n_fb_HA";
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return "i18n_fi_FI";
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return "i18n_fr_FR";
            case 44:
                return "i18n_gu_IN";
            case 45:
                return "i18n_he_IL";
            case 46:
                return "i18n_hi_IN";
            case 47:
                return "i18n_hr_HR";
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return "i18n_hu_HU";
            case 49:
                return "i18n_id_ID";
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return "i18n_it_IT";
            case 51:
                return "i18n_ja_JP";
            case 52:
                return "i18n_km_KH";
            case 53:
                return "i18n_kn_IN";
            case 54:
                return "i18n_ko_KR";
            case 55:
                return "i18n_ml_IN";
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return "i18n_mr_IN";
            case 57:
                return "i18n_ms_MY";
            case 58:
                return "i18n_my_MM";
            case 59:
                return "i18n_nb_NO";
            case 60:
                return "i18n_nl_NL";
            case 61:
                return "i18n_pa_IN";
            case 62:
                return "i18n_pl_PL";
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return "i18n_pt_BR";
            case 64:
                return "i18n_pt_PT";
            case 65:
                return "i18n_ro_RO";
            case 66:
                return "i18n_ru_RU";
            case 67:
                return "i18n_sk_SK";
            case 68:
                return "i18n_sr_RS";
            case 69:
                return "i18n_sv_SE";
            case 70:
                return "i18n_ta_IN";
            case 71:
                return "i18n_te_IN";
            case 72:
                return "i18n_th_TH";
            case 73:
                return "i18n_tl_PH";
            case 74:
                return "i18n_tr_TR";
            case 75:
                return "i18n_uk_UA";
            case 76:
                return "i18n_vi_VN";
            case 77:
                return "i18n_zh_CN";
            case 78:
                return "i18n_zh_HK";
            case 79:
                return "i18n_zh_TW";
            case 80:
                return "instantgamesads";
            case 81:
                return "internalprefs";
            case 82:
                return "longtail";
            case 83:
                return "mapbox";
            case 84:
                return "mlkittextrecognition";
            case 85:
                return "papaya";
            case 86:
                return "s_416359002";
            case 87:
                return "s_arservicesforexpressionfitting_slam";
            case 88:
                return "s_compphoto_fb4a_stories_editor";
            case 89:
                return "s_fb4a_stories_editor_fb4a_stories_homebase";
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return "slam";
            case 91:
                return "spm";
            case 92:
                return "supmediastreamcontroller";
            default:
                C18960nH.A0G("VoltronModuleMetadata", AbstractC10760Rg.A0V("Unexpected module index: ", i));
                return null;
        }
    }

    public static String A1F(String str) {
        str.hashCode();
        switch (str) {
            case "TestTupleInput":
            case "TArtifactoDebugDeleteAvatarMutationInput":
            case "TestEnum":
            case "MessengerSandboxType$Companion":
            case "XFBAVAUserUniverse":
            case "SurveyRemoveInjectionData":
            case "TArtifactoDebugSetRandomAvatarMutationInput":
            case "TestPairInput":
            case "SurveyInjectData":
            case "TestEnum$Companion":
            case "XFBAVAUserUniverse$Companion":
            case "MessengerSandboxType":
                return getModuleName(81);
            case "PagePhotoMenuTitle":
            case "FollowSettingOptoutData":
            case "XFBFbShortsMidcardInvalidateData":
            case "FbShortsSetRemixData":
            case "AvailablePhotoCategoriesEnum$Companion":
            case "XFBFanHubBuzzTopicSurface":
            case "BusinessSavedHashtagGroupTypeEnum$Companion":
            case "XFBVideoSmartThumbnailType$Companion":
            case "MemorializedSplitTimeFilterEnum$Companion":
            case "StructuredSuggestionType$Companion":
            case "FBShortsSortOrder$Companion":
            case "PinProfileSongData":
            case "UnifiedInterceptionPlacementTypeEnum$Companion":
            case "FBShortsSortOrder":
            case "FBCreatorsBouncerCopyrightEventStatus":
            case "FBCreatorsBouncerCopyrightSurface$Companion":
            case "ProfilePrivacyFilter$Companion":
            case "StoryMediaRenderCapability":
            case "XFBMobileDefaultSFVToReelsOptedInState":
            case "HideAttributionFbShortsAddYoursStickerPromptData":
            case "FBCreatorsBouncerCopyrightSubsurface":
            case "ProfileTimelineRenderStyle":
            case "PagesComposerAttachmentTypeEnum":
            case "FBShortsParadeSubset$Companion":
            case "FBShortsMidCardType":
            case "GroupAdminActivityDateRange":
            case "FbShortsAutoAttributionRemovalData":
            case "FundraiserActionSources$Companion":
            case "GroupAdminActivityCategoryType":
            case "DeleteProfileSongData":
            case "GroupAdminActivityCategoryType$Companion":
            case "HideTextDelightsOnEntityData":
            case "PagesComposerEntryPointEnum":
            case "CreateProfileSongData":
            case "GroupAdminActivityModerationActionType$Companion":
            case "ProfilePostedByFilter":
            case "PagesInterceptionPlacementTypeEnum":
            case "FollowSettingOptinData":
            case "CreateAndPinProfileSongData":
            case "ProfileTimelineRenderStyle$Companion":
            case "PagesComposerInterceptionProductTypeEnum$Companion":
            case "XFBFBShortsMidcardUndoHideInput":
            case "XFBVideoSmartThumbnailType":
            case "XFBFBShortsMidcardHideInput":
            case "XFBSearchScope$Companion":
            case "StoryMediaRenderCapability$Companion":
            case "XFBSetComposerDefaultSfvToReelsViewerOptedInStateData":
            case "ManagementLogActivityUndoData":
            case "PagesComposerEntryPointEnum$Companion":
            case "GroupRuleMutationParams":
            case "XFBGenAISATPImageSource$Companion":
            case "GroupAdminActivityFiltersArg":
            case "FBCreatorsBouncerCopyrightEvent$Companion":
            case "FBShortsParadeSubset":
            case "XFBOpenConnectWhatsAppScreenInput":
            case "UnifiedInterceptionPlacementTypeEnum":
            case "UnifiedInterceptionRequestParam":
            case "BusinessSavedHashtagGroupTypeEnum":
            case "FBCreatorsBouncerCopyrightSurface":
            case "VoyagerCallType":
            case "PagesComposerInterceptionRequestParam":
            case "BusinessHashtagGroupEditInput":
            case "UnifiedInterceptionTargetTypeEnum$Companion":
            case "XFBFanHubBuzzTopicSurface$Companion":
            case "PagesInterceptionPlacementTypeEnum$Companion":
            case "XFBFBShortsPromptType":
            case "XFBSearchScope":
            case "BusinessHashtagSaveData":
            case "PagePhotoMenuPhotoUploadData":
            case "StarsOneTapFlowSendData":
            case "UnifiedInterceptionLoggingEntryPointEnum":
            case "XFBMobileAIProductTaggingStatus":
            case "FBShortsSeenStateInput":
            case "XFBMobileDefaultSFVToReelsOptedInState$Companion":
            case "GroupAdminActivityModerationActionType":
            case "FBCreatorsBouncerCopyrightEvent":
            case "ProfileTilesSectionType":
            case "BusinessHashtagGroupCreateData":
            case "UnifiedInterceptionPostConfig":
            case "XFBBouncerAudioOnlyCopyrightPrecheckRunStatusUpdateSubscribeData":
            case "PagesComposerInterceptionProductTypeEnum":
            case "StoryAddSendMessageCtaData":
            case "UnifiedInterceptionLoggingData":
            case "FundraiserActionSources":
            case "XFBProfileMentionsSortStyle$Companion":
            case "XFBGenAISATPImageSource":
            case "UnifiedInterceptionTargetTypeEnum":
            case "ShowTextDelightsOnEntityData":
            case "MemorializedSplitTimeFilterEnum":
            case "XFBMobileAIProductTaggingStatus$Companion":
            case "XFBFBShortsPromptType$Companion":
            case "UnifiedInterceptionLoggingEntryPointEnum$Companion":
            case "BusinessHashtagGroupDeleteData":
            case "VoyagerCallType$Companion":
            case "GroupAdminActivityTypeEnum$Companion":
            case "XFBMeaningfulDogfoodingControlStatus":
            case "UpdateConnectedCommerceProductTaggingUserSettingsData":
            case "BusinessHashtagGroupEditData":
            case "BusinessHashtagDeleteData":
            case "XFBProfileMentionsSortStyle":
            case "UnifiedInterceptionProductTypeEnum$Companion":
            case "BusinessHashtagGroupSavedHashtagData":
            case "GroupSetGroupRulesData":
            case "XFBProfileReelsTabVideoQueryParams":
            case "UnifiedInterceptionSchedulingConfig":
            case "ProfileTilesSectionType$Companion":
            case "AvailablePhotoCategoriesEnum":
            case "XFBFbShortsUntagSelfData":
            case "UnifiedInterceptionLinkData":
            case "FBCreatorsBouncerCopyrightSubsurface$Companion":
            case "ProfilePrivacyFilter":
            case "StructuredSuggestionType":
            case "GroupAdminActivityTypeEnum":
            case "UnifiedInterceptionProductTypeEnum":
            case "PagesComposerAttachmentTypeEnum$Companion":
            case "PagesComposerInterceptionLinkData":
            case "FBCreatorsBouncerCopyrightEventStatus$Companion":
            case "UnpinProfileSongData":
            case "GroupAdminActivityUndoData":
            case "FBShortsMidCardType$Companion":
            case "ProfilePostedByFilter$Companion":
            case "GroupAdminActivityUpdateNoteData":
                return getModuleName(27);
            case "AutoXpostToIGSetting$Companion":
            case "XFBFBInspirationVideoTemplateMediaType$Companion":
            case "XCXPMetaGalleryAlbumQueryInputData":
            case "MetaGalleryAlbumType$Companion":
            case "XFBCommentPinMutationSurface":
            case "PinCommentData":
            case "XFBInspirationTextSuggestionsQueryParams":
            case "CommentPinType":
            case "CommentUnhideData":
            case "StoriesEphemeralitySetting$Companion":
            case "CommentHideLocation":
            case "XFBFBInspirationVideoTemplateSuggestionsInput":
            case "XFBAIExpanderBoundingBox":
            case "CivicEngagementAddressEditData":
            case "CommentUnvoteData":
            case "XFBTagSearchEntrypoint":
            case "XFBFBInspirationVideoTemplateSegmentInfo":
            case "CommentHideLocation$Companion":
            case "FBInspirationVideoTemplateRMSUseCase$Companion":
            case "CommentVoteReactionType$Companion":
            case "XFBAIGenProductFeatureName":
            case "CommentVoteReactionType":
            case "XFBCameraRollControlType":
            case "XFBAIGenPromptSuggestionProduct$Companion":
            case "XFBTaggingTypeaheadSearchInput":
            case "CommentHideData":
            case "InspirationsCaptureMode":
            case "XFBAIGenProductFeatureName$Companion":
            case "XFBAIGenOutpaintingModelType$Companion":
            case "CommentVoteData":
            case "StoriesEphemeralitySetting":
            case "MarkCommentJoinUpsellAsSeenData":
            case "XCXPMetaGalleryAlbumInfoInputData":
            case "XFBFBInspirationVideoTemplateMediaType":
            case "AutoXpostToIGSetting":
            case "XFBCameraRollControlType$Companion":
            case "XFBFBCreationGenAINuxInteractionInput":
            case "XFBGenAiProductName":
            case "XFBFBInspirationVideoTemplateSuggestionsForRMSInput":
            case "CommentDeleteData":
            case "InspirationsCaptureMode$Companion":
            case "AIExpanderMutationInputData":
            case "XFBInjectContextIntoGenAiMessengerThreadData":
            case "XFBAIGenOutpaintingModelType":
            case "CommentCreateSubscribeData":
            case "XCXPMetaGalleryAlbumAssetTypeFilter$Companion":
            case "MusicStreamingService$Companion":
            case "AIGenMagicModMutationInputData":
            case "XCXPMetaGalleryAlbumAssetTypeFilter":
            case "XFBAIGenSuggestedPromptsInputParams":
            case "MusicStreamingService":
            case "MetaGalleryAlbumType":
            case "FeedbackTypingSubscribeData":
            case "XFBCommentPinMutationSurface$Companion":
            case "XFBFBInspirationStoryDraftsAction":
            case "UnpinCommentData":
            case "XFBGenAiProductName$Companion":
            case "XFBAIExpanderMutationPhotoEligibilityCheckInputData":
            case "CommentPinType$Companion":
            case "XFBFBInspirationStoryDraftsAction$Companion":
            case "XFBTagSearchOptions":
            case "FBInspirationVideoTemplateRMSUseCase":
            case "MutedOrSnoozedParticipantsQueryType":
            case "XFBAIGenPromptSuggestionProduct":
            case "UnifiedStoriesAudienceSetData":
            case "CommonAREffectSearchContext":
            case "XFBFBInspirationStoryDraftsInput":
            case "XFBAIGenMagicModSuggestedPromptInputParams":
            case "MutedOrSnoozedParticipantsQueryType$Companion":
            case "MusicSongBatchQueryParams":
                return getModuleName(89);
            case "XFBHorizonXSLoadingContentQueryParam":
            case "CloudHorizonUpdateFirstTravelInput":
            case "XFBCloudHorizonCloseSessionData":
                return getModuleName(22);
            default:
                return null;
        }
    }
}
