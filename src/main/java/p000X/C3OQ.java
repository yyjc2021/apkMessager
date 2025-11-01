package p000X;

import com.facebook.messaging.lockbox.LockBoxStorageManager;
import org.json.JSONObject;

/* renamed from: X.3OQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3OQ implements C48Y {

    /* renamed from: $t */
    public final int f308$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C3OQ(C22I c22i, String str, C03G c03g, int i) {
        this.f308$t = i;
        this.A01 = c22i;
        this.A00 = c03g;
        this.A02 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    @Override // p000X.C48Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        JSONObject jSONObject;
        switch (this.f308$t) {
            case 0:
                C68533Ay c68533Ay = (C68533Ay) obj;
                if ((c68533Ay != null ? c68533Ay.A00 : null) != null || c68533Ay == null || (jSONObject = c68533Ay.A01) == null) {
                    ((C22I) this.A01).A05(false);
                } else {
                    C03G c03g = (C03G) this.A00;
                    if (jSONObject.has((String) c03g.element)) {
                        jSONObject.remove((String) c03g.element);
                        String strA03 = C24750yX.A03(jSONObject);
                        C672632x c672632x = new C672632x();
                        c672632x.A00 = strA03;
                        C33801cn c33801cn = LockBoxStorageManager.backupManager;
                        if (c33801cn == null) {
                            C24750yX.A0O("backupManager");
                            throw C0RU.createAndThrow();
                        }
                        c33801cn.A00.A01(c672632x, C39P.A02, this.A02).A04(new C58820TdE(this.A01, 3));
                    }
                }
                InterfaceC75803de interfaceC75803de = LockBoxStorageManager.logger;
                if (interfaceC75803de != null) {
                    interfaceC75803de.AV3("LOCK_BOX_DELETE_SECRET_END");
                    return;
                }
                return;
            case 1:
                LockBoxStorageManager lockBoxStorageManager = LockBoxStorageManager.INSTANCE;
                lockBoxStorageManager.nullableComplete((C22I) this.A01, lockBoxStorageManager.parseToLockBoxResult((String) obj, (String) ((C03G) this.A00).element, this.A02));
                return;
            default:
                return;
        }
    }
}
