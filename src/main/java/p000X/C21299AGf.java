package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.google.common.collect.ImmutableList;

/* renamed from: X.AGf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21299AGf implements InterfaceC09450Kv {
    public final C0M4 A00;
    public final /* synthetic */ C7Sa A01;

    public C21299AGf(C0M4 c0m4, C7Sa c7Sa) {
        this.A01 = c7Sa;
        this.A00 = c0m4;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int i2;
        int iA04 = C18P.A04(intent, -1507701070);
        C0M4 c0m4 = this.A00;
        ThreadKey threadKey = ((C1738489v) c0m4.get()).A01;
        C7Sa c7Sa = this.A01;
        if (C24750yX.areEqual(threadKey, c7Sa.A07)) {
            ImmutableList immutableList = ((C1738489v) c0m4.get()).A02;
            if (immutableList != null) {
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    Message messageAzZ = ((MediaMessageItem) c4ggA0e.next()).AzZ();
                    if (messageAzZ != null) {
                        String stringExtra = intent.getStringExtra("message_id");
                        String stringExtra2 = intent.getStringExtra("offline_threading_id");
                        if (stringExtra != null) {
                            if (!stringExtra.equals(messageAzZ.A1f)) {
                                if (stringExtra2 == null) {
                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                    i = -1202695635;
                                } else if (stringExtra2.equals(messageAzZ.A1q)) {
                                }
                            }
                            C205779pV c205779pV = c7Sa.A05;
                            if (c205779pV != null) {
                                c205779pV.A00.A10();
                            }
                            C1738489v c1738489v = (C1738489v) c0m4.get();
                            c1738489v.A03(null);
                            c1738489v.A02 = null;
                            c1738489v.mediaMessageListeners.clear();
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i = 445442736;
                        }
                    }
                }
                i2 = -1419397807;
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -1946543175;
            }
            C0D8.A01(i, iA04);
            throw illegalStateExceptionA0P;
        }
        i2 = -1480360685;
        C0D8.A01(i2, iA04);
    }
}
