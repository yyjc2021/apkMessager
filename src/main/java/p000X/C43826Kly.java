package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kly, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43826Kly extends C0RQ implements Function1 {
    public static final C43826Kly A00 = new C43826Kly();

    public C43826Kly() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map map;
        String string;
        Object obj2;
        C7n7 c7n7 = (C7n7) obj;
        C24750yX.A0G(c7n7, 0);
        if (!(c7n7 instanceof C37127Hiy)) {
            return C18N.A17("", AbstractC22354AkF.A0r());
        }
        C37127Hiy c37127Hiy = (C37127Hiy) c7n7;
        C4AG c4ag = (C4AG) c37127Hiy.A0K.A00;
        if (c4ag == null || (map = ((AbstractC29761Kr) c4ag).A04) == null) {
            map = AbstractC41552JjU.A00(null, null, c37127Hiy).A0H;
        }
        if (map == null || (obj2 = map.get("origin")) == null || (string = obj2.toString()) == null) {
            string = XplatRemoteAsset.UNKNOWN;
        }
        return C18O.A0y(string, AbstractC41168JdI.A00(string));
    }
}
