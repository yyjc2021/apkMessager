package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2uO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63632uO implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f239$t;
    public final Object A00;

    public C63632uO(Object obj, int i) {
        this.f239$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC09450Kv
    public final void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00;
        int i;
        switch (this.f239$t) {
            case 0:
                iA00 = C0D8.A00(-617220815);
                ((C44D) this.A00).Ccv();
                i = 390724920;
                break;
            case 1:
                iA00 = C18P.A04(intent, -1815207002);
                if (!ECE.A00(459).equals(intent.getAction())) {
                    i = -965868241;
                    break;
                } else {
                    C40311pR.A0D((C40311pR) this.A00);
                    i = -557455326;
                    break;
                }
            case 2:
                iA00 = C18P.A04(intent, 1951013744);
                if (!AnonymousClass001.A1W(AbstractC93724aA.A00(63), intent)) {
                    i = 525729974;
                    break;
                } else {
                    C40311pR c40311pR = (C40311pR) this.A00;
                    C40311pR.A03(c40311pR);
                    C40311pR.A04(c40311pR);
                    i = 27759402;
                    break;
                }
            case 3:
                iA00 = C18P.A04(intent, -1728041038);
                Serializable serializableExtra = intent.getSerializableExtra("extra_multi_select_bulk_action_button");
                C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type com.facebook.messaging.intents.MessagesBroadcastIntents.BulkActionButtonType");
                ((Function1) this.A00).invoke(serializableExtra);
                i = -577933005;
                break;
            case 4:
                iA00 = C18P.A04(intent, 460074889);
                ((Function1) this.A00).invoke(Boolean.valueOf(intent.getBooleanExtra("multi_select_toggle_state", false)));
                i = 1103932548;
                break;
            case 5:
                iA00 = C0D8.A00(-797374783);
                ThreadKey threadKey = (ThreadKey) intent.getParcelableExtra("pending_thread_key");
                C34231dc c34231dc = (C34231dc) this.A00;
                Preconditions.checkArgument(ThreadKey.A0t(c34231dc.A0H));
                Preconditions.checkNotNull(threadKey);
                if (!threadKey.equals(c34231dc.A0H)) {
                    i = -464118268;
                    break;
                } else {
                    C34231dc.A0F(c34231dc);
                    try {
                        ((GKE) c34231dc.A0D.get()).A02(threadKey);
                    } catch (C79293mL unused) {
                        C18N.A0I(c34231dc.A1A).DBI(C34231dc.__redex_internal_original_name, "failed to remove pending thread");
                    }
                    i = 743555860;
                    break;
                }
            case 6:
                iA00 = C0D8.A00(-1910073634);
                Parcelable parcelableExtra = intent.getParcelableExtra("pending_thread_key");
                C34231dc c34231dc2 = (C34231dc) this.A00;
                Preconditions.checkArgument(ThreadKey.A0t(c34231dc2.A0H));
                Preconditions.checkNotNull(parcelableExtra);
                if (!parcelableExtra.equals(c34231dc2.A0H)) {
                    i = -1434068420;
                    break;
                } else {
                    C34231dc.A08(intent, c34231dc2);
                    i = -535698082;
                    break;
                }
            default:
                iA00 = C0D8.A00(1956240937);
                ThreadKey threadKey2 = (ThreadKey) intent.getParcelableExtra(ECE.A00(190));
                Preconditions.checkArgument(ThreadKey.A0s(threadKey2));
                Preconditions.checkNotNull(threadKey2);
                C34231dc c34231dc3 = (C34231dc) this.A00;
                if (!threadKey2.equals(c34231dc3.A0H)) {
                    i = -220114213;
                    break;
                } else {
                    C34231dc.A08(intent, c34231dc3);
                    i = 1819434411;
                    break;
                }
        }
        C0D8.A01(i, iA00);
    }
}
