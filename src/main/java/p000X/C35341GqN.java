package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GqN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35341GqN implements HNZ {
    public FbUserSession A00;
    public FN5 A01;
    public HRI A02;
    public C30417EMf A03;

    @Override // p000X.HNZ
    public ImmutableList DFf(G65 g65, ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        C33759FvD c33759FvD = new C33759FvD();
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        int i = 0;
        while (c4ggA0e.hasNext()) {
            EEv eEv = (EEv) c4ggA0e.next();
            C24750yX.A0F(eEv);
            EG7.A00(eEv.A00);
            Object objA03 = eEv.A03(new C35393GrH(new C35401GrQ(this, c33759FvD, eEv, i), 0));
            if (objA03 != null) {
                i++;
                builder.add(objA03);
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        int size = immutableListA01.size();
        if (c33759FvD.A00 != -1) {
            throw AnonymousClass001.A0P("mNumTotalItems was already set!");
        }
        c33759FvD.A00 = size;
        return immutableListA01;
    }
}
