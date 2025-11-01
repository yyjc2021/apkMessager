package p000X;

/* loaded from: classes5.dex */
public final class AQZ implements Runnable {
    public static final String __redex_internal_original_name = "MessageListSectionsHelper$17";
    public final /* synthetic */ C134476Sv A00;

    public AQZ(C134476Sv c134476Sv) {
        this.A00 = c134476Sv;
    }

    @Override // java.lang.Runnable
    public void run() {
        C134476Sv c134476Sv = this.A00;
        c134476Sv.A0N.A1D(c134476Sv.A08);
        int iA1r = c134476Sv.A07.A1r();
        int top = c134476Sv.A0N.getChildCount() != 0 ? c134476Sv.A0N.getChildAt(0).getTop() : 0;
        c134476Sv.A07.A23(true);
        c134476Sv.A07.CuE(iA1r, top);
    }
}
