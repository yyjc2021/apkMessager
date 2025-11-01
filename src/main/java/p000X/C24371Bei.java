package p000X;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bei, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24371Bei extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public HighlightsFeedContent A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iMin;
        DB4 db4 = DB4.A00;
        HighlightsFeedContent highlightsFeedContent = this.A02;
        if (!db4.A06(highlightsFeedContent)) {
            return null;
        }
        FbUserSession fbUserSession = this.A00;
        String str = highlightsFeedContent.A0P;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(str);
        String str2 = this.A02.A0Q;
        if (str2 != null && !AbstractC18130li.A0Q(str2)) {
            int i = 0;
            List listA0w = C18O.A0w(str2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            int iA00 = AbstractC066407c.A00(0, AnonymousClass001.A05(listA0w), 2);
            if (iA00 >= 0) {
                while (true) {
                    Integer numA0e = AbstractC18180ln.A0e(C18N.A0w(listA0w, i));
                    if (numA0e != null) {
                        int iIntValue = numA0e.intValue();
                        if (iIntValue < 0 || iIntValue >= spannableStringBuilderA0A.length()) {
                            listA0w.get(i);
                        } else {
                            if (i + 1 < listA0w.size()) {
                                Integer numA0e2 = AbstractC18180ln.A0e(C18N.A0w(listA0w, i + 1));
                                if (numA0e2 != null) {
                                    iMin = Math.min(numA0e2.intValue(), spannableStringBuilderA0A.length());
                                }
                            } else {
                                iMin = iIntValue + 1;
                            }
                            if (iMin <= iIntValue) {
                                AbstractC12100Xa.A0a(listA0w, i + 1);
                            } else {
                                spannableStringBuilderA0A.setSpan(new StyleSpan(1), iIntValue, iMin, 33);
                            }
                        }
                    }
                    if (i == iA00) {
                        break;
                    }
                    i += 2;
                }
            }
        }
        int i2 = this.A02.A01 == CLU.A08.value ? 5 : 7;
        MigColorScheme migColorScheme = this.A03;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        boolean zA1P = AnonymousClass001.A1P(highlightsFeedContent.A01, CLU.A0A.value);
        long jA06 = AbstractC165617oR.A06();
        AbstractC22361AkM.A0y(1, fbUserSession, migColorScheme, interfaceC187048r6);
        C9NW c9nw = new C9NW();
        c9nw.A02 = fbUserSession;
        c9nw.A05 = spannableStringBuilderA0A;
        c9nw.A00 = i2;
        c9nw.A04 = migColorScheme;
        c9nw.A03 = interfaceC187048r6;
        c9nw.A01 = jA06;
        c9nw.A06 = zA1P;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9nw;
    }
}
