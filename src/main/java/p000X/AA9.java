package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes5.dex */
public final class AA9 implements InterfaceC1518878t {
    public String[] A01;
    public final Context A02;
    public final C0X0 A03;
    public final FbUserSession A04;
    public final AbstractC90674Kz A06;
    public final C136746b2 A07;
    public final C136756b3 A08;
    public final EBB A09;
    public final ThreadKey A0A;
    public final ThreadSummary A0B;
    public final MigColorScheme A0D;
    public final InterfaceC165107nL A0E;
    public final Capabilities A0F;
    public final C4H2 A05 = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0C = C1YE.A01;

    public AA9(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C136746b2 c136746b2, C136756b3 c136756b3, EBB ebb, ThreadKey threadKey, ThreadSummary threadSummary, MigColorScheme migColorScheme, InterfaceC165107nL interfaceC165107nL, Capabilities capabilities) {
        this.A02 = context;
        this.A04 = fbUserSession;
        this.A06 = abstractC90674Kz;
        this.A09 = ebb;
        this.A0A = threadKey;
        this.A0B = threadSummary;
        this.A0F = capabilities;
        this.A07 = c136746b2;
        this.A03 = c0x0;
        this.A08 = c136756b3;
        this.A0E = interfaceC165107nL;
        this.A0D = migColorScheme;
    }

    @Override // p000X.InterfaceC1518878t
    public C180058dK AfS(String str) {
        C18N.A19();
        C1YE c1ye = this.A0C;
        c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "getComposerButton");
        c1ye.A00();
        return null;
    }

    @Override // p000X.InterfaceC1518878t
    public String[] B1f() {
        String[] strArr = this.A01;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        if (i == -1) {
            i = 0;
            this.A00 = 0;
        }
        String[] strArr2 = new String[i];
        this.A01 = strArr2;
        return strArr2;
    }

    @Override // p000X.InterfaceC1518878t
    public boolean BaS(String str) {
        C18N.A19();
        C1YE c1ye = this.A0C;
        c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "isReallyNeeded");
        c1ye.A00();
        return false;
    }

    @Override // p000X.InterfaceC1518878t
    public boolean Bo4(Intent intent, String str, int i, int i2) {
        C18N.A19();
        C1YE c1ye = this.A0C;
        c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onActivityResult");
        c1ye.A00();
        return false;
    }

    @Override // p000X.InterfaceC1518878t
    public void Buo(String str) {
        C18N.A19();
        C1YE c1ye = this.A0C;
        c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onClick");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC1518878t
    public void CFu(String str) {
        C18N.A19();
        C1YE c1ye = this.A0C;
        c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onMoreDrawerKeyboardOpened");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC1518878t
    public void CFv(String str) {
        C18N.A19();
        C1YE c1ye = this.A0C;
        c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onMoreDrawerKeyboardOpenedExposure");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC1518878t
    public void Ca0(String str) {
        C18N.A19();
        C1YE c1ye = this.A0C;
        c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onThreadUpdated");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC1518878t
    public void Cf5() {
        C18N.A19();
        C1YE c1ye = this.A0C;
        c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onZeroRatingDialogCancel");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC1518878t
    public boolean Cf6(Integer num, Object obj, String str) {
        C18N.A19();
        C1YE c1ye = this.A0C;
        c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onZeroRatingDialogConfirm");
        c1ye.A00();
        return false;
    }
}
