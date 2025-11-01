package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.ECg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30189ECg implements C4AX {

    /* renamed from: $t */
    public final int f1607$t;
    public final Object A00;
    public final Object A01;

    public C30189ECg(FbUserSession fbUserSession, C2PC c2pc, int i) {
        this.f1607$t = i;
        this.A01 = c2pc;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // p000X.C4AX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Bsg(Context context, C53682aI c53682aI, C29B c29b) {
        boolean z;
        String str;
        boolean z2;
        switch (this.f1607$t) {
            case 0:
                boolean zA0V = C24750yX.A0V(context, c29b);
                C2PC c2pc = (C2PC) this.A01;
                ThreadSummary threadSummary = c29b.A01;
                if (C273418w.A0K(c2pc.A01) && threadSummary.A2P) {
                    z = true;
                    str = "fb-messenger-secure://rtccall/video/%s";
                } else {
                    z = false;
                    str = "fb-messenger-secure://rtccall/audio/%s";
                }
                ThreadKey threadKey = threadSummary.A0i;
                Uri uriA0G = AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe(str, Long.valueOf(threadKey.A02)));
                Intent intentA0C = AbstractC93734aB.A0C();
                intentA0C.setFlags(335544320);
                if (threadKey.A12()) {
                    intentA0C.putExtra("THREAD_KEY", threadKey);
                }
                intentA0C.setData(uriA0G);
                intentA0C.putExtra("EXTRA_VOIP_START_CALL_WITH_CONFIRMATION", zA0V);
                AbstractC93754aD.A0c(c2pc.A07).A0F(z ? "MESSENGER_VIDEO_CALL" : "MESSENGER_AUDIO_CALL").A0B(context, intentA0C);
                break;
            case 1:
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                ((AnonymousClass463) AbstractC29061Hl.A06(fbUserSession, 66124)).A0K(fbUserSession, false, AnonymousClass993.A07.sourceName);
                break;
            default:
                boolean zA0V2 = C24750yX.A0V(context, c29b);
                C2PC c2pc2 = (C2PC) this.A01;
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                ThreadSummary threadSummary2 = c29b.A01;
                if (threadSummary2 != null) {
                    z2 = threadSummary2.BJ5().A01 == "VIDEO_GROUP_CALL";
                }
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary2);
                if (!threadKeyA0b.A11()) {
                    ((C34209GCn) C273418w.A0D(c2pc2.A06)).A01(context, fbUserSession2, threadKeyA0b, threadSummary2, null, AbstractC165597oP.A00(z2 ? 643 : 642), null, z2);
                    break;
                } else {
                    ImmutableList immutableListA01 = C5T5.A01(threadSummary2);
                    if (immutableListA01 != null) {
                        ((C125125um) C273418w.A0D(c2pc2.A05)).A04(context, fbUserSession2, threadKeyA0b, immutableListA01, null, zA0V2, z2);
                        break;
                    }
                }
                break;
        }
    }
}
