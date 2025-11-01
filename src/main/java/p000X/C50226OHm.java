package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.stash.core.FileStash;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.OHm */
/* loaded from: classes9.dex */
public final class C50226OHm implements InterfaceC12750aj {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ NiW A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ AtomicReference A07;

    public C50226OHm(FbUserSession fbUserSession, NiW niW, String str, String str2, AtomicReference atomicReference, int i, long j, long j2) {
        this.A04 = niW;
        this.A00 = i;
        this.A05 = str;
        this.A02 = j;
        this.A06 = str2;
        this.A01 = j2;
        this.A07 = atomicReference;
        this.A03 = fbUserSession;
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() throws JSONException {
        NiW niW = this.A04;
        int i = this.A00;
        String str = this.A05;
        long j = this.A02;
        String str2 = this.A06;
        long j2 = this.A01;
        AtomicReference atomicReference = this.A07;
        FbUserSession fbUserSession = this.A03;
        C50722Lj c50722Lj = (C50722Lj) niW.A03.get();
        C50682Lf c50682LfA00 = AbstractC50672Le.A00();
        c50682LfA00.A09 = false;
        c50682LfA00.A01 = new C1S6(j, j, j, false, false);
        c50682LfA00.A02 = new C1S7(((int) j2) * 86400, false);
        M1R m1r = new M1R(niW, str2, atomicReference);
        List listA11 = c50682LfA00.A08;
        if (listA11 == null) {
            listA11 = C18N.A11();
            c50682LfA00.A08 = listA11;
        }
        listA11.add(m1r);
        C50712Li c50712Li = new C50712Li(c50682LfA00);
        FileStash fileStashA00 = fbUserSession == null ? C45O.A00(c50722Lj, C45O.A04(c50712Li, i), i) : c50722Lj.A0B(fbUserSession, c50712Li, i);
        NCZ ncz = niW.A02;
        AbstractC93764aE.A0i();
        try {
            JSONObject jSONObjectA18 = C18N.A18(C18N.A0v(C1CO.A08(), 36873891964059890L));
            if (jSONObjectA18.has(str)) {
                int i2 = jSONObjectA18.getInt(str);
                if (i2 > 0) {
                    C0M4 c0m4 = ncz.A00;
                    FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                    C28051Cd c28051Cd = NCZ.A01;
                    if (fbSharedPreferencesA0Q.Atr(C18N.A0S(c28051Cd, str), 0) < i2) {
                        fileStashA00.removeAll();
                        C48c c48cA0V = C18P.A0V(c0m4);
                        c48cA0V.Ck8(C18N.A0S(c28051Cd, str), i2);
                        c48cA0V.commit();
                    }
                }
            }
        } catch (JSONException unused) {
        }
        C24750yX.A0G(atomicReference, 2);
        MTS mts = new MTS();
        mts.A02 = fileStashA00;
        mts.A03 = atomicReference;
        mts.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mts;
    }
}
