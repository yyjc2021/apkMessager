package p000X;

import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes7.dex */
public final class GFA {
    public static final void A00(String str, String str2, String str3, long j, long j2, boolean z) {
        int i;
        C18O.A1M(str, 2, str2);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "ls_montage_click");
        ERE ere = new ERE();
        if (EnumC118355hZ.A04.equals(str2)) {
            i = 2;
        } else {
            i = 1;
            if (EnumC118355hZ.A02.equals(str2)) {
                i = 3;
            }
        }
        AbstractC165607oQ.A1I(ere, TraceFieldType.ContentType, i);
        ere.A07("montage_thread_fbid", str3);
        AbstractC165607oQ.A1I(ere, "read_entry_point", 12);
        ere.A07(TraceFieldType.RequestID, "");
        AbstractC165607oQ.A1I(ere, "story_source", 1);
        ere.A07("sender_fbtype", "28790");
        AbstractC165607oQ.A1I(ere, "account_link_type", z ? 1 : 2);
        ERD erd = new ERD();
        erd.A07("id", str);
        erd.A06("sender_id", Long.valueOf(j2));
        EU3 eu3 = new EU3();
        ECG.A1E(eu3, "id", j);
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7h(ere, "story");
            c62112rgA0A.A7h(erd, "msg");
            c62112rgA0A.A7h(eu3, "owner");
            c62112rgA0A.Beo();
        }
    }
}
