package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Collection;

/* renamed from: X.P0k, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51752P0k extends C79Y {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C51724OzK A03;

    @Override // p000X.C79Y
    public C09Z A01(C5UP c5up, Object obj, String str) {
        return ((InterfaceC55665RmS) AbstractC272018e.A05(148535)).Aju(c5up, obj, str);
    }

    @Override // p000X.C79Y
    public String A03() {
        return this.A00.getString(2132035707);
    }

    @Override // p000X.C79Y
    public void A04() {
        C0M4 c0m4 = this.A02;
        AbstractC36448HTg abstractC36448HTg = (AbstractC36448HTg) c0m4.get();
        C51724OzK c51724OzK = this.A03;
        Collection collection = (Collection) abstractC36448HTg.A00.get(C54396R3x.class);
        if (collection != null) {
            collection.clear();
        }
        ((AbstractC36448HTg) c0m4.get()).A09(c51724OzK);
    }

    @Override // p000X.C79Y
    public boolean A08(String str) {
        return str == C18M.A00(2127);
    }
}
