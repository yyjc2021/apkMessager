package p000X;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.2nD */
/* loaded from: classes2.dex */
public final class C59642nD implements C46a {
    public final Set A00 = new HashSet();

    @Override // p000X.C46a
    public int Afn() {
        return 1702;
    }

    @Override // p000X.C46a
    public void Bwy(int i) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC75813df) it.next()).CFN();
        }
    }
}
