package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8rv */
/* loaded from: classes5.dex */
public abstract class AbstractC187518rv implements InterfaceC44631Kzp {
    public final List A00;

    public AbstractC187518rv(List list) {
        this.A00 = list;
    }

    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) throws NoSuchMethodException, SecurityException {
        List list;
        C186318pn c186318pn;
        InterfaceC21909AcT interfaceC21909AcT;
        Object next;
        C194969Hl c194969Hl;
        AbstractC187648sH abstractC187648sH;
        C153777Gq c153777GqA0D;
        C153777Gq c153777GqA0D2;
        int iIntValue;
        C24750yX.A0G(interfaceC21908AcS, 0);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (interfaceC164647mX instanceof C113955Wf) {
            List list2 = this.A00;
            if (!list2.isEmpty() && (!(list2 instanceof Collection) || !list2.isEmpty())) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
                    int iOrdinal = ((EnumC165857op) it.next()).ordinal();
                    if (iOrdinal == 0) {
                        C24750yX.A0G(c113955Wf, 0);
                        Integer num = c113955Wf.A09;
                        if (num != null && ((iIntValue = num.intValue()) == 1 || iIntValue == 17)) {
                            return false;
                        }
                    } else if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            throw C18N.A16();
                        }
                        C24750yX.A0G(c113955Wf, 0);
                        C186288pk c186288pk = (C186288pk) c113955Wf.B09(C69U.A00);
                        if (c186288pk != null && (list = (List) c186288pk.A00) != null && (c186318pn = (C186318pn) list.get(0)) != null && (interfaceC21909AcT = (InterfaceC21909AcT) c186318pn.A01) != null && (interfaceC21909AcT instanceof C142726lw)) {
                            List list3 = ((C142726lw) interfaceC21909AcT).A00;
                            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                for (Object obj : list3) {
                                    if (C194969Hl.A00(5, obj) || C194969Hl.A00(1, obj) || C194969Hl.A00(2, obj)) {
                                        return false;
                                    }
                                }
                            }
                            Iterator it2 = list3.iterator();
                            do {
                                next = null;
                                if (!it2.hasNext()) {
                                    break;
                                }
                                next = it2.next();
                            } while (!C194969Hl.A00(6, next));
                            if (C194969Hl.A00(6, next) && (c194969Hl = (C194969Hl) next) != null && (abstractC187648sH = (AbstractC187648sH) c194969Hl.A00) != null) {
                                ImmutableList immutableListA07 = abstractC187648sH.A07("sections", C9DB.class);
                                if (!(immutableListA07 instanceof Collection) || !immutableListA07.isEmpty()) {
                                    Iterator<E> it3 = immutableListA07.iterator();
                                    while (it3.hasNext()) {
                                        C9DX c9dxA0D = new C9DY(AbstractC93744aC.A11(it3)).A0D();
                                        if (c9dxA0D != null) {
                                            C9DW c9dwA0D = c9dxA0D.A0D();
                                            if (c9dwA0D != null && (c153777GqA0D2 = c9dwA0D.A0D()) != null && c153777GqA0D2.A0D() != null) {
                                                return false;
                                            }
                                            C9DW c9dwA0D2 = c9dxA0D.A0D();
                                            if (c9dwA0D2 != null && (c153777GqA0D = c9dwA0D2.A0D()) != null && c153777GqA0D.A0F() != null) {
                                                return false;
                                            }
                                        }
                                        if (C83s.A01(c9dxA0D)) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (AbstractC139926gi.A00(c113955Wf)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
