package p000X;

import java.util.Iterator;
import java.util.regex.Matcher;
import kotlin.text.MatchNamedGroupCollection;
import redex.C$StoreFenceHelper;

/* renamed from: X.0mM */
/* loaded from: classes.dex */
public final class C18510mM extends AbstractC18270lw<C18610mX> implements MatchNamedGroupCollection, C0SI {
    public final /* synthetic */ C10610Qo A00;

    public C18510mM(C10610Qo c10610Qo) {
        this.A00 = c10610Qo;
    }

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A00.A01.groupCount() + 1;
    }

    public C18610mX A09(int i) {
        Matcher matcher = this.A00.A01;
        C066307b c066307bA09 = AbstractC066207a.A09(matcher.start(i), matcher.end(i));
        if (c066307bA09.A00 < 0) {
            return null;
        }
        String strGroup = matcher.group(i);
        C24750yX.A0C(strGroup);
        C18610mX c18610mX = new C18610mX();
        c18610mX.A00 = strGroup;
        c18610mX.A01 = c066307bA09;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c18610mX;
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null || (obj instanceof C18610mX)) {
            return super.contains(obj);
        }
        return false;
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return false;
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new C09S(C09O.A0A(new C24940yw(this, 6), AbstractC12100Xa.A0H(AbstractC16250gj.A1J(this))));
    }
}
