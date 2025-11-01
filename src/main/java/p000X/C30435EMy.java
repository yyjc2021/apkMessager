package p000X;

import java.util.List;

/* renamed from: X.EMy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30435EMy implements InterfaceC21958AdH {
    public final /* synthetic */ C30431EMu A00;

    public C30435EMy(C30431EMu c30431EMu) {
        this.A00 = c30431EMu;
    }

    @Override // p000X.InterfaceC21958AdH
    public void CQK(C2JS c2js, C2JT c2jt) {
        C30431EMu c30431EMu = this.A00;
        ((AbstractC63092tJ) C273418w.A0D(c30431EMu.A0D)).A0J("channel_list");
        if (c2js != null && c2jt != null) {
            c2js.mResultSet.getCount();
            ((C30434EMx) C18N.A0q(c30431EMu.A0O)).A00(c2js, c2jt);
            return;
        }
        C22G c22gA0G = AbstractC22357AkI.A0G(c30431EMu.A0B);
        List list = (List) c30431EMu.A0N.get();
        if (list == null) {
            list = C17700kr.A00;
        }
        c22gA0G.A00(c30431EMu, new C56558SHp(list));
    }
}
