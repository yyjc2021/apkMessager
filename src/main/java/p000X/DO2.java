package p000X;

import android.content.Intent;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DO2 implements InterfaceC44615KzZ {
    public final /* synthetic */ CEU A00;

    public DO2(CEU ceu) {
        this.A00 = ceu;
    }

    @Override // p000X.InterfaceC44615KzZ
    public void AHg(InterfaceC44533KyF interfaceC44533KyF, String[] strArr) {
        C24750yX.A0G(strArr, 0);
        CEU ceu = this.A00;
        C49799Nzc c49799Nzc = new C49799Nzc(ceu, interfaceC44533KyF, 1);
        InterfaceC165107nL interfaceC165107nL = ceu.A06;
        if (interfaceC165107nL != null) {
            interfaceC165107nL.AHf(c49799Nzc, strArr);
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void BnC() {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void Bss() {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void Byr() {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void C48(Intent intent) {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void C6b() {
        Function0 function0 = this.A00.A08;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void C6c() {
        Function0 function0 = this.A00.A09;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CAZ(MediaResource mediaResource) {
    }

    @Override // p000X.InterfaceC44615KzZ
    public /* bridge */ /* synthetic */ void CEO(Boolean bool) {
    }

    @Override // p000X.InterfaceC44615KzZ
    public /* bridge */ /* synthetic */ void CEP(Boolean bool) {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CO8(MediaResource mediaResource, String str) {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CTE() {
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CUe(C40821JTx c40821JTx, MediaResource mediaResource) {
        C24750yX.A0G(mediaResource, 0);
        Function1 function1 = this.A00.A0A;
        if (function1 != null) {
            function1.invoke(mediaResource);
        }
    }

    @Override // p000X.InterfaceC44615KzZ
    public void CZQ() {
    }
}
