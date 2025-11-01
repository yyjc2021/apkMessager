package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.CwC */
/* loaded from: classes6.dex */
public final class C27499CwC {
    public final C273418w A01 = C273318u.A00(83179);
    public final C273418w A00 = C273318u.A00(98361);

    public void A00(Context context, FbUserSession fbUserSession, MontageComposerFragmentParams montageComposerFragmentParams, NavigationTrigger navigationTrigger) {
        C18O.A1K(fbUserSession, 0, context);
        C273418w.A0G(this.A01);
        C6HV c6hv = montageComposerFragmentParams.A0E;
        if (C6HW.A03(c6hv) && AbstractC12100Xa.A15(AbstractC16250gj.A1H(C6HV.A0G, C6HV.A08, C6HV.A0D, C6HV.A0F), c6hv)) {
            boolean zA1X = C18N.A1X(C1CO.A03(), 72341328170523435L);
            C4A5 c4a5A03 = C1CO.A03();
            if (zA1X ? C18N.A1X(c4a5A03, 72341328170457898L) : C18N.A1V(C1DO.A0A, c4a5A03, 72341328170457898L)) {
                AbstractC42681u7.A02(null, null, new C22715AqH(this, context, fbUserSession, AbstractC272018e.A05(114748), navigationTrigger, montageComposerFragmentParams, (InterfaceC09350Kg) null, 9), AbstractC43061un.A01(AbstractC43031uk.A05(false)), 3);
                return;
            }
        }
        AbstractC10200Or.A09(context, MontageComposerActivity.A1A(context, montageComposerFragmentParams, navigationTrigger));
    }
}
