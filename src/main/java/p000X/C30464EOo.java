package p000X;

import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.EOo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30464EOo extends C4K7 {
    public FbUserSession A00;
    public C33762FvI A01;
    public InterfaceC36346HOx A02;
    public ImmutableList A03;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        G2B g2b = (G2B) this.A03.get(i);
        this.A02.AC4(new ViewOnClickListenerC34508Gag(this, g2b, 24), g2b, (EPC) c44c);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        return this.A02.AME(viewGroup);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A03.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public long getItemId(int i) {
        User user = ((G2B) this.A03.get(i)).A00;
        if (user != null) {
            return AbstractC165607oQ.A06(user);
        }
        return 0L;
    }
}
