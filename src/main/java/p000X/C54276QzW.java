package p000X;

import java.util.LinkedList;
import java.util.List;

/* renamed from: X.QzW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54276QzW implements C6KA {
    public final C6KA A00;

    public C54276QzW(C6KA c6ka) {
        this.A00 = c6ka;
    }

    @Override // p000X.C6KA
    public List Ais(String str, boolean z, boolean z2) {
        List listAis = this.A00.Ais(str, z, z2);
        if (str.contains("video") && listAis.size() > 1) {
            LinkedList linkedList = new LinkedList(listAis);
            C116975eZ c116975eZ = (C116975eZ) linkedList.get(0);
            if (c116975eZ != null && C116655e1.A04.A00(c116975eZ.A03) == C0RG.A00) {
                linkedList.remove(0);
                listAis = linkedList;
            }
        }
        AbstractC103564sq.A02("MediaCodecSelectorHelper", "%s dec order (exclusion fallback order) %s", str, listAis);
        return listAis;
    }
}
