package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.List;

/* renamed from: X.83s */
/* loaded from: classes5.dex */
public abstract class C83s {
    public static final String A00(C113955Wf c113955Wf) {
        C142726lw c142726lw;
        List<C194969Hl> list;
        String string;
        List list2;
        C186318pn c186318pn;
        C24750yX.A0G(c113955Wf, 0);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C186288pk c186288pk = (C186288pk) c113955Wf.B09(C69U.A00);
        InterfaceC21909AcT interfaceC21909AcT = (c186288pk == null || (list2 = (List) c186288pk.A00) == null || (c186318pn = (C186318pn) AbstractC12100Xa.A0a(list2, 0)) == null) ? null : (InterfaceC21909AcT) c186318pn.A01;
        String strA01 = C6SF.A00.A01(AbstractC210189zT.A00(interfaceC21909AcT));
        if (strA01 != null) {
            return strA01;
        }
        StringBuilder sb = new StringBuilder();
        if ((interfaceC21909AcT instanceof C142726lw) && (c142726lw = (C142726lw) interfaceC21909AcT) != null && (list = c142726lw.A00) != null) {
            for (C194969Hl c194969Hl : list) {
                if (C194969Hl.A00(4, c194969Hl)) {
                    string = ((C40937JYr) c194969Hl.A00).A00;
                } else if (C194969Hl.A00(0, c194969Hl)) {
                    string = ((J94) c194969Hl.A00).A00.A07;
                } else if (C194969Hl.A00(1, c194969Hl)) {
                    string = ((KOQ) c194969Hl.A00).A00;
                } else if (C194969Hl.A00(5, c194969Hl)) {
                    KOR kor = (KOR) c194969Hl.A00;
                    List<JAJ> list3 = kor.A02;
                    if (!list3.isEmpty() && kor.A01 != 0 && kor.A00 != 0) {
                        StringBuilder sb2 = new StringBuilder("|");
                        StringBuilder sb3 = new StringBuilder("|");
                        int i = 0;
                        boolean z = ((JAJ) list3.get(0)).A03;
                        for (JAJ jaj : list3) {
                            if (jaj.A01 == i) {
                                String str = jaj.A02;
                                sb2.append(AbstractC10760Rg.A0M(str, '|'));
                                if (z) {
                                    sb3.append(AbstractC10760Rg.A0M(AbstractC18140lj.A0X("-", str.length()), '|'));
                                }
                            } else {
                                if (z) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append('\n');
                                    sbA0k.append((Object) sb3);
                                    AnonymousClass001.A1H(sb2, sbA0k);
                                    z = jaj.A03;
                                    sb3.setLength(0);
                                    sb3.append("|");
                                }
                                sb2.append(AbstractC10760Rg.A0a("\n|", jaj.A02, '|'));
                                i++;
                            }
                        }
                        string = sb2.toString();
                    }
                }
                if (string != null && string.length() > 0) {
                    sb.append(AbstractC10760Rg.A0M(string, '\n'));
                }
            }
        }
        String string2 = sb.toString();
        C24750yX.A0C(string2);
        if (string2.length() == 0) {
            return null;
        }
        return AbstractC93744aC.A0r(string2);
    }

    public static final boolean A01(C9DX c9dx) {
        if (c9dx == null || c9dx.A0B("__typename").hashCode() != 1027657437) {
            return false;
        }
        return AbstractC165607oQ.A1b(new C9D9(c9dx.A00).A07("primitives", C9D8.class));
    }

    public static final boolean A02(C113955Wf c113955Wf) {
        List list;
        C186318pn c186318pn;
        Object obj;
        C24750yX.A0G(c113955Wf, 0);
        C186288pk c186288pk = (C186288pk) c113955Wf.B09(C69U.A00);
        if (c186288pk == null || (list = (List) c186288pk.A00) == null || (c186318pn = (C186318pn) list.get(0)) == null || (obj = c186318pn.A01) == null) {
            return false;
        }
        return obj instanceof C142726lw;
    }
}
