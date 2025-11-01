package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.6BU */
/* loaded from: classes4.dex */
public final class C6BU extends C7MC {
    public InterfaceC21902AcM A00;

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        C7M6 c7m6 = new C7M6(this);
        ((C7MB) c7m6).A00 = C18N.A0c();
        ((C7MB) c7m6).A00 = ((C7MC) this).A00;
        return c7m6;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return (obj instanceof C6BU) && (obj instanceof AbstractC187088rA);
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A00;
    }

    @Override // p000X.C7MC, p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6BU) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // p000X.C7MC, p000X.AbstractC187088rA
    public String toString() {
        ImmutableList immutableList = ((C7MC) this).A00;
        String strA0b = AbstractC12100Xa.A0b(", ", "[", "]", immutableList, C160947gK.A00, 3);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[MultiPhotoMessage photosCount=");
        sbA0k.append(immutableList.size());
        sbA0k.append(", photoMessages=");
        sbA0k.append(strA0b);
        sbA0k.append(" super=");
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
