package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.74Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C74Q implements InterfaceC30531Og {
    public String A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final FbUserSession A06;

    public C74Q(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        this.A01 = context;
        this.A06 = fbUserSession;
        this.A05 = threadKey;
        this.A02 = C273518x.A00(67028);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66406);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65700);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C187308rY c187308rY;
        long j;
        int i;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode == -2099842703) {
            if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
                c187308rY = new C187308rY(this, 1);
                ThreadKey threadKey = this.A05;
                j = threadKey.A01;
                if (j == -1) {
                }
            }
            throw C18P.A0c(str);
        }
        if (iHashCode == -609719278) {
            if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
                i = 2;
                c187308rY = new C187308rY(this, i);
            }
            throw C18P.A0c(str);
        }
        if (iHashCode == 763992870 && str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView")) {
            if (this.A00 != null) {
                return;
            }
            i = 0;
            c187308rY = new C187308rY(this, i);
        }
        throw C18P.A0c(str);
        ThreadKey threadKey2 = this.A05;
        j = threadKey2.A01;
        if (j == -1) {
            c187308rY.invoke(Long.valueOf(j));
            return;
        }
        C24750yX.A0F(((C112715Pz) C273418w.A0D(this.A03)).A02(new C187358rd((Function1) c187308rY, 2), threadKey2.A04));
    }
}
