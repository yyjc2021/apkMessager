package p000X;

import com.facebook.graphql.calls.GraphQlCallInput;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.N0i */
/* loaded from: classes9.dex */
public final class C48366N0i {
    public final M7X A00;
    public final List A01 = AnonymousClass001.A0t();
    public final C49422Nnp A02;
    public final C4JT A03;
    public final String A04;
    public final Function0 A05;

    public C48366N0i(C49422Nnp c49422Nnp, C4JT c4jt, String str, Function0 function0) {
        this.A04 = str;
        this.A03 = c4jt;
        this.A02 = c49422Nnp;
        this.A05 = function0;
        this.A00 = (M7X) function0.invoke();
    }

    public final void A00(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM) throws NoSuchAlgorithmException {
        EZI eziA0G = AbstractC44815L6u.A0G(101);
        eziA0G.A0A("device_id", this.A04);
        M7X m7x = this.A00;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(m7x.A02());
        byte[] bArrDigest = messageDigest.digest();
        C24750yX.A0C(bArrDigest);
        eziA0G.A0A("td_key_fp", AbstractC44812L6r.A16(bArrDigest));
        List list = this.A01;
        eziA0G.A0B("actions", list);
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArrayA12.put(new JSONObject(((GraphQlCallInput) it.next()).A04()));
        }
        eziA0G.A0A("actions_signature", m7x.A01(AbstractC44812L6r.A1Z(C24750yX.A03(jSONArrayA12))));
        eziA0G.A0A("upl_session_id", null);
        eziA0G.A0A("iab_session_id", null);
        eziA0G.A0A("product_id", "8226720310697253");
        eziA0G.A0A("ad_id", null);
        C49422Nnp c49422Nnp = this.A02;
        c49422Nnp.A01.A01(eziA0G, "input");
        this.A03.ASb(interfaceC50456OTm, interfaceC162207iM, C49422Nnp.A00(c49422Nnp));
    }
}
