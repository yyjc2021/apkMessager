package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Jnm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41799Jnm {
    public static final Integer[] A0A = {0, 2, 1};
    public int A00;
    public R7L A01;
    public Function1 A02;
    public Function1 A03;
    public boolean A05;
    public final C273418w A06 = C273518x.A00(32821);
    public final C273418w A07 = C273318u.A00(82688);
    public boolean A04 = true;
    public final KBQ A09 = new KBQ(this);
    public final K4B A08 = new K4B();

    public final void A00() {
        if (this.A04) {
            return;
        }
        int i = this.A00 + 1;
        Integer[] numArr = A0A;
        int i2 = i % 3;
        this.A00 = i2;
        R7L r7l = this.A01;
        if (r7l == null) {
            C24750yX.A0O("liteCameraController");
            throw C0RU.createAndThrow();
        }
        R7L.A00(r7l).Cz7(numArr[i2].intValue());
    }

    public final void A01() {
        boolean z = this.A05;
        this.A05 = !z;
        float f = z ? 0.0f : 1.0f;
        R7L r7l = this.A01;
        if (r7l == null) {
            C24750yX.A0O("liteCameraController");
            throw C0RU.createAndThrow();
        }
        R7L.A00(r7l).Cys(f);
    }

    public final void A02(Context context) {
        C40265J7g c40265J7g = (C40265J7g) C28231Dh.A01(context, 114881);
        KBQ kbq = this.A09;
        C24750yX.A0G(kbq, 0);
        c40265J7g.A07.remove(kbq);
        if (c40265J7g.A08) {
            c40265J7g.A08 = false;
            c40265J7g.A05.disable();
            c40265J7g.A00.unregisterComponentCallbacks(c40265J7g.A06);
        }
        R7L r7l = this.A01;
        if (r7l == null) {
            C24750yX.A0O("liteCameraController");
            throw C0RU.createAndThrow();
        }
        r7l.pause();
    }

    public final void A03(Context context) {
        C40265J7g c40265J7g = (C40265J7g) C28231Dh.A01(context, 114881);
        KBQ kbq = this.A09;
        C24750yX.A0G(kbq, 0);
        c40265J7g.A07.add(kbq);
        c40265J7g.A00();
        R7L r7l = this.A01;
        if (r7l == null) {
            C24750yX.A0O("liteCameraController");
            throw C0RU.createAndThrow();
        }
        r7l.resume();
    }

    public final void A04(Context context, FrameLayout frameLayout) {
        R7L r7lA00 = AbstractC53628QTy.A00(context, new QHH(71000000L, 50000000L), "messenger_camera_profile");
        this.A01 = r7lA00;
        r7lA00.A07(1);
        r7lA00.A08(921600);
        R7L.A00(r7lA00).D2n(2097152);
        ((InterfaceC56147Rwm) r7lA00.A00.AfJ(InterfaceC56147Rwm.A00)).CwN();
        ((C51678OxX) R7L.A00(r7lA00)).A0U = true;
        ((C51678OxX) R7L.A00(r7lA00)).A0R = false;
        R7L.A00(r7lA00).D3N(9, 16);
        R7L r7l = this.A01;
        if (r7l == null) {
            C24750yX.A0O("liteCameraController");
            throw C0RU.createAndThrow();
        }
        frameLayout.addView(r7l.A04());
        A03(context);
    }

    public final void A05(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        JU6 ju6 = new JU6();
        ju6.A05 = true;
        ju6.A07 = false;
        ju6.A06 = false;
        ju6.A00 = null;
        ju6.A03 = false;
        ju6.A04 = true;
        ju6.A01 = false;
        ju6.A02 = false;
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 114893);
        ju6.A07 = true;
        ju6.A03 = false;
        ju6.A00 = ((N22) c29931LmA0L.get()).A01("photo", ".png");
        R7L r7l = this.A01;
        if (r7l == null) {
            C24750yX.A0O("liteCameraController");
            throw C0RU.createAndThrow();
        }
        r7l.A0C(ju6, new K4A(fbUserSession, this), this.A08);
    }
}
