package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.9Wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C198049Wx extends AbstractC187088rA {
    public InterfaceC21902AcM A00;
    public Photo A01;
    public String A02;

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C198049Wx;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A00;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C198049Wx) {
                C198049Wx c198049Wx = (C198049Wx) obj;
                if (!C24750yX.areEqual(this.A02, c198049Wx.A02) || !C24750yX.areEqual(this.A01, c198049Wx.A01) || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass001.A04(this.A02, super.hashCode() * 31));
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[AvatarDetailMessage avatarOwnerPk=");
        sbA0k.append(this.A02);
        sbA0k.append(", avatarAsset=%");
        sbA0k.append(this.A01);
        sbA0k.append(", super=");
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
