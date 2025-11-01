package p000X;

import android.app.Activity;
import android.widget.LinearLayout;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.google.common.base.Optional;

/* renamed from: X.8ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188508ub implements C4JB {

    /* renamed from: $t */
    public final int f569$t;
    public final Object A00;

    public C188508ub(Object obj, int i) {
        this.f569$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4JB
    public final void CK3() {
        InterfaceC22323Ajk interfaceC22323Ajk;
        C175798Ik c175798Ik;
        DialogC39082Ift dialogC39082Ift;
        DialogC39082Ift dialogC39082Ift2;
        LinearLayout linearLayout;
        switch (this.f569$t) {
            case 0:
                ActiveCallControls activeCallControls = (ActiveCallControls) this.A00;
                if (((C40601pw) activeCallControls.A0x.A00.get()).A05() && (linearLayout = activeCallControls.A0A) != null) {
                    linearLayout.setVisibility(4);
                    break;
                }
                break;
            case 1:
                ActiveCallControls.A07((ActiveCallControls) this.A00, !AbstractC165637oT.A1X(r1.A0x));
                break;
            case 2:
                C8GI c8gi = (C8GI) this.A00;
                c8gi.A0a(new C8KW(C8GI.A06(c8gi)));
                if (!((C40601pw) c8gi.A0W.A00.get()).A05()) {
                    C8GI.A0F(c8gi);
                    break;
                } else {
                    C8GI.A0B(c8gi);
                    break;
                }
            case 3:
                C176178Kg.A01((C176178Kg) this.A00);
                break;
            case 4:
                C8J7 c8j7 = (C8J7) this.A00;
                c8j7.A0A(((C40601pw) c8j7.A0O.A00.get()).A05() ? C0RG.A01 : ((C8JB) c8j7.A0L.A00.get()).A02 != C8JC.A08 ? C0RG.A0N : C0RG.A00);
                break;
            case 5:
                C8JB.A07((C8JB) this.A00);
                break;
            case 6:
                C8Km c8Km = (C8Km) this.A00;
                if (AbstractC165637oT.A1X(c8Km.A0B) && (dialogC39082Ift = c8Km.A00) != null && dialogC39082Ift.isShowing() && (dialogC39082Ift2 = c8Km.A00) != null) {
                    dialogC39082Ift2.dismiss();
                    break;
                }
                break;
            case 7:
                C8IO c8io = (C8IO) this.A00;
                if (!((C40601pw) c8io.A05.A00.get()).A05()) {
                    Activity activity = c8io.A00;
                    if (activity != null && (c175798Ik = c8io.A01) != null) {
                        c175798Ik.A00(activity, c8io.A03, C273418w.A0E(c8io.A06));
                        break;
                    }
                } else {
                    C175798Ik c175798Ik2 = c8io.A01;
                    if (c175798Ik2 != null) {
                        c175798Ik2.A01(c8io.A03);
                    }
                    C8GK c8gk = c8io.A02;
                    if (c8gk != null) {
                        c8gk.A00(C8G3.A00);
                        break;
                    }
                }
                break;
            case 8:
                C8HQ c8hq = (C8HQ) this.A00;
                c8hq.A05(null);
                C8HQ.A01(c8hq);
                break;
            case 9:
                C176198Kj c176198Kj = (C176198Kj) this.A00;
                if (Optional.fromNullable(((C8r3) c176198Kj).A00).isPresent() && (interfaceC22323Ajk = (InterfaceC22323Ajk) Optional.fromNullable(((C8r3) c176198Kj).A00).get()) != null && interfaceC22323Ajk.isShown() && ((C40601pw) c176198Kj.A0A.A00.get()).A05()) {
                    c176198Kj.A0d();
                    break;
                }
                break;
            case 10:
                C175278Gb.A00((C175278Gb) this.A00);
                break;
            case 11:
                C176138Kc.A06((C176138Kc) this.A00);
                break;
            default:
                ((C176238Kr) this.A00).A0b();
                break;
        }
    }
}
