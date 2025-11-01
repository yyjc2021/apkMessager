package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Lbw */
/* loaded from: classes9.dex */
public final class C45323Lbw extends C89174Dt implements InterfaceC50814Oei {
    @Override // p000X.InterfaceC50814Oei
    public SXT AgN() {
        return AbstractC44815L6u.A0X(this);
    }

    @Override // p000X.InterfaceC50814Oei
    public EnumC46622MIe BCB() {
        return (EnumC46622MIe) this.A00.A08(EnumC46622MIe.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -43062483);
    }

    @Override // p000X.InterfaceC50814Oei
    public EnumC46623MIf BFd() {
        return (EnumC46623MIf) this.A00.A08(EnumC46623MIf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1345036493);
    }

    @Override // p000X.InterfaceC50814Oei
    public ImmutableList BGa() {
        ImmutableList immutableListA04 = this.A00.A04(-1848676866);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA04);
        Iterator<E> it = immutableListA04.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(new C45322Lbv(AbstractC44815L6u.A0N(it)));
        }
        return C18N.A0d(arrayListA1R);
    }
}
