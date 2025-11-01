package p000X;

import android.os.Process;
import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Akl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22385Akl extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f865$t;
    public final int A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22385Akl(String str, int i, int i2) {
        super(1);
        this.f865$t = i2;
        this.A01 = str;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f865$t != 0) {
            InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) obj;
            C24750yX.A0G(interfaceC186928qq, 0);
            MetaAiVoiceStateApi metaAiVoiceStateApi = (MetaAiVoiceStateApi) InterfaceC186928qq.A00(MetaAiVoiceStateApi.CONVERTER, interfaceC186928qq);
            if (metaAiVoiceStateApi != null) {
                metaAiVoiceStateApi.sendUserContextUpdate(this.A01, this.A00);
            }
        } else {
            Map mapA0y = AbstractC22355AkG.A0y(obj);
            mapA0y.put("name", this.A01);
            mapA0y.put("threadPriority", Integer.valueOf(Process.getThreadPriority(Process.myTid())));
            mapA0y.put("waiting-on", Integer.valueOf(this.A00));
        }
        return C0Es.A00;
    }
}
