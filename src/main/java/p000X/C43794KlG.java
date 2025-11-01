package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KlG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43794KlG extends C0RQ implements Function1 {

    /* renamed from: $c */
    public final /* synthetic */ Context f2598$c;
    public final /* synthetic */ Function1 $callback;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ List $images;
    public final /* synthetic */ C0CN $imagesAttemptedToSave;
    public final /* synthetic */ C0CN $imagesSaved;
    public final /* synthetic */ List $mediaUris;
    public final /* synthetic */ boolean $suppressToast;
    public final /* synthetic */ C41996JtR this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43794KlG(Context context, FbUserSession fbUserSession, C41996JtR c41996JtR, List list, List list2, Function1 function1, C0CN c0cn, C0CN c0cn2, boolean z) {
        super(1);
        this.f2598$c = context;
        this.$imagesSaved = c0cn;
        this.$imagesAttemptedToSave = c0cn2;
        this.$mediaUris = list;
        this.$images = list2;
        this.$suppressToast = z;
        this.this$0 = c41996JtR;
        this.$fbUserSession = fbUserSession;
        this.$callback = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map map = (Map) obj;
        C24750yX.A0G(map, 0);
        String strA0c = AnonymousClass001.A0c("save result", map);
        if ((strA0c != null && strA0c.equals("true")) || AbstractC18140lj.A0c(AnonymousClass001.A0c("reason for failure", map), this.f2598$c.getString(2132023698), false)) {
            this.$imagesSaved.element++;
        }
        this.$imagesAttemptedToSave.element++;
        Object obj2 = map.get("saved media uri");
        if (obj2 != null) {
            this.$mediaUris.add(obj2);
        }
        if (this.$imagesAttemptedToSave.element == this.$images.size()) {
            if (!this.$suppressToast) {
                EEN een = (EEN) C273418w.A0D(this.this$0.A03);
                Context context = this.f2598$c;
                Object[] objArrA1a = AnonymousClass001.A1a(Integer.valueOf(this.$imagesSaved.element), this.$imagesAttemptedToSave.element);
                C152387Av c152387Av = new C152387Av();
                c152387Av.A01 = 2132023730;
                c152387Av.A04 = objArrA1a;
                een.A01(context, c152387Av);
            }
            Function1 function1 = this.$callback;
            C03R c03rA17 = C18N.A17("save result", "true");
            List list = this.$mediaUris;
            C24750yX.A0G(list, 0);
            function1.invoke(AbstractC93754aD.A0y(AbstractC22351AkC.A00(725), C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list, null), c03rA17));
        }
        return C0Es.A00;
    }
}
