package p000X;

import android.content.Context;
import android.os.Handler;
import android.widget.FrameLayout;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JSS {
    public Context A00;
    public Handler A01;
    public FrameLayout A02;
    public InterfaceC44385Kvo A03;

    public JSS(Context context, InterfaceC44385Kvo interfaceC44385Kvo) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A03 = interfaceC44385Kvo;
        this.A01 = AnonymousClass001.A09();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
