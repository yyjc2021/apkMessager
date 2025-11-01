package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.call.gen.CallModel;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.Callable;

/* renamed from: X.AVy, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class CallableC21677AVy implements Callable {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C56332fO A01;
    public final /* synthetic */ C8Pz A02;
    public final /* synthetic */ CallModel A03;
    public final /* synthetic */ ImmutableList A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public CallableC21677AVy(C56332fO c56332fO, C8Pz c8Pz, CallModel callModel, ImmutableList immutableList, String str, String str2, String str3, String str4, long j) {
        this.A01 = c56332fO;
        this.A05 = str;
        this.A06 = str2;
        this.A02 = c8Pz;
        this.A04 = immutableList;
        this.A03 = callModel;
        this.A08 = str3;
        this.A00 = j;
        this.A07 = str4;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C56332fO c56332fO = this.A01;
        String str = this.A05;
        String str2 = this.A06;
        C8Pz c8Pz = this.A02;
        ImmutableList immutableList = this.A04;
        CallModel callModel = this.A03;
        String str3 = this.A08;
        long j = this.A00;
        String str4 = this.A07;
        c56332fO.A0C("event", str);
        c56332fO.A0C("entry_point", str2);
        c56332fO.A0C("server_info_data", AbstractC165637oT.A0m(((C8QM) C273418w.A0D(c8Pz.A05)).A00).A0F);
        c56332fO.A0D(AbstractC44809L6o.A00(504), immutableList);
        c56332fO.A0C("peer_id", immutableList.size() == 1 ? (String) AbstractC12100Xa.A0U(immutableList) : null);
        c56332fO.A0B("participants_count", C18N.A0l(C8R2.A08(callModel).size()));
        c56332fO.A0C("session_id", str3);
        c56332fO.A0B(TraceFieldType.Duration, j != -1 ? Long.valueOf(j) : null);
        c56332fO.A0C("exit_reason", str4);
        c56332fO.Beo();
        return C0Es.A00;
    }
}
