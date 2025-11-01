package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes9.dex */
public final class NQl implements DialogInterface.OnClickListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ GQ8 A01;
    public final /* synthetic */ C36624HaZ A02;
    public final /* synthetic */ InterfaceC44543KyP A03;
    public final /* synthetic */ InterfaceC44543KyP A04;
    public final /* synthetic */ InterfaceC44543KyP A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ List A08;

    public NQl(FbUserSession fbUserSession, GQ8 gq8, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, InterfaceC44543KyP interfaceC44543KyP3, String str, String str2, List list) {
        this.A04 = interfaceC44543KyP;
        this.A02 = c36624HaZ;
        this.A01 = gq8;
        this.A00 = fbUserSession;
        this.A07 = str;
        this.A08 = list;
        this.A06 = str2;
        this.A05 = interfaceC44543KyP2;
        this.A03 = interfaceC44543KyP3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        InterfaceC44543KyP interfaceC44543KyP = this.A04;
        C36624HaZ c36624HaZ = this.A02;
        MjL.A00.post(new RunnableC50075OBn(c36624HaZ, interfaceC44543KyP));
        FbUserSession fbUserSession = this.A00;
        String str = this.A07;
        List list = this.A08;
        GQ8.A01(fbUserSession, new C49594Nr9(c36624HaZ, this.A05, this.A03), str, this.A06, list);
    }
}
