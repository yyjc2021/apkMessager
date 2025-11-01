package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.Display;
import android.view.WindowManager;
import kotlin.jvm.functions.Function0;

/* loaded from: classes10.dex */
public final class P2U extends P38 implements InterfaceC56128RwT {
    public int A00;
    public int A01;
    public Handler A02;
    public final Context A03;
    public final C8F9 A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final boolean A07;

    public P2U(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        this.A07 = true;
        this.A04 = AbstractC50863Ofy.A0U();
        Context context = interfaceC56103Rvt.getContext();
        C24750yX.A0C(context);
        this.A03 = context;
        Integer num = C0RG.A0C;
        this.A05 = AnonymousClass016.A00(num, new C55321RfK(this, 19));
        this.A06 = AnonymousClass016.A00(num, new C55321RfK(this, 20));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[Catch: RuntimeException -> 0x0049, PHI: r0
      0x0033: PHI (r0v6 android.view.Display) = (r0v5 android.view.Display), (r0v16 android.view.Display) binds: [B:10:0x0031, B:6:0x0023] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {RuntimeException -> 0x0049, blocks: (B:3:0x0001, B:5:0x0012, B:11:0x0033, B:7:0x0025, B:9:0x002d), top: B:25:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025 A[Catch: RuntimeException -> 0x0049, TryCatch #0 {RuntimeException -> 0x0049, blocks: (B:3:0x0001, B:5:0x0012, B:11:0x0033, B:7:0x0025, B:9:0x002d), top: B:25:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A00(P2U p2u) {
        try {
            P3F p3f = InterfaceC56151Rwq.A00;
            InterfaceC56160Rwz interfaceC56160RwzA0D = p2u.A0D(p3f);
            C24750yX.A0C(interfaceC56160RwzA0D);
            if (((InterfaceC56151Rwq) interfaceC56160RwzA0D).BRk()) {
                InterfaceC56160Rwz interfaceC56160RwzA0D2 = p2u.A0D(p3f);
                C24750yX.A0C(interfaceC56160RwzA0D2);
                Display defaultDisplay = ((InterfaceC56151Rwq) interfaceC56160RwzA0D2).B7A().getDisplay();
                if (defaultDisplay == null) {
                    WindowManager windowManagerA0X = AbstractC50864Ofz.A0X(p2u.A03);
                    if (windowManagerA0X != null && (defaultDisplay = windowManagerA0X.getDefaultDisplay()) != null) {
                        int rotation = defaultDisplay.getRotation();
                        if (rotation == 1) {
                            return 90;
                        }
                        if (rotation == 2) {
                            return 180;
                        }
                        if (rotation == 3) {
                            return 270;
                        }
                    }
                }
            }
        } catch (RuntimeException unused) {
        }
        return 0;
    }

    public static final void A01(P2U p2u, final Function0 function0) {
        Handler handler = p2u.A02;
        if (handler == null) {
            Q6E q6e = InterfaceC56157Rww.A00;
            InterfaceC56103Rvt interfaceC56103Rvt = ((P38) p2u).A00;
            if (interfaceC56103Rvt.BVy(q6e)) {
                p2u.A02 = InterfaceC56103Rvt.A00(interfaceC56103Rvt, q6e);
            }
            handler = p2u.A02;
            if (handler == null) {
                function0.invoke();
                return;
            }
        }
        handler.post(new Runnable() { // from class: X.RLk
            public static final String __redex_internal_original_name = "OrientationControllerImpl$sam$java_lang_Runnable$0";

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                function0.invoke();
            }
        });
    }

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        InterfaceC56160Rwz interfaceC56160RwzA0D = A0D(InterfaceC56151Rwq.A00);
        C24750yX.A0C(interfaceC56160RwzA0D);
        ((InterfaceC56151Rwq) interfaceC56160RwzA0D).A7M((InterfaceC55933Rsk) this.A05.getValue());
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        P3F p3f = InterfaceC56128RwT.A00;
        C24750yX.A0D(p3f);
        return p3f;
    }
}
