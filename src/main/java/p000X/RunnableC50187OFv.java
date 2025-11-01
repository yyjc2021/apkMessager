package p000X;

import android.os.Bundle;
import java.util.HashMap;

/* renamed from: X.OFv */
/* loaded from: classes9.dex */
public final class RunnableC50187OFv implements Runnable {
    public static final String __redex_internal_original_name = "PIIHttpsDataCommunicationHandler$1";
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ NFS A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;

    public RunnableC50187OFv(Bundle bundle, NFS nfs, Integer num, String str, String str2, String str3, boolean z) {
        this.A01 = nfs;
        this.A00 = bundle;
        this.A03 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A06 = z;
        this.A02 = num;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        HashMap map;
        NFS nfs = this.A01;
        Bundle bundle = this.A00;
        if (bundle != null) {
            i = bundle.getInt("form_num_screens");
            map = (HashMap) bundle.getSerializable("user_input_data");
        } else {
            i = 0;
            map = null;
        }
        NFS.A00(nfs, this.A02, this.A03, this.A04, this.A05, map, i, this.A06);
    }
}
