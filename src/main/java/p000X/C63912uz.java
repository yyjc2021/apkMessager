package p000X;

import android.content.res.Resources;
import com.facebook.inject.FbInjector;

/* renamed from: X.2uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63912uz implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f253$t;
    public final Object A00;

    public C63912uz(Object obj, int i) {
        this.f253$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() throws Resources.NotFoundException {
        switch (this.f253$t) {
            case 0:
                return AbstractC272018e.A08(null, ((C106434zI) this.A00).A00, 99390);
            case 1:
                return AbstractC272018e.A06(66275);
            case 2:
                return AbstractC272018e.A05(98331);
            case 3:
                return AbstractC272018e.A08(FbInjector.A00(), null, 66264);
            default:
                C6SR c6sr = (C6SR) this.A00;
                c6sr.A1Y();
                C136646ar c136646ar = c6sr.A0a;
                if (c136646ar != null) {
                    return c136646ar;
                }
                AnonymousClass066.A00(c136646ar);
                throw C0RU.createAndThrow();
        }
    }
}
