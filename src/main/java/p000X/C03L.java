package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.03L */
/* loaded from: classes.dex */
public final class C03L implements Serializable {
    public Set _options;
    public final Pattern nativePattern;

    /* JADX WARN: Illegal instructions before constructor call */
    public C03L(String str, Set set) {
        C24750yX.A0G(set, 2);
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((EnumC18340m4) ((InterfaceC18870mz) it.next())).value;
        }
        Pattern patternCompile = Pattern.compile(str, (i & 2) != 0 ? i | 64 : i);
        C24750yX.A0C(patternCompile);
        this(patternCompile);
    }

    public static final C10610Qo A00(CharSequence charSequence, C03L c03l) {
        C24750yX.A0G(charSequence, 0);
        Matcher matcher = c03l.nativePattern.matcher(charSequence);
        C24750yX.A0C(matcher);
        if (matcher.find(0)) {
            return new C10610Qo(charSequence, matcher);
        }
        return null;
    }

    @NeverInline
    public final String A01(CharSequence charSequence, String str) {
        C24750yX.A0G(charSequence, 0);
        String strReplaceAll = this.nativePattern.matcher(charSequence).replaceAll(str);
        C24750yX.A0C(strReplaceAll);
        return strReplaceAll;
    }

    @NeverInline
    public final String A02(CharSequence charSequence, String str) {
        C24750yX.A0G(charSequence, 0);
        String strReplaceFirst = this.nativePattern.matcher(charSequence).replaceFirst(str);
        C24750yX.A0C(strReplaceFirst);
        return strReplaceFirst;
    }

    public final String A03(CharSequence charSequence, Function1 function1) {
        C24750yX.A0G(charSequence, 0);
        int i = 0;
        C10610Qo c10610QoA00 = A00(charSequence, this);
        if (c10610QoA00 == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sbA0l = AnonymousClass001.A0l(length);
        do {
            sbA0l.append(charSequence, i, c10610QoA00.A02().A00);
            sbA0l.append((CharSequence) function1.invoke(c10610QoA00));
            i = c10610QoA00.A02().A01 + 1;
            c10610QoA00 = c10610QoA00.A03();
            if (i >= length) {
                break;
            }
        } while (c10610QoA00 != null);
        if (i < length) {
            sbA0l.append(charSequence, i, length);
        }
        return C24750yX.A03(sbA0l);
    }

    public final List A04(CharSequence charSequence, int i) {
        C24750yX.A0G(charSequence, 0);
        Matcher matcher = this.nativePattern.matcher(charSequence);
        if (!matcher.find()) {
            List listSingletonList = Collections.singletonList(charSequence.toString());
            C24750yX.A0C(listSingletonList);
            return listSingletonList;
        }
        ArrayList arrayList = new ArrayList(i > 0 ? i : 10);
        int i2 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i2 >= 0 && arrayList.size() == i2) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public final C07980Dd A05(final CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        if (0 > charSequence.length()) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0C(0, charSequence.length(), "Start index out of bounds: ", ", input length: "));
        }
        Function0 function0 = new Function0() { // from class: X.0Qm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C03L.A00(charSequence, this);
            }
        };
        C10600Qn c10600Qn = C10600Qn.A00;
        C24750yX.A0G(c10600Qn, 1);
        return new C07980Dd(function0, c10600Qn);
    }

    public final C10610Qo A06(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        Matcher matcher = this.nativePattern.matcher(charSequence);
        C24750yX.A0C(matcher);
        if (!matcher.matches()) {
            return null;
        }
        C10610Qo c10610Qo = new C10610Qo();
        c10610Qo.A01 = matcher;
        c10610Qo.A00 = charSequence;
        c10610Qo.A02 = new C18510mM(c10610Qo);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c10610Qo;
    }

    public final boolean A07(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        return this.nativePattern.matcher(charSequence).find();
    }

    public final boolean A08(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        return this.nativePattern.matcher(charSequence).matches();
    }

    private final Object writeReplace() {
        String strPattern = this.nativePattern.pattern();
        C24750yX.A0C(strPattern);
        int iFlags = this.nativePattern.flags();
        C18430mE c18430mE = new C18430mE();
        c18430mE.pattern = strPattern;
        c18430mE.flags = iFlags;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c18430mE;
    }

    public String toString() {
        return C24750yX.A03(this.nativePattern);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C03L(String str) {
        C24750yX.A0G(str, 1);
        Pattern patternCompile = Pattern.compile(str);
        C24750yX.A0C(patternCompile);
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C03L(String str, EnumC18340m4 enumC18340m4) {
        C24750yX.A0G(str, 1);
        int i = enumC18340m4.value;
        Pattern patternCompile = Pattern.compile(str, (i & 2) != 0 ? i | 64 : i);
        C24750yX.A0C(patternCompile);
        this(patternCompile);
    }

    public C03L(Pattern pattern) {
        this.nativePattern = pattern;
    }
}
