package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.6xW */
/* loaded from: classes4.dex */
public final class C149316xW implements InterfaceC44631Kzp {
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0017, code lost:
    
        if (r2 == null) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0039  */
    @Override // p000X.InterfaceC44631Kzp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        boolean z;
        C24750yX.A0G(interfaceC21908AcS, 0);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        C5WZ c5wz = interfaceC164647mX instanceof C5WZ ? (C5WZ) interfaceC164647mX : null;
        if (!(interfaceC164647mX instanceof C113945We)) {
            interfaceC164647mX = null;
        }
        if (c5wz != null) {
            Photo photo = (Photo) AbstractC12100Xa.A0Z(c5wz.A01);
            if (photo != null) {
                z = true;
                if (!photo.A0K) {
                }
                C142676lq c142676lq = (C142676lq) c131016Ek.A01.A01.A00(C142676lq.A01);
                EnumC142686lr enumC142686lr = c142676lq != null ? c142676lq.A00 : null;
                if (z && enumC142686lr != EnumC142686lr.A04 && enumC142686lr != null) {
                    return true;
                }
            }
            return false;
        }
        z = false;
        C142676lq c142676lq2 = (C142676lq) c131016Ek.A01.A01.A00(C142676lq.A01);
        if (c142676lq2 != null) {
        }
        if (z) {
        }
        return false;
    }
}
