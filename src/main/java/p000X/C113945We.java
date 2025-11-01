package p000X;

import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;

/* renamed from: X.5We */
/* loaded from: classes4.dex */
public final class C113945We extends AbstractC187088rA {
    public final VideoAttachment A00;
    public final InterfaceC21902AcM A01;

    public C113945We(C130846Do c130846Do) {
        super(c130846Do);
        this.A01 = C5W3.A0Y;
        VideoAttachment videoAttachment = c130846Do.A00;
        if (videoAttachment == null) {
            throw C18N.A0j();
        }
        this.A00 = videoAttachment;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        C130846Do c130846Do = new C130846Do(this);
        c130846Do.A00 = this.A00;
        return c130846Do;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C113945We;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A01;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C113945We) && this.A00.equals(((C113945We) obj).A00) && super.equals(obj));
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        return C18N.A07(this.A00, super.hashCode() * 31);
    }

    @Override // p000X.AbstractC187088rA
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[VideoMessage videoAttachment=");
        AbstractC93764aE.A1C(sbA0k, this.A00);
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
