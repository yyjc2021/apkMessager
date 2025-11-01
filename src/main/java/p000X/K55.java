package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.policyawareencryption.PAEContextJNI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* loaded from: classes8.dex */
public final class K55 implements InterfaceC162087iA {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public InterfaceC76673fl A06;

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        if (!c51k.A01()) {
            return false;
        }
        FbUserSession fbUserSessionA00 = c51k.A00();
        if (!((C34331dm) this.A00.get()).A03(fbUserSessionA00, 73)) {
            return true;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        C24750yX.A0G(fbUserSessionA00, 1);
        Charset charset = AnonymousClass062.A05;
        byte[] bytes = "Contactpoint_Consents".getBytes(charset);
        C24750yX.A0C(bytes);
        List listA08 = AbstractC061004r.A08(bytes);
        byte[] bArrDecode = Base64.decode(C18O.A0k(C1CO.A08(), 36882731006690692L), 11);
        C24750yX.A0F(bArrDecode);
        List listA082 = AbstractC061004r.A08(bArrDecode);
        int i = 0;
        do {
            String strA07 = ((C51Y) this.A04.get()).A07(i);
            if (strA07 != null) {
                PAEContextJNI pAEContextJNI = new PAEContextJNI();
                PAEContextJNI.initSenderContext(pAEContextJNI, listA082, listA08);
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(24);
                String strEncodeToString = Base64.encodeToString(AbstractC12100Xa.A16(PAEContextJNI.getPLEMetadata()), 11);
                C24750yX.A0C(strEncodeToString);
                c58472jeA0H.A0A("metadata_b64url", strEncodeToString);
                byte[] bytes2 = strA07.getBytes(charset);
                C24750yX.A0C(bytes2);
                String strEncodeToString2 = Base64.encodeToString(AbstractC12100Xa.A16(pAEContextJNI.seal(AbstractC061004r.A08(bytes2))), 11);
                C24750yX.A0C(strEncodeToString2);
                c58472jeA0H.A0A("enc_data_b64url", strEncodeToString2);
                arrayListA0t2.add(c58472jeA0H);
            }
            i++;
        } while (i < 2);
        if (((L77) this.A05.get()).A08("android.permission.GET_ACCOUNTS")) {
            for (Account account : AccountManager.get((Context) this.A02.get()).getAccountsByType(AbstractC44809L6o.A00(19))) {
                arrayListA0t.add(account.name);
            }
        }
        arrayListA0t.toString();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        arrayListA0t3.add("UNKNOWN_PURPOSE");
        C64352vo c64352voA00 = C64352vo.A00(19);
        c64352voA00.A04(arrayListA0t3, "purposes");
        c64352voA00.A04(arrayListA0t2, "encrypted_contacts");
        c64352voA00.A04(arrayListA0t, "numbers");
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        AbstractC93754aD.A1B(c84793wtA00, false);
        this.A02.get();
        C85303yD c85303yDA0A = ECG.A0A(fbUserSessionA00, c84793wtA00);
        C1E6.A0D(new KJI(fbUserSessionA00, this, 3), c85303yDA0A);
        try {
            C1FZ.A00(c85303yDA0A);
            return true;
        } catch (ExecutionException unused) {
            return false;
        }
    }
}
