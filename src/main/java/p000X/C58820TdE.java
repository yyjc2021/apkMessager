package p000X;

import android.content.Context;
import android.widget.Toast;
import com.facebook.messaging.lockbox.LockBoxStorageManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.TdE */
/* loaded from: classes11.dex */
public final class C58820TdE implements C48Y {

    /* renamed from: $t */
    public final int f3356$t;
    public final Object A00;

    public C58820TdE(Object obj, int i) {
        this.f3356$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C22I c22i;
        C23229AzN c23229AzN;
        C58351TBd c58351TBd;
        EnumC56750SUk enumC56750SUk;
        C22I c22i2;
        C22I c22i3;
        Object c23230AzO;
        switch (this.f3356$t) {
            case 0:
                String str = (String) obj;
                C22I c22i4 = (C22I) this.A00;
                if (str == null) {
                    c23230AzO = new C23230AzO(S9A.A00);
                    c22i3 = c22i4;
                    c22i3.A05(c23230AzO);
                } else {
                    C23229AzN c23229AzN2 = new C23229AzN();
                    c23229AzN2.A00 = str;
                    c23229AzN2.A01 = null;
                    c23229AzN = c23229AzN2;
                    c22i = c22i4;
                    break;
                }
            case 1:
                SZC szc = (SZC) obj;
                if (szc instanceof S9H) {
                    C22I c22i5 = (C22I) this.A00;
                    c58351TBd = new C58351TBd();
                    c58351TBd.A01 = AnonymousClass001.A0K();
                    enumC56750SUk = EnumC56750SUk.A0G;
                    c22i2 = c22i5;
                } else if (szc instanceof S9G) {
                    C22I c22i6 = (C22I) this.A00;
                    c58351TBd = new C58351TBd();
                    c58351TBd.A01 = false;
                    enumC56750SUk = ((S9G) szc).A00;
                    c22i2 = c22i6;
                } else {
                    if (szc != null) {
                        throw C18N.A16();
                    }
                    C22I c22i7 = (C22I) this.A00;
                    c58351TBd = new C58351TBd();
                    c58351TBd.A01 = false;
                    enumC56750SUk = EnumC56750SUk.A0D;
                    c22i2 = c22i7;
                }
                c58351TBd.A00 = enumC56750SUk;
                SkN skN = new SkN();
                skN.A00 = enumC56750SUk;
                skN.A01 = c58351TBd.A01;
                c23229AzN = skN;
                c22i = c22i2;
                break;
            case 2:
                SkV skV = (SkV) obj;
                Context context = (Context) this.A00;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("result:");
                Toast.makeText(context, AnonymousClass001.A0b(skV != null ? Boolean.valueOf(skV.A03) : "error", sbA0k), 1).show();
                return;
            case 3:
                C22I c22i8 = (C22I) this.A00;
                c23230AzO = Boolean.valueOf(obj instanceof C11260To);
                c22i3 = c22i8;
                c22i3.A05(c23230AzO);
            case 4:
                LockBoxStorageManager.INSTANCE.nullableComplete((C22I) this.A00, obj);
                return;
            default:
                C0V2 c0v2 = (C0V2) obj;
                InterfaceC75803de interfaceC75803de = LockBoxStorageManager.logger;
                if (interfaceC75803de != null) {
                    interfaceC75803de.AV3("LOCK_BOX_BACKUP_BLOCK_STORE_END");
                }
                LockBoxStorageManager lockBoxStorageManager = LockBoxStorageManager.INSTANCE;
                lockBoxStorageManager.markEntrySaveSuccess();
                C22I c22i9 = (C22I) this.A00;
                c23230AzO = Integer.valueOf(lockBoxStorageManager.parseBackupManagerResultToLockboxResult(c0v2));
                c22i3 = c22i9;
                c22i3.A05(c23230AzO);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c23230AzO = c23229AzN;
        c22i3 = c22i;
        c22i3.A05(c23230AzO);
    }
}
