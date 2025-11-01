package p000X;

import android.os.Handler;
import androidx.media3.common.util.Util;

/* renamed from: X.QzK */
/* loaded from: classes10.dex */
public final class C54265QzK implements C6P7 {
    public InterfaceC55972RtY A00;
    public boolean A01;
    public final C6N2 A02;
    public final /* synthetic */ C54266QzL A03;

    public C54265QzK(C54266QzL c54266QzL, C6N2 c6n2) {
        this.A03 = c54266QzL;
        this.A02 = c6n2;
    }

    @Override // p000X.C6P7
    public void release() {
        Handler handler = this.A03.A02;
        AbstractC116205dI.A01(handler);
        Util.A0O(handler, new Runnable() { // from class: X.RLF
            public static final String __redex_internal_original_name = "DefaultDrmSessionManager$PreacquiredSessionReference$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C54265QzK c54265QzK = this.A00;
                if (c54265QzK.A01) {
                    return;
                }
                InterfaceC55972RtY interfaceC55972RtY = c54265QzK.A00;
                if (interfaceC55972RtY != null) {
                    interfaceC55972RtY.Cmj(c54265QzK.A02);
                }
                c54265QzK.A03.A0G.remove(c54265QzK);
                c54265QzK.A01 = true;
            }
        });
    }
}
