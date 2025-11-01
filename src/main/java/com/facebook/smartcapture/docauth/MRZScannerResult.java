package com.facebook.smartcapture.docauth;

import android.content.Intent;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class MRZScannerResult {
    public static final Companion Companion = new Companion();
    public static final String RESULT_MRZ_DATE_OF_BIRTH = "MRZ_DATE_OF_BIRTH";
    public static final String RESULT_MRZ_DOCUMENT_NUMBER = "MRZ_DOCUMENT_NUMBER";
    public static final String RESULT_MRZ_EXPIRY_DATE = "MRZ_EXPIRY_DATE";
    public final String dateOfBirth;
    public final String documentNumber;
    public final String expiryDate;
    public final boolean isFound;

    public /* synthetic */ MRZScannerResult(boolean z, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }

    public static final String getDebugReadableFormat(String str, String str2, String str3) {
        return Companion.getDebugReadableFormat(str, str2, str3);
    }

    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final String getDisplayFormat() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String str = this.documentNumber;
        if (str == null) {
            str = "N/A";
        }
        AbstractC93764aE.A17("Document: ", str, sbA0k);
        String str2 = this.dateOfBirth;
        if (str2 != null) {
            AbstractC93764aE.A17("\nBirth: ", str2, sbA0k);
        }
        String str3 = this.expiryDate;
        if (str3 != null) {
            AbstractC93764aE.A17("\nExpiry: ", str3, sbA0k);
        }
        return C24750yX.A03(sbA0k);
    }

    public final String getDocumentNumber() {
        return this.documentNumber;
    }

    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public final boolean isFound() {
        return this.isFound;
    }

    public final boolean isInvalid() {
        return !this.isFound || this.documentNumber == null || this.dateOfBirth == null || this.expiryDate == null;
    }

    public String toString() {
        String str = String.format(Locale.US, "Found: %b\n%s", Arrays.copyOf(new Object[]{Boolean.valueOf(this.isFound), Companion.getDebugReadableFormat(this.documentNumber, this.dateOfBirth, this.expiryDate)}, 2));
        C24750yX.A0C(str);
        return str;
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final MRZScannerResult fromIntent(Intent intent) {
            C24750yX.A0G(intent, 0);
            return new MRZScannerResult(true, intent.getStringExtra(MRZScannerResult.RESULT_MRZ_DOCUMENT_NUMBER), intent.getStringExtra(MRZScannerResult.RESULT_MRZ_DATE_OF_BIRTH), intent.getStringExtra(MRZScannerResult.RESULT_MRZ_EXPIRY_DATE));
        }

        public final String getDebugReadableFormat(String str, String str2, String str3) {
            Locale locale = Locale.US;
            if (str == null) {
                str = "N/A";
            }
            if (str2 == null) {
                str2 = "N/A";
            }
            if (str3 == null) {
                str3 = "N/A";
            }
            String str4 = String.format(locale, "Document: %s\nBirth: %s\nExpiry: %s", Arrays.copyOf(new Object[]{str, str2, str3}, 3));
            C24750yX.A0C(str4);
            return str4;
        }

        public Companion() {
        }

        public final String getDebugReadableFormat(Intent intent) {
            C24750yX.A0G(intent, 0);
            return getDebugReadableFormat(intent.getStringExtra(MRZScannerResult.RESULT_MRZ_DOCUMENT_NUMBER), intent.getStringExtra(MRZScannerResult.RESULT_MRZ_DATE_OF_BIRTH), intent.getStringExtra(MRZScannerResult.RESULT_MRZ_EXPIRY_DATE));
        }
    }

    public MRZScannerResult(boolean z, String str, String str2, String str3) {
        this.isFound = z;
        this.documentNumber = str;
        this.dateOfBirth = str2;
        this.expiryDate = str3;
    }

    public static final String getDebugReadableFormat(Intent intent) {
        return Companion.getDebugReadableFormat(intent);
    }
}
