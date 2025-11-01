package p000X;

import android.text.Editable;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.2wD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64572wD implements InterfaceC89074Dj {

    /* renamed from: $t */
    public final int f276$t;

    public C64572wD(int i) {
        this.f276$t = i;
    }

    @Override // p000X.InterfaceC89074Dj
    public List AjS(Editable editable, C79573mr c79573mr) {
        C09H c09hA1O;
        switch (this.f276$t) {
            case 0:
                boolean zA0V = C24750yX.A0V(editable, c79573mr);
                Pattern patternCompile = Pattern.compile("(^ *[*-] ?)(.*?$)", 8);
                int i = c79573mr.A01;
                Matcher matcher = patternCompile.matcher(editable.subSequence(i, c79573mr.A00));
                c09hA1O = AbstractC16950jO.A1O();
                while (matcher.find()) {
                    C18Q.A0a(c09hA1O, matcher, zA0V ? 1 : 0, i);
                }
                break;
            case 1:
                boolean zA0V2 = C24750yX.A0V(editable, c79573mr);
                Pattern patternCompile2 = Pattern.compile("\\[([^\\]]+)\\]");
                Pattern patternCompile3 = Pattern.compile(".*\\(([^)]+)\\)");
                int i2 = c79573mr.A01;
                int i3 = c79573mr.A00;
                Matcher matcher2 = patternCompile2.matcher(editable.subSequence(i2, i3));
                Matcher matcher3 = patternCompile3.matcher(editable.subSequence(i2, i3));
                C24750yX.A0C(matcher3);
                c09hA1O = AbstractC16950jO.A1O();
                while (matcher3.find() && matcher2.find()) {
                    c09hA1O.add(new C79563mq((i2 + matcher2.start(zA0V2 ? 1 : 0)) - (zA0V2 ? 1 : 0), i2 + matcher2.start(zA0V2 ? 1 : 0)));
                    c09hA1O.add(new C79563mq(i2 + matcher2.end(zA0V2 ? 1 : 0), matcher2.end(zA0V2 ? 1 : 0) + i2 + 1));
                    c09hA1O.add(new C79563mq((i2 + matcher3.start(zA0V2 ? 1 : 0)) - (zA0V2 ? 1 : 0), matcher3.end(zA0V2 ? 1 : 0) + i2 + 1));
                }
                break;
            case 2:
                boolean zA0V3 = C24750yX.A0V(editable, c79573mr);
                Pattern patternCompile4 = Pattern.compile("(^> ?)(.*?$)", 8);
                int i4 = c79573mr.A01;
                Matcher matcher4 = patternCompile4.matcher(editable.subSequence(i4, c79573mr.A00));
                c09hA1O = AbstractC16950jO.A1O();
                while (matcher4.find()) {
                    C18Q.A0a(c09hA1O, matcher4, zA0V3 ? 1 : 0, i4);
                }
                break;
            case 3:
                boolean zA0V4 = C24750yX.A0V(editable, c79573mr);
                Pattern patternCompile5 = Pattern.compile("(^ *([1-9][0-9]?)\\.\\s ?)(.*?$)", 8);
                int i5 = c79573mr.A01;
                Matcher matcher5 = patternCompile5.matcher(editable.subSequence(i5, c79573mr.A00));
                c09hA1O = AbstractC16950jO.A1O();
                while (matcher5.find()) {
                    C18Q.A0a(c09hA1O, matcher5, zA0V4 ? 1 : 0, i5);
                }
                break;
            case 4:
                boolean zA0V5 = C24750yX.A0V(editable, c79573mr);
                Pattern patternCompile6 = Pattern.compile("(^([1-9][0-9]?)\\.\\s ?)(.*?$)", 8);
                int i6 = c79573mr.A01;
                Matcher matcher6 = patternCompile6.matcher(editable.subSequence(i6, c79573mr.A00));
                c09hA1O = AbstractC16950jO.A1O();
                while (matcher6.find()) {
                    C18Q.A0a(c09hA1O, matcher6, zA0V5 ? 1 : 0, i6);
                }
                break;
            default:
                return null;
        }
        return AbstractC16950jO.A1P(c09hA1O);
    }
}
