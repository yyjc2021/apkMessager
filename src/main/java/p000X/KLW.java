package p000X;

import android.text.Editable;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class KLW implements InterfaceC44392Kvv {

    /* renamed from: $t */
    public final int f2455$t;

    public KLW(int i) {
        this.f2455$t = i;
    }

    @Override // p000X.InterfaceC44392Kvv
    public List AjT(Editable editable, JAE jae) {
        C09H c09hA1O;
        switch (this.f2455$t) {
            case 0:
                return jae.A03;
            case 1:
                boolean zA0V = C24750yX.A0V(editable, jae);
                Pattern patternCompile = Pattern.compile(C18M.A00(635), 8);
                int i = jae.A01;
                Matcher matcher = patternCompile.matcher(editable.subSequence(i, jae.A00));
                c09hA1O = AbstractC16950jO.A1O();
                while (matcher.find()) {
                    C18Q.A0a(c09hA1O, matcher, zA0V ? 1 : 0, i);
                }
                break;
            case 2:
                boolean zA0V2 = C24750yX.A0V(editable, jae);
                Pattern patternCompile2 = Pattern.compile(C18M.A00(891));
                Pattern patternCompile3 = Pattern.compile(C18M.A00(659));
                int i2 = jae.A01;
                int i3 = jae.A00;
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
            case 3:
                boolean zA0V3 = C24750yX.A0V(editable, jae);
                Pattern patternCompile4 = Pattern.compile(C18M.A00(637), 8);
                int i4 = jae.A01;
                Matcher matcher4 = patternCompile4.matcher(editable.subSequence(i4, jae.A00));
                c09hA1O = AbstractC16950jO.A1O();
                while (matcher4.find()) {
                    C18Q.A0a(c09hA1O, matcher4, zA0V3 ? 1 : 0, i4);
                }
                break;
            case 4:
                boolean zA0V4 = C24750yX.A0V(editable, jae);
                Pattern patternCompile5 = Pattern.compile(C18M.A00(633), 8);
                int i5 = jae.A01;
                Matcher matcher5 = patternCompile5.matcher(editable.subSequence(i5, jae.A00));
                c09hA1O = AbstractC16950jO.A1O();
                while (matcher5.find()) {
                    C18Q.A0a(c09hA1O, matcher5, zA0V4 ? 1 : 0, i5);
                }
                break;
            case 5:
                boolean zA0V5 = C24750yX.A0V(editable, jae);
                Pattern patternCompile6 = Pattern.compile(C18M.A00(636), 8);
                int i6 = jae.A01;
                Matcher matcher6 = patternCompile6.matcher(editable.subSequence(i6, jae.A00));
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
