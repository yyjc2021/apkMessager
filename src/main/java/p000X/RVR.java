package p000X;

import android.util.Log;

/* loaded from: classes10.dex */
public final class RVR implements Runnable {
    public static final String __redex_internal_original_name = "FBMediaCompositionPlayer$onPlayerExceptionCallback$1";
    public final /* synthetic */ RBW A00;
    public final /* synthetic */ InterfaceC55732RnX A01;
    public final /* synthetic */ EnumC52188Pet A02;
    public final /* synthetic */ EnumC52176Peg A03;
    public final /* synthetic */ Throwable A04;

    public RVR(RBW rbw, InterfaceC55732RnX interfaceC55732RnX, EnumC52188Pet enumC52188Pet, EnumC52176Peg enumC52176Peg, Throwable th) {
        this.A01 = interfaceC55732RnX;
        this.A02 = enumC52188Pet;
        this.A00 = rbw;
        this.A04 = th;
        this.A03 = enumC52176Peg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC55732RnX interfaceC55732RnX = this.A01;
        EnumC52188Pet enumC52188Pet = this.A02;
        String str = this.A00.A0s;
        Throwable th = this.A04;
        String stackTraceString = Log.getStackTraceString(th);
        C24750yX.A0F(stackTraceString);
        interfaceC55732RnX.CKb(enumC52188Pet, this.A03, str, stackTraceString, th);
    }
}
