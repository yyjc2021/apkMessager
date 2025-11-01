package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.io.InputStream;

/* renamed from: X.Oip, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51031Oip implements InterfaceC55932Rsi {
    public final Uri A00;
    public final FbUserSession A01;
    public final InterfaceC55932Rsi A02;
    public final C1291766s A03;

    public C51031Oip(Uri uri, FbUserSession fbUserSession, InterfaceC55932Rsi interfaceC55932Rsi, C1291766s c1291766s) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A03 = c1291766s;
        this.A00 = uri;
        this.A02 = interfaceC55932Rsi;
    }

    public static final void A00(Uri uri, C1291766s c1291766s) {
        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 2342165504695618531L)) {
            Integer num = c1291766s.A04;
            int iA00 = AbstractC1291566q.A00(C0RG.A0C);
            if (num != null && num.intValue() == iA00 && c1291766s.A08) {
                String strA03 = C24750yX.A03(uri);
                String str = c1291766s.A06;
                if (str != null) {
                    ((AFI) AbstractC272018e.A05(69448)).backupFile(strA03, str);
                } else {
                    C18960nH.A0E("[MP] MediaManager", "save to camera roll mime type is null");
                }
            }
        }
    }

    @Override // p000X.InterfaceC55932Rsi
    public void C4p(BT8 bt8, Throwable th, int i) {
        this.A02.C4p(bt8, th, i);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CQ6(InputStream inputStream, int i, boolean z) {
        A00(this.A00, this.A03);
        this.A02.CQ6(inputStream, i, z);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CXJ(String str, byte[] bArr, long j, long j2, long j3, boolean z) {
        if (z) {
            A00(this.A00, this.A03);
        }
        this.A02.CXJ(str, bArr, j, j2, j3, z);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CXK(String str, Uri uri) {
        this.A02.CXK(str, uri);
    }

    @Override // p000X.InterfaceC55932Rsi
    public void CXL(String str, String str2) {
        this.A02.CXL(str, str2);
    }
}
