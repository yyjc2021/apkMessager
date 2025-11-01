package p000X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.9AO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9AO extends AbstractC89334Eq {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public ThreadKey A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        C24750yX.A0G(recyclerView, 0);
        if (i == 0) {
            this.A05 = false;
        } else if (i != 1) {
            return;
        } else {
            this.A05 = true;
        }
        this.A04 = false;
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        C24750yX.A0G(recyclerView, 0);
        if (i2 == 0 || !this.A05 || this.A04) {
            return;
        }
        this.A04 = true;
        ((C9WV) C273418w.A0D(this.A02)).A00(EnumC177648We.A03, this.A03);
    }
}
