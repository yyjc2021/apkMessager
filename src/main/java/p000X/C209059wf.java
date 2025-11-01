package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.concurrent.ExecutorService;

/* renamed from: X.9wf */
/* loaded from: classes5.dex */
public final class C209059wf {
    public final CallerContext A01 = CallerContext.A0B("PeopleYouMayKnowItemsFetcher");
    public final ExecutorService A03 = (ExecutorService) C272118f.A01(16421);
    public final ExecutorService A02 = (ExecutorService) C272118f.A01(16437);
    public final C273418w A00 = C273518x.A00(66943);

    public final C2AH A00(Context context, FbUserSession fbUserSession, Integer num, String str, String str2, String str3, int i, boolean z) {
        C24750yX.A0I(context, fbUserSession);
        int iIntValue = num != null ? num.intValue() : C18N.A08(C37601jo.A00((C37601jo) C273418w.A0D(this.A00)), 36604460076047547L);
        C64352vo c64352vo = new C64352vo(35);
        c64352vo.A08("after_param", str);
        c64352vo.A07("first_param", Integer.valueOf(i));
        c64352vo.A08("location", str2);
        c64352vo.A07("max", Integer.valueOf(iIntValue));
        c64352vo.A07("picture_size", Integer.valueOf(MapboxConstants.ANIMATION_DURATION));
        if (str3 != null) {
            c64352vo.A04(C24750yX.A07(str3), "directory_slice");
        }
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        c84793wtA00.A03.A01 = RequestPriority.INTERACTIVE;
        c84793wtA00.A01 = this.A01;
        c84793wtA00.A04 = 0L;
        ((AbstractC91064Mx) c84793wtA00).A03 = 0L;
        return C2AA.A02(new C28510Dc0(this, 6), AbstractC93744aC.A0T(fbUserSession, c84793wtA00), z ? this.A02 : this.A03);
    }
}
