package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.6J9 */
/* loaded from: classes4.dex */
public final class C6J9 implements InterfaceC162907ja {
    public final double A00;
    public final FbUserSession A01;
    public final CallerContext A02;
    public final VideoPlayerParams A03;
    public final ImmutableMap A04;
    public final ImmutableSet A05;
    public final Map A06;
    public final boolean A07;
    public final boolean A08;

    public C6J9(FbUserSession fbUserSession, CallerContext callerContext, VideoPlayerParams videoPlayerParams, ImmutableMap immutableMap, ImmutableSet immutableSet, Map map, double d, boolean z, boolean z2) {
        this.A03 = videoPlayerParams;
        this.A01 = fbUserSession;
        this.A04 = immutableMap;
        this.A05 = immutableSet;
        this.A00 = d;
        this.A07 = z;
        this.A02 = callerContext;
        this.A06 = map;
        this.A08 = z2;
    }

    public static final String A00(C6J9 c6j9) {
        EnumC39998IyN enumC39998IyN;
        c6j9.A02("GraphQLStoryProps");
        BaseModelWithTree baseModelWithTree = (BaseModelWithTree) c6j9.A02("GraphQLMedia");
        if (baseModelWithTree == null || (enumC39998IyN = (EnumC39998IyN) baseModelWithTree.A0P(EnumC39998IyN.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 968642340)) == null) {
            return null;
        }
        return enumC39998IyN.name();
    }

    public static final String A01(C6J9 c6j9) {
        ImmutableList immutableListA0N;
        c6j9.A02("GraphQLStoryProps");
        BaseModelWithTree baseModelWithTree = (BaseModelWithTree) c6j9.A02("GraphQLMedia");
        if (baseModelWithTree == null || (immutableListA0N = baseModelWithTree.A0N(420409332, C56520SCa.class, 857529263)) == null || immutableListA0N.isEmpty()) {
            return null;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C4GG c4ggA0e = C18N.A0e(immutableListA0N);
        while (c4ggA0e.hasNext()) {
            BaseModelWithTree baseModelWithTree2 = (BaseModelWithTree) c4ggA0e.next();
            if (sbA0k.length() > 0) {
                sbA0k.append(";");
            }
            sbA0k.append(baseModelWithTree2.A0E(934616806));
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            sbA0k.append(baseModelWithTree2.A0E(-510524321));
        }
        return sbA0k.toString();
    }

    @NeverInline
    public Object A02(String str) {
        ImmutableMap immutableMap = this.A04;
        if (immutableMap == null) {
            return null;
        }
        return immutableMap.get(str);
    }

    @NeverInline
    public String A03() {
        String str;
        VideoPlayerParams videoPlayerParams = this.A03;
        return (videoPlayerParams == null || (str = videoPlayerParams.A0u) == null) ? "" : str;
    }

    public boolean A04() {
        VideoPlayerParams videoPlayerParams = this.A03;
        return videoPlayerParams != null && videoPlayerParams.A1a;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0061  */
    @Override // p000X.InterfaceC162907ja
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cqg(C6G2 c6g2) throws JSONException {
        boolean z;
        String string;
        String strA0L;
        ImmutableList immutableListA0N;
        c6g2.A02(C0RG.A0j, String.valueOf(A03()));
        Integer num = C0RG.A1G;
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0G(fbUserSession, 0);
        c6g2.A02(num, String.valueOf(HVB.A03(fbUserSession, this, false)));
        Integer num2 = C0RG.A1O;
        String strA00 = A00(this);
        String strA01 = StrictModeDI.empty;
        c6g2.A02(num2, strA00 == null ? StrictModeDI.empty : A00(this));
        c6g2.A02(C0RG.A02, A00(this) == null ? StrictModeDI.empty : A00(this));
        Integer num3 = C0RG.A0L;
        A02("GraphQLStoryProps");
        BaseModelWithTree baseModelWithTree = (BaseModelWithTree) A02("GraphQLMedia");
        if (baseModelWithTree == null || (immutableListA0N = baseModelWithTree.A0N(420409332, C56520SCa.class, 857529263)) == null) {
            z = false;
        } else {
            boolean zIsEmpty = immutableListA0N.isEmpty();
            z = true;
            if (zIsEmpty) {
            }
        }
        c6g2.A02(num3, String.valueOf(z));
        Integer num4 = C0RG.A0M;
        if (A01(this) != null) {
            strA01 = A01(this);
        }
        c6g2.A02(num4, strA01);
        Integer num5 = C0RG.A0q;
        String strValueOf = String.valueOf(this.A00);
        c6g2.A02(num5, strValueOf);
        Integer num6 = C0RG.A0G;
        VideoPlayerParams videoPlayerParams = this.A03;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        int i = 0;
        while (true) {
            if (i >= c77173i9._children.size()) {
                string = null;
                break;
            }
            if (c77173i9.A0E(i) != null && (strA0L = c77173i9.A0E(i).A0L()) != null && strA0L.contains("content_owner_id_new")) {
                try {
                    string = C18N.A18(strA0L).getString("content_owner_id_new");
                    break;
                } catch (JSONException e) {
                    C18960nH.A0H("RichVideoPlayerParams", "tracking code json parsing failed.", e);
                }
            }
            i++;
        }
        c6g2.A02(num6, string);
        c6g2.A02(C0RG.A1C, String.valueOf(videoPlayerParams.A0l));
        videoPlayerParams.Cqg(c6g2);
        ImmutableMap immutableMap = this.A04;
        if (immutableMap != null) {
            C4GG it = immutableMap.keySet().iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                c6g2.A05("RichVideoPlayerParams:additionalData", strA0h, immutableMap.get(strA0h) == null ? "" : String.valueOf(immutableMap.get(strA0h)));
            }
        }
        ImmutableSet immutableSet = this.A05;
        if (immutableSet != null) {
            C4GG it2 = immutableSet.iterator();
            while (it2.hasNext()) {
                c6g2.A05("RichVideoPlayerParams:oneTimeKeys", AnonymousClass001.A0h(it2), "");
            }
        }
        c6g2.A05("RichVideoPlayerParams", "aspectRatio", strValueOf);
        c6g2.A05("RichVideoPlayerParams", "callerContext", String.valueOf(this.A02));
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C6J9) {
                C6J9 c6j9 = (C6J9) obj;
                if (!Objects.equal(this.A03, c6j9.A03) || !Objects.equal(Double.valueOf(this.A00), Double.valueOf(c6j9.A00)) || !Objects.equal(this.A02, c6j9.A02) || !Objects.equal(this.A04, c6j9.A04) || !Objects.equal(((FbUserSessionImpl) this.A01).A02, ((FbUserSessionImpl) c6j9.A01).A02) || !Objects.equal(this.A06, c6j9.A06) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A08), c6j9.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, this.A04, Double.valueOf(this.A00), null, this.A02, this.A06, Boolean.valueOf(this.A08)});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoPlayerParams : (");
        sbA0k.append(this.A03);
        sbA0k.append(", additionalData : ");
        ImmutableMap immutableMap = this.A04;
        StringBuilder sbA0l = AnonymousClass001.A0l(immutableMap.size() * 8);
        sbA0l.append('{');
        C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
        boolean z = true;
        while (c4ggA0S.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
            if (!z) {
                AnonymousClass001.A1G(sbA0l);
            }
            sbA0l.append(entryA13.getKey());
            sbA0l.append('=');
            sbA0l.append(entryA13.getValue());
            sbA0l.append("\n");
            z = false;
        }
        sbA0k.append(AnonymousClass001.A0f(sbA0l));
        sbA0k.append(", loggingExtras : ");
        sbA0k.append(this.A06);
        sbA0k.append(", oneTimeKeys : ");
        sbA0k.append(this.A05);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
