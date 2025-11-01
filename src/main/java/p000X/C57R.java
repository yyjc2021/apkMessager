package p000X;

import java.util.List;

/* renamed from: X.57R, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C57R {
    public C1084957q A00;
    public List A01;
    public List A02;
    public List A03;

    public void A00(AbstractC63372to abstractC63372to, C1084957q c1084957q, String str) {
        C1084957q c1084957q2 = this.A00;
        if (c1084957q2 != null) {
            throw C18O.A0T("Conflicting property-based creators: already had %s creator %s, encountered another: %s", new Object[]{str, c1084957q2.A04, c1084957q.A04});
        }
        c1084957q.A00(abstractC63372to);
        this.A00 = c1084957q;
    }
}
