package p000X;

import java.io.File;
import java.net.URL;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Pud */
/* loaded from: classes10.dex */
public final class C52857Pud {
    public PeT A00;
    public File A01;
    public URL A02;

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00() {
        int i;
        List listA1H = AbstractC16250gj.A1H(this.A01, this.A02, null);
        if ((listA1H instanceof Collection) && listA1H.isEmpty()) {
            i = 0;
        } else {
            Iterator it = listA1H.iterator();
            i = 0;
            while (it.hasNext()) {
                if (it.next() != null && (i = i + 1) < 0) {
                    AbstractC16250gj.A1K();
                    throw C0RU.createAndThrow();
                }
            }
        }
        boolean z = this.A00 == PeT.A04 ? 1 : 0;
        int i2 = !z;
        if (i == i2) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Invalid input: isNoInputMediaType = ");
        sbA0k.append(z);
        sbA0k.append(" so expected ");
        sbA0k.append(i2);
        sbA0k.append(" source(s), but found ");
        sbA0k.append(i);
        sbA0k.append(".sourceFile = ");
        sbA0k.append(this.A01);
        sbA0k.append(", url = ");
        sbA0k.append(this.A02);
        throw new C55183Rc3(EnumC52176Peg.A07, AnonymousClass001.A0Z(null, ", drawable = ", sbA0k), null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C52857Pud c52857Pud = (C52857Pud) obj;
                if (!AbstractC54086QoK.A0C(this.A02, c52857Pud.A02) || !AbstractC54086QoK.A0C(this.A01, c52857Pud.A01) || !AbstractC54086QoK.A0C(this.A00, c52857Pud.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(this.A02, this.A01, null, this.A00);
    }
}
