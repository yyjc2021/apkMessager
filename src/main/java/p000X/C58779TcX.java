package p000X;

import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException;
import com.facebook.secure.strictmodedi.StrictModeDI;
import redex.C$StoreFenceHelper;

/* renamed from: X.TcX, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58779TcX implements U9L {
    public final /* synthetic */ TDC A00;
    public final /* synthetic */ C22I A01;

    public C58779TcX(TDC tdc, C22I c22i) {
        this.A01 = c22i;
        this.A00 = tdc;
    }

    @Override // p000X.U9L
    public void C4X(BackupException backupException, Integer num, Integer num2) {
        EnumC56750SUk enumC56750SUkA00 = TDC.A00(backupException);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Restore module fetch failure (error: ");
        sbA0k.append(enumC56750SUkA00.loggingName);
        sbA0k.append(", attempts remaining: ");
        Object obj = StrictModeDI.empty;
        Object obj2 = num;
        if (num == null) {
            obj2 = StrictModeDI.empty;
        }
        sbA0k.append(obj2);
        sbA0k.append(", backoff time (s): ");
        if (num2 != null) {
            obj = num2;
        }
        C18960nH.A0H("VestaLoginClient", AnonymousClass001.A0b(obj, sbA0k), backupException);
        SkV skV = new SkV();
        skV.A01 = num2;
        skV.A00 = enumC56750SUkA00;
        skV.A03 = false;
        skV.A02 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01.A05(skV);
    }

    @Override // p000X.U9L
    public void onSuccess(String str) {
        C22I c22i = this.A01;
        EnumC56750SUk enumC56750SUk = EnumC56750SUk.A0G;
        SkV skV = new SkV();
        skV.A01 = null;
        skV.A00 = enumC56750SUk;
        skV.A03 = true;
        skV.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c22i.A05(skV);
    }
}
