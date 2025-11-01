package p000X;

import com.facebook.xapp.messaging.composer.autocomplete.event.SuggestionEvent;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CXV {
    public C15490fM A00;
    public C26141CTs A01;
    public C27259CrX A02;
    public C137236bs A03;
    public ListenableFuture A04;
    public String A05;
    public List A06;

    public final String A00(String str) {
        String str2;
        C24750yX.A0G(str, 1);
        C27259CrX c27259CrX = this.A02;
        if (c27259CrX != null && C24750yX.A0W(c27259CrX.A01, 1, str)) {
            String strA0D = AbstractC18130li.A0D(c27259CrX.A01, str);
            for (C31728ErT c31728ErT : c27259CrX.A02) {
                if (c31728ErT != null && (str2 = c31728ErT.A01) != null && C24750yX.A0W(strA0D, 1, str2) && str2.length() > strA0D.length()) {
                    return AbstractC18130li.A0D(strA0D, str2);
                }
            }
        }
        C27259CrX c27259CrX2 = (C27259CrX) this.A00.A00(str);
        if (c27259CrX2 == null) {
            return null;
        }
        this.A02 = c27259CrX2;
        List list = c27259CrX2.A02;
        if (AbstractC12100Xa.A0V(list) != null) {
            C137236bs c137236bs = this.A03;
            C31728ErT c31728ErT2 = (C31728ErT) AbstractC12100Xa.A0V(list);
            String str3 = c31728ErT2 != null ? c31728ErT2.A01 : null;
            BTM btm = c27259CrX2.A00;
            SuggestionEvent suggestionEvent = new SuggestionEvent();
            suggestionEvent.A01 = str;
            suggestionEvent.A02 = str3;
            suggestionEvent.A00 = btm;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, suggestionEvent);
        }
        C31728ErT c31728ErT3 = (C31728ErT) AbstractC12100Xa.A0V(list);
        if (c31728ErT3 != null) {
            return c31728ErT3.A01;
        }
        return null;
    }
}
