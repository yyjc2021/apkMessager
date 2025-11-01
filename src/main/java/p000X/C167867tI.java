package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;

/* renamed from: X.7tI */
/* loaded from: classes5.dex */
public final class C167867tI implements InterfaceC44631Kzp {
    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        ImmutableList immutableList = ((C5WZ) ((C131016Ek) interfaceC21908AcS).A00).A01;
        if (immutableList.size() == 1) {
            String str = ((Photo) AbstractC12100Xa.A0U(immutableList)).A0H;
            C24750yX.A0C(str);
            if (str.length() != 0) {
                return true;
            }
        }
        return false;
    }
}
