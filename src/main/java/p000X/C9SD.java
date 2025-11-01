package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;
import java.util.BitSet;

/* renamed from: X.9SD */
/* loaded from: classes5.dex */
public final class C9SD extends C94B implements InterfaceC21979Adc, InterfaceC184578mD {
    public C0X0 A00;
    public ThreadKey A01;
    public InterfaceC187018r0 A02;
    public final C201109gP A03;

    public C9SD() {
        super((Context) AbstractC272018e.A07(AbstractC272018e.A00(), 66026));
        this.A03 = ((HTL) AbstractC272018e.A05(115491)).A11((Context) AbstractC272018e.A07(AbstractC272018e.A00(), 66026));
    }

    @Override // p000X.C94B
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        C82893st c82893st = (C82893st) C272118f.A01(32874);
        C135306Wa c135306Wa = (C135306Wa) AbstractC272018e.A05(68314);
        Message message = c181488gO.A03;
        this.A01 = message.A0V;
        ThreadViewColorScheme threadViewColorSchemeA00 = c135306Wa.A00(interfaceC187048r6);
        this.A02 = interfaceC187018r0;
        C195219Iu c195219IuA05 = C9QA.A05(c41681s6);
        c195219IuA05.A01.A00 = fbUserSession;
        c195219IuA05.A02.set(2);
        boolean zA04 = c82893st.A04(message);
        C9QA c9qa = c195219IuA05.A01;
        c9qa.A05 = zA04;
        BitSet bitSet = c195219IuA05.A02;
        bitSet.set(4);
        c9qa.A01 = interfaceC22305AjS;
        bitSet.set(5);
        c9qa.A03 = this;
        bitSet.set(0);
        c9qa.A04 = threadViewColorSchemeA00;
        bitSet.set(1);
        c9qa.A02 = message;
        bitSet.set(3);
        AbstractC165617oR.A1K(c195219IuA05, bitSet, c195219IuA05.A03);
        return c195219IuA05.A01;
    }

    @Override // p000X.InterfaceC21979Adc
    public void BQx(View view, FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, Message message) {
        InterfaceC187018r0 interfaceC187018r0 = this.A02;
        if (interfaceC187018r0 != null) {
            interfaceC187018r0.Ch1(view, new C209359xQ(null, null, AbstractC93724aA.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1)));
        }
        this.A03.A00(view, this.A00, fbUserSession, interfaceC22305AjS, message, this.A01);
    }

    @Override // p000X.InterfaceC184578mD
    public void CzK(C0X0 c0x0) {
        this.A00 = c0x0;
    }
}
