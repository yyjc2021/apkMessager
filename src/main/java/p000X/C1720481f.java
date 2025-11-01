package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.81f */
/* loaded from: classes5.dex */
public final class C1720481f implements InterfaceC30531Og {
    public final LifecycleOwner A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final EnumC28021Bz A03;
    public final Context A04;

    @NeverInline
    public C1720481f(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey, EnumC28021Bz enumC28021Bz) {
        C18Q.A0W(context, fbUserSession, threadKey);
        this.A04 = context;
        this.A01 = fbUserSession;
        this.A02 = threadKey;
        this.A03 = enumC28021Bz;
        this.A00 = lifecycleOwner;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent")) {
            throw C18P.A0c(str);
        }
        C273418w c273418wA00 = C273318u.A00(81982);
        LiveData liveDataAU7 = ((E9N) C272118f.A01(65894)).AU7(this.A02);
        liveDataAU7.observe(this.A00, new EN9(0, liveDataAU7, C273518x.A00(65608), c273418wA00, this));
    }
}
