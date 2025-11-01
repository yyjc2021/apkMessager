package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.Ifi */
/* loaded from: classes8.dex */
public abstract class AbstractC39072Ifi extends AbstractC40188J4c {
    public L0T A00;
    public boolean A01;

    public AbstractC39072Ifi(C58462jc c58462jc) {
        super.A01 = EnumC40023Iyn.A00(c58462jc);
        super.A00 = c58462jc;
        this.A02 = c58462jc.A0Z(1672361201);
        this.A00 = (I8F) c58462jc.A0L(3029410, I8F.class, -1548508359);
        this.A01 = c58462jc.getBooleanValue(-1128169708);
    }

    public ImmutableList A01() {
        if (this instanceof C39070Ifg) {
            C39070Ifg c39070Ifg = (C39070Ifg) this;
            return ImmutableList.copyOf((Collection) AnonymousClass001.A0v(Collections.singletonList(c39070Ifg.A03() == null ? "" : c39070Ifg.A03().A02)));
        }
        if (this instanceof C39069Iff) {
            return ImmutableList.copyOf((Collection) AnonymousClass001.A0v(Collections.singletonList(((C39069Iff) this).A00)));
        }
        C39071Ifh c39071Ifh = (C39071Ifh) this;
        if (c39071Ifh instanceof C39068Ife) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG it = ((C39068Ife) c39071Ifh).A07().iterator();
            while (it.hasNext()) {
                arrayListA0t.add(AbstractC36435HSq.A11(it).A02);
            }
            return ImmutableList.copyOf((Collection) arrayListA0t);
        }
        ImmutableList immutableListA05 = c39071Ifh.A05();
        int size = c39071Ifh.A04().size();
        String[] strArr = new String[size];
        C4GG it2 = immutableListA05.iterator();
        while (it2.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it2);
            strArr[((JS4) entryA13.getKey()).A00] = ((JS4) entryA13.getValue()).A02;
        }
        for (int i = 0; i < size; i++) {
            if (strArr[i] == null) {
                strArr[i] = "";
            }
        }
        return ImmutableList.copyOf(strArr);
    }

    public abstract boolean A02();
}
