package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* renamed from: X.6lK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC142366lK {
    public Context A00;
    public Uri A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C273418w A04;
    public AwE A05;
    public C143526nJ A06;
    public MailboxThreadSourceKey A07;
    public Integer A08;
    public C0K4 A09;
    public InterfaceC880948m A0A;
    public boolean A0B;

    public abstract AwE A02(ViewGroup viewGroup);

    public void A03() {
        InterfaceC880948m interfaceC880948m;
        InterfaceC880948m interfaceC880948m2 = this.A0A;
        if ((interfaceC880948m2 == null || !interfaceC880948m2.BV1()) && this.A01 == null) {
            if (C18N.A1X(C1CO.A03(), 72341890808487811L) && (interfaceC880948m = this.A0A) != null) {
                interfaceC880948m.ADv(null);
            }
            this.A0A = AbstractC42681u7.A02(null, null, new C22589Ao8(this, null, 18), (C4D0) this.A09.getValue(), 3);
        }
    }

    public void A04() {
        AwE awE = this.A05;
        if (awE == null || !awE.A0E) {
            return;
        }
        awE.A00 = 0;
    }

    public abstract void A05();

    public abstract void A06(boolean z);
}
