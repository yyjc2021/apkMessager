package p000X;

import java.util.List;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.Okl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51137Okl {
    public final String A05;
    public List A00 = C17700kr.A00;
    public final List A03 = AnonymousClass001.A0t();
    public final Set A06 = AnonymousClass001.A0x();
    public final List A02 = AnonymousClass001.A0t();
    public final List A01 = AnonymousClass001.A0t();
    public final List A04 = AnonymousClass001.A0t();

    public C51137Okl(String str) {
        this.A05 = str;
    }

    public final void A00(String str, List list, SerialDescriptor serialDescriptor) {
        C24750yX.A0G(str, 0);
        C18P.A1I(serialDescriptor, list);
        if (!this.A06.add(str)) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Element with name '", str, "' is already registered in ", this.A05));
        }
        this.A03.add(str);
        this.A02.add(serialDescriptor);
        this.A01.add(list);
        this.A04.add(false);
    }
}
