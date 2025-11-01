package p000X;

import android.app.Application;

/* renamed from: X.0sK */
/* loaded from: classes.dex */
public final class C21830sK implements InterfaceC20940qo {
    public static final C21830sK A00 = ;

    @Override // p000X.InterfaceC20940qo
    public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
        C24750yX.A0G(c21070r1, 0);
        Application application = c21070r1.A08;
        C24750yX.A0C(application);
        return new InterfaceC13230bV(application) { // from class: X.036
            public final Application A00;

            @Override // p000X.InterfaceC13230bV
            public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
                C24750yX.A0G(c19700oY, 0);
                String strA01 = C1BE.A00(this.A00).A01();
                C24750yX.A0C(strA01);
                c19700oY.A0A(AbstractC19630oQ.A9T, strA01);
            }

            @Override // p000X.InterfaceC13230bV
            public Integer B1V() {
                return C0RG.A0q;
            }

            public AnonymousClass036(Application application2) {
                this.A00 = application2;
            }

            @Override // p000X.InterfaceC13230bV
            public /* synthetic */ boolean BRP(Integer num) {
                return false;
            }
        };
    }
}
