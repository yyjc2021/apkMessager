package p000X;

import android.text.Editable;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rF */
/* loaded from: classes2.dex */
public final class C61852rF extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f117$t;
    public final Object A00;
    public final boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C61852rF(int i, Object obj, boolean z) {
        super(0);
        this.f117$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Object value;
        switch (this.f117$t) {
            case 0:
                ((C48602Cc) this.A00).A0R = this.A01;
                break;
            case 1:
                ((C48602Cc) this.A00).A09 = this.A01;
                break;
            case 2:
                ((C48602Cc) this.A00).A0A = this.A01;
                break;
            case 3:
                ((C48602Cc) this.A00).A0B = this.A01;
                break;
            case 4:
                ((C48602Cc) this.A00).A0C = this.A01;
                break;
            case 5:
                ((C48602Cc) this.A00).A0D = this.A01;
                break;
            case 6:
                ((C48602Cc) this.A00).A0N = this.A01;
                break;
            case 7:
                ((C48602Cc) this.A00).A0E = this.A01;
                break;
            case 8:
                ((C48602Cc) this.A00).A0F = this.A01;
                break;
            case 9:
                ((C48602Cc) this.A00).A0H = this.A01;
                break;
            case 10:
                ((C48602Cc) this.A00).A0I = this.A01;
                break;
            case 11:
                ((C48602Cc) this.A00).A0J = this.A01;
                break;
            case 12:
                ((C48602Cc) this.A00).A0G = this.A01;
                break;
            case 13:
                ((C48602Cc) this.A00).A0K = this.A01;
                break;
            case 14:
                ((C48602Cc) this.A00).A0L = this.A01;
                break;
            case 15:
                ((C48602Cc) this.A00).A0M = this.A01;
                break;
            case 16:
                ((C48602Cc) this.A00).A0P = this.A01;
                break;
            case 17:
                ((C48602Cc) this.A00).A0O = this.A01;
                break;
            default:
                C54212bL c54212bL = (C54212bL) this.A00;
                boolean z = this.A01;
                C54312bV c54312bV = null;
                C54312bV c54312bV2 = (C54312bV) (z ? c54212bL.A06.getValue() : null);
                if (z) {
                    C127105yr c127105yr = c54212bL.A03;
                    value = ((c127105yr == null || !c127105yr.A01) ? c54212bL.A0I : c54212bL.A0G).getValue();
                } else {
                    value = null;
                }
                C54312bV c54312bV3 = (C54312bV) value;
                C127095yq c127095yq = c54212bL.A04;
                if (c127095yq != null) {
                    final String strA0R = AbstractC10760Rg.A0R("#{1,", '}', c127095yq.A00);
                    Integer num = C0RG.A05;
                    Pattern patternCompile = Pattern.compile(AbstractC10760Rg.A0k("(^", strA0R, "\\s\\S.*$)"), 8);
                    C24750yX.A0C(patternCompile);
                    c54312bV = new C54312bV(new InterfaceC89074Dj() { // from class: X.3UT
                        @Override // p000X.InterfaceC89074Dj
                        public List AjS(Editable editable, C79573mr c79573mr) {
                            boolean zA0V = C24750yX.A0V(editable, c79573mr);
                            Pattern patternCompile2 = Pattern.compile(AbstractC10760Rg.A0k("(^", strA0R, "\\s)(.*?$)"), 8);
                            int i = c79573mr.A01;
                            Matcher matcher = patternCompile2.matcher(editable.subSequence(i, c79573mr.A00));
                            C09H c09hA1O = AbstractC16950jO.A1O();
                            while (matcher.find()) {
                                C18Q.A0a(c09hA1O, matcher, zA0V ? 1 : 0, i);
                            }
                            return AbstractC16950jO.A1P(c09hA1O);
                        }
                    }, new KL8(c127095yq, c54212bL, 0), num, patternCompile, false, false, true);
                }
                return AbstractC061004r.A0C(new C54312bV[]{c54312bV2, c54312bV3, c54312bV, null});
        }
        return C0Es.A00;
    }
}
