package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.regex.Pattern;

/* renamed from: X.Ol7 */
/* loaded from: classes10.dex */
public final class C51155Ol7 {
    public static final Pattern A02;
    public final C273418w A01 = C273318u.A00(66216);
    public final C273418w A00 = C273518x.A00(66011);

    static {
        Pattern patternCompile = Pattern.compile("\\w+(_+\\w+)*");
        C24750yX.A0C(patternCompile);
        A02 = patternCompile;
    }

    private final InterfaceC09250Jq A00(String str, String str2, String str3, String str4, int i) {
        if (str2.length() <= 0) {
            throw AnonymousClass001.A0P("Originator should not be empty. Use class name is preferred.");
        }
        if (str.length() <= 0) {
            throw AnonymousClass001.A0P("Error category should not be empty. Choose a unique name connected with underscore. E.g. negative_video_duration");
        }
        String strA0b = AbstractC10760Rg.A0b(C24750yX.A04(str), str2, '@');
        ((C19p) C273418w.A0D(this.A00)).A02();
        if (C18O.A0w(AbstractC93744aC.A0r(C18O.A0k(C1CO.A03(), 72906399834702367L)), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0).contains(strA0b)) {
            return null;
        }
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(this.A01)).ACl(strA0b, i);
        interfaceC09250JqACl.A8c("session_id", str3);
        interfaceC09250JqACl.A8c("message", str4);
        return interfaceC09250JqACl;
    }

    public final InterfaceC09250Jq A01(String str, String str2) {
        return A04(str, str2, null, null);
    }

    public final InterfaceC09250Jq A02(String str, String str2, String str3) {
        return A04(str, str2, null, str3);
    }

    public final InterfaceC09250Jq A03(String str, String str2, String str3, String str4) {
        C24750yX.A0G(str2, 1);
        return A00(str, str2, str3, str4, 193596062);
    }

    public final InterfaceC09250Jq A04(String str, String str2, String str3, String str4) {
        C24750yX.A0I(str, str2);
        return A00(str, str2, str3, str4, 193604189);
    }
}
