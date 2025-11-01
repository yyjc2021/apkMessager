package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.LdF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45397LdF extends C89174Dt implements InterfaceC50826Oeu {
    @Override // p000X.InterfaceC50826Oeu
    public String AZi() {
        return this.A00.A0B(1023900298);
    }

    @Override // p000X.InterfaceC50826Oeu
    public ImmutableList AaA() {
        ImmutableList immutableListA04 = this.A00.A04(-1379637006);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45396LdE(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }

    @Override // p000X.InterfaceC50826Oeu
    public EnumC46618MIa AaB() {
        return (EnumC46618MIa) this.A00.A08(EnumC46618MIa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -921188818);
    }

    @Override // p000X.InterfaceC50826Oeu
    public EnumC46619MIb AaC() {
        return (EnumC46619MIb) this.A00.A08(EnumC46619MIb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1212095370);
    }

    @Override // p000X.InterfaceC50826Oeu
    public String Aot() {
        return this.A00.A0B(-1375934236);
    }

    @Override // p000X.InterfaceC50826Oeu
    public int BLH() {
        return this.A00.A00(115180);
    }

    @Override // p000X.InterfaceC50826Oeu
    public String getId() {
        return AbstractC44814L6t.A0m(this);
    }
}
