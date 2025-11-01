package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8c5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179458c5 extends AnonymousClass947 {
    public Parcelable A00;
    public InterfaceC22326Ajn A01;
    public InterfaceC21999Adw A02;
    public C181488gO A03;
    public final boolean A04;

    public C179458c5(Parcelable parcelable, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC22326Ajn interfaceC22326Ajn, InterfaceC21999Adw interfaceC21999Adw, C181488gO c181488gO) {
        this.A03 = c181488gO;
        this.A01 = interfaceC22326Ajn;
        this.A02 = interfaceC21999Adw;
        this.A00 = parcelable;
        boolean z = false;
        if (c181488gO.A04.A02("reactionEnabled")) {
            Context context = c41681s6.A0C;
            C24750yX.A0C(context);
            if (!((C182088hX) C28231Dh.A01(context, 68367)).A01(fbUserSession, c181488gO, null) && !((C182098hY) C28231Dh.A01(context, 66930)).A00(fbUserSession, c181488gO, null)) {
                z = true;
            }
        }
        this.A04 = z;
    }

    @Override // p000X.AnonymousClass947, p000X.AbstractViewOnTouchListenerC187858sh
    public void A00(View view, MotionEvent motionEvent) {
        C24750yX.A0G(view, 0);
        Parcelable parcelable = this.A00;
        InterfaceC22326Ajn interfaceC22326Ajn = this.A01;
        if (parcelable != null) {
            if (interfaceC22326Ajn != null) {
                C181488gO c181488gO = this.A03;
                if (c181488gO == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                interfaceC22326Ajn.Bpn(parcelable, motionEvent, view, c181488gO);
            }
        } else if (interfaceC22326Ajn != null) {
            C181488gO c181488gO2 = this.A03;
            if (c181488gO2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC22326Ajn.CDR(motionEvent, view, c181488gO2);
        }
        super.A00(view, motionEvent);
    }
}
