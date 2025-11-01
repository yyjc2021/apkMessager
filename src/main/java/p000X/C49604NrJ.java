package p000X;

import com.facebook.common.callercontext.CallerContextable;
import com.facebook.msys.mci.DataTask;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.msys.mci.NetworkUtils;
import com.google.common.base.Preconditions;

/* renamed from: X.NrJ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49604NrJ implements InterfaceC76193ee, CallerContextable {
    public static final String __redex_internal_original_name = "DataStreamingDataTask";
    public C61402qR A00;
    public final C60192oE A01;
    public final LA6 A02;
    public final DataTask A03;
    public final NetworkSession A04;

    public C49604NrJ(C60192oE c60192oE, C61402qR c61402qR, LA6 la6, DataTask dataTask, NetworkSession networkSession) {
        this.A03 = dataTask;
        this.A02 = la6;
        this.A01 = c60192oE;
        this.A04 = networkSession;
        this.A00 = c61402qR;
    }

    @Override // p000X.InterfaceC76193ee
    public void AEH() {
        this.A02.A00();
        C60192oE c60192oE = this.A01;
        C61402qR c61402qR = this.A00;
        Preconditions.checkNotNull(c61402qR);
        c60192oE.A02(c61402qR);
        DataTask dataTask = this.A03;
        NetworkUtils.A03(dataTask, this.A04, NetworkUtils.A00(dataTask.mUrlRequest), AnonymousClass001.A0H("Task cancelled."));
    }

    @Override // p000X.InterfaceC76193ee
    public void BR6(byte[] bArr) {
        throw AnonymousClass001.A0q("DataStreamingDataTask doesn't support handleUpdate API");
    }
}
