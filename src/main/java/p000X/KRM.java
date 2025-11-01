package p000X;

/* loaded from: classes8.dex */
public final class KRM implements Runnable {
    public static final String __redex_internal_original_name = "CameraUtil$BackgroundJob$1";
    public final /* synthetic */ RunnableC43113KYj A00;

    public KRM(RunnableC43113KYj runnableC43113KYj) {
        this.A00 = runnableC43113KYj;
    }

    @Override // java.lang.Runnable
    public void run() {
        RunnableC43113KYj runnableC43113KYj = this.A00;
        runnableC43113KYj.A02.A0I.remove(runnableC43113KYj);
        DialogC37896Hzm dialogC37896Hzm = runnableC43113KYj.A01;
        if (dialogC37896Hzm.getWindow() != null) {
            dialogC37896Hzm.dismiss();
        }
    }
}
