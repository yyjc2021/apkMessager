package p000X;

import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NG1 {
    public ImmutableList A00;
    public final C48401N2t A01;
    public final FbSharedPreferences A02;
    public final Map A03;

    public NG1() {
        FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
        C27801Bb c27801BbA0U = ECF.A0U(FbInjector.A00(), 132177);
        this.A03 = AnonymousClass001.A0w();
        this.A02 = fbSharedPreferencesA0W;
        this.A01 = (C48401N2t) c27801BbA0U.get();
    }

    public static final NG1 A00() {
        return new NG1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void A01(InterfaceC50614ObU interfaceC50614ObU) {
        HT4 ht4 = (HT4) interfaceC50614ObU;
        this.A03.put(ht4.A0m(), interfaceC50614ObU);
        C48401N2t c48401N2t = this.A01;
        if (c48401N2t.A01(interfaceC50614ObU)) {
            ImmutableList immutableList = this.A00;
            if (immutableList != null) {
                ArrayList arrayListA0v = AnonymousClass001.A0v(immutableList);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = arrayListA0v.iterator();
                while (it.hasNext()) {
                    InterfaceC50614ObU interfaceC50614ObU2 = (InterfaceC50614ObU) it.next();
                    String strA1J = AbstractC36435HSq.A1J(interfaceC50614ObU2);
                    if (strA1J != null && strA1J.equals(ht4.A0m())) {
                        arrayListA0t.add(interfaceC50614ObU2);
                    }
                }
                arrayListA0v.removeAll(arrayListA0t);
                arrayListA0v.add(interfaceC50614ObU);
                A02(c48401N2t.A00(C1C4.A02(AbstractC93734aB.A0x(), arrayListA0v)));
            }
        }
    }

    public synchronized void A02(ImmutableList immutableList) {
        this.A00 = immutableList;
        C4GG it = immutableList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.A01.A02((InterfaceC50614ObU) it.next())) {
                i++;
            }
        }
        C48c c48cEdit = this.A02.edit();
        c48cEdit.Ck8(AbstractC47591Mkv.A01, i);
        c48cEdit.commit();
    }
}
