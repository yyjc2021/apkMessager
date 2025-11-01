package p000X;

import com.facebook.papaya.p085fb.messenger.MessengerPapayaExecutionJobService;

/* renamed from: X.Tia, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59122Tia implements InterfaceC60147UAr {
    public final /* synthetic */ InterfaceC60147UAr A00;
    public final /* synthetic */ MessengerPapayaExecutionJobService A01;

    public C59122Tia(InterfaceC60147UAr interfaceC60147UAr, MessengerPapayaExecutionJobService messengerPapayaExecutionJobService) {
        this.A01 = messengerPapayaExecutionJobService;
        this.A00 = interfaceC60147UAr;
    }

    @Override // p000X.InterfaceC60147UAr
    public void C5m(Throwable th) {
        MessengerPapayaExecutionJobService.A00(this.A01).execute(new RunnableC59669Tuz(this, th));
    }

    @Override // p000X.InterfaceC60147UAr
    public void CWw(String str, boolean z, boolean z2) {
        MessengerPapayaExecutionJobService.A00(this.A01).execute(new RunnableC59718TwD(this, str, z, z2));
    }

    @Override // p000X.InterfaceC60147UAr
    public void onDestroy() {
        MessengerPapayaExecutionJobService.A00(this.A01).execute(new RunnableC59602Tth(this));
    }

    @Override // p000X.InterfaceC60147UAr
    public void onLog(String str) {
        MessengerPapayaExecutionJobService.A00(this.A01).execute(new RunnableC59670Tv0(this, str));
    }

    @Override // p000X.InterfaceC60147UAr
    public void onStart() {
        MessengerPapayaExecutionJobService.A00(this.A01).execute(new RunnableC59601Ttg(this));
    }
}
