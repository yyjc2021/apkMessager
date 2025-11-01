package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadsettings2.params.ThreadSettingsParams;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class H69 implements HOV {
    public C273418w A00;
    public HRZ A01;
    public C32819Fcg A02;
    public String A03;

    @Override // p000X.HOV
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        C31753Es0 c31753Es0 = (C31753Es0) obj;
        C24750yX.A0G(c31753Es0, 0);
        String str = this.A03;
        C32819Fcg c32819Fcg = this.A02;
        Context context = c32819Fcg.A00;
        FbUserSession fbUserSession = c32819Fcg.A03;
        ThreadSettingsParams threadSettingsParams = c32819Fcg.A08;
        C47701Mml c47701Mml = (C47701Mml) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_row_RowInterfaceSpec", str, new Object[]{context, fbUserSession, threadSettingsParams.A01, c31753Es0.A03, c31753Es0.A00, c31753Es0.A04, c31753Es0.A05, c32819Fcg.A02, c31753Es0.A01, c31753Es0.A06, c32819Fcg.A06, c32819Fcg.A05, c32819Fcg.A07, this.A01, C273418w.A0D(this.A00), threadSettingsParams.A04});
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HQT hqt = c47701Mml.A00;
        String[] strArrB1f = hqt.B1f();
        C24750yX.A0C(strArrB1f);
        for (String str2 : strArrB1f) {
            E92 e92BPD = hqt.BPD(str2);
            if (e92BPD != null) {
                arrayListA0t.add(e92BPD);
            } else {
                HO0 ho0BBK = hqt.BBK(str2);
                if (ho0BBK != null) {
                    e92BPD = new C31787EtN(ho0BBK);
                    arrayListA0t.add(e92BPD);
                } else {
                    ImmutableList immutableListBBQ = hqt.BBQ(str2);
                    if (immutableListBBQ != null) {
                        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListBBQ);
                        Iterator<E> it = immutableListBBQ.iterator();
                        while (it.hasNext()) {
                            HO0 ho0 = (HO0) it.next();
                            C24750yX.A0F(ho0);
                            arrayListA1R.add(new C31787EtN(ho0));
                        }
                        arrayListA0t.addAll(arrayListA1R);
                    }
                }
            }
        }
        return arrayListA0t;
    }
}
