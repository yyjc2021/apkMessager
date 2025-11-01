package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.parody.ParodyRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.AxA */
/* loaded from: classes6.dex */
public final class C23103AxA extends AndroidViewModel {
    public Application A00;
    public FbUserSession A01;
    public C273418w A02;
    public ParodyRepository A03;
    public ThreadKey A04;
    public C5TO A05;
    public C0WC A06;
    public C0WF A07;
    public boolean A08;
    public boolean A09;

    public static final void A00(C23103AxA c23103AxA) {
        Long l;
        String string;
        C5TO c5to = c23103AxA.A05;
        if (c5to == null || !c5to.A0A || (l = c5to.A04) == null || (string = l.toString()) == null) {
            return;
        }
        AbstractC42681u7.A02(null, null, new C29053DmF(c23103AxA, string, null, 4), ViewModelKt.getViewModelScope(c23103AxA), 3);
    }

    public static final void A01(C23103AxA c23103AxA, String str) {
        Long l;
        String string;
        InterfaceC09350Kg interfaceC09350KgA0z = AbstractC22355AkG.A0z(c23103AxA.A06, EnumC25884CIe.A02);
        C5TO c5to = c23103AxA.A05;
        if (c5to == null || (l = c5to.A04) == null || (string = l.toString()) == null) {
            return;
        }
        AbstractC42681u7.A02(null, null, new C29022Dlk(c23103AxA, string, str, interfaceC09350KgA0z, 0), ViewModelKt.getViewModelScope(c23103AxA), 3);
    }
}
