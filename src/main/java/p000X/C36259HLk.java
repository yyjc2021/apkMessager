package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.HLk */
/* loaded from: classes7.dex */
public final class C36259HLk extends C5IJ {
    public List A00 = C17700kr.A00;
    public final Map A01;
    public final C0K4 A02;
    public final InterfaceC09800Mt A03;
    public final Map A04;

    public C36259HLk(String str, InterfaceC09800Mt interfaceC09800Mt, InterfaceC09800Mt[] interfaceC09800MtArr, C47R[] c47rArr) {
        this.A03 = interfaceC09800Mt;
        this.A02 = AnonymousClass016.A00(C0RG.A01, new C55041RYe(str, this, 0));
        int length = interfaceC09800MtArr.length;
        int length2 = c47rArr.length;
        if (length != length2) {
            throw C18O.A0S("All subclasses of sealed class ", AbstractC069208n.A01(((C08O) this.A03).A00), " should be marked @Serializable");
        }
        int iMin = Math.min(length, length2);
        ArrayList arrayListA0u = AnonymousClass001.A0u(iMin);
        for (int i = 0; i < iMin; i++) {
            AbstractC22356AkH.A1V(interfaceC09800MtArr[i], c47rArr[i], arrayListA0u);
        }
        Map mapA08 = C05A.A08(arrayListA0u);
        this.A04 = mapA08;
        Set<Map.Entry> setEntrySet = mapA08.entrySet();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        for (Map.Entry entry : setEntrySet) {
            String strBD6 = ((C47R) entry.getValue()).getDescriptor().BD6();
            Object obj = linkedHashMapA10.get(strBD6);
            if (obj == null) {
                linkedHashMapA10.containsKey(strBD6);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Multiple sealed subclasses of '");
                sbA0k.append(this.A03);
                sbA0k.append("' have the same serial name '");
                sbA0k.append(strBD6);
                sbA0k.append("': '");
                sbA0k.append(entry2.getKey());
                sbA0k.append("', '");
                sbA0k.append(entry.getKey());
                throw AnonymousClass001.A0P(AnonymousClass001.A0g(sbA0k, '\''));
            }
            linkedHashMapA10.put(strBD6, entry);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(linkedHashMapA10.size()));
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entry3 = (Map.Entry) itA10.next();
            linkedHashMap.put(entry3.getKey(), ((Map.Entry) entry3.getValue()).getValue());
        }
        this.A01 = linkedHashMap;
    }

    @Override // p000X.C5IJ
    public InterfaceC09800Mt A00() {
        return this.A03;
    }

    @Override // p000X.C5IJ
    public C4DL A01(String str, InterfaceC56098Rvo interfaceC56098Rvo) {
        C4DL c4dl = (C4DL) this.A01.get(str);
        return c4dl == null ? super.A01(str, interfaceC56098Rvo) : c4dl;
    }

    @Override // p000X.C5IJ
    public InterfaceC874545e A02(Object obj, Encoder encoder) {
        InterfaceC874545e interfaceC874545e = (InterfaceC874545e) this.A04.get(new C08O(obj.getClass()));
        if (interfaceC874545e != null) {
            return interfaceC874545e;
        }
        InterfaceC874545e interfaceC874545eA02 = super.A02(obj, encoder);
        if (interfaceC874545eA02 == null) {
            return null;
        }
        return interfaceC874545eA02;
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return ECJ.A0o(this.A02);
    }
}
