package p000X;

import java.io.ByteArrayOutputStream;
import java.util.Iterator;

/* renamed from: X.4jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C98914jk extends AbstractC64442vy {
    @Override // p000X.AbstractC64442vy
    public /* bridge */ /* synthetic */ AbstractC64462w0 A03(AbstractC64462w0 abstractC64462w0, String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C42L c42lA02 = C40Y.A01().A02(byteArrayOutputStream);
        if (!c42lA02.A0A(this)) {
            throw AnonymousClass001.A0P("Couldn't lock newly created batch");
        }
        Iterator it = this.A09.iterator();
        while (it.hasNext()) {
            it.next();
        }
        return new C98984jr(c42lA02, this, byteArrayOutputStream);
    }

    @Override // p000X.AbstractC64442vy
    public /* bridge */ /* synthetic */ Object A04() {
        AbstractC64462w0 abstractC64462w0 = this.A02;
        if (abstractC64462w0 == null) {
            return null;
        }
        return ((C98984jr) abstractC64462w0).A00;
    }
}
