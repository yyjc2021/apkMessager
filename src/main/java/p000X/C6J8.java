package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.6J8 */
/* loaded from: classes4.dex */
public final class C6J8 {
    public boolean A04;
    public boolean A06;
    public final FbUserSession A07;
    public final Map A08 = new HashMap();
    public final Set A09 = new HashSet();
    public double A00 = 0.0d;
    public boolean A05 = false;
    public CallerContext A01 = CallerContext.A08;
    public Map A03 = null;
    public VideoPlayerParams A02 = new VideoPlayerParams(new C6J1());

    public C6J8(FbUserSession fbUserSession) {
        this.A07 = fbUserSession;
    }

    public static C6J9 A00(FbUserSession fbUserSession, CallerContext callerContext, VideoPlayerParams videoPlayerParams, Map map, Set set, double d) {
        return new C6J9(fbUserSession, callerContext, videoPlayerParams, ImmutableMap.copyOf(map), ImmutableSet.A08(set), null, d, false, false);
    }

    public C6J9 A01() {
        if (this.A04) {
            Set set = this.A09;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.A08.remove(it.next());
            }
            set.clear();
        }
        VideoPlayerParams videoPlayerParams = this.A02;
        return new C6J9(this.A07, this.A01, videoPlayerParams, ImmutableMap.copyOf(this.A08), ImmutableSet.A08(this.A09), this.A03, this.A00, this.A05, this.A06);
    }

    public void A02(CallerContext callerContext) {
        if (callerContext == null) {
            callerContext = CallerContext.A08;
        }
        this.A01 = callerContext;
    }

    public void A03(C6J9 c6j9) {
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        if (videoPlayerParams != null) {
            this.A02 = videoPlayerParams;
        }
        ImmutableMap immutableMap = c6j9.A04;
        if (immutableMap != null) {
            this.A08.putAll(immutableMap);
        }
        ImmutableSet immutableSet = c6j9.A05;
        if (immutableSet != null) {
            this.A09.addAll(immutableSet);
        }
        double d = c6j9.A00;
        if (d != 0.0d) {
            this.A00 = d;
        }
        this.A01 = c6j9.A02;
        Map map = c6j9.A06;
        if (map != null) {
            this.A03 = map;
        }
        this.A06 = c6j9.A08;
        this.A05 = c6j9.A07;
    }

    public void A04(Object obj, String str) {
        if (obj != null) {
            this.A08.put(str, obj);
            this.A09.remove(str);
        }
    }
}
