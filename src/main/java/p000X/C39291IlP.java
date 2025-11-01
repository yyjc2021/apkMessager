package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.IlP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39291IlP extends AbstractC131886Ir {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C37312HnF A01;
    public final /* synthetic */ String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39291IlP(FbUserSession fbUserSession, C37312HnF c37312HnF, String str) {
        super(false);
        this.A02 = str;
        this.A01 = c37312HnF;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        String str;
        C6IN c6inA01 = HVH.A01(interfaceC21871Abq);
        C6IX c6ix = c6inA01.A01;
        if (c6ix == null || (str = c6inA01.A02) == null || !str.equals(this.A02)) {
            return;
        }
        this.A01.A0A.A03(this.A00, c6ix, str.hashCode(), true);
    }
}
