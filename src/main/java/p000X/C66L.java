package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* renamed from: X.66L */
/* loaded from: classes4.dex */
public final class C66L extends C4GP {
    public final ContentResolver A00;
    public final C4GP A01;
    public final C2F5 A02;
    public final C0K4 A03;

    public C66L(ContentResolver contentResolver, C4GP c4gp, C2F5 c2f5) {
        C24750yX.A0G(c2f5, 1);
        C24750yX.A0G(c4gp, 2);
        this.A02 = c2f5;
        this.A01 = c4gp;
        this.A00 = contentResolver;
        this.A03 = AnonymousClass016.A00(C0RG.A00, C66M.A00);
    }

    @Override // p000X.C4GP
    public /* bridge */ /* synthetic */ C4N3 A07(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        C24750yX.A0G(interfaceC877346o, 0);
        C24750yX.A0G(c4Hb, 1);
        return new P07(interfaceC877346o, c4Hb);
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0185  */
    @Override // p000X.C4GP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A0A(C4N3 c4n3, InterfaceC55861RrF interfaceC55861RrF) throws NumberFormatException, IOException {
        C2L1 c2l1;
        int i;
        int i2;
        C2L1 c2l12;
        P07 p07 = (P07) c4n3;
        C24750yX.A0G(p07, 0);
        C4Hb c4Hb = p07.A03;
        C2CD c2cd = ((C46J) c4Hb).A07;
        C1292166w c1292166w = null;
        if (!(c2cd instanceof C2L1) || (c2l1 = (C2L1) c2cd) == null) {
            interfaceC55861RrF.onFailure(AnonymousClass001.A0L("imageRequest is not an instance of E2EEImageRequest"));
            return;
        }
        Uri uri = c2l1.A01;
        if (uri != null) {
            try {
                InputStream inputStreamOpenInputStream = this.A00.openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    return;
                }
                try {
                    interfaceC55861RrF.CQ5(inputStreamOpenInputStream, -1);
                    inputStreamOpenInputStream.close();
                    return;
                } finally {
                }
            } catch (IOException e) {
                C18960nH.A0H("[MP] EncryptedMediaNetworkFetcher", AnonymousClass001.A0Z(uri, "Failed to fetch from localContentUri ", AnonymousClass001.A0k()), e);
            }
        }
        Uri uri2 = c2l1.A02;
        if (uri2 != null) {
            C2CD c2cdA00 = C2CD.A00(uri2);
            if (c2cdA00 == null) {
                interfaceC55861RrF.onFailure(AnonymousClass001.A0L("Unable to wrap http fetch state for receiver fetch"));
                return;
            }
            C50602Ku c50602Ku = new C50602Ku(c4Hb, c2cdA00);
            C4GP c4gp = this.A01;
            c4gp.A0A(c4gp.A07(p07.A02, c50602Ku), new C54410R4m(p07, interfaceC55861RrF));
            return;
        }
        C1291766s c1291766s = c2l1.A03;
        if (c1291766s == null) {
            interfaceC55861RrF.onFailure(AnonymousClass001.A0L("Encrypted payload required but it's null"));
            return;
        }
        C51029Oin c51029Oin = new C51029Oin(interfaceC55861RrF, p07, this, c2l1, c1291766s);
        Integer num = C0RG.A00;
        C1292166w c1292166w2 = new C1292166w(num, num, null, false);
        if (!(c4Hb instanceof C46J)) {
            c2cd = null;
        }
        if ((c2cd instanceof C2L1) && (c2l12 = (C2L1) c2cd) != null) {
            c1292166w = c2l12.A04;
        }
        Boolean boolValueOf = Boolean.valueOf(c4Hb.BaC());
        if (C24750yX.areEqual(boolValueOf, true)) {
            num = C0RG.A01;
        } else if (C18O.A1Y(boolValueOf, false)) {
            num = C0RG.A0C;
        }
        if (c1292166w != null) {
            c1292166w2 = new C1292166w(c1292166w.A02, num, c1292166w.A01, c1292166w.A03);
        }
        C2F5 c2f5 = this.A02;
        Uri uri3 = ((C2CD) c2l1).A05;
        C24750yX.A0C(uri3);
        Uri uri4 = c2l1.A00;
        C3La c3La = c2l1.A06;
        FbUserSession fbUserSession = (FbUserSession) c2f5.A05.get();
        C24750yX.A0F(fbUserSession);
        C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06(fbUserSession, 16585);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        List<String> pathSegments = uri3.getPathSegments();
        long j = -1;
        if (!pathSegments.isEmpty()) {
            try {
                Object objA0U = AbstractC12100Xa.A0U(pathSegments);
                C24750yX.A0C(objA0U);
                j = Long.parseLong((String) objA0U);
            } catch (NumberFormatException unused) {
            }
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36322495480810459L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36322495483431921L);
        InterfaceC164947n1 interfaceC164947n1A01 = C2F5.A01(c2f5);
        C51031Oip c51031Oip = new C51031Oip(uri4, fbUserSession, c51029Oin, c1291766s);
        if (!zAc4) {
            c1292166w2 = null;
        } else if (zAc42) {
            c1292166w2 = new C1292166w(c1292166w2.A02, c1292166w2.A00, c1292166w2.A01, true);
        }
        C51040Oj0 c51040Oj0 = (mobileConfigUnsafeContext.Ac4(36322495476550580L) || mobileConfigUnsafeContext.Ac4(36322495486970898L)) ? new C51040Oj0((Kaleidoscope) c2f5.A04.A00.get()) : null;
        Context context = c2f5.A01;
        C1290166a c1290166aA02 = c2f5.A02();
        String str = ((FbUserSessionImpl) fbUserSession).A02;
        if (c3La != null) {
            i = c3La.A00;
            int i3 = c3La.A01;
            if (i3 != 0 && i3 != Integer.MAX_VALUE) {
                i2 = i3 - i;
            }
            AbstractC99344kW.A03(context, uri3, uri4, null, c1290166aA02, c51031Oip, c51040Oj0, interfaceC164947n1A01, c1291766s, c4gj, str, !zAc4 ? String.valueOf(c1292166w2) : null, i, i2, j, true, false);
        }
        i = 0;
        i2 = c1291766s.A02;
        AbstractC99344kW.A03(context, uri3, uri4, null, c1290166aA02, c51031Oip, c51040Oj0, interfaceC164947n1A01, c1291766s, c4gj, str, !zAc4 ? String.valueOf(c1292166w2) : null, i, i2, j, true, false);
    }
}
