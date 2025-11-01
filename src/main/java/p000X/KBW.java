package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.text.ImageWithTextView;
import com.facebook.messaging.reactions.MessageReactionsView;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.widget.FbImageView;

/* loaded from: classes8.dex */
public final class KBW implements InterfaceC162357ib {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessageReactionsView A01;

    public KBW(FbUserSession fbUserSession, MessageReactionsView messageReactionsView) {
        this.A01 = messageReactionsView;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC162357ib
    public void CZz() {
        MessageReactionsView messageReactionsView = this.A01;
        C0M4 c0m4 = messageReactionsView.A04;
        AnonymousClass066.A00(c0m4);
        ThreadViewColorScheme threadViewColorSchemeA00 = ((C135306Wa) c0m4.get()).A00(messageReactionsView.A05.A00);
        if (messageReactionsView.A05.A00 != null) {
            FbImageView fbImageView = messageReactionsView.A08;
            AnonymousClass066.A00(fbImageView);
            C8Uv c8Uv = messageReactionsView.A07;
            AnonymousClass066.A00(c8Uv);
            C0M4 c0m42 = messageReactionsView.A03;
            AnonymousClass066.A00(c0m42);
            c0m42.get();
            fbImageView.setBackground(c8Uv.A00(messageReactionsView.A05.A00));
            C0M4 c0m43 = messageReactionsView.A04;
            AnonymousClass066.A00(c0m43);
            ((C135306Wa) c0m43.get()).A00(messageReactionsView.A05.A00);
            FbImageView fbImageView2 = messageReactionsView.A08;
            AnonymousClass066.A00(fbImageView2);
            fbImageView2.setImageDrawable(C45801zo.A00(messageReactionsView.getResources(), messageReactionsView.A08.getDrawable(), -2130706433));
            ImageWithTextView imageWithTextView = messageReactionsView.A00;
            AnonymousClass066.A00(imageWithTextView);
            C8Uv c8Uv2 = messageReactionsView.A07;
            messageReactionsView.A03.get();
            imageWithTextView.setBackground(c8Uv2.A00(messageReactionsView.A05.A00));
            C184098lL c184098lL = messageReactionsView.A06;
            AnonymousClass066.A00(c184098lL);
            c184098lL.A04.setColor(threadViewColorSchemeA00.A04);
        }
    }
}
