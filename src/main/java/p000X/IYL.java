package p000X;

import android.content.res.Resources;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessengerCallToActionProperties;
import com.facebook.widget.text.BetterTextView;

/* loaded from: classes8.dex */
public final class IYL extends AbstractC39236Ik6 implements InterfaceC164317lx {
    public C273418w A00;
    public BetterTextView A01;

    /* JADX WARN: Removed duplicated region for block: B:57:0x0028  */
    @Override // p000X.InterfaceC164317lx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AC1(C181488gO c181488gO) {
        CallToAction callToAction;
        C24750yX.A0G(c181488gO, 0);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        if (genericAdminMessageInfo == null) {
            callToAction = null;
        } else {
            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
            if (genericAdminMessageExtensibleData == null) {
                genericAdminMessageExtensibleData = null;
            }
            MessengerCallToActionProperties messengerCallToActionProperties = (MessengerCallToActionProperties) genericAdminMessageExtensibleData;
            if (messengerCallToActionProperties != null) {
                callToAction = messengerCallToActionProperties.A00;
            }
        }
        if (callToAction == null) {
            BetterTextView betterTextView = this.A01;
            if (betterTextView == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            betterTextView.setVisibility(8);
            return;
        }
        Resources resources = getResources();
        InterfaceC187048r6 interfaceC187048r6 = super.A00.A00;
        String str = message.A0F().A00;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        SpannableString spannableStringA00 = JFO.A00(resources, interfaceC187048r6, null, Integer.valueOf(interfaceC187048r6 != null ? interfaceC187048r6.BOV() : -16089857), str, callToAction.A00(), false);
        BetterTextView betterTextView2 = this.A01;
        if (betterTextView2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        betterTextView2.setVisibility(0);
        BetterTextView betterTextView3 = this.A01;
        if (betterTextView3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        betterTextView3.setText(spannableStringA00);
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        BetterTextView betterTextView4 = this.A01;
        if (betterTextView4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        betterTextView4.setOnClickListener(new ViewOnClickListenerC42241Jzy(7, fbUserSessionA0H, this, c181488gO, callToAction));
    }

    @Override // p000X.InterfaceC164317lx
    public void D0n(C6TN c6tn) {
    }

    @Override // p000X.InterfaceC164317lx
    public void D5T(InterfaceC187048r6 interfaceC187048r6) {
        C24750yX.A0G(interfaceC187048r6, 0);
        super.A00.A02(interfaceC187048r6);
    }
}
