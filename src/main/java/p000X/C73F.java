package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* renamed from: X.73F, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73F {
    public final FbUserSession A00;
    public final C73H A01;

    public C73F(FbUserSession fbUserSession, InterfaceC146816tC interfaceC146816tC, final InterfaceC164357m1 interfaceC164357m1, InterfaceC164357m1... interfaceC164357m1Arr) {
        C24750yX.A0G(interfaceC164357m1, 3);
        this.A00 = fbUserSession;
        InterfaceC164357m1 interfaceC164357m12 = new InterfaceC164357m1(interfaceC164357m1) { // from class: X.73G
            public final InterfaceC164357m1 A00;
            public final boolean A01;
            public final boolean A02;
            public volatile Object A03;

            {
                this.A00 = interfaceC164357m1;
                this.A01 = interfaceC164357m1.ApN();
                this.A02 = interfaceC164357m1.B9X();
            }

            @Override // p000X.InterfaceC164357m1
            public boolean ApN() {
                return this.A01;
            }

            @Override // p000X.InterfaceC164357m1
            public boolean B9X() {
                return this.A02;
            }

            @Override // p000X.InterfaceC164357m1
            public Object DFZ(Object obj) {
                Object objDFZ = this.A00.DFZ(obj);
                if (objDFZ == null || objDFZ.equals(this.A03)) {
                    return null;
                }
                this.A03 = objDFZ;
                return objDFZ;
            }
        };
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            final InterfaceC164357m1 interfaceC164357m13 = interfaceC164357m1Arr[i];
            if (interfaceC164357m13 != null) {
                arrayList.add(new InterfaceC164357m1(interfaceC164357m13) { // from class: X.73G
                    public final InterfaceC164357m1 A00;
                    public final boolean A01;
                    public final boolean A02;
                    public volatile Object A03;

                    {
                        this.A00 = interfaceC164357m13;
                        this.A01 = interfaceC164357m13.ApN();
                        this.A02 = interfaceC164357m13.B9X();
                    }

                    @Override // p000X.InterfaceC164357m1
                    public boolean ApN() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC164357m1
                    public boolean B9X() {
                        return this.A02;
                    }

                    @Override // p000X.InterfaceC164357m1
                    public Object DFZ(Object obj) {
                        Object objDFZ = this.A00.DFZ(obj);
                        if (objDFZ == null || objDFZ.equals(this.A03)) {
                            return null;
                        }
                        this.A03 = objDFZ;
                        return objDFZ;
                    }
                });
            }
            i++;
        } while (i < 6);
        this.A01 = new C73H(interfaceC146816tC, interfaceC164357m12, arrayList);
    }
}
