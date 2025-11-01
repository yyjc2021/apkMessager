package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1kX */
/* loaded from: classes2.dex */
public final class C37981kX {
    public final C0M4 A04 = new C271818c(65663);
    public final C47P A05 = (C47P) C272118f.A01(98421);
    public final C0M4 A03 = new C271818c(65727);
    public final C0M4 A02 = new C271818c(16684);
    public final C0M4 A01 = new C271818c(67322);
    public final C0M4 A00 = new C271918d(101383);

    private DblLiteCredentials A00(String str) {
        try {
            return (DblLiteCredentials) this.A05.A0S(str, DblLiteCredentials.class);
        } catch (IOException e) {
            C18N.A0I(this.A03).softReport("Corrupt DblLiteCredentials Read", str, e);
            return null;
        }
    }

    public synchronized DblLiteCredentials A01(String str) {
        C28051Cd c28051Cd = (C28051Cd) AbstractC39231n8.A00.A06(str);
        C19F c19f = (C19F) ((FbSharedPreferences) this.A04.get());
        C24750yX.A0G(c28051Cd, 1);
        String strBGH = c19f.BGH(c28051Cd);
        if (strBGH == null) {
            return null;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return A00(strBGH);
    }

    public synchronized ArrayList A02() {
        ArrayList arrayListA0t;
        arrayListA0t = AnonymousClass001.A0t();
        Iterator itA10 = AnonymousClass001.A10(C18N.A0Q(this.A04).AmS(AbstractC39231n8.A00));
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            C1BN.A0B();
            DblLiteCredentials dblLiteCredentialsA00 = A00(AnonymousClass001.A0i(entryA13));
            if (dblLiteCredentialsA00 != null) {
                arrayListA0t.add(dblLiteCredentialsA00);
            }
        }
        return arrayListA0t;
    }
}
