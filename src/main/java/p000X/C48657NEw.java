package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableSet;
import java.io.File;
import redex.C$StoreFenceHelper;

/* renamed from: X.NEw */
/* loaded from: classes9.dex */
public final class C48657NEw {
    public static final ImmutableSet A02;
    public final C273418w A00 = AbstractC93734aB.A0W();
    public final C273418w A01 = C273518x.A00(131281);

    static {
        ImmutableSet immutableSetA03 = ImmutableSet.A03("image/jpeg", "image/jpg");
        C24750yX.A0C(immutableSetA03);
        A02 = immutableSetA03;
    }

    public final MSQ A00(Uri uri, FbUserSession fbUserSession, Integer num, String str, String str2, int i, int i2) throws Throwable {
        MSQ msq;
        Integer num2;
        L9Q l9qA02;
        File file;
        String path;
        File fileA01;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22363AkO.A0u(1, uri, str, str2, num);
        L9Q l9q = null;
        try {
            try {
                L9O l9o = (L9O) C273418w.A0D(this.A01);
                num2 = C0RG.A00;
                l9qA02 = l9o.A02(uri, num2);
                file = l9qA02.A00;
            } catch (Exception e) {
                e = e;
            }
            if (!file.exists() || file.length() <= 0) {
                throw AnonymousClass001.A0H(AnonymousClass001.A0Z(uri, "failed to resolve backing file: ", AnonymousClass001.A0k()));
            }
            try {
                path = file.getPath();
                C24750yX.A0C(path);
                C273418w.A07(this.A00).A00();
                try {
                    fileA01 = ((N22) C1C7.A02(null, fbUserSession, 114893)).A01(str, str2);
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                l9q = l9qA02;
                Integer num3 = C0RG.A01;
                msq = new MSQ();
                msq.A02 = num3;
                msq.A00 = null;
                msq.A01 = e;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (l9q != null) {
                    l9q.A00();
                    return msq;
                }
                return msq;
            } catch (Throwable th) {
                th = th;
                l9q = l9qA02;
                l9q.A00();
                throw th;
            }
            try {
                ((InterfaceC55900Rs2) AbstractC93754aD.A0l(148266)).Ctp(new QQ3(1.0f, i2, i, i, false, true, false), path, fileA01.getPath());
                msq = new MSQ();
                msq.A02 = num2;
                msq.A00 = fileA01;
                msq.A01 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } catch (Exception e4) {
                e = e4;
                try {
                    fileA01.delete();
                } catch (Exception unused) {
                }
                Integer num4 = C0RG.A01;
                msq = new MSQ();
                msq.A02 = num4;
                msq.A00 = null;
                msq.A01 = e;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                l9qA02.A00();
                return msq;
            }
            l9qA02.A00();
            return msq;
        } catch (Throwable th2) {
            th = th2;
            if (0 == 0) {
                throw th;
            }
        }
    }
}
