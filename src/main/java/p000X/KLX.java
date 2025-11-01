package p000X;

import android.text.Editable;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class KLX implements InterfaceC44392Kvv {
    public final /* synthetic */ String A00;

    public KLX(String str) {
        this.A00 = str;
    }

    @Override // p000X.InterfaceC44392Kvv
    public List AjT(Editable editable, JAE jae) {
        boolean zA0V = C24750yX.A0V(editable, jae);
        Pattern patternCompile = Pattern.compile(AbstractC10760Rg.A0k("(^", this.A00, "\\s)(.*?$)"), 8);
        int i = jae.A01;
        Matcher matcher = patternCompile.matcher(editable.subSequence(i, jae.A00));
        C09H c09hA1O = AbstractC16950jO.A1O();
        while (matcher.find()) {
            C18Q.A0a(c09hA1O, matcher, zA0V ? 1 : 0, i);
        }
        return AbstractC16950jO.A1P(c09hA1O);
    }
}
