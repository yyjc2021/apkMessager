package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8Gb */
/* loaded from: classes5.dex */
public final class C175278Gb extends AbstractC90684La {
    public Activity A00;
    public Window A01;
    public boolean A02;
    public Function0 A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final String A0A;
    public final C0K4 A0B;
    public final Context A0C;
    public final FbUserSession A0D;
    public final InterfaceC163487kX A0E;
    public final InterfaceC22214Ahr A0F;
    public final AbstractC190188xX A0G;
    public final C4JB A0H;

    public C175278Gb(Context context, FbUserSession fbUserSession, String str) {
        C24750yX.A0G(str, 3);
        this.A0D = fbUserSession;
        this.A0C = context;
        this.A0A = str;
        this.A06 = C273518x.A00(115534);
        this.A07 = C273518x.A00(68520);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A09 = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        this.A0B = AnonymousClass016.A00(C0RG.A0C, new C186548qD(this, 32));
        this.A0G = new C1916691h(this, 6);
        this.A0F = new C1916791i(this, 16);
        this.A0E = new InterfaceC163487kX() { // from class: X.8Gc
            @Override // p000X.InterfaceC163487kX
            public void BrH() {
            }

            @Override // p000X.InterfaceC163487kX
            public void CLU(Intent intent) {
                String action;
                C175278Gb c175278Gb;
                boolean z = false;
                C24750yX.A0G(intent, 0);
                if (intent.getAction() == null || (action = intent.getAction()) == null) {
                    return;
                }
                int iHashCode = action.hashCode();
                if (iHashCode != -1980154005) {
                    if (iHashCode != 490310653 || !action.equals(AbstractC93724aA.A00(942))) {
                        return;
                    }
                    c175278Gb = this.A00;
                    z = true;
                } else if (!action.equals(AbstractC93724aA.A00(943))) {
                    return;
                } else {
                    c175278Gb = this.A00;
                }
                c175278Gb.A02 = z;
                C175278Gb.A00(c175278Gb);
            }
        };
        this.A0H = new C188508ub(this, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C175278Gb c175278Gb) {
        boolean z;
        boolean z2;
        int i;
        if (c175278Gb.A01 == null || ((C40601pw) c175278Gb.A08.A00.get()).A05()) {
            return;
        }
        Window window = c175278Gb.A01;
        if (window == null) {
            throw AnonymousClass001.A0O();
        }
        window.setSoftInputMode(48);
        Integer num = ((C8J7) c175278Gb.A04.A00.get()).A07;
        Activity activity = c175278Gb.A00;
        if (num == C0RG.A01 && AbstractC165627oS.A0d(c175278Gb.A05).AXR() == 0 && !c175278Gb.A02) {
            z = true;
            if (activity == null) {
            }
        } else {
            z = false;
        }
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c175278Gb.A09.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        if (callModel != null) {
            z2 = callModel.inCallState == 2;
        }
        boolean z3 = false;
        boolean z4 = true;
        if (z) {
            z3 = true;
            z4 = false;
            i = 4;
        } else {
            if (z2) {
                z3 = true;
                z4 = false;
            }
            i = 0;
        }
        int i2 = i | 1024;
        if (!z4) {
            i2 |= 2;
        }
        int i3 = i2 | 512 | 256;
        if (z3) {
            i3 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        }
        Window window2 = c175278Gb.A01;
        if (window2 == null) {
            throw AnonymousClass001.A0O();
        }
        View decorView = window2.getDecorView();
        C24750yX.A0C(decorView);
        decorView.setSystemUiVisibility(i3);
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void Bom(Bundle bundle, View view, Fragment fragment) {
        C24750yX.A0G(view, 1);
        Activity activityA04 = C0DE.A04(view.getContext());
        if (activityA04 == null) {
            C24750yX.A0K(activityA04, "null cannot be cast to non-null type android.app.Activity");
            throw C0RU.createAndThrow();
        }
        Window window = activityA04.getWindow();
        if (window == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = window;
        this.A00 = activityA04;
        int iA00 = ((C125365vF) this.A07.A00.get()).A00(activityA04, C01872._name_removed__res_0x7f180007);
        window.addFlags(67108864);
        C43411vV.A02(window, iA00);
        window.addFlags(-2013265920);
        AbstractC43401vU.A03(window, iA00);
        WindowManager.LayoutParams attributes = window.getAttributes();
        C24750yX.A0C(attributes);
        attributes.layoutInDisplayCutoutMode = 1;
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void Bon(Fragment fragment) {
        this.A01 = null;
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CVk(Fragment fragment) {
        ((C8J7) this.A04.A00.get()).A08(this.A0G);
        ((InterfaceC22289Aj9) this.A05.A00.get()).A6M(this.A0F);
        C0M4 c0m4 = this.A06.A00;
        ((C99234kL) c0m4.get()).A03(this.A0E);
        this.A03 = ((C80113nm) this.A0B.getValue()).A01(new C186618qK(this, 21), true);
        ((C40601pw) this.A08.A00.get()).A02(this.A0H);
        this.A02 = ((C99234kL) c0m4.get()).A04(15);
        A00(this);
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CWv(Fragment fragment) {
        ((C8J7) this.A04.A00.get()).A09(this.A0G);
        ((InterfaceC22289Aj9) this.A05.A00.get()).Cov(this.A0F);
        C99234kL c99234kL = (C99234kL) this.A06.A00.get();
        InterfaceC163487kX interfaceC163487kX = this.A0E;
        synchronized (c99234kL.A03) {
            c99234kL.A02.A03(interfaceC163487kX);
        }
        Function0 function0 = this.A03;
        if (function0 != null) {
            function0.invoke();
        }
        this.A03 = null;
        ((C40601pw) this.A08.A00.get()).A03(this.A0H);
    }
}
