package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;

/* renamed from: X.5wA */
/* loaded from: classes4.dex */
public final class C125875wA {
    public InterfaceC76673fl A00;
    public final Context A01 = (Context) AbstractC272018e.A09(null, 66026);
    public final C0M4 A02 = new C271818c(65727);

    public C125875wA(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x00d1, code lost:
    
        if (r1 != null) goto L115;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A00(ServiceException serviceException, boolean z, boolean z2) {
        Resources resources;
        int i;
        int i2;
        EnumC37701k2 enumC37701k2 = serviceException.errorCode;
        String string = null;
        if (enumC37701k2 == EnumC37701k2.API_ERROR) {
            Uri uri = AbstractC70253Kd.A00;
            ApiErrorResult apiErrorResult = (ApiErrorResult) serviceException.result.A0A();
            AnonymousClass066.A00(apiErrorResult);
            boolean zA00 = AbstractC70253Kd.A00(apiErrorResult);
            if (z && !zA00) {
                C1BN.A0G(AbstractC272018e.A09(this.A00, 65552));
                int iA00 = apiErrorResult.A00();
                if (iA00 == 535) {
                    i2 = 2132022924;
                    string = this.A01.getString(i2);
                } else {
                    if (iA00 != 536) {
                        switch (iA00) {
                            case 100:
                                i2 = 2132033591;
                                break;
                            case 200:
                                i2 = 2132033590;
                                break;
                            case 321:
                                i2 = 2132021907;
                                break;
                            case 332:
                                i2 = 2132021935;
                                break;
                            case 368:
                                i2 = 2132031219;
                                break;
                            case 506:
                                i2 = 2132031217;
                                break;
                            case 803:
                                i2 = 2132023187;
                                break;
                            case 1357010:
                                i2 = 2132018750;
                                break;
                            case 1404006:
                                i2 = 2132033180;
                                break;
                            case 1404078:
                                i2 = 2132033179;
                                break;
                            case 1446005:
                                i2 = 2132022744;
                                break;
                            case 1446008:
                                i2 = 2132022742;
                                break;
                            case 1446011:
                                i2 = 2132022743;
                                break;
                            case 1446013:
                                i2 = 2132022745;
                                break;
                            case 1446034:
                                i2 = 2132022746;
                                break;
                            case 1609005:
                                i2 = 2132032973;
                                break;
                            case 1610007:
                                i2 = 2132031218;
                                break;
                            default:
                                switch (iA00) {
                                    case 520:
                                        i2 = 2132022933;
                                        break;
                                    case 521:
                                    case 524:
                                    case 529:
                                    case 532:
                                    case 533:
                                        i2 = 2132022925;
                                        break;
                                    case 522:
                                        i2 = 2132022923;
                                        break;
                                    case 523:
                                    case 525:
                                    case 530:
                                    case 531:
                                        break;
                                    case 526:
                                        i2 = 2132022934;
                                        break;
                                    case 527:
                                        i2 = 2132022932;
                                        break;
                                    case 528:
                                        i2 = 2132022926;
                                        break;
                                    default:
                                        switch (iA00) {
                                            case 1357005:
                                                i2 = 2132018751;
                                                break;
                                            case 1357006:
                                                i2 = 2132018749;
                                                break;
                                            default:
                                                C18N.A0I(this.A02).DBI("ErrorMessageGenerator", AbstractC10760Rg.A0V("No error message for error code ", iA00));
                                                break;
                                        }
                                }
                        }
                    } else {
                        i2 = 2132022927;
                    }
                    string = this.A01.getString(i2);
                }
                return string;
            }
            string = apiErrorResult.A03();
        } else {
            if (enumC37701k2 != EnumC37701k2.CONNECTION_FAILURE) {
                if (enumC37701k2 == EnumC37701k2.TAGGING_ERROR) {
                    resources = this.A01.getResources();
                    i = 2132031218;
                }
                if (z2) {
                    return this.A01.getString(2132023194);
                }
                return string;
            }
            resources = this.A01.getResources();
            i = 2132029019;
            string = resources.getString(i);
        }
        if (string == null) {
            if (z2) {
            }
        }
        return string;
    }
}
