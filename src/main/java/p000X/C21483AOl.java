package p000X;

import android.content.Context;
import android.text.Spannable;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* renamed from: X.AOl */
/* loaded from: classes5.dex */
public final class C21483AOl implements InterfaceC44493Kxa {
    public Context A00;
    public LifecycleOwner A01;
    public MigColorScheme A02;
    public AnonymousClass473 A03;

    @Override // p000X.InterfaceC44493Kxa
    public C1GB Aqc(List list) {
        return null;
    }

    @Override // p000X.InterfaceC44493Kxa
    public C9OO BIZ(Integer num, String str, List list, int i) {
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(str);
        if (spannableNewSpannable == null) {
            C2N6.A07(spannableNewSpannable, "text");
            throw C0RU.createAndThrow();
        }
        C130956Dz c130956Dz = new C130956Dz(spannableNewSpannable);
        C6FQ c6fq = new C6FQ();
        c6fq.A02(new C5W0(null, null, null, null, null, null, null, "MESSAGE_AUTHOR", "AUTHOR_NAME", null, "", "AUTHOR_SHORT_NAME", AnonymousClass001.A0x(), 0L, 0L, 0L));
        c6fq.A03("ID");
        c6fq.A03("");
        c6fq.A01(C130946Dy.A00, c130956Dz);
        C113955Wf c113955Wf = new C113955Wf(c6fq);
        Context context = this.A00;
        C54212bL c54212bL = new C54212bL(context, null, null, -1, -1, -1, -1, 1, -1, false, false, false, false, false, false, true);
        EnumC1517478e enumC1517478e = EnumC1517478e.A02;
        AMT amt = AMT.A00;
        C167717sz c167717sz = new C167717sz(context, c54212bL, amt, enumC1517478e);
        C188138tl c188138tl = new C188138tl(Capabilities.A02, c113955Wf, null, 124, false, false, false);
        AnonymousClass473 anonymousClass473 = this.A03;
        C24750yX.A0G(anonymousClass473, 0);
        return new C9OO((FbUserSession) anonymousClass473, this.A02, (Capabilities) c188138tl.A00, (InterfaceC164647mX) c188138tl.A02, amt, c167717sz, null, str, list, 1792, false);
    }
}
