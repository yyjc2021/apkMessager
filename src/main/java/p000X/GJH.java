package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public final class GJH {
    public final Context A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C113755Vh A0C;
    public final ExecutorService A0D;

    public GJH(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 65700);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 65701);
        this.A00 = FbInjector.A00();
        this.A0D = (ExecutorService) C272118f.A01(16437);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 100915);
        this.A0C = (C113755Vh) AbstractC272018e.A05(68352);
        this.A04 = C273318u.A00(65905);
        this.A0B = C273518x.A00(65904);
        this.A03 = AbstractC165607oQ.A0O();
        this.A09 = C273518x.A00(68564);
        this.A05 = C273318u.A00(68563);
        this.A0A = C273318u.A01(context, 69014);
    }

    public static final String A00(int i) {
        switch (i) {
            case 0:
                return "none";
            case 1:
            case 10:
            case 15:
                return "sticker";
            case 2:
            case 8:
                return "image";
            case 3:
                return "gif";
            case 4:
            case 9:
                return "video";
            case 5:
                return "audio";
            case 6:
                return "file";
            case 7:
                return "xma";
            case 11:
            case 12:
            case 13:
            case 14:
            case 16:
                return "others";
            default:
                return XplatRemoteAsset.UNKNOWN;
        }
    }
}
