package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Qo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10610Qo {
    public CharSequence A00;
    public Matcher A01;
    public C18510mM A02 = new C18510mM(this);
    public List A03;

    public String A00() {
        String strGroup = this.A01.group();
        C24750yX.A0C(strGroup);
        return strGroup;
    }

    @NeverInline
    public List A01() {
        List list = this.A03;
        if (list != null) {
            return list;
        }
        AbstractC19080nT<String> abstractC19080nT = new AbstractC19080nT<String>() { // from class: X.0mP
            @Override // p000X.AbstractC18270lw
            public int A08() {
                return this.A00.A01.groupCount() + 1;
            }

            @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
            public final /* bridge */ boolean contains(Object obj) {
                if (obj instanceof String) {
                    return super.contains(obj);
                }
                return false;
            }

            @Override // p000X.AbstractC19080nT, java.util.List
            public /* bridge */ /* synthetic */ Object get(int i) {
                String strGroup = this.A00.A01.group(i);
                return strGroup == null ? "" : strGroup;
            }

            @Override // p000X.AbstractC19080nT, java.util.List
            public final /* bridge */ int indexOf(Object obj) {
                if (obj instanceof String) {
                    return super.indexOf(obj);
                }
                return -1;
            }

            @Override // p000X.AbstractC19080nT, java.util.List
            public final /* bridge */ int lastIndexOf(Object obj) {
                if (obj instanceof String) {
                    return super.lastIndexOf(obj);
                }
                return -1;
            }
        };
        this.A03 = abstractC19080nT;
        return abstractC19080nT;
    }

    public C066307b A02() {
        Matcher matcher = this.A01;
        return AbstractC066207a.A09(matcher.start(), matcher.end());
    }

    public C10610Qo A03() {
        Matcher matcher = this.A01;
        int iEnd = matcher.end() + (AnonymousClass001.A1P(matcher.end(), matcher.start()) ? 1 : 0);
        CharSequence charSequence = this.A00;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = this.A01.pattern().matcher(charSequence);
        C24750yX.A0C(matcher2);
        if (!matcher2.find(iEnd)) {
            return null;
        }
        C10610Qo c10610Qo = new C10610Qo();
        c10610Qo.A01 = matcher2;
        c10610Qo.A00 = charSequence;
        c10610Qo.A02 = new C18510mM(c10610Qo);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c10610Qo;
    }

    @NeverInline
    public C10610Qo(CharSequence charSequence, Matcher matcher) {
        this.A01 = matcher;
        this.A00 = charSequence;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
