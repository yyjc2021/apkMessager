package p000X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.Gkl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35111Gkl implements InterfaceC44599KzJ {
    public C149806yJ A00;

    @Override // p000X.InterfaceC44599KzJ
    public void AOh(InterfaceC36288HMo interfaceC36288HMo, Integer num) {
        C24750yX.A0G(num, 0);
        this.A00.A01(interfaceC36288HMo, num);
    }

    @Override // p000X.InterfaceC44599KzJ
    public void CvE(C5QV c5qv, Message message, boolean z) {
    }

    @Override // p000X.InterfaceC44599KzJ
    public void Czr(Uri uri) throws Resources.NotFoundException {
        C136426aV c136426aVA00 = this.A00.A00();
        if (c136426aVA00 != null) {
            c136426aVA00.Czr(uri);
        }
    }

    @Override // p000X.InterfaceC44599KzJ
    public void Czt() throws Resources.NotFoundException {
        C136426aV c136426aVA00 = this.A00.A00();
        if (c136426aVA00 != null) {
            c136426aVA00.Czt();
        }
    }

    @Override // p000X.InterfaceC44599KzJ
    public void D5a(String str) throws Resources.NotFoundException {
        C24750yX.A0G(str, 0);
        C136426aV c136426aVA00 = this.A00.A00();
        if (c136426aVA00 != null) {
            c136426aVA00.D5a(str);
        }
    }

    @Override // p000X.InterfaceC44599KzJ
    public void D5c() throws Resources.NotFoundException {
        C136426aV c136426aVA00 = this.A00.A00();
        if (c136426aVA00 != null) {
            c136426aVA00.D5c();
        }
    }

    @Override // p000X.InterfaceC44599KzJ
    public void D5u(boolean z) throws Resources.NotFoundException {
        C136426aV c136426aVA00 = this.A00.A00();
        if (c136426aVA00 != null) {
            c136426aVA00.D5u(z);
        }
    }
}
