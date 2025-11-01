package p000X;

import com.facebook.multiusermqtt.MultiuserMqttService;
import java.util.List;

/* renamed from: X.Tvi */
/* loaded from: classes11.dex */
public final class RunnableC59696Tvi implements Runnable {
    public static final String __redex_internal_original_name = "MultiuserMqttService$1$2";
    public final /* synthetic */ MultiuserMqttService.BinderC01861 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ List A02;

    public RunnableC59696Tvi(MultiuserMqttService.BinderC01861 binderC01861, String str, List list) {
        this.A00 = binderC01861;
        this.A02 = list;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.A02;
        TMN tmn = (TMN) MultiuserMqttService.this.A03.get(this.A01);
        if (tmn == null) {
            C18960nH.A0F("MultiuserMqttService", "unsubscribe - Cannot find connection for user");
        } else {
            tmn.A0E.A0Y(list);
        }
    }
}
