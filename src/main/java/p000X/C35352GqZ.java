package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.GqZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public class C35352GqZ implements HQD {
    public ImmutableList A00;
    public final FbUserSession A01;
    public final HNZ A02;
    public final HPO A03;

    public C35352GqZ(FbUserSession fbUserSession, HNZ hnz, HPO hpo) {
        C24750yX.A0G(fbUserSession, 3);
        this.A02 = hnz;
        this.A03 = hpo;
        this.A01 = fbUserSession;
    }

    @Override // p000X.HQD
    public boolean BV1() {
        return this.A03.BV1();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    @Override // p000X.HQD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList Cit(G65 g65, ImmutableList immutableList) {
        ImmutableList immutableListDFf;
        HashSet hashSetA13 = ECH.A13(immutableList, 0);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        this.A00 = null;
        C4GG c4ggA0e = C18N.A0e(immutableList);
        boolean z = false;
        while (c4ggA0e.hasNext()) {
            EEv eEv = (EEv) c4ggA0e.next();
            Object objA03 = eEv.A03(C35394GrI.A00);
            if (objA03 != null) {
                builderA0x.add(objA03);
                z = true;
            }
            Object objA032 = eEv.A03(C35395GrJ.A00);
            if (objA032 != null) {
                hashSetA13.add(objA032);
            }
        }
        if (!hashSetA13.isEmpty()) {
            Iterator it = hashSetA13.iterator();
            while (it.hasNext()) {
                builderA0x.add(it.next());
            }
        }
        this.A00 = builderA0x.build();
        if (z) {
            C272118f.A01(68360);
            immutableListDFf = !C18N.A1X(C1CO.A08(), 36324385258296852L) ? this.A02.DFf(g65, ImmutableList.m410of()) : this.A02.DFf(g65, immutableList);
        }
        C24750yX.A0C(immutableListDFf);
        return immutableListDFf;
    }

    @Override // p000X.HQD
    public void Cq4(G65 g65, ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        this.A03.Cq2(g65, immutableList, this.A00);
    }
}
