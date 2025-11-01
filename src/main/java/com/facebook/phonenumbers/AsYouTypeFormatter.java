package com.facebook.phonenumbers;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44811L6q;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18O;

/* loaded from: classes9.dex */
public class AsYouTypeFormatter {
    public static final Pattern CHARACTER_CLASS_PATTERN;
    public static final Pattern DIGIT_PATTERN;
    public static final Pattern ELIGIBLE_FORMAT_PATTERN;
    public static final Phonemetadata$PhoneMetadata EMPTY_METADATA;
    public static final Pattern NATIONAL_PREFIX_SEPARATORS_PATTERN;
    public static final Pattern STANDALONE_DIGIT_PATTERN;
    public Phonemetadata$PhoneMetadata currentMetadata;
    public String defaultCountry;
    public Phonemetadata$PhoneMetadata defaultMetadata;
    public final PhoneNumberUtil phoneUtil;
    public String currentOutput = "";
    public StringBuilder formattingTemplate = AnonymousClass001.A0k();
    public String currentFormattingPattern = "";
    public StringBuilder accruedInput = AnonymousClass001.A0k();
    public StringBuilder accruedInputWithoutFormatting = AnonymousClass001.A0k();
    public boolean ableToFormat = true;
    public boolean inputHasFormatting = false;
    public boolean isCompleteNumber = false;
    public boolean isExpectingCountryCallingCode = false;
    public int lastMatchPosition = 0;
    public int originalPosition = 0;
    public int positionToRemember = 0;
    public StringBuilder prefixBeforeNationalNumber = AnonymousClass001.A0k();
    public boolean shouldAddSpaceAfterNationalPrefix = false;
    public String extractedNationalPrefix = "";
    public StringBuilder nationalNumber = AnonymousClass001.A0k();
    public List possibleFormats = AnonymousClass001.A0t();
    public RegexCache regexCache = new RegexCache(64);

    static {
        Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata = new Phonemetadata$PhoneMetadata();
        phonemetadata$PhoneMetadata.hasInternationalPrefix = true;
        phonemetadata$PhoneMetadata.internationalPrefix_ = "NA";
        EMPTY_METADATA = phonemetadata$PhoneMetadata;
        CHARACTER_CLASS_PATTERN = Pattern.compile("\\[([^\\[\\]])*\\]");
        STANDALONE_DIGIT_PATTERN = Pattern.compile("\\d(?=[^,}][^,}])");
        ELIGIBLE_FORMAT_PATTERN = Pattern.compile("[-x\u2010-\u2015\u2212\u30fc\uff0d-\uff0f \u00a0\u00ad\u200b\u2060\u3000()\uff08\uff09\uff3b\uff3d.\\[\\]/~\u2053\u223c\uff5e]*(\\$\\d[-x\u2010-\u2015\u2212\u30fc\uff0d-\uff0f \u00a0\u00ad\u200b\u2060\u3000()\uff08\uff09\uff3b\uff3d.\\[\\]/~\u2053\u223c\uff5e]*)+");
        NATIONAL_PREFIX_SEPARATORS_PATTERN = Pattern.compile("[- ]");
        DIGIT_PATTERN = Pattern.compile("\u2008");
    }

    public AsYouTypeFormatter(String str, PhoneNumberUtil phoneNumberUtil) {
        this.phoneUtil = phoneNumberUtil;
        this.defaultCountry = str;
        Phonemetadata$PhoneMetadata metadataForRegion = getMetadataForRegion(str);
        this.currentMetadata = metadataForRegion;
        this.defaultMetadata = metadataForRegion;
    }

    private String appendNationalNumber(String str) {
        StringBuilder sbA0k;
        StringBuilder sb = this.prefixBeforeNationalNumber;
        int length = sb.length();
        if (!this.shouldAddSpaceAfterNationalPrefix || length <= 0 || sb.charAt(length - 1) == ' ') {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append((Object) this.prefixBeforeNationalNumber);
        } else {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(new String(this.prefixBeforeNationalNumber));
            sbA0k.append(' ');
        }
        return AnonymousClass001.A0e(str, sbA0k);
    }

    private String attemptToChooseFormattingPattern() {
        Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata;
        List<Phonemetadata$NumberFormat> list;
        StringBuilder sb = this.nationalNumber;
        int length = sb.length();
        String string = sb.toString();
        if (length < 3) {
            return appendNationalNumber(string);
        }
        if (!this.isCompleteNumber || this.currentMetadata.intlNumberFormat_.size() <= 0) {
            phonemetadata$PhoneMetadata = this.currentMetadata;
            list = phonemetadata$PhoneMetadata.numberFormat_;
        } else {
            phonemetadata$PhoneMetadata = this.currentMetadata;
            list = phonemetadata$PhoneMetadata.intlNumberFormat_;
        }
        boolean z = phonemetadata$PhoneMetadata.hasNationalPrefix;
        for (Phonemetadata$NumberFormat phonemetadata$NumberFormat : list) {
            if (!z || this.isCompleteNumber || phonemetadata$NumberFormat.nationalPrefixOptionalWhenFormatting_ || PhoneNumberUtil.formattingRuleHasFirstGroupOnly(phonemetadata$NumberFormat.nationalPrefixFormattingRule_)) {
                if (C18O.A1V(phonemetadata$NumberFormat.format_, ELIGIBLE_FORMAT_PATTERN)) {
                    this.possibleFormats.add(phonemetadata$NumberFormat);
                }
            }
        }
        narrowDownPossibleFormats(string);
        String strAttemptToFormatAccruedDigits = attemptToFormatAccruedDigits();
        return strAttemptToFormatAccruedDigits.length() <= 0 ? maybeCreateNewTemplate() ? inputAccruedNationalNumber() : this.accruedInput.toString() : strAttemptToFormatAccruedDigits;
    }

    private boolean attemptToExtractCountryCallingCode() {
        StringBuilder sbA0k;
        int iExtractCountryCode;
        Phonemetadata$PhoneMetadata metadataForRegion;
        StringBuilder sb = this.nationalNumber;
        if (sb.length() == 0 || (iExtractCountryCode = this.phoneUtil.extractCountryCode(sb, (sbA0k = AnonymousClass001.A0k()))) == 0) {
            return false;
        }
        this.nationalNumber.setLength(0);
        this.nationalNumber.append((CharSequence) sbA0k);
        String regionCodeForCountryCallingCode = this.phoneUtil.data.getRegionCodeForCountryCallingCode(iExtractCountryCode);
        if (!"001".equals(regionCodeForCountryCallingCode)) {
            if (!regionCodeForCountryCallingCode.equals(this.defaultCountry)) {
                metadataForRegion = getMetadataForRegion(regionCodeForCountryCallingCode);
            }
            String string = Integer.toString(iExtractCountryCode);
            StringBuilder sb2 = this.prefixBeforeNationalNumber;
            sb2.append(string);
            sb2.append(' ');
            this.extractedNationalPrefix = "";
            return true;
        }
        metadataForRegion = this.phoneUtil.getMetadataForNonGeographicalRegion(iExtractCountryCode);
        this.currentMetadata = metadataForRegion;
        String string2 = Integer.toString(iExtractCountryCode);
        StringBuilder sb22 = this.prefixBeforeNationalNumber;
        sb22.append(string2);
        sb22.append(' ');
        this.extractedNationalPrefix = "";
        return true;
    }

    private boolean attemptToExtractIdd() {
        Matcher matcher = this.regexCache.getPatternForRegex(AbstractC10760Rg.A0Z("\\+|", this.currentMetadata.internationalPrefix_)).matcher(this.accruedInputWithoutFormatting);
        if (!matcher.lookingAt()) {
            return false;
        }
        this.isCompleteNumber = true;
        int iEnd = matcher.end();
        this.nationalNumber.setLength(0);
        this.nationalNumber.append(this.accruedInputWithoutFormatting.substring(iEnd));
        this.prefixBeforeNationalNumber.setLength(0);
        this.prefixBeforeNationalNumber.append(this.accruedInputWithoutFormatting.substring(0, iEnd));
        if (this.accruedInputWithoutFormatting.charAt(0) != '+') {
            this.prefixBeforeNationalNumber.append(' ');
        }
        return true;
    }

    private Phonemetadata$PhoneMetadata getMetadataForRegion(String str) {
        Phonemetadata$PhoneMetadata metadataForRegion = this.phoneUtil.getMetadataForRegion(this.phoneUtil.data.getRegionCodeForCountryCallingCode(this.phoneUtil.getCountryCodeForRegion(str)));
        return metadataForRegion == null ? EMPTY_METADATA : metadataForRegion;
    }

    private String inputAccruedNationalNumber() {
        StringBuilder sb;
        String strInputDigitHelper;
        int length = this.nationalNumber.length();
        if (length > 0) {
            int i = 0;
            do {
                strInputDigitHelper = inputDigitHelper(this.nationalNumber.charAt(i));
                i++;
            } while (i < length);
            if (this.ableToFormat) {
                return appendNationalNumber(strInputDigitHelper);
            }
            sb = this.accruedInput;
        } else {
            sb = this.prefixBeforeNationalNumber;
        }
        return sb.toString();
    }

    private String inputDigitHelper(char c) {
        Matcher matcher = DIGIT_PATTERN.matcher(this.formattingTemplate);
        if (!matcher.find(this.lastMatchPosition)) {
            if (this.possibleFormats.size() == 1) {
                this.ableToFormat = false;
            }
            this.currentFormattingPattern = "";
            return this.accruedInput.toString();
        }
        String strReplaceFirst = matcher.replaceFirst(Character.toString(c));
        this.formattingTemplate.replace(0, strReplaceFirst.length(), strReplaceFirst);
        int iStart = matcher.start();
        this.lastMatchPosition = iStart;
        return this.formattingTemplate.substring(0, iStart + 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (attemptToExtractCountryCallingCode() != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String inputDigitWithOptionToRememberPosition(char c, boolean z) {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3 = this.accruedInput;
        sb3.append(c);
        if (z) {
            this.originalPosition = sb3.length();
        }
        boolean z2 = true;
        if (!Character.isDigit(c)) {
            if (this.accruedInput.length() != 1) {
                z2 = false;
            } else {
                Pattern patternCompile = PhoneNumberUtil.LAZY_PLUS_CHARS_PATTERN;
                if (patternCompile == null) {
                    patternCompile = Pattern.compile("[+\uff0b]+", 0);
                }
                PhoneNumberUtil.LAZY_PLUS_CHARS_PATTERN = patternCompile;
                if (!C18O.A1V(Character.toString(c), patternCompile)) {
                }
            }
        }
        if (z2) {
            if (c == '+') {
                sb2 = this.accruedInputWithoutFormatting;
                sb = sb2;
            } else {
                c = Character.forDigit(Character.digit(c, 10), 10);
                sb = this.accruedInputWithoutFormatting;
                sb.append(c);
                sb2 = this.nationalNumber;
            }
            sb2.append(c);
            if (z) {
                this.positionToRemember = sb.length();
            }
        } else {
            this.ableToFormat = false;
            this.inputHasFormatting = true;
        }
        if (this.ableToFormat) {
            int length = this.accruedInputWithoutFormatting.length();
            if (length != 0 && length != 1 && length != 2) {
                if (length == 3) {
                    if (!attemptToExtractIdd()) {
                        this.extractedNationalPrefix = removeNationalPrefixFromNationalNumber();
                        return attemptToChooseFormattingPattern();
                    }
                    this.isExpectingCountryCallingCode = true;
                }
                if (this.isExpectingCountryCallingCode) {
                    if (attemptToExtractCountryCallingCode()) {
                        this.isExpectingCountryCallingCode = false;
                    }
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append((Object) this.prefixBeforeNationalNumber);
                    AnonymousClass001.A1H(sbA0k, this.nationalNumber);
                    return sbA0k.toString();
                }
                if (this.possibleFormats.size() <= 0) {
                    return attemptToChooseFormattingPattern();
                }
                String strInputDigitHelper = inputDigitHelper(c);
                String strAttemptToFormatAccruedDigits = attemptToFormatAccruedDigits();
                if (strAttemptToFormatAccruedDigits.length() > 0) {
                    return strAttemptToFormatAccruedDigits;
                }
                narrowDownPossibleFormats(this.nationalNumber.toString());
                if (maybeCreateNewTemplate()) {
                    return inputAccruedNationalNumber();
                }
                if (this.ableToFormat) {
                    return appendNationalNumber(strInputDigitHelper);
                }
            }
        } else if (!this.inputHasFormatting) {
            if (!attemptToExtractIdd()) {
                String str = this.extractedNationalPrefix;
                if (str.length() > 0) {
                    this.nationalNumber.insert(0, str);
                    this.prefixBeforeNationalNumber.setLength(this.prefixBeforeNationalNumber.lastIndexOf(this.extractedNationalPrefix));
                }
                if (!this.extractedNationalPrefix.equals(removeNationalPrefixFromNationalNumber())) {
                    this.prefixBeforeNationalNumber.append(' ');
                    this.ableToFormat = true;
                    this.isExpectingCountryCallingCode = false;
                    this.possibleFormats.clear();
                    return attemptToChooseFormattingPattern();
                }
            }
        }
        return this.accruedInput.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0094, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean maybeCreateNewTemplate() {
        Iterator it = this.possibleFormats.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.ableToFormat = false;
                break;
            }
            Phonemetadata$NumberFormat phonemetadata$NumberFormat = (Phonemetadata$NumberFormat) it.next();
            String str = phonemetadata$NumberFormat.pattern_;
            if (this.currentFormattingPattern.equals(str)) {
                break;
            }
            if (str.indexOf(124) == -1) {
                String strReplaceAll = STANDALONE_DIGIT_PATTERN.matcher(CHARACTER_CLASS_PATTERN.matcher(str).replaceAll("\\\\d")).replaceAll("\\\\d");
                this.formattingTemplate.setLength(0);
                String str2 = phonemetadata$NumberFormat.format_;
                Matcher matcher = this.regexCache.getPatternForRegex(strReplaceAll).matcher("999999999999999");
                matcher.find();
                String strGroup = matcher.group();
                String strReplaceAll2 = strGroup.length() < this.nationalNumber.length() ? "" : strGroup.replaceAll(strReplaceAll, str2).replaceAll("9", "\u2008");
                if (strReplaceAll2.length() > 0) {
                    this.formattingTemplate.append(strReplaceAll2);
                    this.currentFormattingPattern = str;
                    this.shouldAddSpaceAfterNationalPrefix = AbstractC44811L6q.A1Y(phonemetadata$NumberFormat.nationalPrefixFormattingRule_, NATIONAL_PREFIX_SEPARATORS_PATTERN);
                    this.lastMatchPosition = 0;
                    return true;
                }
            }
            it.remove();
        }
    }

    private void narrowDownPossibleFormats(String str) {
        int length = str.length() - 3;
        Iterator it = this.possibleFormats.iterator();
        while (it.hasNext()) {
            Phonemetadata$NumberFormat phonemetadata$NumberFormat = (Phonemetadata$NumberFormat) it.next();
            if (phonemetadata$NumberFormat.leadingDigitsPattern_.size() != 0) {
                if (!this.regexCache.getPatternForRegex(C18N.A0w(phonemetadata$NumberFormat.leadingDigitsPattern_, Math.min(length, AnonymousClass001.A05(phonemetadata$NumberFormat.leadingDigitsPattern_)))).matcher(str).lookingAt()) {
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String removeNationalPrefixFromNationalNumber() {
        boolean z = false;
        if (this.currentMetadata.countryCode_ == 1 && this.nationalNumber.charAt(0) == '1' && this.nationalNumber.charAt(1) != '0' && this.nationalNumber.charAt(1) != '1') {
            z = true;
        }
        int iEnd = 1;
        if (z) {
            StringBuilder sb = this.prefixBeforeNationalNumber;
            sb.append('1');
            sb.append(' ');
            this.isCompleteNumber = true;
        } else {
            Phonemetadata$PhoneMetadata phonemetadata$PhoneMetadata = this.currentMetadata;
            if (phonemetadata$PhoneMetadata.hasNationalPrefixForParsing) {
                Matcher matcher = this.regexCache.getPatternForRegex(phonemetadata$PhoneMetadata.nationalPrefixForParsing_).matcher(this.nationalNumber);
                if (!matcher.lookingAt() || matcher.end() <= 0) {
                    iEnd = 0;
                } else {
                    this.isCompleteNumber = true;
                    iEnd = matcher.end();
                    this.prefixBeforeNationalNumber.append(this.nationalNumber.substring(0, iEnd));
                }
            }
        }
        String strSubstring = this.nationalNumber.substring(0, iEnd);
        this.nationalNumber.delete(0, iEnd);
        return strSubstring;
    }

    public String attemptToFormatAccruedDigits() {
        for (Phonemetadata$NumberFormat phonemetadata$NumberFormat : this.possibleFormats) {
            Matcher matcher = this.regexCache.getPatternForRegex(phonemetadata$NumberFormat.pattern_).matcher(this.nationalNumber);
            if (matcher.matches()) {
                this.shouldAddSpaceAfterNationalPrefix = AbstractC44811L6q.A1Y(phonemetadata$NumberFormat.nationalPrefixFormattingRule_, NATIONAL_PREFIX_SEPARATORS_PATTERN);
                return appendNationalNumber(matcher.replaceAll(phonemetadata$NumberFormat.format_));
            }
        }
        return "";
    }

    public void clear() {
        this.currentOutput = "";
        this.accruedInput.setLength(0);
        this.accruedInputWithoutFormatting.setLength(0);
        this.formattingTemplate.setLength(0);
        this.lastMatchPosition = 0;
        this.currentFormattingPattern = "";
        this.prefixBeforeNationalNumber.setLength(0);
        this.extractedNationalPrefix = "";
        this.nationalNumber.setLength(0);
        this.ableToFormat = true;
        this.inputHasFormatting = false;
        this.positionToRemember = 0;
        this.originalPosition = 0;
        this.isCompleteNumber = false;
        this.isExpectingCountryCallingCode = false;
        this.possibleFormats.clear();
        this.shouldAddSpaceAfterNationalPrefix = false;
        if (this.currentMetadata.equals(this.defaultMetadata)) {
            return;
        }
        this.currentMetadata = getMetadataForRegion(this.defaultCountry);
    }

    public String inputDigit(char c) {
        String strInputDigitWithOptionToRememberPosition = inputDigitWithOptionToRememberPosition(c, false);
        this.currentOutput = strInputDigitWithOptionToRememberPosition;
        return strInputDigitWithOptionToRememberPosition;
    }

    public String inputDigitAndRememberPosition(char c) {
        String strInputDigitWithOptionToRememberPosition = inputDigitWithOptionToRememberPosition(c, true);
        this.currentOutput = strInputDigitWithOptionToRememberPosition;
        return strInputDigitWithOptionToRememberPosition;
    }
}
