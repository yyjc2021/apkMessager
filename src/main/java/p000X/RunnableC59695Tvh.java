package p000X;

import com.facebook.multiusermqtt.MultiuserMqttService;
import java.util.List;

/* renamed from: X.Tvh */
/* loaded from: classes11.dex */
public final class RunnableC59695Tvh implements Runnable {
    public static final String __redex_internal_original_name = "MultiuserMqttService$1$1";
    public final /* synthetic */ MultiuserMqttService.BinderC01861 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ List A02;

    public RunnableC59695Tvh(MultiuserMqttService.BinderC01861 binderC01861, String str, List list) {
        this.A00 = binderC01861;
        this.A02 = list;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.A02;
        TMN tmn = (TMN) MultiuserMqttService.this.A03.get(this.A01);
        if (tmn == null) {
            C18960nH.A0F("MultiuserMqttService", "subscribe - Cannot find connection for user");
            return;
        }
        Integer num = C0RG.A0C;
        TMN.A00(tmn);
        tmn.A0E.A0K(num, "UserMqttConnection");
        tmn.A0E.A0Z(0, list);
    }
}
