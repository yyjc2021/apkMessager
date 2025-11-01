package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: X.R1e, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54332R1e implements OXY {
    public final QHk A00 = (QHk) C272118f.A01(148515);

    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        ImmutableMap immutableMapBuild = ECF.A15().build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        ImmutableMap immutableMapBuild;
        QHk qHk = this.A00;
        synchronized (qHk) {
            ImmutableMap.Builder builderA15 = ECF.A15();
            LinkedList linkedList = qHk.A00;
            if (linkedList != null) {
                Iterator itA0z = C18N.A0z(linkedList);
                int i = 0;
                while (itA0z.hasNext()) {
                    C53470QIu c53470QIu = (C53470QIu) C18N.A0o(itA0z);
                    i++;
                    Iterator itA0z2 = C18N.A0z(c53470QIu.A01);
                    int i2 = 0;
                    while (itA0z2.hasNext()) {
                        C53478QJd c53478QJd = (C53478QJd) C18N.A0o(itA0z2);
                        i2++;
                        C2L6 c2l6 = new C2L6(C38941mF.A00);
                        c2l6.A0r("time", String.valueOf(c53478QJd.A00));
                        c2l6.A0r("qn", c53470QIu.A00);
                        c2l6.A0r("event", AbstractC53192Q6j.A00(c53478QJd.A01));
                        Iterator itA12 = AnonymousClass001.A12(c53478QJd.A02);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            c2l6.A0r(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                        }
                        builderA15.put(AbstractC10760Rg.A0C(i, i2, "Upload_", "_Event_"), C24750yX.A03(c2l6));
                    }
                }
            }
            immutableMapBuild = builderA15.build();
            C24750yX.A0C(immutableMapBuild);
        }
        return immutableMapBuild;
    }

    @Override // p000X.OXY
    public String getName() {
        return "PhotosBugReport";
    }
}
