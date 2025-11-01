package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.8YO */
/* loaded from: classes5.dex */
public final class C8YO {
    public final C273418w A00 = C273318u.A00(68572);

    public static final String A00(C181488gO c181488gO) {
        Message message = c181488gO.A03;
        if (message != null) {
            String str = message.A1g;
            if (str != null) {
                return str;
            }
            String str2 = message.A1q;
            if (str2 != null) {
                return str2;
            }
        }
        return String.valueOf(c181488gO.Auf());
    }

    public final boolean A01(Message message) {
        EnumC113145Sj enumC113145SjA00 = message.A0B().A00();
        if (enumC113145SjA00 != EnumC113145Sj.A09 && enumC113145SjA00 != EnumC113145Sj.A07 && enumC113145SjA00 != EnumC113145Sj.A08 && enumC113145SjA00 != EnumC113145Sj.A0A) {
            return false;
        }
        C273418w.A0G(this.A00);
        return C6X6.A00();
    }
}
