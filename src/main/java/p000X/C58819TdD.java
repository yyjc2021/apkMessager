package p000X;

import com.facebook.messaging.lockbox.LockBoxStorageManager;

/* renamed from: X.TdD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58819TdD implements C48Y {
    public final /* synthetic */ C22I A00;
    public final /* synthetic */ String A01;

    public C58819TdD(C22I c22i, String str) {
        this.A00 = c22i;
        this.A01 = str;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C59159TjN c59159TjNA00;
        String str;
        AbstractC11950Wl abstractC11950Wl = (AbstractC11950Wl) obj;
        if (!(abstractC11950Wl instanceof C0V9) || (c59159TjNA00 = AbstractC57440SnK.A00(((C0V9) abstractC11950Wl).A00)) == null || (str = c59159TjNA00.A00) == null) {
            this.A00.A03();
        } else {
            this.A00.A05(str);
            LockBoxStorageManager.INSTANCE.moveRecoveryCodeFromLegacyToLockBox(this.A01, str);
        }
    }
}
