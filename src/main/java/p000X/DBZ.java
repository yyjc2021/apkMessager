package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public final class DBZ implements DialogInterface.OnClickListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ C4P A04;
    public final /* synthetic */ C24584Bi9 A05;

    public DBZ(C0X0 c0x0, C273418w c273418w, C273418w c273418w2, C4P c4p, C24584Bi9 c24584Bi9, long j) {
        this.A01 = c0x0;
        this.A00 = j;
        this.A05 = c24584Bi9;
        this.A04 = c4p;
        this.A03 = c273418w;
        this.A02 = c273418w2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        HRJ hrj = (HRJ) C273418w.A0D(this.A03);
        C0X0 c0x0 = this.A01;
        long j = this.A00;
        C135276Vx c135276Vx = (C135276Vx) hrj;
        C24750yX.A0G(c0x0, 0);
        ThreadKey threadKeyA0A = ThreadKey.A0A(0L);
        GD9 gd9A0b = AbstractC22360AkL.A0b(c135276Vx);
        gd9A0b.A08 = EnumC113315Th.A0P;
        gd9A0b.A00 = EnumC113335Tj.A0f;
        String strValueOf = String.valueOf(j);
        gd9A0b.A0B = strValueOf;
        C2N6.A07(strValueOf, "objectId");
        gd9A0b.A04 = threadKeyA0A;
        FRXParams fRXParams = new FRXParams(gd9A0b);
        FbUserSession fbUserSession = C19p.A07;
        c135276Vx.A06.A03(c0x0, C273418w.A04(c135276Vx.A04), fRXParams);
        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(this.A02);
        String str = this.A04.A01;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("category_id", strValueOf);
        linkedHashMapA10.put("category_name", str);
        c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "community_chat_channel_list", "messenger", "report_channel_category_to_fb", null, null, linkedHashMapA10));
    }
}
