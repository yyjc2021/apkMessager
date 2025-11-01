package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FN6 {
    public static final /* synthetic */ FN6[] A00;
    public static final FN6 A01;
    public final String serverValue;

    static {
        FN6 fn6A00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = fn6A00;
        FN6 fn6A002 = A00("ADDRESS_BOOK_SYNC", 1);
        FN6 fn6A003 = A00("ALOHA_AUTO_ADD", 2);
        FN6 fn6A004 = A00("ARMADILLO", 3);
        FN6 fn6A005 = A00("ARMADILLO_RTC", 4);
        FN6 fn6A006 = A00("AUTO_ADD_FOR_MESSENGER_ONLY", 5);
        FN6 fn6A007 = A00("AUTO_ADD_INSTAGRAM_MATCH_FLOW", 6);
        FN6 fn6A008 = A00("CONTACT_SUGGESTION", 7);
        FN6 fn6A009 = A00("DELAYED_PHONE_NUMBER_MATCH", 8);
        FN6 fn6A0010 = A00("DMA_INTEROP", 9);
        FN6 fn6A0011 = A00("FACEBOOK_FRIENDSHIP", 10);
        FN6 fn6A0012 = A00("INSTAGRAM", 11);
        FN6 fn6A0013 = A00("INSTAGRAM_THREAD_MIGRATION", 12);
        FN6 fn6A0014 = A00("INVITE_CONVERSION", 13);
        FN6 fn6A0015 = A00("MENTORSHIP_MATCH", 14);
        FN6 fn6A0016 = A00("MESSAGE_REQUEST", 15);
        FN6 fn6A0017 = A00("MESSAGE_REQUEST_ACCEPT", 16);
        FN6 fn6A0018 = A00("MESSAGE_SEND", 17);
        FN6 fn6A0019 = A00("MESSENGER", 18);
        FN6 fn6A0020 = A00("MESSENGER_FROM_USER_TO_USER_MIGRATION", 19);
        FN6 fn6A0021 = A00("MESSENGER_PHONE_CONNECTION", 20);
        FN6 fn6A0022 = A00("MSPLIT_IMPORTED", 21);
        FN6 fn6A0023 = A00("MSPLIT_IMPORTED_OTHER", 22);
        FN6 fn6A0024 = A00("NORMAL_ACCOUNT_ADD_CONTACTS_FLOW", 23);
        FN6 fn6A0025 = A00("PARENT_APPROVAL", 24);
        FN6 fn6A0026 = A00("PEOPLE_TAB", 25);
        FN6 fn6A0027 = A00(PaymentDetailChangeTypes$Companion.PHONE_NUMBER, 26);
        FN6[] fn6Arr = new FN6[33];
        System.arraycopy(new FN6[]{A00("RTC", 27), A00("SEARCH_ADD_CONTACT_FLOW", 28), A00("SINGLE_PHONE_NUMBER", 29), A00("TEST", 30), A00("THREADS_MESSAGE_SEND", 31), A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 32)}, C18O.A1X(new FN6[]{fn6A00, fn6A002, fn6A003, fn6A004, fn6A005, fn6A006, fn6A007, fn6A008, fn6A009, fn6A0010, fn6A0011, fn6A0012, fn6A0013, fn6A0014, fn6A0015, fn6A0016, fn6A0017, fn6A0018, fn6A0019, fn6A0020, fn6A0021, fn6A0022, fn6A0023, fn6A0024, fn6A0025, fn6A0026, fn6A0027}, fn6Arr) ? 1 : 0, fn6Arr, 27, 6);
        A00 = fn6Arr;
    }

    public FN6(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static FN6 A00(String str, int i) {
        return new FN6(str, i, str);
    }

    public static FN6 valueOf(String str) {
        return (FN6) Enum.valueOf(FN6.class, str);
    }

    public static FN6[] values() {
        return (FN6[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
