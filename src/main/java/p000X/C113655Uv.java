package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;

/* renamed from: X.5Uv */
/* loaded from: classes4.dex */
public final class C113655Uv {
    public boolean A00;
    public final C113665Uw A02 = (C113665Uw) C272118f.A01(131350);
    public final C113675Ux A01 = (C113675Ux) C28231Dh.A01((Context) AbstractC272018e.A09(null, 66026), 49442);
    public final C113635Ur A03 = (C113635Ur) AbstractC272018e.A07((Context) AbstractC272018e.A09(null, 66026), 98777);
    public final C113685Uy A04 = new C113685Uy(this);

    public void A00() {
        if (this.A00) {
            C113665Uw c113665Uw = this.A02;
            C113685Uy c113685Uy = this.A04;
            C24750yX.A0G(c113685Uy, 0);
            c113665Uw.A06.remove(c113685Uy);
            this.A01.A01();
            this.A00 = false;
        }
    }

    public void A01(FbUserSession fbUserSession) {
        if (this.A00) {
            C24750yX.A0G(fbUserSession, 0);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343243722991375L)) {
                return;
            }
            this.A01.A02(fbUserSession, this.A02.A0A.size());
            return;
        }
        this.A00 = true;
        C113675Ux c113675Ux = this.A01;
        C113665Uw c113665Uw = this.A02;
        c113675Ux.A02(fbUserSession, c113665Uw.A0A.size());
        C113685Uy c113685Uy = this.A04;
        C24750yX.A0G(c113685Uy, 0);
        ArrayList arrayList = c113665Uw.A06;
        if (arrayList.contains(c113685Uy)) {
            return;
        }
        arrayList.add(c113685Uy);
    }

    public boolean A02(FbUserSession fbUserSession) {
        if (!this.A00) {
            return false;
        }
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343243722991375L);
    }
}
