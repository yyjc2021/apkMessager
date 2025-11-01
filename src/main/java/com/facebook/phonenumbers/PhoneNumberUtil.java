package com.facebook.phonenumbers;

import android.content.Context;
import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtilData;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C56246Ryv;

/* loaded from: classes4.dex */
public class PhoneNumberUtil {
    public static Pattern LAZY_CAPTURING_DIGIT_PATTERN;
    public static Pattern LAZY_EXTN_PATTERN;
    public static Pattern LAZY_FG_PATTERN;
    public static Pattern LAZY_FIRST_GROUP_ONLY_PREFIX_PATTERN;
    public static Pattern LAZY_FIRST_GROUP_PATTERN;
    public static Pattern LAZY_NON_DIGITS_PATTERN;
    public static Pattern LAZY_NP_PATTERN;
    public static Pattern LAZY_PLUS_CHARS_PATTERN;
    public static Pattern LAZY_SECOND_NUMBER_START_PATTERN;
    public static Pattern LAZY_UNIQUE_INTERNATIONAL_PREFIX_PATTERN;
    public static Pattern LAZY_UNWANTED_END_CHAR_PATTERN;
    public static Pattern LAZY_VALID_ALPHA_PHONE_PATTERN;
    public static Pattern LAZY_VALID_PHONE_NUMBER_PATTERN;
    public static Pattern LAZY_VALID_START_CHAR_PATTERN;
    public static PhoneNumberUtil instance;
    public final PhoneNumberUtilData data;
    public final Context mContext;
    public final MetadataLoader metadataLoader;
    public static final MetadataLoader DEFAULT_METADATA_LOADER = new MetadataLoader() { // from class: com.facebook.phonenumbers.PhoneNumberUtil.1
        @Override // com.facebook.phonenumbers.MetadataLoader
        public InputStream loadMetadata(String str) {
            throw C0RU.createAndThrow();
        }
    };
    public static final Logger logger = Logger.getLogger(PhoneNumberUtil.class.getName());
    public static final SimpleCharMap ASCII_DIGIT_MAPPINGS = new C56246Ryv(0);
    public static final SimpleCharMap ALPHA_MAPPINGS = new C56246Ryv(1);
    public static final SimpleCharMap ALPHA_PHONE_MAPPINGS = new C56246Ryv(2);
    public static final SimpleCharMap DIALLABLE_CHAR_MAPPINGS = new C56246Ryv(3);
    public static final SimpleCharMap ALL_PLUS_NUMBER_GROUPING_SYMBOLS = new C56246Ryv(4);
    public final Map regionToMetadataMap = Collections.synchronizedMap(new HashMap());
    public final Map countryCodeToNonGeographicalMetadataMap = Collections.synchronizedMap(new HashMap());
    public final RegexCache regexCache = new RegexCache(100);
    public final String currentFilePrefix = "PhoneNumberMetadataProto";

    /* renamed from: com.facebook.phonenumbers.PhoneNumberUtil$1 */
    public class C01981 implements MetadataLoader {
        @Override // com.facebook.phonenumbers.MetadataLoader
        public InputStream loadMetadata(String str) {
            throw C0RU.createAndThrow();
        }
    }

    /* renamed from: com.facebook.phonenumbers.PhoneNumberUtil$7 */
    public class C01997 implements MetadataLoader {
        public final /* synthetic */ Context val$appContext;

        public C01997(Context context) {
            context = context;
        }

        @Override // com.facebook.phonenumbers.MetadataLoader
        public InputStream loadMetadata(String str) throws IOException {
            ZipInputStream zipInputStream;
            ZipEntry nextEntry;
            try {
                zipInputStream = new ZipInputStream(context.getAssets().open("libphone_data.zip"));
            } catch (IOException unused) {
            }
            do {
                nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    return null;
                }
            } while (!nextEntry.getName().equals(str));
            return zipInputStream;
        }
    }

    public enum Leniency {
        POSSIBLE { // from class: com.facebook.phonenumbers.PhoneNumberUtil.Leniency.1
            @Override // com.facebook.phonenumbers.PhoneNumberUtil.Leniency
            public boolean verify(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str, PhoneNumberUtil phoneNumberUtil) {
                return phoneNumberUtil.isPossibleNumber(phonenumber$PhoneNumber);
            }
        },
        VALID { // from class: com.facebook.phonenumbers.PhoneNumberUtil.Leniency.2
            @Override // com.facebook.phonenumbers.PhoneNumberUtil.Leniency
            public boolean verify(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str, PhoneNumberUtil phoneNumberUtil) {
                if (phoneNumberUtil.isValidNumberForRegion(phonenumber$PhoneNumber, phoneNumberUtil.getRegionCodeForNumber(phonenumber$PhoneNumber))) {
                    int i = 0;
                    while (i < str.length() - 1) {
                        char cCharAt = str.charAt(i);
                        if (cCharAt == 'x' || cCharAt == 'X') {
                            char cCharAt2 = str.charAt(i + 1);
                            if (cCharAt2 == 'x' || cCharAt2 == 'X') {
                                i++;
                                if (phoneNumberUtil.isNumberMatch(phonenumber$PhoneNumber, str.substring(i)) != MatchType.NSN_MATCH) {
                                }
                            } else if (!PhoneNumberUtil.normalizeDigitsOnly(str.substring(i)).equals(phonenumber$PhoneNumber.extension_)) {
                            }
                        }
                        i++;
                    }
                    if (phonenumber$PhoneNumber.countryCodeSource_ != Phonenumber$PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY) {
                        return true;
                    }
                    Phonemetadata$PhoneMetadata metadataForRegion = phoneNumberUtil.getMetadataForRegion(phoneNumberUtil.data.getRegionCodeForCountryCallingCode(phonenumber$PhoneNumber.countryCode_));
                    if (metadataForRegion == null) {
                        return true;
                    }
                    Phonemetadata$NumberFormat phonemetadata$NumberFormatChooseFormattingPatternForNumber = phoneNumberUtil.chooseFormattingPatternForNumber(metadataForRegion.numberFormat_, phoneNumberUtil.getNationalSignificantNumber(phonenumber$PhoneNumber));
                    if (phonemetadata$NumberFormatChooseFormattingPatternForNumber == null) {
                        return true;
                    }
                    String str2 = phonemetadata$NumberFormatChooseFormattingPatternForNumber.nationalPrefixFormattingRule_;
                    if (str2.length() <= 0 || phonemetadata$NumberFormatChooseFormattingPatternForNumber.nationalPrefixOptionalWhenFormatting_ || PhoneNumberUtil.formattingRuleHasFirstGroupOnly(str2)) {
                        return true;
                    }
                    return phoneNumberUtil.maybeStripNationalPrefixAndCarrierCode(AnonymousClass001.A0o(PhoneNumberUtil.normalizeDigitsOnly(phonenumber$PhoneNumber.rawInput_)), metadataForRegion, null);
                }
                return false;
            }
        };

        /* renamed from: com.facebook.phonenumbers.PhoneNumberUtil$Leniency$1 */
        public enum C02001 extends Leniency {
            @Override // com.facebook.phonenumbers.PhoneNumberUtil.Leniency
            public boolean verify(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str, PhoneNumberUtil phoneNumberUtil) {
                return phoneNumberUtil.isPossibleNumber(phonenumber$PhoneNumber);
            }
        }

        /* renamed from: com.facebook.phonenumbers.PhoneNumberUtil$Leniency$2 */
        public enum C02012 extends Leniency {
            @Override // com.facebook.phonenumbers.PhoneNumberUtil.Leniency
            public boolean verify(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str, PhoneNumberUtil phoneNumberUtil) {
                if (phoneNumberUtil.isValidNumberForRegion(phonenumber$PhoneNumber, phoneNumberUtil.getRegionCodeForNumber(phonenumber$PhoneNumber))) {
                    int i = 0;
                    while (i < str.length() - 1) {
                        char cCharAt = str.charAt(i);
                        if (cCharAt == 'x' || cCharAt == 'X') {
                            char cCharAt2 = str.charAt(i + 1);
                            if (cCharAt2 == 'x' || cCharAt2 == 'X') {
                                i++;
                                if (phoneNumberUtil.isNumberMatch(phonenumber$PhoneNumber, str.substring(i)) != MatchType.NSN_MATCH) {
                                }
                            } else if (!PhoneNumberUtil.normalizeDigitsOnly(str.substring(i)).equals(phonenumber$PhoneNumber.extension_)) {
                            }
                        }
                        i++;
                    }
                    if (phonenumber$PhoneNumber.countryCodeSource_ != Phonenumber$PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY) {
                        return true;
                    }
                    Phonemetadata$PhoneMetadata metadataForRegion = phoneNumberUtil.getMetadataForRegion(phoneNumberUtil.data.getRegionCodeForCountryCallingCode(phonenumber$PhoneNumber.countryCode_));
                    if (metadataForRegion == null) {
                        return true;
                    }
                    Phonemetadata$NumberFormat phonemetadata$NumberFormatChooseFormattingPatternForNumber = phoneNumberUtil.chooseFormattingPatternForNumber(metadataForRegion.numberFormat_, phoneNumberUtil.getNationalSignificantNumber(phonenumber$PhoneNumber));
                    if (phonemetadata$NumberFormatChooseFormattingPatternForNumber == null) {
                        return true;
                    }
                    String str2 = phonemetadata$NumberFormatChooseFormattingPatternForNumber.nationalPrefixFormattingRule_;
                    if (str2.length() <= 0 || phonemetadata$NumberFormatChooseFormattingPatternForNumber.nationalPrefixOptionalWhenFormatting_ || PhoneNumberUtil.formattingRuleHasFirstGroupOnly(str2)) {
                        return true;
                    }
                    return phoneNumberUtil.maybeStripNationalPrefixAndCarrierCode(AnonymousClass001.A0o(PhoneNumberUtil.normalizeDigitsOnly(phonenumber$PhoneNumber.rawInput_)), metadataForRegion, null);
                }
                return false;
            }
        }

        public abstract boolean verify(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str, PhoneNumberUtil phoneNumberUtil);
    }

    /* loaded from: classes5.dex */
    public enum MatchType {
        NOT_A_NUMBER,
        NO_MATCH,
        SHORT_NSN_MATCH,
        NSN_MATCH,
        EXACT_MATCH
    }

    public enum PhoneNumberFormat {
        E164,
        INTERNATIONAL,
        NATIONAL,
        RFC3966
    }

    /* loaded from: classes2.dex */
    public enum PhoneNumberType {
        FIXED_LINE,
        MOBILE,
        FIXED_LINE_OR_MOBILE,
        TOLL_FREE,
        PREMIUM_RATE,
        SHARED_COST,
        VOIP,
        PERSONAL_NUMBER,
        PAGER,
        UAN,
        VOICEMAIL,
        UNKNOWN
    }

    /* loaded from: classes11.dex */
    public interface SimpleCharMap {
        char get(char c, char c2);
    }

    public enum ValidationResult {
        IS_POSSIBLE,
        INVALID_COUNTRY_CODE,
        TOO_SHORT,
        TOO_LONG
    }

    public PhoneNumberUtil(String str, MetadataLoader metadataLoader, PhoneNumberUtilData phoneNumberUtilData, Context context) {
        this.mContext = context;
        this.metadataLoader = metadataLoader;
        this.data = phoneNumberUtilData;
    }

    private String formatNsnUsingPattern(String str, Phonemetadata$NumberFormat phonemetadata$NumberFormat, PhoneNumberFormat phoneNumberFormat, String str2) {
        String str3 = phonemetadata$NumberFormat.format_;
        Matcher matcher = this.regexCache.getPatternForRegex(phonemetadata$NumberFormat.pattern_).matcher(str);
        PhoneNumberFormat phoneNumberFormat2 = PhoneNumberFormat.NATIONAL;
        String str4 = phonemetadata$NumberFormat.nationalPrefixFormattingRule_;
        if (phoneNumberFormat != phoneNumberFormat2 || str4 == null || str4.length() <= 0) {
            return matcher.replaceAll(str3);
        }
        Pattern patternCompile = LAZY_FIRST_GROUP_PATTERN;
        if (patternCompile == null) {
            patternCompile = Pattern.compile("(\\$\\d)", 0);
        }
        LAZY_FIRST_GROUP_PATTERN = patternCompile;
        return matcher.replaceAll(patternCompile.matcher(str3).replaceFirst(str4));
    }

    public static boolean formattingRuleHasFirstGroupOnly(String str) {
        if (str.length() != 0) {
            Pattern patternCompile = LAZY_FIRST_GROUP_ONLY_PREFIX_PATTERN;
            if (patternCompile == null) {
                patternCompile = Pattern.compile("\\(?\\$1\\)?", 0);
            }
            LAZY_FIRST_GROUP_ONLY_PREFIX_PATTERN = patternCompile;
            if (!C18O.A1V(str, patternCompile)) {
                return false;
            }
        }
        return true;
    }

    private int getCountryCodeForValidRegion(String str) {
        int countryCallingCodeForRegionCode = this.data.getCountryCallingCodeForRegionCode(str, -1);
        if (countryCallingCodeForRegionCode != -1) {
            return countryCallingCodeForRegionCode;
        }
        Phonemetadata$PhoneMetadata metadataForRegion = getMetadataForRegion(str);
        if (metadataForRegion == null) {
            throw AbstractC10760Rg.A04("Invalid region code: ", str);
        }
        PhoneNumberUtilData phoneNumberUtilData = this.data;
        int i = metadataForRegion.countryCode_;
        if (str == null || str.length() == 0 || i < 0 || i > 32767) {
            throw new IllegalArgumentException();
        }
        if (phoneNumberUtilData.getCountryCallingCodeForRegionCode(str, -1) == -1) {
            synchronized (phoneNumberUtilData) {
                Map mapA0w = phoneNumberUtilData.mRegionCodeToCountryCallingCodeMapAddendum;
                if (mapA0w == null) {
                    mapA0w = AnonymousClass001.A0w();
                    phoneNumberUtilData.mRegionCodeToCountryCallingCodeMapAddendum = mapA0w;
                }
                if (!mapA0w.containsKey(str)) {
                    C18N.A1N(str, phoneNumberUtilData.mRegionCodeToCountryCallingCodeMapAddendum, i);
                }
            }
        }
        return metadataForRegion.countryCode_;
    }

    public static synchronized PhoneNumberUtil getInstance(Context context) {
        PhoneNumberUtil phoneNumberUtil;
        phoneNumberUtil = instance;
        if (phoneNumberUtil == null) {
            if (context == null) {
                AnonymousClass066.A00(context);
                throw C0RU.createAndThrow();
            }
            Context applicationContext = context.getApplicationContext();
            phoneNumberUtil = new PhoneNumberUtil("PhoneNumberMetadataProto", new MetadataLoader() { // from class: com.facebook.phonenumbers.PhoneNumberUtil.7
                public final /* synthetic */ Context val$appContext;

                public C01997(Context applicationContext2) {
                    context = applicationContext2;
                }

                @Override // com.facebook.phonenumbers.MetadataLoader
                public InputStream loadMetadata(String str) throws IOException {
                    ZipInputStream zipInputStream;
                    ZipEntry nextEntry;
                    try {
                        zipInputStream = new ZipInputStream(context.getAssets().open("libphone_data.zip"));
                    } catch (IOException unused) {
                    }
                    do {
                        nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry == null) {
                            return null;
                        }
                    } while (!nextEntry.getName().equals(str));
                    return zipInputStream;
                }
            }, new PhoneNumberUtilData(), applicationContext2);
            try {
                instance = phoneNumberUtil;
            } catch (Throwable th) {
                throw th;
            }
        }
        return phoneNumberUtil;
    }

    private Phonemetadata$PhoneMetadata getMetadataForRegionOrCallingCode(int i, String str) {
        return "001".equals(str) ? getMetadataForNonGeographicalRegion(i) : getMetadataForRegion(str);
    }

    private PhoneNumberType getNumberTypeHelper(String str, Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata) {
        if (isNumberMatchingDesc(str, phonemetadata$PhoneMetadata.generalDesc_)) {
            if (isNumberMatchingDesc(str, phonemetadata$PhoneMetadata.premiumRate_)) {
                return PhoneNumberType.PREMIUM_RATE;
            }
            if (isNumberMatchingDesc(str, phonemetadata$PhoneMetadata.tollFree_)) {
                return PhoneNumberType.TOLL_FREE;
            }
            if (isNumberMatchingDesc(str, phonemetadata$PhoneMetadata.sharedCost_)) {
                return PhoneNumberType.SHARED_COST;
            }
            if (isNumberMatchingDesc(str, phonemetadata$PhoneMetadata.voip_)) {
                return PhoneNumberType.VOIP;
            }
            if (isNumberMatchingDesc(str, phonemetadata$PhoneMetadata.personalNumber_)) {
                return PhoneNumberType.PERSONAL_NUMBER;
            }
            if (isNumberMatchingDesc(str, phonemetadata$PhoneMetadata.pager_)) {
                return PhoneNumberType.PAGER;
            }
            if (isNumberMatchingDesc(str, phonemetadata$PhoneMetadata.uan_)) {
                return PhoneNumberType.UAN;
            }
            if (isNumberMatchingDesc(str, phonemetadata$PhoneMetadata.voicemail_)) {
                return PhoneNumberType.VOICEMAIL;
            }
            boolean zIsNumberMatchingDesc = isNumberMatchingDesc(str, phonemetadata$PhoneMetadata.fixedLine_);
            boolean z = phonemetadata$PhoneMetadata.sameMobileAndFixedLinePattern_;
            if (zIsNumberMatchingDesc) {
                return (z || isNumberMatchingDesc(str, phonemetadata$PhoneMetadata.mobile_)) ? PhoneNumberType.FIXED_LINE_OR_MOBILE : PhoneNumberType.FIXED_LINE;
            }
            if (!z && isNumberMatchingDesc(str, phonemetadata$PhoneMetadata.mobile_)) {
                return PhoneNumberType.MOBILE;
            }
        }
        return PhoneNumberType.UNKNOWN;
    }

    private void maybeAppendFormattedExtension(Phonenumber$PhoneNumber phonenumber$PhoneNumber, Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata, PhoneNumberFormat phoneNumberFormat, StringBuilder sb) {
        if (phonenumber$PhoneNumber.hasExtension) {
            String str = phonenumber$PhoneNumber.extension_;
            if (str.length() > 0) {
                sb.append(phonemetadata$PhoneMetadata.hasPreferredExtnPrefix ? phonemetadata$PhoneMetadata.preferredExtnPrefix_ : " ext. ");
                sb.append(str);
            }
        }
    }

    public static void normalize(StringBuilder sb) {
        String string = sb.toString();
        Pattern patternCompile = LAZY_VALID_ALPHA_PHONE_PATTERN;
        if (patternCompile == null) {
            patternCompile = Pattern.compile("(?:.*?[A-Za-z]){3}.*", 0);
        }
        LAZY_VALID_ALPHA_PHONE_PATTERN = patternCompile;
        sb.replace(0, sb.length(), patternCompile.matcher(string).matches() ? normalizeHelper(string, ALPHA_PHONE_MAPPINGS, true) : normalizeDigitsOnly(string));
    }

    public static String normalizeDigitsOnly(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (char c : str.toCharArray()) {
            int iDigit = Character.digit(c, 10);
            if (iDigit != -1) {
                sb.append(iDigit);
            }
        }
        return sb.toString();
    }

    @NeverInline
    public static String normalizeHelper(String str, SimpleCharMap simpleCharMap, boolean z) {
        int length = str.length();
        StringBuilder sbA0l = AnonymousClass001.A0l(length);
        for (int i = 0; i < length; i++) {
            char c = simpleCharMap.get(Character.toUpperCase(str.charAt(i)), '\ud800');
            if (c != '\ud800') {
                sbA0l.append(c);
            }
        }
        return sbA0l.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:196:0x00a3, code lost:
    
        if (r5.matcher(r6).lookingAt() == false) goto L197;
     */
    /* JADX WARN: Removed duplicated region for block: B:243:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void parseHelper(String str, String str2, boolean z, boolean z2, Phonenumber$PhoneNumber phonenumber$PhoneNumber) throws NumberFormatException, NumberParseException {
        String strSubstring;
        String strGroup;
        int iMaybeExtractCountryCode;
        if (str == null) {
            throw new NumberParseException(NumberParseException.ErrorType.NOT_A_NUMBER, "The phone number supplied was null.");
        }
        if (str.length() > 250) {
            throw new NumberParseException(NumberParseException.ErrorType.TOO_LONG, "The string supplied was too long to parse.");
        }
        StringBuilder sb = new StringBuilder();
        int iIndexOf = str.indexOf(";phone-context=");
        if (iIndexOf > 0) {
            int i = iIndexOf + 15;
            if (str.charAt(i) == '+') {
                int iIndexOf2 = str.indexOf(59, i);
                sb.append(iIndexOf2 > 0 ? str.substring(i, iIndexOf2) : str.substring(i));
            }
            int iIndexOf3 = str.indexOf("tel:");
            strSubstring = str.substring(iIndexOf3 >= 0 ? iIndexOf3 + 4 : 0, iIndexOf);
        } else {
            Pattern patternCompile = LAZY_VALID_START_CHAR_PATTERN;
            if (patternCompile == null) {
                patternCompile = Pattern.compile("[+\uff0b\\p{Nd}]", 0);
            }
            LAZY_VALID_START_CHAR_PATTERN = patternCompile;
            Matcher matcher = patternCompile.matcher(str);
            if (matcher.find()) {
                strSubstring = str.substring(matcher.start());
                Pattern patternCompile2 = LAZY_UNWANTED_END_CHAR_PATTERN;
                if (patternCompile2 == null) {
                    patternCompile2 = Pattern.compile("[[\\P{N}&&\\P{L}]&&[^#]]+$", 0);
                }
                LAZY_UNWANTED_END_CHAR_PATTERN = patternCompile2;
                Matcher matcher2 = patternCompile2.matcher(strSubstring);
                if (matcher2.find()) {
                    strSubstring = strSubstring.substring(0, matcher2.start());
                    logger.log(Level.FINER, AbstractC10760Rg.A0Z("Stripped trailing characters: ", strSubstring));
                }
                Pattern patternCompile3 = LAZY_SECOND_NUMBER_START_PATTERN;
                if (patternCompile3 == null) {
                    patternCompile3 = Pattern.compile("[\\\\/] *x", 0);
                }
                LAZY_SECOND_NUMBER_START_PATTERN = patternCompile3;
                Matcher matcher3 = patternCompile3.matcher(strSubstring);
                if (matcher3.find()) {
                    strSubstring = strSubstring.substring(0, matcher3.start());
                }
            } else {
                strSubstring = "";
            }
        }
        sb.append(strSubstring);
        int iIndexOf4 = sb.indexOf(";isub=");
        if (iIndexOf4 > 0) {
            sb.delete(iIndexOf4, sb.length());
        }
        String string = sb.toString();
        if (string.length() >= 2) {
            Pattern patternCompile4 = LAZY_VALID_PHONE_NUMBER_PATTERN;
            if (patternCompile4 == null) {
                patternCompile4 = Pattern.compile("\\p{Nd}{2}|[+\uff0b]*+(?:[-x\u2010-\u2015\u2212\u30fc\uff0d-\uff0f \u00a0\u00ad\u200b\u2060\u3000()\uff08\uff09\uff3b\uff3d.\\[\\]/~\u2053\u223c\uff5e*]*\\p{Nd}){3,}[-x\u2010-\u2015\u2212\u30fc\uff0d-\uff0f \u00a0\u00ad\u200b\u2060\u3000()\uff08\uff09\uff3b\uff3d.\\[\\]/~\u2053\u223c\uff5e*ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz\\p{Nd}]*(?:;ext=(\\p{Nd}{1,7})|[ \u00a0\\t,]*(?:e?xt(?:ensi(?:o\u0301?|\u00f3))?n?|\uff45?\uff58\uff54\uff4e?|[,x\uff58#\uff03~\uff5e]|int|anexo|\uff49\uff4e\uff54)[:\\.\uff0e]?[ \u00a0\\t,-]*(\\p{Nd}{1,7})#?|[- ]+(\\p{Nd}{1,5})#)?", 66);
            }
            LAZY_VALID_PHONE_NUMBER_PATTERN = patternCompile4;
            if (patternCompile4.matcher(string).matches()) {
                if (z2) {
                    String string2 = sb.toString();
                    if (!this.data.isValidRegionCode(str2)) {
                        if (string2 != null && string2.length() != 0) {
                            Pattern patternCompile5 = LAZY_PLUS_CHARS_PATTERN;
                            if (patternCompile5 == null) {
                                patternCompile5 = Pattern.compile("[+\uff0b]+", 0);
                            }
                            LAZY_PLUS_CHARS_PATTERN = patternCompile5;
                        }
                        throw new NumberParseException(NumberParseException.ErrorType.INVALID_COUNTRY_CODE, "Missing or invalid default region.");
                    }
                }
                if (z) {
                    phonenumber$PhoneNumber.hasRawInput = true;
                    phonenumber$PhoneNumber.rawInput_ = str;
                }
                Pattern patternCompile6 = LAZY_EXTN_PATTERN;
                if (patternCompile6 == null) {
                    patternCompile6 = Pattern.compile("(?:;ext=(\\p{Nd}{1,7})|[ \u00a0\\t,]*(?:e?xt(?:ensi(?:o\u0301?|\u00f3))?n?|\uff45?\uff58\uff54\uff4e?|[,x\uff58#\uff03~\uff5e]|int|anexo|\uff49\uff4e\uff54)[:\\.\uff0e]?[ \u00a0\\t,-]*(\\p{Nd}{1,7})#?|[- ]+(\\p{Nd}{1,5})#)$", 66);
                }
                LAZY_EXTN_PATTERN = patternCompile6;
                Matcher matcher4 = patternCompile6.matcher(sb);
                if (matcher4.find()) {
                    String strSubstring2 = sb.substring(0, matcher4.start());
                    if (strSubstring2.length() < 2) {
                        strGroup = "";
                    } else {
                        Pattern patternCompile7 = LAZY_VALID_PHONE_NUMBER_PATTERN;
                        if (patternCompile7 == null) {
                            patternCompile7 = Pattern.compile("\\p{Nd}{2}|[+\uff0b]*+(?:[-x\u2010-\u2015\u2212\u30fc\uff0d-\uff0f \u00a0\u00ad\u200b\u2060\u3000()\uff08\uff09\uff3b\uff3d.\\[\\]/~\u2053\u223c\uff5e*]*\\p{Nd}){3,}[-x\u2010-\u2015\u2212\u30fc\uff0d-\uff0f \u00a0\u00ad\u200b\u2060\u3000()\uff08\uff09\uff3b\uff3d.\\[\\]/~\u2053\u223c\uff5e*ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz\\p{Nd}]*(?:;ext=(\\p{Nd}{1,7})|[ \u00a0\\t,]*(?:e?xt(?:ensi(?:o\u0301?|\u00f3))?n?|\uff45?\uff58\uff54\uff4e?|[,x\uff58#\uff03~\uff5e]|int|anexo|\uff49\uff4e\uff54)[:\\.\uff0e]?[ \u00a0\\t,-]*(\\p{Nd}{1,7})#?|[- ]+(\\p{Nd}{1,5})#)?", 66);
                        }
                        LAZY_VALID_PHONE_NUMBER_PATTERN = patternCompile7;
                        if (C18O.A1V(strSubstring2, patternCompile7)) {
                            int iGroupCount = matcher4.groupCount();
                            for (int i2 = 1; i2 <= iGroupCount; i2++) {
                                if (matcher4.group(i2) != null) {
                                    strGroup = matcher4.group(i2);
                                    sb.delete(matcher4.start(), sb.length());
                                    break;
                                }
                            }
                            strGroup = "";
                        }
                    }
                }
                if (strGroup.length() > 0) {
                    phonenumber$PhoneNumber.hasExtension = true;
                    phonenumber$PhoneNumber.extension_ = strGroup;
                }
                Phonemetadata$PhoneMetadata metadataForRegion = getMetadataForRegion(str2);
                StringBuilder sb2 = new StringBuilder();
                try {
                    iMaybeExtractCountryCode = maybeExtractCountryCode(sb.toString(), metadataForRegion, sb2, z, phonenumber$PhoneNumber);
                } catch (NumberParseException e) {
                    Pattern patternCompile8 = LAZY_PLUS_CHARS_PATTERN;
                    if (patternCompile8 == null) {
                        patternCompile8 = Pattern.compile("[+\uff0b]+", 0);
                    }
                    LAZY_PLUS_CHARS_PATTERN = patternCompile8;
                    Matcher matcher5 = patternCompile8.matcher(sb.toString());
                    NumberParseException.ErrorType errorType = e.errorType;
                    NumberParseException.ErrorType errorType2 = NumberParseException.ErrorType.INVALID_COUNTRY_CODE;
                    if (errorType != errorType2 || !matcher5.lookingAt()) {
                        throw new NumberParseException(e.errorType, e.getMessage());
                    }
                    iMaybeExtractCountryCode = maybeExtractCountryCode(sb.substring(matcher5.end()), metadataForRegion, sb2, z, phonenumber$PhoneNumber);
                    if (iMaybeExtractCountryCode == 0) {
                        throw new NumberParseException(errorType2, "Could not interpret numbers after plus-sign.");
                    }
                }
                if (iMaybeExtractCountryCode == 0) {
                    normalize(sb);
                    sb2.append((CharSequence) sb);
                    if (str2 != null) {
                        int i3 = metadataForRegion.countryCode_;
                        phonenumber$PhoneNumber.hasCountryCode = true;
                        phonenumber$PhoneNumber.countryCode_ = i3;
                    } else if (z) {
                        phonenumber$PhoneNumber.hasCountryCodeSource = false;
                        phonenumber$PhoneNumber.countryCodeSource_ = Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_PLUS_SIGN;
                    }
                } else {
                    String regionCodeForCountryCallingCode = this.data.getRegionCodeForCountryCallingCode(iMaybeExtractCountryCode);
                    if (!regionCodeForCountryCallingCode.equals(str2)) {
                        metadataForRegion = getMetadataForRegionOrCallingCode(iMaybeExtractCountryCode, regionCodeForCountryCallingCode);
                    }
                }
                if (sb2.length() < 2) {
                    throw new NumberParseException(NumberParseException.ErrorType.TOO_SHORT_NSN, "The string supplied is too short to be a phone number.");
                }
                if (metadataForRegion != null) {
                    StringBuilder sb3 = new StringBuilder();
                    StringBuilder sb4 = new StringBuilder(sb2);
                    maybeStripNationalPrefixAndCarrierCode(sb4, metadataForRegion, sb3);
                    if (testNumberLengthAgainstPattern(this.regexCache.getPatternForRegex(metadataForRegion.generalDesc_.possibleNumberPattern_), sb4.toString()) != ValidationResult.TOO_SHORT) {
                        if (z) {
                            String string3 = sb3.toString();
                            if (string3 == null) {
                                throw new NullPointerException();
                            }
                            phonenumber$PhoneNumber.hasPreferredDomesticCarrierCode = true;
                            phonenumber$PhoneNumber.preferredDomesticCarrierCode_ = string3;
                        }
                        sb2 = sb4;
                    }
                }
                int length = sb2.length();
                if (length < 2) {
                    throw new NumberParseException(NumberParseException.ErrorType.TOO_SHORT_NSN, "The string supplied is too short to be a phone number.");
                }
                if (length > 17) {
                    throw new NumberParseException(NumberParseException.ErrorType.TOO_LONG, "The string supplied is too long to be a phone number.");
                }
                String string4 = sb2.toString();
                int length2 = string4.length();
                if (length2 > 1 && string4.charAt(0) == '0') {
                    phonenumber$PhoneNumber.hasItalianLeadingZero = true;
                    phonenumber$PhoneNumber.italianLeadingZero_ = true;
                    int i4 = 1;
                    while (i4 < length2 - 1 && string4.charAt(i4) == '0') {
                        i4++;
                    }
                    if (i4 != 1) {
                        phonenumber$PhoneNumber.hasNumberOfLeadingZeros = true;
                        phonenumber$PhoneNumber.numberOfLeadingZeros_ = i4;
                    }
                }
                long j = Long.parseLong(sb2.toString());
                phonenumber$PhoneNumber.hasNationalNumber = true;
                phonenumber$PhoneNumber.nationalNumber_ = j;
                return;
            }
        }
        throw new NumberParseException(NumberParseException.ErrorType.NOT_A_NUMBER, "The string supplied did not seem to be a phone number.");
    }

    private void prefixNumberWithCountryCallingCode(int i, PhoneNumberFormat phoneNumberFormat, StringBuilder sb) {
        int iOrdinal = phoneNumberFormat.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                return;
            } else {
                sb.insert(0, " ");
            }
        }
        sb.insert(0, i);
        sb.insert(0, '+');
    }

    private ValidationResult testNumberLengthAgainstPattern(Pattern pattern, String str) {
        Matcher matcher = pattern.matcher(str);
        return matcher.matches() ? ValidationResult.IS_POSSIBLE : matcher.lookingAt() ? ValidationResult.TOO_LONG : ValidationResult.TOO_SHORT;
    }

    public Phonemetadata$NumberFormat chooseFormattingPatternForNumber(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Phonemetadata$NumberFormat phonemetadata$NumberFormat = (Phonemetadata$NumberFormat) it.next();
            int size = phonemetadata$NumberFormat.leadingDigitsPattern_.size();
            if (size != 0) {
                if (!this.regexCache.getPatternForRegex(C18N.A0w(phonemetadata$NumberFormat.leadingDigitsPattern_, size - 1)).matcher(str).lookingAt()) {
                    continue;
                }
            }
            if (this.regexCache.getPatternForRegex(phonemetadata$NumberFormat.pattern_).matcher(str).matches()) {
                return phonemetadata$NumberFormat;
            }
        }
        return null;
    }

    public int extractCountryCode(StringBuilder sb, StringBuilder sb2) throws NumberFormatException {
        if (sb.length() != 0 && sb.charAt(0) != '0') {
            int length = sb.length();
            int i = 1;
            while (i <= length) {
                int i2 = Integer.parseInt(sb.substring(0, i));
                if (Arrays.binarySearch(PhoneNumberUtilData.CountryCallingCodeToRegionCodeTable.COUNTRY_CALLING_CODE_KEY_COLUMN, (short) i2) < 0) {
                    i++;
                    if (i > 3) {
                        break;
                    }
                } else {
                    sb2.append(sb.substring(i));
                    return i2;
                }
            }
        }
        return 0;
    }

    public String format(Phonenumber$PhoneNumber phonenumber$PhoneNumber, PhoneNumberFormat phoneNumberFormat) {
        if (phonenumber$PhoneNumber.nationalNumber_ == 0 && phonenumber$PhoneNumber.hasRawInput) {
            String str = phonenumber$PhoneNumber.rawInput_;
            if (str.length() > 0) {
                return str;
            }
        }
        StringBuilder sb = new StringBuilder(20);
        sb.setLength(0);
        int i = phonenumber$PhoneNumber.countryCode_;
        String nationalSignificantNumber = getNationalSignificantNumber(phonenumber$PhoneNumber);
        PhoneNumberFormat phoneNumberFormat2 = PhoneNumberFormat.E164;
        if (phoneNumberFormat == phoneNumberFormat2) {
            sb.append(nationalSignificantNumber);
            prefixNumberWithCountryCallingCode(i, phoneNumberFormat2, sb);
        } else if (Arrays.binarySearch(PhoneNumberUtilData.CountryCallingCodeToRegionCodeTable.COUNTRY_CALLING_CODE_KEY_COLUMN, (short) i) >= 0) {
            Phonemetadata$PhoneMetadata metadataForRegionOrCallingCode = getMetadataForRegionOrCallingCode(i, this.data.getRegionCodeForCountryCallingCode(i));
            Phonemetadata$NumberFormat phonemetadata$NumberFormatChooseFormattingPatternForNumber = chooseFormattingPatternForNumber((metadataForRegionOrCallingCode.intlNumberFormat_.size() == 0 || phoneNumberFormat == PhoneNumberFormat.NATIONAL) ? metadataForRegionOrCallingCode.numberFormat_ : metadataForRegionOrCallingCode.intlNumberFormat_, nationalSignificantNumber);
            if (phonemetadata$NumberFormatChooseFormattingPatternForNumber != null) {
                nationalSignificantNumber = formatNsnUsingPattern(nationalSignificantNumber, phonemetadata$NumberFormatChooseFormattingPatternForNumber, phoneNumberFormat, null);
            }
            sb.append(nationalSignificantNumber);
            if (phonenumber$PhoneNumber.hasExtension) {
                maybeAppendFormattedExtension(phonenumber$PhoneNumber, metadataForRegionOrCallingCode, phoneNumberFormat, sb);
            }
            prefixNumberWithCountryCallingCode(i, phoneNumberFormat, sb);
        } else {
            sb.append(nationalSignificantNumber);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x0039, code lost:
    
        if (r2 == false) goto L144;
     */
    /* JADX WARN: Removed duplicated region for block: B:146:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String formatInOriginalFormat(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str) throws NumberFormatException {
        String nationalSignificantNumber;
        PhoneNumberFormat phoneNumberFormat;
        StringBuilder sbA0o;
        int length;
        boolean zIsValidNumberForRegion;
        String str2;
        int iIndexOf;
        if (phonenumber$PhoneNumber.hasRawInput) {
            if (phonenumber$PhoneNumber.italianLeadingZero_) {
                int i = phonenumber$PhoneNumber.countryCode_;
                Phonemetadata$PhoneMetadata metadataForRegionOrCallingCode = getMetadataForRegionOrCallingCode(i, this.data.getRegionCodeForCountryCallingCode(i));
                boolean z = metadataForRegionOrCallingCode == null || !metadataForRegionOrCallingCode.leadingZeroPossible_;
                if (!z) {
                    int i2 = phonenumber$PhoneNumber.countryCode_;
                    Phonemetadata$PhoneMetadata metadataForRegionOrCallingCode2 = getMetadataForRegionOrCallingCode(i2, this.data.getRegionCodeForCountryCallingCode(i2));
                    boolean z2 = false;
                    if (metadataForRegionOrCallingCode2 != null) {
                        if (chooseFormattingPatternForNumber(metadataForRegionOrCallingCode2.numberFormat_, getNationalSignificantNumber(phonenumber$PhoneNumber)) != null) {
                            z2 = true;
                        }
                    }
                }
                return phonenumber$PhoneNumber.rawInput_;
            }
        }
        if (!phonenumber$PhoneNumber.hasCountryCodeSource) {
            return format(phonenumber$PhoneNumber, PhoneNumberFormat.NATIONAL);
        }
        int iOrdinal = phonenumber$PhoneNumber.countryCodeSource_.ordinal();
        if (iOrdinal == 0) {
            nationalSignificantNumber = format(phonenumber$PhoneNumber, PhoneNumberFormat.INTERNATIONAL);
        } else if (iOrdinal == 1) {
            if (this.data.isValidRegionCode(str)) {
                int i3 = phonenumber$PhoneNumber.countryCode_;
                nationalSignificantNumber = getNationalSignificantNumber(phonenumber$PhoneNumber);
                if (Arrays.binarySearch(PhoneNumberUtilData.CountryCallingCodeToRegionCodeTable.COUNTRY_CALLING_CODE_KEY_COLUMN, (short) i3) >= 0) {
                    if (i3 == 1) {
                        List regionCodesForCountryCallingCode = this.data.getRegionCodesForCountryCallingCode(1);
                        if (regionCodesForCountryCallingCode == null) {
                            regionCodesForCountryCallingCode = Collections.emptyList();
                        }
                        if (regionCodesForCountryCallingCode.contains(str)) {
                            sbA0o = AnonymousClass001.A0k();
                            sbA0o.append(i3);
                            sbA0o.append(" ");
                            sbA0o.append(format(phonenumber$PhoneNumber, PhoneNumberFormat.NATIONAL));
                        }
                        nationalSignificantNumber = sbA0o.toString();
                    } else if (i3 == getCountryCodeForValidRegion(str)) {
                        phoneNumberFormat = PhoneNumberFormat.NATIONAL;
                    }
                    Phonemetadata$PhoneMetadata metadataForRegion = getMetadataForRegion(str);
                    String str3 = metadataForRegion.internationalPrefix_;
                    Pattern patternCompile = LAZY_UNIQUE_INTERNATIONAL_PREFIX_PATTERN;
                    if (patternCompile == null) {
                        patternCompile = Pattern.compile("[\\d]+(?:[~\u2053\u223c\uff5e][\\d]+)?", 0);
                    }
                    LAZY_UNIQUE_INTERNATIONAL_PREFIX_PATTERN = patternCompile;
                    if (!C18O.A1V(str3, patternCompile)) {
                        str3 = metadataForRegion.hasPreferredInternationalPrefix ? metadataForRegion.preferredInternationalPrefix_ : "";
                    }
                    Phonemetadata$PhoneMetadata metadataForRegionOrCallingCode3 = getMetadataForRegionOrCallingCode(i3, this.data.getRegionCodeForCountryCallingCode(i3));
                    PhoneNumberFormat phoneNumberFormat2 = PhoneNumberFormat.INTERNATIONAL;
                    Phonemetadata$NumberFormat phonemetadata$NumberFormatChooseFormattingPatternForNumber = chooseFormattingPatternForNumber(metadataForRegionOrCallingCode3.intlNumberFormat_.size() != 0 ? metadataForRegionOrCallingCode3.intlNumberFormat_ : metadataForRegionOrCallingCode3.numberFormat_, nationalSignificantNumber);
                    if (phonemetadata$NumberFormatChooseFormattingPatternForNumber != null) {
                        nationalSignificantNumber = formatNsnUsingPattern(nationalSignificantNumber, phonemetadata$NumberFormatChooseFormattingPatternForNumber, phoneNumberFormat2, null);
                    }
                    sbA0o = AnonymousClass001.A0o(nationalSignificantNumber);
                    maybeAppendFormattedExtension(phonenumber$PhoneNumber, metadataForRegionOrCallingCode3, phoneNumberFormat2, sbA0o);
                    if (str3.length() > 0) {
                        sbA0o.insert(0, " ");
                        sbA0o.insert(0, i3);
                        sbA0o.insert(0, " ");
                        sbA0o.insert(0, str3);
                    } else {
                        prefixNumberWithCountryCallingCode(i3, phoneNumberFormat2, sbA0o);
                    }
                    nationalSignificantNumber = sbA0o.toString();
                }
            } else {
                logger.log(Level.WARNING, AbstractC10760Rg.A0k("Trying to format number from invalid region ", str, ". International formatting applied."));
                phoneNumberFormat = PhoneNumberFormat.INTERNATIONAL;
            }
            nationalSignificantNumber = format(phonenumber$PhoneNumber, phoneNumberFormat);
        } else if (iOrdinal != 2) {
            String regionCodeForCountryCallingCode = this.data.getRegionCodeForCountryCallingCode(phonenumber$PhoneNumber.countryCode_);
            String str4 = regionCodeForCountryCallingCode;
            Phonemetadata$PhoneMetadata metadataForRegion2 = getMetadataForRegion(regionCodeForCountryCallingCode);
            String strReplace = null;
            if (metadataForRegion2 == null) {
                Logger logger2 = logger;
                Level level = Level.WARNING;
                if (regionCodeForCountryCallingCode == null) {
                    str4 = StrictModeDI.empty;
                }
                logger2.log(level, AbstractC10760Rg.A0k("Invalid or missing region code (", str4, ") provided."));
            } else {
                String str5 = metadataForRegion2.nationalPrefix_;
                if (str5.length() != 0) {
                    strReplace = str5.replace("~", "");
                }
            }
            PhoneNumberFormat phoneNumberFormat3 = PhoneNumberFormat.NATIONAL;
            nationalSignificantNumber = format(phonenumber$PhoneNumber, phoneNumberFormat3);
            if (strReplace != null && (length = strReplace.length()) != 0) {
                String strNormalizeDigitsOnly = normalizeDigitsOnly(phonenumber$PhoneNumber.rawInput_);
                if (strNormalizeDigitsOnly.startsWith(strReplace)) {
                    try {
                        Phonenumber$PhoneNumber phonenumber$PhoneNumber2 = parse(strNormalizeDigitsOnly.substring(length), regionCodeForCountryCallingCode);
                        zIsValidNumberForRegion = isValidNumberForRegion(phonenumber$PhoneNumber2, getRegionCodeForNumber(phonenumber$PhoneNumber2));
                    } catch (NumberParseException unused) {
                    }
                    if (!zIsValidNumberForRegion) {
                        Phonemetadata$NumberFormat phonemetadata$NumberFormatChooseFormattingPatternForNumber2 = chooseFormattingPatternForNumber(getMetadataForRegion(regionCodeForCountryCallingCode).numberFormat_, getNationalSignificantNumber(phonenumber$PhoneNumber));
                        if (phonemetadata$NumberFormatChooseFormattingPatternForNumber2 != null && (iIndexOf = (str2 = phonemetadata$NumberFormatChooseFormattingPatternForNumber2.nationalPrefixFormattingRule_).indexOf("$1")) > 0 && normalizeDigitsOnly(str2.substring(0, iIndexOf)).length() != 0) {
                            Phonemetadata$NumberFormat phonemetadata$NumberFormat = new Phonemetadata$NumberFormat();
                            phonemetadata$NumberFormat.mergeFrom(phonemetadata$NumberFormatChooseFormattingPatternForNumber2);
                            phonemetadata$NumberFormat.hasNationalPrefixFormattingRule = false;
                            String strReplaceFirst = "";
                            phonemetadata$NumberFormat.nationalPrefixFormattingRule_ = "";
                            ArrayList arrayListA0u = AnonymousClass001.A0u(1);
                            arrayListA0u.add(phonemetadata$NumberFormat);
                            int i4 = phonenumber$PhoneNumber.countryCode_;
                            nationalSignificantNumber = getNationalSignificantNumber(phonenumber$PhoneNumber);
                            if (Arrays.binarySearch(PhoneNumberUtilData.CountryCallingCodeToRegionCodeTable.COUNTRY_CALLING_CODE_KEY_COLUMN, (short) i4) >= 0) {
                                Phonemetadata$PhoneMetadata metadataForRegionOrCallingCode4 = getMetadataForRegionOrCallingCode(i4, this.data.getRegionCodeForCountryCallingCode(i4));
                                sbA0o = AnonymousClass001.A0l(20);
                                Phonemetadata$NumberFormat phonemetadata$NumberFormatChooseFormattingPatternForNumber3 = chooseFormattingPatternForNumber(arrayListA0u, nationalSignificantNumber);
                                if (phonemetadata$NumberFormatChooseFormattingPatternForNumber3 == null) {
                                    sbA0o.append(nationalSignificantNumber);
                                } else {
                                    Phonemetadata$NumberFormat phonemetadata$NumberFormat2 = new Phonemetadata$NumberFormat();
                                    phonemetadata$NumberFormat2.mergeFrom(phonemetadata$NumberFormatChooseFormattingPatternForNumber3);
                                    String str6 = phonemetadata$NumberFormatChooseFormattingPatternForNumber3.nationalPrefixFormattingRule_;
                                    if (str6.length() > 0) {
                                        String str7 = metadataForRegionOrCallingCode4.nationalPrefix_;
                                        if (str7.length() > 0) {
                                            Pattern patternCompile2 = LAZY_NP_PATTERN;
                                            if (patternCompile2 == null) {
                                                patternCompile2 = Pattern.compile("\\$NP", 0);
                                            }
                                            LAZY_NP_PATTERN = patternCompile2;
                                            String strReplaceFirst2 = patternCompile2.matcher(str6).replaceFirst(str7);
                                            Pattern patternCompile3 = LAZY_FG_PATTERN;
                                            if (patternCompile3 == null) {
                                                patternCompile3 = Pattern.compile("\\$FG", 0);
                                            }
                                            LAZY_FG_PATTERN = patternCompile3;
                                            strReplaceFirst = patternCompile3.matcher(strReplaceFirst2).replaceFirst("\\$1");
                                            phonemetadata$NumberFormat2.hasNationalPrefixFormattingRule = true;
                                        } else {
                                            phonemetadata$NumberFormat2.hasNationalPrefixFormattingRule = false;
                                        }
                                        phonemetadata$NumberFormat2.nationalPrefixFormattingRule_ = strReplaceFirst;
                                    }
                                    sbA0o.append(formatNsnUsingPattern(nationalSignificantNumber, phonemetadata$NumberFormat2, phoneNumberFormat3, null));
                                }
                                maybeAppendFormattedExtension(phonenumber$PhoneNumber, metadataForRegionOrCallingCode4, phoneNumberFormat3, sbA0o);
                                prefixNumberWithCountryCallingCode(i4, phoneNumberFormat3, sbA0o);
                                nationalSignificantNumber = sbA0o.toString();
                            }
                        }
                    }
                } else {
                    zIsValidNumberForRegion = false;
                    if (!zIsValidNumberForRegion) {
                    }
                }
            }
        } else {
            nationalSignificantNumber = format(phonenumber$PhoneNumber, PhoneNumberFormat.INTERNATIONAL).substring(1);
        }
        String str8 = phonenumber$PhoneNumber.rawInput_;
        if (nationalSignificantNumber != null && str8.length() > 0) {
            SimpleCharMap simpleCharMap = DIALLABLE_CHAR_MAPPINGS;
            if (!normalizeHelper(nationalSignificantNumber, simpleCharMap, true).equals(normalizeHelper(str8, simpleCharMap, true))) {
                return str8;
            }
        }
        return nationalSignificantNumber;
    }

    public int getCountryCodeForRegion(String str) {
        if (this.data.isValidRegionCode(str)) {
            return getCountryCodeForValidRegion(str);
        }
        Logger logger2 = logger;
        Level level = Level.WARNING;
        if (str == null) {
            str = StrictModeDI.empty;
        }
        logger2.log(level, AbstractC10760Rg.A0k("Invalid or missing region code (", str, ") provided."));
        return 0;
    }

    public int getLengthOfGeographicalAreaCode(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        Phonenumber$PhoneNumber phonenumber$PhoneNumber2;
        Phonemetadata$PhoneMetadata metadataForRegion = getMetadataForRegion(getRegionCodeForNumber(phonenumber$PhoneNumber));
        if (metadataForRegion != null && (metadataForRegion.hasNationalPrefix || phonenumber$PhoneNumber.italianLeadingZero_)) {
            Phonemetadata$PhoneMetadata metadataForRegionOrCallingCode = getMetadataForRegionOrCallingCode(phonenumber$PhoneNumber.countryCode_, getRegionCodeForNumber(phonenumber$PhoneNumber));
            PhoneNumberType numberTypeHelper = metadataForRegionOrCallingCode == null ? PhoneNumberType.UNKNOWN : getNumberTypeHelper(getNationalSignificantNumber(phonenumber$PhoneNumber), metadataForRegionOrCallingCode);
            if (numberTypeHelper == PhoneNumberType.FIXED_LINE || numberTypeHelper == PhoneNumberType.FIXED_LINE_OR_MOBILE) {
                if (phonenumber$PhoneNumber.hasExtension) {
                    phonenumber$PhoneNumber2 = new Phonenumber$PhoneNumber();
                    phonenumber$PhoneNumber2.mergeFrom(phonenumber$PhoneNumber);
                    phonenumber$PhoneNumber2.hasExtension = false;
                    phonenumber$PhoneNumber2.extension_ = "";
                } else {
                    phonenumber$PhoneNumber2 = phonenumber$PhoneNumber;
                }
                String str = format(phonenumber$PhoneNumber2, PhoneNumberFormat.INTERNATIONAL);
                Pattern patternCompile = LAZY_NON_DIGITS_PATTERN;
                if (patternCompile == null) {
                    patternCompile = Pattern.compile("(\\D+)", 0);
                }
                LAZY_NON_DIGITS_PATTERN = patternCompile;
                String[] strArrSplit = patternCompile.split(str);
                if (strArrSplit.length > 3) {
                    Phonemetadata$PhoneMetadata metadataForRegionOrCallingCode2 = getMetadataForRegionOrCallingCode(phonenumber$PhoneNumber.countryCode_, getRegionCodeForNumber(phonenumber$PhoneNumber));
                    if ((metadataForRegionOrCallingCode2 == null ? PhoneNumberType.UNKNOWN : getNumberTypeHelper(getNationalSignificantNumber(phonenumber$PhoneNumber), metadataForRegionOrCallingCode2)) == PhoneNumberType.MOBILE) {
                        int i = phonenumber$PhoneNumber.countryCode_;
                        if (!(i != 52 ? i != 54 ? "" : "9" : ConstantsKt.CAMERA_ID_BACK).equals("")) {
                            return strArrSplit[2].length() + strArrSplit[3].length();
                        }
                    }
                    return strArrSplit[2].length();
                }
            }
        }
        return 0;
    }

    public Phonemetadata$PhoneMetadata getMetadataForNonGeographicalRegion(int i) {
        synchronized (this.countryCodeToNonGeographicalMetadataMap) {
            if (Arrays.binarySearch(PhoneNumberUtilData.CountryCallingCodeToRegionCodeTable.COUNTRY_CALLING_CODE_KEY_COLUMN, (short) i) < 0) {
                return null;
            }
            Map map = this.countryCodeToNonGeographicalMetadataMap;
            Integer numValueOf = Integer.valueOf(i);
            if (!map.containsKey(numValueOf)) {
                loadMetadataFromFile(this.currentFilePrefix, "001", i, this.metadataLoader);
            }
            return (Phonemetadata$PhoneMetadata) this.countryCodeToNonGeographicalMetadataMap.get(numValueOf);
        }
    }

    public Phonemetadata$PhoneMetadata getMetadataForRegion(String str) {
        if (!this.data.isValidRegionCode(str)) {
            return null;
        }
        synchronized (this.regionToMetadataMap) {
            if (!this.regionToMetadataMap.containsKey(str)) {
                loadMetadataFromFile(this.currentFilePrefix, str, 0, this.metadataLoader);
            }
        }
        return (Phonemetadata$PhoneMetadata) this.regionToMetadataMap.get(str);
    }

    public String getNationalSignificantNumber(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        StringBuilder sb = new StringBuilder();
        if (phonenumber$PhoneNumber.italianLeadingZero_) {
            char[] cArr = new char[phonenumber$PhoneNumber.numberOfLeadingZeros_];
            Arrays.fill(cArr, '0');
            sb.append(new String(cArr));
        }
        sb.append(phonenumber$PhoneNumber.nationalNumber_);
        return sb.toString();
    }

    public String getRegionCodeForNumber(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        int i = phonenumber$PhoneNumber.countryCode_;
        List regionCodesForCountryCallingCode = this.data.getRegionCodesForCountryCallingCode(i);
        if (regionCodesForCountryCallingCode == null) {
            logger.log(Level.WARNING, AbstractC10760Rg.A0F(i, "Missing/invalid country_code (", ") for number ", getNationalSignificantNumber(phonenumber$PhoneNumber)));
            return null;
        }
        if (regionCodesForCountryCallingCode.size() == 1) {
            return (String) C18N.A0p(regionCodesForCountryCallingCode);
        }
        String nationalSignificantNumber = getNationalSignificantNumber(phonenumber$PhoneNumber);
        Iterator it = regionCodesForCountryCallingCode.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            Phonemetadata$PhoneMetadata metadataForRegion = getMetadataForRegion(strA0h);
            if (metadataForRegion.hasLeadingDigits) {
                if (this.regexCache.getPatternForRegex(metadataForRegion.leadingDigits_).matcher(nationalSignificantNumber).lookingAt()) {
                    return strA0h;
                }
            } else if (getNumberTypeHelper(nationalSignificantNumber, metadataForRegion) != PhoneNumberType.UNKNOWN) {
                return strA0h;
            }
        }
        return null;
    }

    public MatchType isNumberMatch(Phonenumber$PhoneNumber phonenumber$PhoneNumber, Phonenumber$PhoneNumber phonenumber$PhoneNumber2) {
        Phonenumber$PhoneNumber phonenumber$PhoneNumber3 = new Phonenumber$PhoneNumber();
        phonenumber$PhoneNumber3.mergeFrom(phonenumber$PhoneNumber);
        Phonenumber$PhoneNumber phonenumber$PhoneNumber4 = new Phonenumber$PhoneNumber();
        phonenumber$PhoneNumber4.mergeFrom(phonenumber$PhoneNumber2);
        phonenumber$PhoneNumber3.hasRawInput = false;
        phonenumber$PhoneNumber3.rawInput_ = "";
        phonenumber$PhoneNumber3.hasCountryCodeSource = false;
        Phonenumber$PhoneNumber.CountryCodeSource countryCodeSource = Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_PLUS_SIGN;
        phonenumber$PhoneNumber3.countryCodeSource_ = countryCodeSource;
        phonenumber$PhoneNumber3.hasPreferredDomesticCarrierCode = false;
        phonenumber$PhoneNumber3.preferredDomesticCarrierCode_ = "";
        phonenumber$PhoneNumber4.hasRawInput = false;
        phonenumber$PhoneNumber4.rawInput_ = "";
        phonenumber$PhoneNumber4.hasCountryCodeSource = false;
        phonenumber$PhoneNumber4.countryCodeSource_ = countryCodeSource;
        phonenumber$PhoneNumber4.hasPreferredDomesticCarrierCode = false;
        phonenumber$PhoneNumber4.preferredDomesticCarrierCode_ = "";
        if (phonenumber$PhoneNumber3.hasExtension && phonenumber$PhoneNumber3.extension_.length() == 0) {
            phonenumber$PhoneNumber3.hasExtension = false;
            phonenumber$PhoneNumber3.extension_ = "";
        }
        boolean z = phonenumber$PhoneNumber4.hasExtension;
        if (z && phonenumber$PhoneNumber4.extension_.length() == 0) {
            phonenumber$PhoneNumber4.hasExtension = false;
            z = false;
            phonenumber$PhoneNumber4.extension_ = "";
        }
        if (!phonenumber$PhoneNumber3.hasExtension || !z || phonenumber$PhoneNumber3.extension_.equals(phonenumber$PhoneNumber4.extension_)) {
            int i = phonenumber$PhoneNumber3.countryCode_;
            int i2 = phonenumber$PhoneNumber4.countryCode_;
            if (i == 0 || i2 == 0) {
                phonenumber$PhoneNumber3.hasCountryCode = true;
                phonenumber$PhoneNumber3.countryCode_ = i2;
                if (phonenumber$PhoneNumber3.exactlySameAs(phonenumber$PhoneNumber4)) {
                    return MatchType.NSN_MATCH;
                }
            } else {
                if (phonenumber$PhoneNumber3.exactlySameAs(phonenumber$PhoneNumber4)) {
                    return MatchType.EXACT_MATCH;
                }
                if (i == i2) {
                }
            }
            String strValueOf = String.valueOf(phonenumber$PhoneNumber3.nationalNumber_);
            String strValueOf2 = String.valueOf(phonenumber$PhoneNumber4.nationalNumber_);
            if (strValueOf.endsWith(strValueOf2) || strValueOf2.endsWith(strValueOf)) {
                return MatchType.SHORT_NSN_MATCH;
            }
        }
        return MatchType.NO_MATCH;
    }

    public boolean isNumberMatchingDesc(String str, Phonemetadata$PhoneNumberDesc phonemetadata$PhoneNumberDesc) {
        return C18O.A1V(str, this.regexCache.getPatternForRegex(phonemetadata$PhoneNumberDesc.possibleNumberPattern_)) && this.regexCache.getPatternForRegex(phonemetadata$PhoneNumberDesc.nationalNumberPattern_).matcher(str).matches();
    }

    public boolean isPossibleNumber(Phonenumber$PhoneNumber phonenumber$PhoneNumber) {
        String nationalSignificantNumber = getNationalSignificantNumber(phonenumber$PhoneNumber);
        int i = phonenumber$PhoneNumber.countryCode_;
        return (Arrays.binarySearch(PhoneNumberUtilData.CountryCallingCodeToRegionCodeTable.COUNTRY_CALLING_CODE_KEY_COLUMN, (short) i) >= 0 ? testNumberLengthAgainstPattern(this.regexCache.getPatternForRegex(getMetadataForRegionOrCallingCode(i, this.data.getRegionCodeForCountryCallingCode(i)).generalDesc_.possibleNumberPattern_), nationalSignificantNumber) : ValidationResult.INVALID_COUNTRY_CODE) == ValidationResult.IS_POSSIBLE;
    }

    public boolean isValidNumberForRegion(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str) {
        int i = phonenumber$PhoneNumber.countryCode_;
        Phonemetadata$PhoneMetadata metadataForRegionOrCallingCode = getMetadataForRegionOrCallingCode(i, str);
        return metadataForRegionOrCallingCode != null && ("001".equals(str) || i == getCountryCodeForValidRegion(str)) && getNumberTypeHelper(getNationalSignificantNumber(phonenumber$PhoneNumber), metadataForRegionOrCallingCode) != PhoneNumberType.UNKNOWN;
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x006e: INVOKE 
      (r1v1 ?? I:java.util.logging.Logger)
      (r0v4 ?? I:java.util.logging.Level)
      (r7 I:java.lang.String)
      (r2 I:java.lang.Throwable)
     VIRTUAL call: java.util.logging.Logger.log(java.util.logging.Level, java.lang.String, java.lang.Throwable):void A[Catch: all -> 0x0071, MD:(java.util.logging.Level, java.lang.String, java.lang.Throwable):void (c), TRY_LEAVE], block:B:75:0x006a */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0065: INVOKE (r8 I:java.io.InputStream) VIRTUAL call: java.io.InputStream.close():void A[Catch: IOException -> 0x0069, all -> 0x0071, MD:():void throws java.io.IOException (c), TRY_ENTER], block:B:73:0x0065 */
    public void loadMetadataFromFile(String str, String str2, int i, MetadataLoader metadataLoader) {
        String strLog;
        InputStream inputStreamClose;
        ArrayList arrayList;
        boolean zEquals = "001".equals(str2);
        String strA0x = AbstractC10760Rg.A0x("libphone_data/", str, "_", zEquals ? String.valueOf(i) : str2);
        InputStream inputStreamLoadMetadata = metadataLoader.loadMetadata(strA0x);
        if (inputStreamLoadMetadata == null) {
            logger.log(Level.SEVERE, AbstractC10760Rg.A0Z("missing metadata: ", strA0x));
            throw C18O.A0W("missing metadata: ", strA0x);
        }
        try {
            try {
                try {
                    ObjectInputStream objectInputStream = new ObjectInputStream(inputStreamLoadMetadata);
                    arrayList = new ArrayList();
                    try {
                        try {
                            int i2 = objectInputStream.readInt();
                            for (int i3 = 0; i3 < i2; i3++) {
                                Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata = new Phonemetadata$PhoneMetadata();
                                phonemetadata$PhoneMetadata.readExternal(objectInputStream);
                                arrayList.add(phonemetadata$PhoneMetadata);
                            }
                            try {
                                objectInputStream.close();
                            } catch (IOException e) {
                                logger.log(Level.WARNING, "error closing input stream (ignored)", (Throwable) e);
                            }
                        } catch (IOException e2) {
                            Logger logger2 = logger;
                            Level level = Level.WARNING;
                            logger2.log(level, "error reading input (ignored)", (Throwable) e2);
                            try {
                                objectInputStream.close();
                            } catch (IOException e3) {
                                logger2.log(level, "error closing input stream (ignored)", (Throwable) e3);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                } catch (IOException e4) {
                    logger.log(Level.SEVERE, AbstractC10760Rg.A0Z("cannot load/parse metadata: ", strA0x), (Throwable) e4);
                    throw C18N.A0r(AbstractC10760Rg.A0Z("cannot load/parse metadata: ", strA0x), e4);
                }
            } catch (Throwable unused2) {
                inputStreamClose.close();
            }
        } catch (IOException e5) {
            logger.log(Level.WARNING, strLog, (Throwable) e5);
        }
        if (arrayList.isEmpty()) {
            logger.log(Level.SEVERE, AbstractC10760Rg.A0Z("empty metadata: ", strA0x));
            throw C18O.A0W("empty metadata: ", strA0x);
        }
        if (arrayList.size() > 1) {
            logger.log(Level.WARNING, AbstractC10760Rg.A0Z("invalid metadata (too many entries): ", strA0x));
        }
        Object obj = arrayList.get(0);
        if (zEquals) {
            this.countryCodeToNonGeographicalMetadataMap.put(Integer.valueOf(i), obj);
        } else {
            this.regionToMetadataMap.put(str2, obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int maybeExtractCountryCode(String str, Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata, StringBuilder sb, boolean z, Phonenumber$PhoneNumber phonenumber$PhoneNumber) throws NumberFormatException, NumberParseException {
        Phonenumber$PhoneNumber.CountryCodeSource countryCodeSource;
        int iExtractCountryCode;
        if (str.length() != 0) {
            StringBuilder sb2 = new StringBuilder(str);
            String str2 = phonemetadata$PhoneMetadata != null ? phonemetadata$PhoneMetadata.internationalPrefix_ : "NonMatch";
            if (sb2.length() != 0) {
                Pattern patternCompile = LAZY_PLUS_CHARS_PATTERN;
                if (patternCompile == null) {
                    patternCompile = Pattern.compile("[+\uff0b]+", 0);
                }
                LAZY_PLUS_CHARS_PATTERN = patternCompile;
                Matcher matcher = patternCompile.matcher(sb2);
                if (matcher.lookingAt()) {
                    sb2.delete(0, matcher.end());
                    normalize(sb2);
                    countryCodeSource = Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_PLUS_SIGN;
                } else {
                    Pattern patternForRegex = this.regexCache.getPatternForRegex(str2);
                    normalize(sb2);
                    Matcher matcher2 = patternForRegex.matcher(sb2);
                    if (matcher2.lookingAt()) {
                        int iEnd = matcher2.end();
                        Pattern patternCompile2 = LAZY_CAPTURING_DIGIT_PATTERN;
                        if (patternCompile2 == null) {
                            patternCompile2 = Pattern.compile("(\\p{Nd})", 0);
                        }
                        LAZY_CAPTURING_DIGIT_PATTERN = patternCompile2;
                        Matcher matcher3 = patternCompile2.matcher(sb2.substring(iEnd));
                        if (!matcher3.find() || !normalizeDigitsOnly(matcher3.group(1)).equals(ConstantsKt.CAMERA_ID_FRONT)) {
                            sb2.delete(0, iEnd);
                            countryCodeSource = Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITH_IDD;
                        }
                    }
                }
                if (z) {
                }
                if (countryCodeSource != Phonenumber$PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY) {
                }
                phonenumber$PhoneNumber.hasCountryCode = true;
                phonenumber$PhoneNumber.countryCode_ = iExtractCountryCode;
                return iExtractCountryCode;
            }
            countryCodeSource = Phonenumber$PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY;
            if (z) {
                phonenumber$PhoneNumber.hasCountryCodeSource = true;
                phonenumber$PhoneNumber.countryCodeSource_ = countryCodeSource;
            }
            if (countryCodeSource != Phonenumber$PhoneNumber.CountryCodeSource.FROM_DEFAULT_COUNTRY) {
                if (phonemetadata$PhoneMetadata != null) {
                    iExtractCountryCode = phonemetadata$PhoneMetadata.countryCode_;
                    String strValueOf = String.valueOf(iExtractCountryCode);
                    String string = sb2.toString();
                    if (string.startsWith(strValueOf)) {
                        StringBuilder sb3 = new StringBuilder(string.substring(strValueOf.length()));
                        Phonemetadata$PhoneNumberDesc phonemetadata$PhoneNumberDesc = phonemetadata$PhoneMetadata.generalDesc_;
                        Pattern patternForRegex2 = this.regexCache.getPatternForRegex(phonemetadata$PhoneNumberDesc.nationalNumberPattern_);
                        maybeStripNationalPrefixAndCarrierCode(sb3, phonemetadata$PhoneMetadata, null);
                        Pattern patternForRegex3 = this.regexCache.getPatternForRegex(phonemetadata$PhoneNumberDesc.possibleNumberPattern_);
                        if ((!patternForRegex2.matcher(sb2).matches() && patternForRegex2.matcher(sb3).matches()) || testNumberLengthAgainstPattern(patternForRegex3, sb2.toString()) == ValidationResult.TOO_LONG) {
                            sb.append((CharSequence) sb3);
                            if (z) {
                                Phonenumber$PhoneNumber.CountryCodeSource countryCodeSource2 = Phonenumber$PhoneNumber.CountryCodeSource.FROM_NUMBER_WITHOUT_PLUS_SIGN;
                                phonenumber$PhoneNumber.hasCountryCodeSource = true;
                                phonenumber$PhoneNumber.countryCodeSource_ = countryCodeSource2;
                            }
                        }
                    }
                }
                phonenumber$PhoneNumber.hasCountryCode = true;
                phonenumber$PhoneNumber.countryCode_ = 0;
            } else {
                if (sb2.length() <= 2) {
                    throw new NumberParseException(NumberParseException.ErrorType.TOO_SHORT_AFTER_IDD, "Phone number had an IDD, but after this was not long enough to be a viable phone number.");
                }
                iExtractCountryCode = extractCountryCode(sb2, sb);
                if (iExtractCountryCode == 0) {
                    throw new NumberParseException(NumberParseException.ErrorType.INVALID_COUNTRY_CODE, "Country calling code supplied was not recognised.");
                }
            }
            phonenumber$PhoneNumber.hasCountryCode = true;
            phonenumber$PhoneNumber.countryCode_ = iExtractCountryCode;
            return iExtractCountryCode;
        }
        return 0;
    }

    public boolean maybeStripNationalPrefixAndCarrierCode(StringBuilder sb, Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata, StringBuilder sb2) {
        int length = sb.length();
        String str = phonemetadata$PhoneMetadata.nationalPrefixForParsing_;
        if (length != 0 && str.length() != 0) {
            Matcher matcher = this.regexCache.getPatternForRegex(str).matcher(sb);
            if (matcher.lookingAt()) {
                Pattern patternForRegex = this.regexCache.getPatternForRegex(phonemetadata$PhoneMetadata.generalDesc_.nationalNumberPattern_);
                boolean zMatches = patternForRegex.matcher(sb).matches();
                int iGroupCount = matcher.groupCount();
                String str2 = phonemetadata$PhoneMetadata.nationalPrefixTransformRule_;
                if (str2 == null || str2.length() == 0 || matcher.group(iGroupCount) == null) {
                    if (zMatches && !C18O.A1V(sb.substring(matcher.end()), patternForRegex)) {
                        return false;
                    }
                    if (sb2 != null && iGroupCount > 0 && matcher.group(iGroupCount) != null) {
                        sb2.append(matcher.group(1));
                    }
                    sb.delete(0, matcher.end());
                    return true;
                }
                StringBuilder sb3 = new StringBuilder(sb);
                sb3.replace(0, length, matcher.replaceFirst(str2));
                if (!zMatches || C18O.A1V(sb3.toString(), patternForRegex)) {
                    if (sb2 != null && iGroupCount > 1) {
                        sb2.append(matcher.group(1));
                    }
                    sb.replace(0, sb.length(), sb3.toString());
                    return true;
                }
            }
        }
        return false;
    }

    public Phonenumber$PhoneNumber parse(String str, String str2) throws NumberFormatException, NumberParseException {
        Phonenumber$PhoneNumber phonenumber$PhoneNumber = new Phonenumber$PhoneNumber();
        parseHelper(str, str2, false, true, phonenumber$PhoneNumber);
        return phonenumber$PhoneNumber;
    }

    public Phonenumber$PhoneNumber parseAndKeepRawInput(String str, String str2) throws NumberFormatException, NumberParseException {
        Phonenumber$PhoneNumber phonenumber$PhoneNumber = new Phonenumber$PhoneNumber();
        parseHelper(str, str2, true, true, phonenumber$PhoneNumber);
        return phonenumber$PhoneNumber;
    }

    public MatchType isNumberMatch(Phonenumber$PhoneNumber phonenumber$PhoneNumber, String str) throws NumberFormatException {
        try {
            return isNumberMatch(phonenumber$PhoneNumber, parse(str, "ZZ"));
        } catch (NumberParseException e) {
            if (e.errorType == NumberParseException.ErrorType.INVALID_COUNTRY_CODE) {
                String regionCodeForCountryCallingCode = this.data.getRegionCodeForCountryCallingCode(phonenumber$PhoneNumber.countryCode_);
                try {
                    if (!regionCodeForCountryCallingCode.equals("ZZ")) {
                        MatchType matchTypeIsNumberMatch = isNumberMatch(phonenumber$PhoneNumber, parse(str, regionCodeForCountryCallingCode));
                        if (matchTypeIsNumberMatch == MatchType.EXACT_MATCH) {
                            return MatchType.NSN_MATCH;
                        }
                        return matchTypeIsNumberMatch;
                    }
                    Phonenumber$PhoneNumber phonenumber$PhoneNumber2 = new Phonenumber$PhoneNumber();
                    parseHelper(str, null, false, false, phonenumber$PhoneNumber2);
                    return isNumberMatch(phonenumber$PhoneNumber, phonenumber$PhoneNumber2);
                } catch (NumberParseException unused) {
                    return MatchType.NOT_A_NUMBER;
                }
            }
            return MatchType.NOT_A_NUMBER;
        }
    }
}
