package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KGX implements C10l {

    /* renamed from: $t */
    public final int f2413$t;
    public final Object A00;
    public final Object A01;

    public KGX(Object obj, Object obj2, int i) {
        this.f2413$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C10l
    public /* bridge */ /* synthetic */ Object get() {
        return this.f2413$t != 0 ? Boolean.valueOf(C18N.A1X((InterfaceC90164Io) this.A01, 36323938584384430L)) : ((C40269J7o) this.A00).A0I.A02((FbUserSession) this.A01);
    }
}
