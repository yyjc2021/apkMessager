package p000X;

import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.TsL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59556TsL implements Appendable {
    public final StringBuilder A00;
    public final List A01;
    public final List A02;
    public final C57130Sez A03;

    public C59556TsL(int i) {
        this.A00 = AnonymousClass001.A0l(16);
        this.A02 = AnonymousClass001.A0t();
        this.A01 = AnonymousClass001.A0t();
        C57130Sez c57130Sez = new C57130Sez();
        c57130Sez.A00 = this;
        c57130Sez.A01 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c57130Sez;
    }

    public static final void A00(C59556TsL c59556TsL, C59557TsM c59557TsM) {
        StringBuilder sb = c59556TsL.A00;
        int length = sb.length();
        sb.append(c59557TsM.A00);
        List list = c59557TsM.A01;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                TSL tslA0a = AbstractC56225RyY.A0a(list, i);
                c59556TsL.A01.add(new C58456TGx(tslA0a.A02, tslA0a.A03, tslA0a.A01 + length, tslA0a.A00 + length));
            }
        }
    }

    public final int A01(C58741Tbs c58741Tbs) {
        C58456TGx c58456TGx = new C58456TGx(c58741Tbs, "", this.A00.length(), Integer.MIN_VALUE);
        List list = this.A02;
        list.add(c58456TGx);
        this.A01.add(c58456TGx);
        return AnonymousClass001.A05(list);
    }

    public final C59557TsM A02() {
        StringBuilder sb = this.A00;
        String string = sb.toString();
        List list = this.A01;
        ArrayList arrayListA0r = C18O.A0r(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayListA0r.add(((C58456TGx) list.get(i)).A00(sb.length()));
        }
        return new C59557TsM(string, arrayListA0r);
    }

    public final void A03() {
        List list = this.A02;
        if (list.isEmpty()) {
            throw AnonymousClass001.A0P("Nothing to pop.");
        }
        ((C58456TGx) list.remove(AnonymousClass001.A05(list))).A00 = this.A00.length();
    }

    public final void A04(int i) {
        List list = this.A02;
        if (i >= list.size()) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0B(i, list.size(), " should be less than "));
        }
        while (list.size() - 1 >= i) {
            A03();
        }
    }

    @Override // java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i, int i2) {
        List list;
        if (charSequence instanceof C59557TsM) {
            C59557TsM c59557TsM = (C59557TsM) charSequence;
            StringBuilder sb = this.A00;
            int length = sb.length();
            String str = c59557TsM.A00;
            sb.append((CharSequence) str, i, i2);
            C59557TsM c59557TsM2 = TIw.A00;
            if (i != i2 && (list = c59557TsM.A01) != null) {
                if (i != 0 || i2 < str.length()) {
                    ArrayList arrayListA0r = C18O.A0r(list);
                    int size = list.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        Object obj = list.get(i3);
                        if (TSL.A01((TSL) obj, i, i2)) {
                            TSL tsl = (TSL) obj;
                            arrayListA0r.add(new TSL(tsl.A02, tsl.A03, AbstractC066207a.A02(tsl.A01, i, i2) - i, AbstractC066207a.A02(tsl.A00, i, i2) - i));
                        }
                    }
                    list = arrayListA0r;
                }
                int size2 = list.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    TSL tslA0a = AbstractC56225RyY.A0a(list, i4);
                    this.A01.add(new C58456TGx(tslA0a.A02, tslA0a.A03, tslA0a.A01 + length, tslA0a.A00 + length));
                }
            }
        } else {
            this.A00.append(charSequence, i, i2);
        }
        return this;
    }

    public C59556TsL() {
        this(16);
    }

    @Override // java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) {
        if (charSequence instanceof C59557TsM) {
            A00(this, (C59557TsM) charSequence);
            return this;
        }
        this.A00.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(char c) {
        this.A00.append(c);
        return this;
    }
}
