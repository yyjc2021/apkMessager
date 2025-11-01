package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.io.File;

/* renamed from: X.5Ow */
/* loaded from: classes4.dex */
public final class C5Ow {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C5Ow() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A01 = C273518x.A00(65994);
        this.A02 = C273518x.A00(16768);
        this.A04 = C273518x.A00(65993);
        this.A03 = C273518x.A00(32824);
    }

    public final C5P0 A00(int i) {
        String str;
        final int i2;
        C1S6 c1s6;
        if (i == 50089195) {
            str = "custom_fonts";
            i2 = 3;
        } else {
            if (i != 597024465) {
                throw AnonymousClass001.A0L("Cache name is not registered");
            }
            str = "audio";
            i2 = 2;
        }
        long j = 1;
        if (i == 50089195 || i == 597024465) {
            c1s6 = new C1S6(10485760L, 5242880L, 262144L, false, true);
        } else {
            j = -1;
            c1s6 = new C1S6(0L, 0L, 0L, false, false);
        }
        long j2 = c1s6.A02;
        long j3 = c1s6.A01;
        long j4 = c1s6.A00;
        InterfaceC90384Js interfaceC90384Js = new InterfaceC90384Js() { // from class: X.5Ox
            @Override // p000X.InterfaceC90384Js
            public /* bridge */ /* synthetic */ Object get() {
                File fileA02 = C28871Gq.A04.A01(this.A01.A00).A02(i2);
                fileA02.getClass();
                return fileA02;
            }
        };
        C0M4 c0m4 = this.A01.A00;
        C112485Oy c112485Oy = new C112485Oy((InterfaceC89704Gj) c0m4.get(), interfaceC90384Js, str, (int) j);
        C49232Ez c49232Ez = new C49232Ez();
        return new C5P0((InterfaceC89704Gj) c0m4.get(), new C49002Eb(((C2EZ) this.A02.A00.get()).A00(AbstractC10760Rg.A0Z(str, "_file"))), c49232Ez, c112485Oy, (AbstractC63482u7) this.A04.A00.get(), ((C4HZ) this.A03.A00.get()).AVH(), j2, j4, j3);
    }
}
