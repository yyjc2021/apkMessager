package p000X;

import android.os.Looper;
import android.webkit.MimeTypeMap;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;

/* renamed from: X.NfD, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49023NfD implements OT4 {
    public Looper A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    @Override // p000X.OT4
    public void DJj(BSX bsx) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
            C24750yX.A0C(looperMyLooper);
        }
        this.A00 = looperMyLooper;
        C44899LBa c44899LBa = C44899LBa.A01;
        String strA03 = C24750yX.A03(AbstractC44900LBb.A01(AbstractC93734aB.A0F(bsx.A04), true));
        File fileA0G = AnonymousClass001.A0G(strA03);
        String strA0h = AbstractC44811L6q.A0h(MimeTypeMap.getFileExtensionFromUrl(strA03));
        if (strA0h == null) {
            strA0h = "application/octet-stream";
        }
        C44926LCt c44926LCt = new C44926LCt(fileA0G, strA0h);
        C51316OqH c51316OqH = new C51316OqH(new C51313OqE(EnumC44931LCz.A0E));
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A05);
        C53032Yd.A03(new OHE(1, c51316OqH, c44926LCt, this, new C49344NmU(fbUserSessionA04, this, bsx, fileA0G)), C53032Yd.A0C).A05(new C3NS(0, fbUserSessionA04, this, bsx));
    }
}
