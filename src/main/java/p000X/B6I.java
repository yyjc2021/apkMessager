package p000X;

import android.os.Handler;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class B6I extends C45I {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Handler A01;
    public final /* synthetic */ DialogC37896Hzm A02;
    public final /* synthetic */ C07 A03;

    public B6I(Handler handler, DialogC37896Hzm dialogC37896Hzm, C07 c07, long j) {
        this.A01 = handler;
        this.A02 = dialogC37896Hzm;
        this.A03 = c07;
        this.A00 = j;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        Number number = (Number) obj;
        this.A01.removeCallbacksAndMessages(null);
        this.A02.dismiss();
        if (number == null) {
            C0K4 c0k4 = this.A03.A0A;
            ((C81093pf) c0k4.getValue()).A0D("thread_creation_failed");
            ((C81093pf) c0k4.getValue()).A0A(C0RG.A01);
            throw AnonymousClass001.A0T("Error while creating AI Group Activity: null thread key returned");
        }
        C07 c07 = this.A03;
        C0K4 c0k42 = c07.A0A;
        ((C81093pf) c0k42.getValue()).A0D(AbstractC76793hO.A00(674));
        ((C81093pf) c0k42.getValue()).A08();
        C27847D9o c27847D9o = c07.A07;
        ThreadKey threadKeyA03 = ThreadKey.A03(number.longValue());
        AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c07.A05;
        c27847D9o.A03(aiBotPickerEntryPointResolver != null ? aiBotPickerEntryPointResolver.A01 : null, threadKeyA03, Long.valueOf(this.A00), null, null);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C24750yX.A0G(th, 0);
        C0K4 c0k4 = this.A03.A0A;
        ((C81093pf) c0k4.getValue()).A0D("thread_creation_failed");
        ((C81093pf) c0k4.getValue()).A0A(C0RG.A01);
        throw new RuntimeException("Error while creating AI Group Activity: ", th);
    }
}
