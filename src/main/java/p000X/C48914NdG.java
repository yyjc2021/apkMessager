package p000X;

import android.net.Uri;
import java.util.Set;

/* renamed from: X.NdG */
/* loaded from: classes9.dex */
public final class C48914NdG implements InterfaceC50425OSd {
    public final /* synthetic */ NGH A00;

    public C48914NdG(NGH ngh) {
        this.A00 = ngh;
    }

    @Override // p000X.InterfaceC50425OSd
    public final void CLQ(Uri uri, MXU mxu, JKA jka) {
        String strA00;
        AbstractC165637oT.A11(1, mxu, uri, jka);
        mxu.A00();
        NGH ngh = this.A00;
        boolean z = ngh instanceof C45173LUq;
        Set set = z ? ((C45173LUq) ngh).A03 : ((C45172LUp) ngh).A01;
        if ((set.contains(uri.toString()) || set.contains("*")) && (strA00 = mxu.A00()) != null) {
            (z ? ((C45173LUq) ngh).A04 : ((C45172LUp) ngh).A02).invoke(AbstractC44815L6u.A0k(strA00, 0), C24750yX.A03(uri), jka);
        }
    }
}
