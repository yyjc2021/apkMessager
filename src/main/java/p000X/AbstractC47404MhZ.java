package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.MhZ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47404MhZ {
    public static final C46981MZb A00(InterfaceC50826Oeu interfaceC50826Oeu) {
        String string;
        String string2;
        C24750yX.A0G(interfaceC50826Oeu, 0);
        String id = interfaceC50826Oeu.getId();
        if (id == null) {
            throw AnonymousClass001.A0P("id is null");
        }
        EnumC46618MIa enumC46618MIaAaB = interfaceC50826Oeu.AaB();
        if (enumC46618MIaAaB == null || (string = enumC46618MIaAaB.toString()) == null) {
            throw AnonymousClass001.A0P("status is null expected not null");
        }
        EnumC46619MIb enumC46619MIbAaC = interfaceC50826Oeu.AaC();
        if (enumC46619MIbAaC == null || (string2 = enumC46619MIbAaC.toString()) == null) {
            throw AnonymousClass001.A0P("authTicketType is null expected non null");
        }
        String strAot = interfaceC50826Oeu.Aot();
        if (strAot == null) {
            throw AnonymousClass001.A0P("finger print is null expected non null");
        }
        int iBLH = interfaceC50826Oeu.BLH();
        String strAZi = interfaceC50826Oeu.AZi();
        ImmutableList immutableListAaA = interfaceC50826Oeu.AaA();
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListAaA);
        Iterator<E> it = immutableListAaA.iterator();
        while (it.hasNext()) {
            InterfaceC50799OeT interfaceC50799OeT = (InterfaceC50799OeT) it.next();
            String strAdy = interfaceC50799OeT.Ady();
            if (strAdy == null) {
                throw AnonymousClass001.A0P("capability null , expected nonnull");
            }
            int iBLH2 = interfaceC50799OeT.BLH();
            MZK mzk = new MZK();
            mzk.A01 = strAdy;
            mzk.A00 = iBLH2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(mzk);
        }
        C24750yX.A0J(string, string2);
        C46981MZb c46981MZb = new C46981MZb();
        c46981MZb.A05 = id;
        c46981MZb.A03 = string;
        c46981MZb.A02 = string2;
        c46981MZb.A04 = strAot;
        c46981MZb.A06 = arrayListA1R;
        c46981MZb.A00 = iBLH;
        c46981MZb.A01 = strAZi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46981MZb;
    }
}
