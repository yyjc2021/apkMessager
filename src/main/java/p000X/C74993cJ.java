package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3cJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74993cJ extends C0RQ implements Function1 {
    public static final C74993cJ A00 = new C74993cJ();

    public C74993cJ() {
        super(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0031  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String strA01;
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Key: ");
        sbA0k.append(AnonymousClass001.A0j(entry));
        sbA0k.append(", Class: ");
        Object value = entry.getValue();
        if (value != null) {
            Class<?> cls = value.getClass();
            Map map = C08O.A03;
            C24750yX.A0G(cls, 1);
            strA01 = AbstractC069208n.A01(cls);
            if (strA01 == null) {
                strA01 = StrictModeDI.empty;
            }
        }
        sbA0k.append(strA01);
        sbA0k.append(", Value: ");
        return AnonymousClass001.A0b(entry.getValue(), sbA0k);
    }
}
