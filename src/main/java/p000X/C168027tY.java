package p000X;

import java.util.List;

/* renamed from: X.7tY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168027tY implements InterfaceC44631Kzp {
    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        List list;
        C24750yX.A0G(interfaceC21908AcS, 0);
        C113955Wf c113955Wf = (C113955Wf) ((C131016Ek) interfaceC21908AcS).A00;
        C186288pk c186288pk = (C186288pk) c113955Wf.B09(C69U.A00);
        if (c186288pk == null || (list = (List) c186288pk.A00) == null) {
            return false;
        }
        int size = list.size();
        Integer num = c113955Wf.A09;
        return num != null && num.intValue() == 20 && size > 0;
    }
}
