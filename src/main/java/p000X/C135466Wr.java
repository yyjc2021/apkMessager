package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Parcelable;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6Wr */
/* loaded from: classes4.dex */
public final class C135466Wr implements InterfaceC44599KzJ {
    public int A00;
    public Context A01;
    public C0X0 A02;
    public EBB A03;
    public ThreadViewColorScheme A04;
    public final C135476Ws A06 = (C135476Ws) AbstractC272018e.A05(65844);
    public C135486Wt A05 = (C135486Wt) AbstractC272018e.A05(65802);

    public static final C136426aV A00(C135466Wr c135466Wr) {
        C0X0 c0x0 = c135466Wr.A02;
        C136426aV c136426aV = (C136426aV) (c0x0 != null ? c0x0.A0a("extension_container_fragment") : null);
        if (c136426aV == null || !c136426aV.A1V()) {
            return null;
        }
        return c136426aV;
    }

    public final void A01(ExtensionParams extensionParams) {
        C24750yX.A0G(extensionParams, 0);
        EnumC32538FOo enumC32538FOo = extensionParams.A06;
        int i = extensionParams.A01;
        int i2 = extensionParams.A02;
        int i3 = extensionParams.A00;
        Parcelable parcelable = extensionParams.A03;
        EnumC32436FKd enumC32436FKd = extensionParams.A05;
        ThreadKey threadKey = extensionParams.A07;
        boolean z = extensionParams.A0A;
        boolean z2 = extensionParams.A0C;
        ExtensionParams extensionParamsA02 = EDJ.A02(parcelable, extensionParams.A04, enumC32436FKd, enumC32538FOo, threadKey, this.A04, extensionParams.A09, i3, i, i2, z, extensionParams.A0B, z2);
        AOh(new C35108Gki(this, extensionParamsA02), C0RG.A03);
    }

    @Override // p000X.InterfaceC44599KzJ
    @NeverInline
    public void AOh(InterfaceC36288HMo interfaceC36288HMo, Integer num) {
        C136426aV c136426aVA00;
        C24750yX.A0G(num, 0);
        C0X0 c0x0 = this.A02;
        if (c0x0 != null && (c136426aVA00 = A00(this)) != null) {
            c136426aVA00.A1Y(new C35110Gkk(c0x0, interfaceC36288HMo, c136426aVA00, this));
        } else if (interfaceC36288HMo != null) {
            interfaceC36288HMo.onSuccess();
        }
    }

    @Override // p000X.InterfaceC44599KzJ
    public void CvE(C5QV c5qv, Message message, boolean z) {
        EBB ebb;
        C24750yX.A0G(c5qv, 1);
        if (z && (ebb = this.A03) != null) {
            ebb.BjR("more_drawer");
        }
        EBB ebb2 = this.A03;
        if (ebb2 != null) {
            ((C136726b0) ebb2).A00.A1n(c5qv, message);
        }
    }

    @Override // p000X.InterfaceC44599KzJ
    public void Czr(Uri uri) throws Resources.NotFoundException {
        C136426aV c136426aVA00 = A00(this);
        if (c136426aVA00 != null) {
            c136426aVA00.Czr(uri);
        }
    }

    @Override // p000X.InterfaceC44599KzJ
    public void Czt() throws Resources.NotFoundException {
        C136426aV c136426aVA00 = A00(this);
        if (c136426aVA00 != null) {
            c136426aVA00.Czt();
        }
    }

    @Override // p000X.InterfaceC44599KzJ
    public void D5a(String str) throws Resources.NotFoundException {
        C24750yX.A0G(str, 0);
        C136426aV c136426aVA00 = A00(this);
        if (c136426aVA00 != null) {
            c136426aVA00.D5a(str);
        }
    }

    @Override // p000X.InterfaceC44599KzJ
    public void D5c() throws Resources.NotFoundException {
        C136426aV c136426aVA00 = A00(this);
        if (c136426aVA00 != null) {
            c136426aVA00.D5c();
        }
    }

    @Override // p000X.InterfaceC44599KzJ
    public void D5u(boolean z) throws Resources.NotFoundException {
        C136426aV c136426aVA00 = A00(this);
        if (c136426aVA00 != null) {
            c136426aVA00.D5u(z);
        }
    }
}
