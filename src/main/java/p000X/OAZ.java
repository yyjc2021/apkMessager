package p000X;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class OAZ implements Runnable {
    public static final String __redex_internal_original_name = "FBAutofillDataManager$getContactEntriesFromCache$task$1$doInBackgroundWorker$1";
    public final /* synthetic */ OTH A00;
    public final /* synthetic */ ArrayList A01;

    public OAZ(OTH oth, ArrayList arrayList) {
        this.A00 = oth;
        this.A01 = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.CQR(this.A01);
    }
}
